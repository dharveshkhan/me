package com.company.crtracker.controller;

import com.company.crtracker.service.ChangeRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    private final ChangeRequestService changeRequestService;

    public ReportController(ChangeRequestService changeRequestService) {
        this.changeRequestService = changeRequestService;
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("byQbr", changeRequestService.countByQbr());
        model.addAttribute("byTribe", changeRequestService.countByTribe());
        model.addAttribute("byStatus", changeRequestService.countByStatus());
        model.addAttribute("byQbrTribeStatus", changeRequestService.countByQbrTribeStatus());
        model.addAttribute("delayedCrs", changeRequestService.getDelayedCrs());
        model.addAttribute("pageTitle", "Reports");
        model.addAttribute("activeNav", "reports");
        return "reports";
    }
}
