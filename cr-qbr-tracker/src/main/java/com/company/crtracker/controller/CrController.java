package com.company.crtracker.controller;

import com.company.crtracker.model.ChangeRequest;
import com.company.crtracker.model.CrSearchCriteria;
import com.company.crtracker.model.User;
import com.company.crtracker.service.AuthService;
import com.company.crtracker.service.ChangeRequestService;
import com.company.crtracker.util.AppConstants;
import com.company.crtracker.util.DateUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;
import java.util.Optional;

@Controller
public class CrController {

    private final ChangeRequestService changeRequestService;
    private final AuthService authService;

    public CrController(ChangeRequestService changeRequestService, AuthService authService) {
        this.changeRequestService = changeRequestService;
        this.authService = authService;
    }

    @GetMapping("/cr/list")
    public String list(@RequestParam(required = false) String qbr,
                       @RequestParam(required = false) String tribe,
                       @RequestParam(required = false) String sector,
                       @RequestParam(required = false) String status,
                       @RequestParam(required = false) String search,
                       @RequestParam(defaultValue = "LAST_UPDATED_DATE") String sortBy,
                       @RequestParam(defaultValue = "DESC") String sortDir,
                       @RequestParam(defaultValue = "1") int page,
                       Model model) {
        CrSearchCriteria criteria = buildCriteria(qbr, tribe, sector, status, search, sortBy, sortDir, page);
        Map<String, Object> paged = changeRequestService.getPagedResults(criteria);

        model.addAttribute("crs", paged.get("crs"));
        model.addAttribute("total", paged.get("total"));
        model.addAttribute("totalPages", paged.get("totalPages"));
        model.addAttribute("currentPage", paged.get("currentPage"));
        model.addAttribute("criteria", criteria);
        addFilterOptions(model);
        model.addAttribute("pageTitle", "CR List");
        model.addAttribute("activeNav", "cr-list");
        return "cr-list";
    }

    @GetMapping("/cr/{crId}")
    public String detail(@PathVariable String crId, Model model, RedirectAttributes redirectAttributes) {
        Optional<ChangeRequest> cr = changeRequestService.findById(crId);
        if (cr.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Change Request not found: " + crId);
            return "redirect:/cr/list";
        }
        model.addAttribute("cr", cr.get());
        model.addAttribute("auditLogs", changeRequestService.getAuditHistory(crId));
        model.addAttribute("pageTitle", "CR Detail - " + crId);
        model.addAttribute("activeNav", "cr-list");
        return "cr-detail";
    }

    @GetMapping("/cr/add")
    public String addForm(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) {
            redirectAttributes.addFlashAttribute("error", "Admin access required to add CRs");
            return "redirect:/cr/list";
        }
        model.addAttribute("cr", new ChangeRequest());
        model.addAttribute("editMode", false);
        addFormOptions(model);
        model.addAttribute("pageTitle", "Add Change Request");
        model.addAttribute("activeNav", "cr-add");
        return "cr-form";
    }

    @GetMapping("/cr/{crId}/edit")
    public String editForm(@PathVariable String crId, HttpSession session, Model model,
                           RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) {
            redirectAttributes.addFlashAttribute("error", "Admin access required to edit CRs");
            return "redirect:/cr/" + crId;
        }
        Optional<ChangeRequest> cr = changeRequestService.findById(crId);
        if (cr.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Change Request not found: " + crId);
            return "redirect:/cr/list";
        }
        model.addAttribute("cr", cr.get());
        model.addAttribute("editMode", true);
        addFormOptions(model);
        model.addAttribute("pageTitle", "Edit Change Request - " + crId);
        model.addAttribute("activeNav", "cr-add");
        return "cr-form";
    }

    @PostMapping("/cr/save")
    public String save(@RequestParam(required = false) String crId,
                       @RequestParam String crTitle,
                       @RequestParam String qbr,
                       @RequestParam String tribe,
                       @RequestParam(required = false) String sector,
                       @RequestParam String currentStatus,
                       @RequestParam(required = false) String brsdCompletedDate,
                       @RequestParam(required = false) String designStartDate,
                       @RequestParam(required = false) String designCompletedDate,
                       @RequestParam(required = false) String developmentStartDate,
                       @RequestParam(required = false) String developmentCompletedDate,
                       @RequestParam(required = false) String sitStartDate,
                       @RequestParam(required = false) String sitCompletedDate,
                       @RequestParam(required = false) String uatStartDate,
                       @RequestParam(required = false) String uatCompletedDate,
                       @RequestParam(required = false) String goLiveDate,
                       @RequestParam(required = false) String designerName,
                       @RequestParam(required = false) String developerName,
                       @RequestParam(required = false) String testerName,
                       @RequestParam(required = false) String businessOwner,
                       @RequestParam(required = false) String remarks,
                       @RequestParam(defaultValue = "false") boolean editMode,
                       HttpSession session,
                       RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) {
            redirectAttributes.addFlashAttribute("error", "Admin access required");
            return "redirect:/cr/list";
        }

        User user = (User) session.getAttribute(AppConstants.SESSION_USER);
        ChangeRequest cr = new ChangeRequest();
        cr.setCrId(crId != null ? crId.trim() : null);
        cr.setCrTitle(crTitle);
        cr.setQbr(qbr);
        cr.setTribe(tribe);
        cr.setSector(sector);
        cr.setCurrentStatus(currentStatus);
        cr.setBrsdCompletedDate(DateUtil.parseInput(brsdCompletedDate));
        cr.setDesignStartDate(DateUtil.parseInput(designStartDate));
        cr.setDesignCompletedDate(DateUtil.parseInput(designCompletedDate));
        cr.setDevelopmentStartDate(DateUtil.parseInput(developmentStartDate));
        cr.setDevelopmentCompletedDate(DateUtil.parseInput(developmentCompletedDate));
        cr.setSitStartDate(DateUtil.parseInput(sitStartDate));
        cr.setSitCompletedDate(DateUtil.parseInput(sitCompletedDate));
        cr.setUatStartDate(DateUtil.parseInput(uatStartDate));
        cr.setUatCompletedDate(DateUtil.parseInput(uatCompletedDate));
        cr.setGoLiveDate(DateUtil.parseInput(goLiveDate));
        cr.setDesignerName(designerName);
        cr.setDeveloperName(developerName);
        cr.setTesterName(testerName);
        cr.setBusinessOwner(businessOwner);
        cr.setRemarks(remarks);

        try {
            if (editMode) {
                Optional<ChangeRequest> existing = changeRequestService.findById(crId);
                String oldStatus = existing.map(ChangeRequest::getCurrentStatus).orElse(null);
                changeRequestService.update(cr, user.getUsername(), oldStatus);
                redirectAttributes.addFlashAttribute("success", "Change Request updated successfully");
                return "redirect:/cr/" + crId;
            } else {
                if (cr.getCrId() == null || cr.getCrId().isBlank()) {
                    redirectAttributes.addFlashAttribute("error", "CR ID is required");
                    return "redirect:/cr/add";
                }
                if (changeRequestService.findById(cr.getCrId()).isPresent()) {
                    redirectAttributes.addFlashAttribute("error", "CR ID already exists: " + cr.getCrId());
                    return "redirect:/cr/add";
                }
                changeRequestService.create(cr, user.getUsername());
                redirectAttributes.addFlashAttribute("success", "Change Request created successfully");
                return "redirect:/cr/" + cr.getCrId();
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to save CR: " + e.getMessage());
            return editMode ? "redirect:/cr/" + crId + "/edit" : "redirect:/cr/add";
        }
    }

    private CrSearchCriteria buildCriteria(String qbr, String tribe, String sector, String status,
                                             String search, String sortBy, String sortDir, int page) {
        CrSearchCriteria criteria = new CrSearchCriteria();
        criteria.setQbr(qbr);
        criteria.setTribe(tribe);
        criteria.setSector(sector);
        criteria.setStatus(status);
        criteria.setSearch(search);
        criteria.setSortBy(sortBy);
        criteria.setSortDir(sortDir);
        criteria.setPage(page);
        return criteria;
    }

    private void addFilterOptions(Model model) {
        model.addAttribute("qbrOptions", AppConstants.QBR_OPTIONS);
        model.addAttribute("tribeOptions", AppConstants.TRIBE_OPTIONS);
        model.addAttribute("statusOptions", AppConstants.STATUS_OPTIONS);
        model.addAttribute("sectorOptions", changeRequestService.getDistinctSectors());
    }

    private void addFormOptions(Model model) {
        addFilterOptions(model);
    }

    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute(AppConstants.SESSION_USER);
        return authService.isAdmin(user);
    }
}
