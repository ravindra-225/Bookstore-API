package com.bookstore.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDTO {
	@NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Price is required")
    private Double price;

    private LocalDate publishedDate;

    @NotNull(message = "Stock quantity is required")
    private Integer stockQuantity;

    private String description;

    @NotBlank(message = "Category is required")
    private String category;
}
