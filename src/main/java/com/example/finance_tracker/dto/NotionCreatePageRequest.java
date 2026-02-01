package com.example.finance_tracker.dto;

import lombok.Data;

@Data
public class NotionCreatePageRequest {

    private String date;
    private String entry;

    private Double groceries;
    private Double snacks;
	private String paidBy;
    private String notes;
}
