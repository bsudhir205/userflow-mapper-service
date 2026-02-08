package com.example.userflowmapper.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class LinkEdgeDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String from;
    private String to;
}
