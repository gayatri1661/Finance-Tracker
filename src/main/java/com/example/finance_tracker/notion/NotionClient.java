package com.example.finance_tracker.notion;

import java.util.HashMap;


import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.finance_tracker.dto.FinanceNotionDTO;


import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
public class NotionClient {
	 private final WebClient webClient;

	 @Value("${notion.api.database-id}")
     private String databaseId;

    @Value("${notion.api.data-source-id}")
    private String dataSourceId;

    public NotionClient(WebClient.Builder builder,
	                        @Value("${notion.api.base-url}") String baseUrl,
	                        @Value("${notion.api.token}") String token,
	                        @Value("${notion.api.version}") String version) {
	    this.webClient = builder
	                .baseUrl(baseUrl)
	                .defaultHeader("Authorization", "Bearer " + token)
	                .defaultHeader("Notion-Version", version)
	                .defaultHeader("Content-Type", "application/json")
	                .build();
	}
    
    public void createPage(FinanceNotionDTO dto) {

    	Map<String, Object> body = new HashMap<>();

        body.put("parent", Map.of("database_id", databaseId));
        body.put("properties", buildProperties(dto));

        webClient.post()
                .uri("/pages")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }
    
    public void updatePage(String pageId, FinanceNotionDTO dto) {

    	Map<String, Object> body = Map.of(
                "properties", buildProperties(dto)
        );

        webClient.patch()
                .uri("/pages/" + pageId)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }
    
    private Map<String, Object> buildProperties(FinanceNotionDTO dto) {

        Map<String, Object> props = new HashMap<>();

        // Entry (Title)
        props.put("Entry", Map.of(
                "title", List.of(
                        Map.of("text", Map.of("content", dto.getEntry()))
                )
        ));

        // Date
        props.put("Date", Map.of(
                "date", Map.of("start", dto.getDate())
        ));

        number(props, "Rent and utilities", dto.getRent());
        number(props, "Groceries", dto.getGroceries());
        number(props, "Snacks", dto.getSnacks());
        number(props, "Food orders", dto.getFoodOrders());
        number(props, "Outings", dto.getOutings());
        number(props, "Big basket orders", dto.getBigBasket());
        number(props, "Others", dto.getOthers());

        // Paid By (Select)
        if (dto.getPaidBy() != null) {
            props.put("Paid by", Map.of(
                    "select", Map.of("name", dto.getPaidBy())
            ));
        }

        // Notes
        if (dto.getNotes() != null) {
            props.put("Notes", Map.of(
                    "rich_text", List.of(
                            Map.of("text", Map.of("content", dto.getNotes()))
                    )
            ));
        }
        return props;
    }
    
    private void number(Map<String, Object> props, String name, Double val) {

        if (val != null) {
            props.put(name, Map.of("number", val));
        }
    }
    
    public String findByDate(String date) {
    	Map<String, Object> body = Map.of(
                    "filter", Map.of(
                            "property", "Date",
                            "date", Map.of("equals", date)
                    )
                );

        return webClient.post()
                .uri("/data_sources/" + dataSourceId + "/query")
                .bodyValue(body)
                .retrieve()
                .onStatus(
                    status -> status.isError(),
                    resp -> resp.bodyToMono(String.class)
                            .map(err -> new RuntimeException("Notion Query Error: " + err))
                )
                .bodyToMono(String.class)
                .block();
    }


}
