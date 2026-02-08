package com.example.userflowmapper.service.impl;

import com.example.userflowmapper.handler.CustomException;
import com.example.userflowmapper.service.HTMLFetchService;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class HTMLFetchServiceImpl implements HTMLFetchService {

    @Override
    public Document fetch(String url) {
        log.info("HTMLFetchService :: fetch() :: Init -");
        try {
            log.info("HTMLFetchService :: fetch() :: Ends -");
            return Jsoup.connect(url)
                    .userAgent(
                            "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) " +
                                    "AppleWebKit/537.36 (KHTML, like Gecko) " +
                                    "Chrome/121.0.0.0 Safari/537.36"
                    )
                    .header("Accept", "text/html")
                    .header("Accept-Language", "en-US,en;q=0.9")
                    .timeout(10_000)
                    .ignoreHttpErrors(true)
                    .ignoreContentType(true)
                    .get();
        } catch (Exception e) {
            log.error("HTMLFetchService :: fetch() :: Error - Failed to fetch URL: {}", url);
            throw new CustomException("Failed to fetch URL: " + url, e);
        }
    }
}
