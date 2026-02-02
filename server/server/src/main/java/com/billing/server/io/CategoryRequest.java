package com.billing.server.io;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CategoryRequest {

    private String name;        // Category name sent by client
    private String description; // Category description
    private String bgColor;     // Background color for the category
    private String imgUrl;
}
