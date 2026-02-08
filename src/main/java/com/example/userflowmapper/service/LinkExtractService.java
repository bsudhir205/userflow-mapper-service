package com.example.userflowmapper.service;

import org.jsoup.nodes.Document;

import java.util.List;

public interface LinkExtractService {

    List<String> extractInternalLinks(Document document, String domain);
}
