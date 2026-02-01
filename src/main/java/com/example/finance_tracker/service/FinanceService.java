package com.example.finance_tracker.service;

import org.springframework.stereotype.Service;

import com.example.finance_tracker.dto.FinanceNotionDTO;
import com.example.finance_tracker.dto.NotionCreatePageRequest;
import com.example.finance_tracker.notion.NotionClient;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class FinanceService {

	private final NotionClient notionClient;
    private final ObjectMapper mapper = new ObjectMapper();
    
    public void upsert(FinanceNotionDTO dto) {

    	try {
            // 1. Search by date
            String response = notionClient.findByDate(dto.getDate());

            JsonNode root = mapper.readTree(response);
            JsonNode results = root.get("results");

            // 2. If exists → Update
            if (results.size() > 0) {
                String pageId = results.get(0).get("id").asText();
                notionClient.updatePage(pageId, dto);
            }

            // 3. Else → Create
            notionClient.createPage(dto);

        } catch (Exception e) {
            throw new RuntimeException("UPSERT failed", e);
        }
    }

}
