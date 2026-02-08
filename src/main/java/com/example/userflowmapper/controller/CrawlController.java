package com.example.userflowmapper.controller;

import com.example.userflowmapper.constants.EndpointConstants;
import com.example.userflowmapper.dto.request.CrawlRequest;
import com.example.userflowmapper.dto.response.CrawlResponse;
import com.example.userflowmapper.service.CrawlService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class CrawlController {

    @Autowired
    private CrawlService service;

    @PostMapping(EndpointConstants.CRAWL)
    public ResponseEntity<CrawlResponse> crawl(@RequestBody CrawlRequest request) {
        log.info("CrawlController :: crawl() :: Init :: Request - {}", request);
        CrawlResponse response = service.crawl(request);
        log.info("CrawlController :: crawl() :: Ends :: Response - {}", response);
        return ResponseEntity.ok(response);
    }
}
