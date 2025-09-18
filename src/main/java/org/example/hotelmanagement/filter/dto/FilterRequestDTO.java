package org.example.hotelmanagement.filter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilterRequestDTO {
  private List<FilterCriterion> filters = new ArrayList<>();
  private String logicalOperator = "AND"; // AND or OR
  private PaginationDTO pagination;
  private List<SortDTO> sort;

  // Nested class for pagination
  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  public static class PaginationDTO {
    private int page = 0;
    private int size = 20;
    private long total;
  }

  // Nested class for sorting
  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  public static class SortDTO {
    private String field;
    private String direction = "ASC"; // ASC or DESC
  }
}
