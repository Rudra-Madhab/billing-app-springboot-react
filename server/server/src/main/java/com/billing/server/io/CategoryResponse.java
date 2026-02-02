package com.billing.server.io;

import lombok.Builder;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Builder
public class CategoryResponse {

    private String categoryId;   // <-- add this
    private String name;
    private String description;
    private String bgColor;
    private String imgUrl;       // keep the name consistent with entity
    private Timestamp createdAt; // <-- add this
    private Timestamp updatedAt;
}
