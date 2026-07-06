package com.company.crtracker.controller;

import com.company.crtracker.model.CrSearchCriteria;
import com.company.crtracker.model.DashboardSummary;
import com.company.crtracker.service.ChangeRequestService;
import com.company.crtracker.util.AppConstants;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DashboardController {

    private final ChangeRequestService changeRequestService;

    public DashboardController(ChangeRequestService changeRequestService) {
        this.changeRequestService = changeRequestService;
    }

    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(required = false) String qbr,
                            @RequestParam(required = false) String tribe,
                            @RequestParam(required = false) String sector,
                            @RequestParam(required = false) String status,
                            @RequestParam(required = false) String search,
                            Model model) {
        CrSearchCriteria criteria = buildCriteria(qbr, tribe, sector, status, search);
        DashboardSummary summary = changeRequestService.getDashboardSummary(criteria);

        model.addAttribute("summary", summary);
        model.addAttribute("criteria", criteria);
        model.addAttribute("qbrOptions", AppConstants.QBR_OPTIONS);
        model.addAttribute("tribeOptions", AppConstants.TRIBE_OPTIONS);
        model.addAttribute("statusOptions", AppConstants.STATUS_OPTIONS);
        model.addAttribute("sectorOptions", changeRequestService.getDistinctSectors());
        model.addAttribute("pageTitle", "Dashboard");
        model.addAttribute("activeNav", "dashboard");
        return "dashboard";
    }

    private CrSearchCriteria buildCriteria(String qbr, String tribe, String sector,
                                           String status, String search) {
        CrSearchCriteria criteria = new CrSearchCriteria();
        criteria.setQbr(qbr);
        criteria.setTribe(tribe);
        criteria.setSector(sector);
        criteria.setStatus(status);
        criteria.setSearch(search);
        return criteria;
    }
}
