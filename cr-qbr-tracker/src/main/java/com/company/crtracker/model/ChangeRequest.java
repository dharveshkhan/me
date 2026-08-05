package com.company.crtracker.model;

import java.util.Date;

public class ChangeRequest {

    private String crId;
    private String crTitle;
    private String qbr;
    private String tribe;
    private String sector;
    private String currentStatus;
    private Date brsdCompletedDate;
    private Date designStartDate;
    private Date designCompletedDate;
    private Date developmentStartDate;
    private Date developmentCompletedDate;
    private Date sitStartDate;
    private Date sitCompletedDate;
    private Date uatStartDate;
    private Date uatCompletedDate;
    private Date goLiveDate;
    private String designerName;
    private String developerName;
    private String testerName;
    private String businessOwner;
    private String remarks;
    private Date createdDate;
    private Date lastUpdatedDate;

    public String getCrId() { return crId; }
    public void setCrId(String crId) { this.crId = crId; }

    public String getCrTitle() { return crTitle; }
    public void setCrTitle(String crTitle) { this.crTitle = crTitle; }

    public String getQbr() { return qbr; }
    public void setQbr(String qbr) { this.qbr = qbr; }

    public String getTribe() { return tribe; }
    public void setTribe(String tribe) { this.tribe = tribe; }

    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }

    public String getCurrentStatus() { return currentStatus; }
    public void setCurrentStatus(String currentStatus) { this.currentStatus = currentStatus; }

    public Date getBrsdCompletedDate() { return brsdCompletedDate; }
    public void setBrsdCompletedDate(Date brsdCompletedDate) { this.brsdCompletedDate = brsdCompletedDate; }

    public Date getDesignStartDate() { return designStartDate; }
    public void setDesignStartDate(Date designStartDate) { this.designStartDate = designStartDate; }

    public Date getDesignCompletedDate() { return designCompletedDate; }
    public void setDesignCompletedDate(Date designCompletedDate) { this.designCompletedDate = designCompletedDate; }

    public Date getDevelopmentStartDate() { return developmentStartDate; }
    public void setDevelopmentStartDate(Date developmentStartDate) { this.developmentStartDate = developmentStartDate; }

    public Date getDevelopmentCompletedDate() { return developmentCompletedDate; }
    public void setDevelopmentCompletedDate(Date developmentCompletedDate) { this.developmentCompletedDate = developmentCompletedDate; }

    public Date getSitStartDate() { return sitStartDate; }
    public void setSitStartDate(Date sitStartDate) { this.sitStartDate = sitStartDate; }

    public Date getSitCompletedDate() { return sitCompletedDate; }
    public void setSitCompletedDate(Date sitCompletedDate) { this.sitCompletedDate = sitCompletedDate; }

    public Date getUatStartDate() { return uatStartDate; }
    public void setUatStartDate(Date uatStartDate) { this.uatStartDate = uatStartDate; }

    public Date getUatCompletedDate() { return uatCompletedDate; }
    public void setUatCompletedDate(Date uatCompletedDate) { this.uatCompletedDate = uatCompletedDate; }

    public Date getGoLiveDate() { return goLiveDate; }
    public void setGoLiveDate(Date goLiveDate) { this.goLiveDate = goLiveDate; }

    public String getDesignerName() { return designerName; }
    public void setDesignerName(String designerName) { this.designerName = designerName; }

    public String getDeveloperName() { return developerName; }
    public void setDeveloperName(String developerName) { this.developerName = developerName; }

    public String getTesterName() { return testerName; }
    public void setTesterName(String testerName) { this.testerName = testerName; }

    public String getBusinessOwner() { return businessOwner; }
    public void setBusinessOwner(String businessOwner) { this.businessOwner = businessOwner; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }

    public Date getLastUpdatedDate() { return lastUpdatedDate; }
    public void setLastUpdatedDate(Date lastUpdatedDate) { this.lastUpdatedDate = lastUpdatedDate; }
}
