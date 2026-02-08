package com.example.userflowmapper.utils;

import com.example.userflowmapper.handler.CustomException;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;

@Slf4j
public class URLUtils {

    public static String extractBaseDomain(String url) {
        try {
            URI uri = new URI(url);
            return uri.getScheme() + "://" + uri.getHost();
        } catch (Exception e) {
            log.error("Invalid URL: {}", url);
            throw new CustomException("Invalid URL: " + url, e);
        }
    }

    public static String normalize(String url) {
        return url.replaceAll("#.*", "")
                .replaceAll("\\?.*", "")
                .replaceAll("/$", "");
    }
}
