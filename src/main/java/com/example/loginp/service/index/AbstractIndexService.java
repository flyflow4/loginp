package com.example.loginp.service.index;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.ui.Model;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AbstractIndexService implements IndexService {

    @Value("${html.default.page}")
    private String indexHtml;

    @Value("${url.login.page:}")
    private String loginUrl;

    @Value("${url.sign.page:}")
    private String signUrl;

    @Override
    public String index(Model model, HttpServletRequest request, HttpServletResponse response) {
        model.addAttribute("loginUrl", loginUrl);
        model.addAttribute("signUrl", signUrl);
        return indexHtml;
    }
}
