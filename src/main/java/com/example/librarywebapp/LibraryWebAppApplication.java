package com.example.librarywebapp;

import com.example.librarywebapp.controller.HomeController;
import com.example.librarywebapp.controller.LibraryController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.HandlerMapping;
import org.springframework.web.servlet.ViewResolver;

@SpringBootApplication
public class LibraryWebAppApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(LibraryWebAppApplication.class, args);
        System.out.println(context.getBean(HomeController.class));
        System.out.println(context.getBean(LibraryController.class));
        System.out.println(context.getBean(DispatcherServlet.class));
        System.out.println(context.getBeansOfType(HandlerMapping.class));
        System.out.println(context.getBeansOfType(ViewResolver.class));

    }

}
