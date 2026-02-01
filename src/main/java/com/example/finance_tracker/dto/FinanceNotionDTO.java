package com.example.finance_tracker.dto;

import lombok.Data;

@Data
public class FinanceNotionDTO {

    private String date;
    private String entry;

    private Double rent;
    private Double groceries;
    private Double snacks;
    private Double foodOrders;
    private Double outings;
    private Double bigBasket;
    private Double others;

    private String paidBy;
    private String notes;
}