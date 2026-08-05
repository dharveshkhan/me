<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<c:set var="filterAction" value="${pageContext.request.contextPath}/dashboard" scope="request"/>
<%@ include file="/WEB-INF/jspf/filter-bar.jspf" %>

<div class="row g-3 mb-4">
    <div class="col-md-3 col-sm-6">
        <div class="summary-card card border-0 shadow-sm">
            <div class="card-body">
                <div class="summary-label">Total CRs</div>
                <div class="summary-value text-primary">${summary.totalCrs}</div>
            </div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="summary-card card border-0 shadow-sm">
            <div class="card-body">
                <div class="summary-label">CRs in Design</div>
                <div class="summary-value text-info">${summary.crsInDesign}</div>
            </div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="summary-card card border-0 shadow-sm">
            <div class="card-body">
                <div class="summary-label">CRs in Development</div>
                <div class="summary-value text-warning">${summary.crsInDevelopment}</div>
            </div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="summary-card card border-0 shadow-sm">
            <div class="card-body">
                <div class="summary-label">CRs in SIT</div>
                <div class="summary-value">${summary.crsInSit}</div>
            </div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="summary-card card border-0 shadow-sm">
            <div class="card-body">
                <div class="summary-label">CRs in UAT</div>
                <div class="summary-value">${summary.crsInUat}</div>
            </div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="summary-card card border-0 shadow-sm">
            <div class="card-body">
                <div class="summary-label">Completed / Live</div>
                <div class="summary-value text-success">${summary.crsCompletedOrLive}</div>
            </div>
        </div>
    </div>
    <div class="col-md-3 col-sm-6">
        <div class="summary-card card border-0 shadow-sm">
            <div class="card-body">
                <div class="summary-label">On Hold</div>
                <div class="summary-value text-danger">${summary.crsOnHold}</div>
            </div>
        </div>
    </div>
</div>

<div class="card shadow-sm">
    <div class="card-header d-flex justify-content-between align-items-center">
        <span>Quick Actions</span>
        <a href="${pageContext.request.contextPath}/cr/list?qbr=${criteria.qbr}&tribe=${criteria.tribe}&sector=${criteria.sector}&status=${criteria.status}&search=${criteria.search}"
           class="btn btn-sm btn-outline-primary">View Filtered CR List</a>
    </div>
    <div class="card-body">
        <p class="text-muted mb-0">Use the filter bar above to narrow dashboard metrics by QBR, tribe, sector, status, or search term.</p>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
