package com.example.userflowmapper.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
public class CrawlResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String url;
    private int totalPagesVisited;
    private String pages;
}
