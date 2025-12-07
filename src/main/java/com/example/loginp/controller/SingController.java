package com.example.loginp.controller;

import com.example.loginp.service.sign.SignService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Controller
public class SingController {

    @Resource(name="defaultSignService")
    protected SignService signService;

    @GetMapping(value = "${url.sign.page:}")
    public String signGet(Model model, HttpServletRequest request, HttpServletResponse response) {
        return signService.signGet(model,request,response);
    }

    @PostMapping(value = "${url.sign.add}")
    public String signPost(Model model, HttpServletRequest request, HttpServletResponse response) {
        return signService.signPost(model,request,response);
    }
}
