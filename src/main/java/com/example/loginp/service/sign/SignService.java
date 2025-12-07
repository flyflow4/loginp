package com.example.loginp.service.sign;

import org.springframework.ui.Model;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public interface SignService {

    public String signGet(Model model, HttpServletRequest request, HttpServletResponse response);

    public String signPost(Model model, HttpServletRequest request, HttpServletResponse response);
}
