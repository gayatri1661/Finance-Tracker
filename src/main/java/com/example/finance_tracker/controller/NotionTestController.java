package com.example.finance_tracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance_tracker.dto.NotionCreatePageRequest;
import com.example.finance_tracker.notion.NotionClient;

@RestController
@RequestMapping("/api/notion")
public class NotionTestController {
	
	private final NotionClient notionClient;

    public NotionTestController(NotionClient notionClient) {
        this.notionClient = notionClient;
    }
/*
    @PostMapping("/test-entry")
    public String createTest(@RequestBody NotionCreatePageRequest request) {
        return notionClient.createPage(request);
    }
    
    @GetMapping("/health")
    public String health() {
        return "UP";
    }*/

}
