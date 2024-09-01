package org.nomis.central.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PageDTO {
    private long totalRecords;
    private int pageNumber;
    private int pageSize;
    private int totalPages;
    private List<? extends Object> content = new ArrayList<>();
}
