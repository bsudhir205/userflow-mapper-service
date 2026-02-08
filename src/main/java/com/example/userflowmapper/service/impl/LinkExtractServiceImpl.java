package com.example.userflowmapper.service.impl;

import com.example.userflowmapper.service.LinkExtractService;
import com.example.userflowmapper.utils.URLUtils;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class LinkExtractServiceImpl implements LinkExtractService {

    @Override
    public List<String> extractInternalLinks(Document document, String domain) {
        log.info("LinkExtractService :: extractInternalLinks() :: Init -");
        List<String> links = document.select("a[href]")
                .stream()
                .map(element -> element.absUrl("href"))
                .filter(link -> link.startsWith(domain))
                .map(URLUtils::normalize)
                .distinct()
                .toList();
        log.info("LinkExtractService :: extractInternalLinks() :: Ends -");
        return links;
    }
}
