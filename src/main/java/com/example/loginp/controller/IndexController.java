package com.example.loginp.controller;

import com.example.loginp.service.index.IndexService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Controller
public class IndexController {

    @Resource(name = "defaultIndexService")
    protected IndexService indexService;

    @GetMapping(value = "${url.hoyo.index.page:}")
    public String index(Model model, HttpServletRequest request, HttpServletResponse response) {
        return indexService.index(model, request, response);
    }
}
