package com.nick.jsfspringboot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/debug")
    public String debug() {
        return "Spring MVC is working at: " + new java.util.Date();
    }

    @GetMapping("/check-xhtml")
    public String checkXhtmlContent() {
        try {
            java.io.InputStream is = getClass().getClassLoader().getResourceAsStream("META-INF/resources/test.xhtml");
            if (is == null) {
                return "File not found: META-INF/resources/test.xhtml";
            }

            StringBuilder content = new StringBuilder();
            try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(is))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }
            }
            return "Raw XHTML content:\n" + content.toString();
        } catch (Exception e) {
            return "Error reading file: " + e.getMessage();
        }
    }
}