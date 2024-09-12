package org.nomis.central.utils;

import org.nomis.central.domain.dto.PageDTO;
import org.springframework.data.domain.Page;
import java.util.List;

public final class PaginationUtil {
    private PaginationUtil() {
    }


    public static PageDTO generatePagination(Page<? extends Object> page, List records) {
        long totalRecords = page.getTotalElements();
        int pageNumber = page.getNumber();
        int pageSize = page.getSize();
        int totalPages = page.getTotalPages();
        return PageDTO.builder().totalRecords(totalRecords)
                .pageNumber(pageNumber)
                .pageSize(pageSize)
                .totalPages(totalPages)
                .content(records).build();
    }
}
