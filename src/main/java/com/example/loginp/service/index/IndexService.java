package com.example.loginp.service.index;

import org.springframework.ui.Model;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public interface IndexService {

    public String index(Model model, HttpServletRequest request, HttpServletResponse response);
}
