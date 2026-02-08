package com.example.userflowmapper.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class CrawlRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "URL cannot be empty.")
    @Pattern(
            regexp = "https?://.*",
            message = "URL must be a valid HTTP or HTTPS URL."
    )
    private String url;

    @Min(value = 1, message = "maxDepth must be greater than or equal to 1.")
    @Max(value = 5, message = "maxDepth must be lesser than or equal to 5.")
    private int maxDepth = 2;
}
