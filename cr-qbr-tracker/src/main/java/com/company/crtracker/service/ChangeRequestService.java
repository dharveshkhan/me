package com.company.crtracker.service;

import com.company.crtracker.dao.AuditLogDao;
import com.company.crtracker.dao.ChangeRequestDao;
import com.company.crtracker.model.AuditLog;
import com.company.crtracker.model.ChangeRequest;
import com.company.crtracker.model.CrSearchCriteria;
import com.company.crtracker.model.DashboardSummary;
import com.company.crtracker.model.ReportCount;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ChangeRequestService {

    private final ChangeRequestDao changeRequestDao;
    private final AuditLogDao auditLogDao;

    public ChangeRequestService(ChangeRequestDao changeRequestDao, AuditLogDao auditLogDao) {
        this.changeRequestDao = changeRequestDao;
        this.auditLogDao = auditLogDao;
    }

    public Optional<ChangeRequest> findById(String crId) {
        return changeRequestDao.findById(crId);
    }

    public List<ChangeRequest> search(CrSearchCriteria criteria) {
        return changeRequestDao.search(criteria);
    }

    public int count(CrSearchCriteria criteria) {
        return changeRequestDao.count(criteria);
    }

    public DashboardSummary getDashboardSummary(CrSearchCriteria criteria) {
        return changeRequestDao.getDashboardSummary(criteria);
    }

    public List<String> getDistinctSectors() {
        return changeRequestDao.findDistinctSectors();
    }

    public Map<String, Object> getPagedResults(CrSearchCriteria criteria) {
        List<ChangeRequest> crs = search(criteria);
        int total = count(criteria);
        int totalPages = (int) Math.ceil((double) total / criteria.getPageSize());

        Map<String, Object> result = new HashMap<>();
        result.put("crs", crs);
        result.put("total", total);
        result.put("totalPages", Math.max(1, totalPages));
        result.put("currentPage", criteria.getPage());
        return result;
    }

    @Transactional
    public void create(ChangeRequest cr, String updatedBy) {
        changeRequestDao.insert(cr);
        AuditLog audit = new AuditLog();
        audit.setCrId(cr.getCrId());
        audit.setOldStatus(null);
        audit.setNewStatus(cr.getCurrentStatus());
        audit.setUpdatedBy(updatedBy);
        audit.setComments("CR created");
        auditLogDao.insert(audit);
    }

    @Transactional
    public void update(ChangeRequest cr, String updatedBy, String oldStatus) {
        changeRequestDao.update(cr);
        if (oldStatus != null && !oldStatus.equals(cr.getCurrentStatus())) {
            AuditLog audit = new AuditLog();
            audit.setCrId(cr.getCrId());
            audit.setOldStatus(oldStatus);
            audit.setNewStatus(cr.getCurrentStatus());
            audit.setUpdatedBy(updatedBy);
            audit.setComments("Status updated");
            auditLogDao.insert(audit);
        }
    }

    public List<AuditLog> getAuditHistory(String crId) {
        return auditLogDao.findByCrId(crId);
    }

    public List<ReportCount> countByQbr() {
        return changeRequestDao.countByQbr();
    }

    public List<ReportCount> countByTribe() {
        return changeRequestDao.countByTribe();
    }

    public List<ReportCount> countByStatus() {
        return changeRequestDao.countByStatus();
    }

    public List<ReportCount> countByQbrTribeStatus() {
        return changeRequestDao.countByQbrTribeStatus();
    }

    public List<ChangeRequest> getDelayedCrs() {
        return changeRequestDao.findDelayedCrs();
    }
}
