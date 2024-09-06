package org.nomis.central.service;

import org.nomis.central.domain.dto.ApiResponse;
import org.nomis.central.domain.dto.MenuRequest;
import org.nomis.central.domain.dto.PageDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MenuService {

    ApiResponse saveMenu(MenuRequest request);

    ApiResponse updateMenu(Long id,MenuRequest request);

    List<MenuRequest> getAllMenus(Boolean withChild);

    List<MenuRequest> getAllMenusByParentId(Integer parentId);

    ApiResponse delete(Long id);

    PageDTO getPageQueryMenu(Pageable pageable);
}
