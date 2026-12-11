package com.example.librarywebapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/library")
public class LibraryController {
    @RequestMapping("/about")
    public String about() {
        return "about.html";
    }

    @RequestMapping("/catalog")
    public String catalog() {
        return "catalog.html";
    }
}
