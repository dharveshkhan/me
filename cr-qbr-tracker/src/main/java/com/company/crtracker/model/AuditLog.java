package com.company.crtracker.model;

import java.util.Date;

public class AuditLog {

    private Long auditId;
    private String crId;
    private String oldStatus;
    private String newStatus;
    private String updatedBy;
    private Date updatedDate;
    private String comments;

    public Long getAuditId() { return auditId; }
    public void setAuditId(Long auditId) { this.auditId = auditId; }

    public String getCrId() { return crId; }
    public void setCrId(String crId) { this.crId = crId; }

    public String getOldStatus() { return oldStatus; }
    public void setOldStatus(String oldStatus) { this.oldStatus = oldStatus; }

    public String getNewStatus() { return newStatus; }
    public void setNewStatus(String newStatus) { this.newStatus = newStatus; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    public Date getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(Date updatedDate) { this.updatedDate = updatedDate; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}
