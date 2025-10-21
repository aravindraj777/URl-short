package com.buildlive.sample.service;

import com.buildlive.sample.dto.UrlRequestDto;
import com.buildlive.sample.dto.UrlResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;

public interface IUrlService {

    UrlResponseDto shortenUrl(UrlRequestDto data, HttpServletRequest http);
    HttpHeaders redirect(String id);
}
