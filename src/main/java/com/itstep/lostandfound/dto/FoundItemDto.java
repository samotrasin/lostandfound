package com.itstep.lostandfound.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FoundItemDto {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private String imageUrl;
    private String foundDate;
    private String createdDate;
    private String updatedDate;
    private String location;
    private String category;

    @NotNull(message = "User ID is required")
    private Long userId;

    private String userName;
    private String userEmail;
}
