package org.nomis.central.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.*;
import org.nomis.central.domain.entity.Menu;
import org.nomis.central.domain.entity.Permission;
import org.nomis.central.domain.entity.School;
import org.nomis.central.exception.EntityNotFoundException;
import org.nomis.central.repository.MenuRepository;
import org.nomis.central.repository.RoleMenuRepository;
import org.nomis.central.service.MenuService;

import org.nomis.central.utils.PaginationUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import static org.nomis.central.service.impl.ImplementerServiceImpl.UN_ARCHIVED;



@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class MenuServiceImpl implements MenuService {
    private final MenuRepository menuRepository;
    private final UserServiceImpl userService;
    private final RoleMenuRepository roleMenuRepository;
    private final static String ALL_PERMISSION = "all_permission";



    @Override
    public ApiResponse saveMenu(MenuRequest request) {

        Optional<Menu> byNameAndParentId = menuRepository.findByNameAndParentId(request.getName(), request.getParentId());
        byNameAndParentId.ifPresent(menu -> {
            throw new EntityNotFoundException(request.getParentId() + "parent with name already exist" + request.getName());

        });

        Menu menu = toMenu(request);

        menuRepository.save(menu);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Menu saved successfully")
                .data(menu)
                .build();
    }



    @Override
    public ApiResponse updateMenu(Long id,MenuRequest request) {

        menuRepository.findById(id).orElseThrow(()-> new EntityNotFoundException( "id"+ id));

        if(request.getParentId() != null) {

            if (Objects.equals(request.getId(), Long.valueOf(request.getParentId()))) {
                throw new EntityNotFoundException("Menu is the Same as Parent");
            }
        }

        Menu menu = toMenu(request);
        menu.setId(id);

        menuRepository.save(menu);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Menu saved successfully")
                .data(menu)
                .build();
    }

    private Menu getMenuById(Long id){
        return menuRepository
                .findById(id)
                .orElseThrow(()-> new EntityNotFoundException( "id"+ id));
    }


    @Override
    public List<MenuRequest> getAllMenus(Boolean withChild) {
        Set<String> permissions = userService.getCurrentLoggedInUser().getRoles().stream()
                        .flatMap(role -> role.getPermissions().stream())
                        .filter(permission -> permission.getArchived() == 0)
                        .map(Permission::getName)
                        .collect(Collectors.toSet());

        if (withChild) {
            return menuRepository.findAllByArchivedOrderByPositionAsc(UN_ARCHIVED).stream()
                    .map(menu -> {
                        MenuRequest menuDTO = toMenuDTO(menu, null, true);
                        if (menu.getParent() != null) {
                            menuDTO.setParentName(menu.getParent().getName());
                        }
                        return menuDTO;
                    })
                    .sorted(comparePositionAndId())
                    .toList();
        }

        Set<Menu> menus = filterMenuByCurrentUser();

        return menuRepository.findAllByArchivedAndParentIdOrderByPositionAsc(UN_ARCHIVED, null).stream()
                .map(menu -> {
                    boolean includeChildren = permissions.contains(ALL_PERMISSION);
                    MenuRequest menuDTO = toMenuDTO(menu, includeChildren ? null : menus, includeChildren);
                    if (menu.getParent() != null) {
                        menuDTO.setParentName(menu.getParent().getName());
                    }
                    return menuDTO;
                })
                .filter(menuDTO -> menuDTO.getId() != null)
                .sorted(comparePositionAndId())
                .toList();
    }

    private Set<Menu> filterMenuByCurrentUser() {
        return userService.getCurrentLoggedInUser().getRoles().stream()
                        .flatMap(role -> role.getMenu().stream())
                        .collect(Collectors.toSet());
    }

    private Comparator<MenuRequest> comparePositionAndId() {
        // Compare by first position and then id
        return Comparator.comparing(MenuRequest::getPosition)
                .thenComparing(MenuRequest::getId);
    }


    @Override
    public List<MenuRequest> getAllMenusByParentId(Integer parentId) {
        if(parentId == 0) parentId = null;
        return menuRepository.findAllByArchivedAndParentIdOrderByIdDesc(UN_ARCHIVED, parentId).stream().
                map(menu -> {
                    MenuRequest menuDTO =  toMenuDTO(menu, null, true);
                    Menu parent = menu.getParent();
                    if(parent != null)menuDTO.setParentName(parent.getName());
                    return menuDTO;
                }).toList();
    }


    public ApiResponse delete(Long id){

        Menu menu = menuRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Menu by id: " + id + " not found."));

        if(!menu.getChildren().isEmpty()){
            throw new EntityNotFoundException( "Sub menus ,This has sub menus reassign or delete them");
        }
        //delete roleMenu
        roleMenuRepository.deleteByMenuId(menu.getId());
        menuRepository.delete(menu);

        return ApiResponse.builder()
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .message("Menu Deleted Succeccfully")
                .build();
    }


    public Menu toMenu(MenuRequest menuDTO) {
        if (menuDTO == null) {
            return null;
        }
        Menu menu = new Menu();
        BeanUtils.copyProperties(menuDTO, menu);

        if (menuDTO.getChildren() != null) {
            menu.setChildren(new HashSet<>(menuDTO.getChildren()));
        }

        return menu;
    }


    public MenuRequest toMenuDTO(Menu menu, Set<Menu> menus, Boolean withChild) {
        if ( menu == null ) {
            return null;
        }


        MenuRequest menuDTO = new MenuRequest();
        BeanUtils.copyProperties(menu, menuDTO);
        Set<Menu> menuSet = new HashSet<>();

        boolean found = false;
        if(withChild){
            Set<Menu> set1 = menu.getChildren();
            if ( set1 != null ) {
                menuDTO.setChildren(new HashSet<>(set1) );
            }
            return menuDTO;
        } else {
            if (menus != null && !menus.isEmpty()) {
                for (Menu menu1 : menus) {
                    menu.getChildren().forEach(menu2 -> {
                        if (Objects.equals(menu2.getId(), menu1.getId())) {
                            menuSet.add(menu2);
                        }
                    });
                    if (Objects.equals(menu1.getId(), menu.getId())) {
                        found = true;
                    }
                }
            }
            if(found){
                menuDTO.setChildren(menuSet);
                return menuDTO;
            }
        }

        return new MenuRequest();
    }



    @Override
    public PageDTO getPageQueryMenu(Pageable pageable) {
        Page<Menu> allMenu = findAllMenu(pageable);
        return PaginationUtil.generatePagination(allMenu, getMenuFromPage(allMenu));
    }

    private Page<Menu> findAllMenu(Pageable pageable) {

        Page<Menu> menus = menuRepository.findAll(pageable);
        if (menus.isEmpty()) {
            throw new EntityNotFoundException("No school found");
        }
        return menus;
    }

    public List<MenuRequest> getMenuFromPage(Page<Menu> page) {
        return page.getContent().stream()
                .map(this::toMenuRequestDTO)
                .collect(Collectors.toList());
    }

    public MenuRequest toMenuRequestDTO(Menu menu) {
        if (menu == null) {
            return null;
        }
        MenuRequest menuDTO = new MenuRequest();
        BeanUtils.copyProperties(menu, menuDTO);
        return menuDTO;
    }



}
