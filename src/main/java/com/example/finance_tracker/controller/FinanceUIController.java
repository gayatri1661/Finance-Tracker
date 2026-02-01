package com.example.finance_tracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.finance_tracker.dto.FinanceNotionDTO;
import com.example.finance_tracker.service.FinanceService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/ui")
@RequiredArgsConstructor
public class FinanceUIController {

	private final FinanceService financeService;
	
	@GetMapping("/form")
    public String showForm() {
        return "redirect:/finance.html";
    }

    @PostMapping("/submit")
    public String submitForm(FinanceNotionDTO form) {

        FinanceNotionDTO dto = map(form);

        financeService.upsert(dto);

        return "redirect:/finance.html?success=true";
    }

    private FinanceNotionDTO map(FinanceNotionDTO f) {

        FinanceNotionDTO dto = new FinanceNotionDTO();

        dto.setDate(f.getDate());
        dto.setEntry(f.getEntry());
        dto.setRent(f.getRent());
        dto.setGroceries(f.getGroceries());
        dto.setSnacks(f.getSnacks());
        dto.setFoodOrders(f.getFoodOrders());
        dto.setOutings(f.getOutings());
        dto.setBigBasket(f.getBigBasket());
        dto.setOthers(f.getOthers());

        dto.setPaidBy(f.getPaidBy());
        dto.setNotes(f.getNotes());

        return dto;
    }
}
