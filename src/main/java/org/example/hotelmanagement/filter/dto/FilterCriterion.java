package org.example.hotelmanagement.filter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilterCriterion {
  private String field;
  private FilterOperation operation;
  private Object value;
  private Object secondValue; // For BETWEEN operations
  private List<Object> values; // For IN/NOT_IN operations

  // Constructor for simple operations
  public FilterCriterion(String field, FilterOperation operation, Object value) {
    this.field = field;
    this.operation = operation;
    this.value = value;
  }
}
