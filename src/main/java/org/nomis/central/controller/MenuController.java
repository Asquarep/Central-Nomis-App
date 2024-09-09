package org.nomis.central.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.MenuRequest;
import org.nomis.central.domain.dto.PageDTO;
import org.nomis.central.service.MenuService;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
public class MenuController {

    private final MenuService menuService;

    private static final String BASE_VERSION = "/api/v1/menu";


    @PostMapping(BASE_VERSION + "/save")
    //@PreAuthorize("hasAnyAuthority('admin_write', 'admin_read', 'admin_delete', 'all_permission')")
    public ResponseEntity<ApiResponse> saveMemu(@Valid @RequestBody MenuRequest request){
        return ResponseEntity.ok(menuService.saveMenu(request));
    }


    @GetMapping(BASE_VERSION+ "/all")
    public ResponseEntity<List<MenuRequest>> getAllMenus(@RequestParam(required = false, defaultValue = "false") Boolean withChild) {
        return ResponseEntity.ok(this.menuService.getAllMenus(withChild));
    }

    @GetMapping(BASE_VERSION + "/parent/{id}")
    public ResponseEntity<List<MenuRequest>> getAllMenusByParentId(@PathVariable Integer id) {
        return ResponseEntity.ok(this.menuService.getAllMenusByParentId(id));
    }

    @PutMapping(BASE_VERSION +"/update/{id}")
    public ResponseEntity<ApiResponse> update(@PathVariable("id") Long id,@Valid @RequestBody MenuRequest request) {
        return ResponseEntity.ok(this.menuService.updateMenu(id,request));
    }

    @DeleteMapping(BASE_VERSION +"/{id}")
    public ResponseEntity<ApiResponse>delete(@PathVariable("id") Long id) {
       return ResponseEntity.ok(menuService.delete(id));
    }


    @GetMapping(BASE_VERSION +"/page-query")
    public ResponseEntity<PageDTO> pageQueryMenu(Pageable pageable) {
        return ResponseEntity.ok(menuService.getPageQueryMenu(pageable));
    }

}
