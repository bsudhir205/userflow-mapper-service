package com.example.userflowmapper.service.impl;

import com.example.userflowmapper.dto.LinkEdgeDTO;
import com.example.userflowmapper.dto.request.CrawlRequest;
import com.example.userflowmapper.dto.response.CrawlResponse;
import com.example.userflowmapper.enums.PageType;
import com.example.userflowmapper.handler.CustomException;
import com.example.userflowmapper.service.CrawlService;
import com.example.userflowmapper.service.HTMLFetchService;
import com.example.userflowmapper.service.LinkExtractService;
import com.example.userflowmapper.utils.URLUtils;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.nodes.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class CrawlServiceImpl implements CrawlService {

    private final HTMLFetchService htmlFetchService;
    private final LinkExtractService linkExtractService;

    @Autowired
    public CrawlServiceImpl(HTMLFetchService htmlFetchService, LinkExtractService linkExtractService) {
        this.htmlFetchService = htmlFetchService;
        this.linkExtractService = linkExtractService;
    }

    @Override
    public CrawlResponse crawl(CrawlRequest request) {
        log.info("CrawlService :: crawl() :: Init -");
        Set<String> visited = new HashSet<>();
        LinkedHashSet<PageType> pageFlow = new LinkedHashSet<>();
        crawlRecursion(request.getUrl(), request.getMaxDepth(), visited, pageFlow);
        String pages = pageFlow.stream().map(PageType::name).collect(Collectors.joining(" → "));
        log.info("CrawlService :: crawl() :: Ends -");
        return CrawlResponse.builder()
                .url(request.getUrl())
                .totalPagesVisited(visited.size())
                .pages(pages)
                .build();
    }

    private void crawlRecursion(String url, int depth, Set<String> visited, LinkedHashSet<PageType> pageFlow) {
        String normalizedUrl = URLUtils.normalize(url);
        if (depth <= 0) return;
        if (!visited.add(normalizedUrl)) return;

        Document document;
        try {
            document = htmlFetchService.fetch(normalizedUrl);
        } catch (CustomException ex) {
            log.error("Skipping URL due to fetch failure: {}", normalizedUrl);
            return;
        }

        PageType pageType = classify(normalizedUrl, document);
        pageFlow.add(pageType);

        List<String> links = linkExtractService.extractInternalLinks(document, URLUtils.extractBaseDomain(normalizedUrl));
        for (String link : links)
            crawlRecursion(link, depth - 1, visited, pageFlow);
    }

    private PageType classify(String url, Document document) {
        if (url.endsWith("/") || url.endsWith("/index.html")) {
            return PageType.HOME;
        }
        if (url.matches(".*/_[0-9]+/index\\.html$")) {
            return PageType.DETAIL;
        }
        if (url.contains("/category/")) {
            return PageType.CATEGORY;
        }
        if (url.contains("page-")
                || document.select(".product_pod").size() > 1) {
            return PageType.LIST;
        }
        return PageType.UNKNOWN;
    }
}
