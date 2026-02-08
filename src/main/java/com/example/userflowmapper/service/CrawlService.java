package com.example.userflowmapper.service;

import com.example.userflowmapper.dto.request.CrawlRequest;
import com.example.userflowmapper.dto.response.CrawlResponse;

public interface CrawlService {

    CrawlResponse crawl(CrawlRequest request);
}
