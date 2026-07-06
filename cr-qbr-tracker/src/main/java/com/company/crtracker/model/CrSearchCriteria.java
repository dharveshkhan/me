package com.company.crtracker.model;

import java.util.List;

public class CrSearchCriteria {

    private String qbr;
    private String tribe;
    private String sector;
    private String status;
    private String search;
    private String sortBy = "LAST_UPDATED_DATE";
    private String sortDir = "DESC";
    private int page = 1;
    private int pageSize = 15;

    public String getQbr() { return qbr; }
    public void setQbr(String qbr) { this.qbr = qbr; }

    public String getTribe() { return tribe; }
    public void setTribe(String tribe) { this.tribe = tribe; }

    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSearch() { return search; }
    public void setSearch(String search) { this.search = search; }

    public String getSortBy() { return sortBy; }
    public void setSortBy(String sortBy) { this.sortBy = sortBy; }

    public String getSortDir() { return sortDir; }
    public void setSortDir(String sortDir) { this.sortDir = sortDir; }

    public int getPage() { return page; }
    public void setPage(int page) { this.page = Math.max(1, page); }

    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize > 0 ? pageSize : 15; }

    public int getOffset() {
        return (page - 1) * pageSize;
    }

    public boolean hasFilters() {
        return isNotBlank(qbr) || isNotBlank(tribe) || isNotBlank(sector)
                || isNotBlank(status) || isNotBlank(search);
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static final List<String> SORTABLE_COLUMNS = List.of(
            "CR_ID", "CR_TITLE", "QBR", "TRIBE", "SECTOR", "CURRENT_STATUS",
            "BRSD_COMPLETED_DATE", "DESIGN_COMPLETED_DATE", "DEVELOPMENT_COMPLETED_DATE",
            "SIT_COMPLETED_DATE", "UAT_COMPLETED_DATE", "GO_LIVE_DATE", "LAST_UPDATED_DATE"
    );
}
