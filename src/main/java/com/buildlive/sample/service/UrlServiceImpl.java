package com.buildlive.sample.service;

import com.buildlive.sample.data.UrlEntity;
import com.buildlive.sample.dto.UrlRequestDto;
import com.buildlive.sample.dto.UrlResponseDto;
import com.buildlive.sample.repository.UrlRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class UrlServiceImpl implements IUrlService{

    private final UrlRepository urlRepository;


    @Override
    public UrlResponseDto shortenUrl(UrlRequestDto data, HttpServletRequest request) {

        String id;
        do {
            id = RandomStringUtils.randomAlphanumeric(5,10);
        }
        while (urlRepository.existsById(id));
        urlRepository.save(new UrlEntity(
                id,
                data.url()
        ));

        String redirectUrl = request.getRequestURL().toString().replace("shorten-url",id);
        return new UrlResponseDto(data.url(), redirectUrl);
    }

    @Override
    public HttpHeaders redirect(String id) {

        UrlEntity url = urlRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Url not found"));

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setLocation(URI.create(url.getUrl()));
        return httpHeaders;
    }
}
