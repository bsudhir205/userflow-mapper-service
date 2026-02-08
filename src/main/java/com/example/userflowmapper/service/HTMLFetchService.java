package com.example.userflowmapper.service;

import org.jsoup.nodes.Document;

public interface HTMLFetchService {

    Document fetch(String url);
}
