<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <div>
        <h5 class="mb-1">${cr.crId} - ${cr.crTitle}</h5>
        <span class="badge status-badge">${cr.currentStatus}</span>
    </div>
    <div>
        <a href="${pageContext.request.contextPath}/cr/list" class="btn btn-outline-secondary btn-sm">Back to List</a>
        <a href="${pageContext.request.contextPath}/cr/${cr.crId}/edit" class="btn btn-primary btn-sm">Edit CR</a>
    </div>
</div>

<div class="row g-3">
    <div class="col-lg-6">
        <div class="card shadow-sm h-100">
            <div class="card-header">Basic Details</div>
            <div class="card-body">
                <dl class="row detail-list mb-0">
                    <dt class="col-sm-4">CR ID</dt><dd class="col-sm-8">${cr.crId}</dd>
                    <dt class="col-sm-4">Title</dt><dd class="col-sm-8">${cr.crTitle}</dd>
                    <dt class="col-sm-4">QBR</dt><dd class="col-sm-8">${cr.qbr}</dd>
                    <dt class="col-sm-4">Tribe</dt><dd class="col-sm-8">${cr.tribe}</dd>
                    <dt class="col-sm-4">Sector</dt><dd class="col-sm-8">${cr.sector}</dd>
                    <dt class="col-sm-4">Status</dt><dd class="col-sm-8">${cr.currentStatus}</dd>
                    <dt class="col-sm-4">Business Owner</dt><dd class="col-sm-8">${cr.businessOwner}</dd>
                    <dt class="col-sm-4">Remarks</dt><dd class="col-sm-8">${cr.remarks}</dd>
                    <dt class="col-sm-4">Last Updated</dt>
                    <dd class="col-sm-8"><fmt:formatDate value="${cr.lastUpdatedDate}" pattern="dd-MMM-yyyy HH:mm"/></dd>
                </dl>
            </div>
        </div>
    </div>
    <div class="col-lg-6">
        <div class="card shadow-sm h-100">
            <div class="card-header">Assigned People</div>
            <div class="card-body">
                <dl class="row detail-list mb-0">
                    <dt class="col-sm-4">Designer</dt><dd class="col-sm-8">${cr.designerName}</dd>
                    <dt class="col-sm-4">Developer</dt><dd class="col-sm-8">${cr.developerName}</dd>
                    <dt class="col-sm-4">Tester</dt><dd class="col-sm-8">${cr.testerName}</dd>
                </dl>
            </div>
        </div>
    </div>
    <div class="col-12">
        <div class="card shadow-sm">
            <div class="card-header">Stage Dates</div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-sm table-bordered mb-0">
                        <thead>
                        <tr>
                            <th>Stage</th>
                            <th>Start Date</th>
                            <th>Completed Date</th>
                        </tr>
                        </thead>
                        <tbody>
                        <tr>
                            <td>BRSD</td>
                            <td>-</td>
                            <td><fmt:formatDate value="${cr.brsdCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        </tr>
                        <tr>
                            <td>Design</td>
                            <td><fmt:formatDate value="${cr.designStartDate}" pattern="dd-MMM-yyyy"/></td>
                            <td><fmt:formatDate value="${cr.designCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        </tr>
                        <tr>
                            <td>Development</td>
                            <td><fmt:formatDate value="${cr.developmentStartDate}" pattern="dd-MMM-yyyy"/></td>
                            <td><fmt:formatDate value="${cr.developmentCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        </tr>
                        <tr>
                            <td>SIT</td>
                            <td><fmt:formatDate value="${cr.sitStartDate}" pattern="dd-MMM-yyyy"/></td>
                            <td><fmt:formatDate value="${cr.sitCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        </tr>
                        <tr>
                            <td>UAT</td>
                            <td><fmt:formatDate value="${cr.uatStartDate}" pattern="dd-MMM-yyyy"/></td>
                            <td><fmt:formatDate value="${cr.uatCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        </tr>
                        <tr>
                            <td>Go-Live</td>
                            <td colspan="2"><fmt:formatDate value="${cr.goLiveDate}" pattern="dd-MMM-yyyy"/></td>
                        </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
    <div class="col-12">
        <div class="card shadow-sm">
            <div class="card-header">Audit History</div>
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-sm mb-0">
                        <thead>
                        <tr>
                            <th>Date</th>
                            <th>Updated By</th>
                            <th>Old Status</th>
                            <th>New Status</th>
                            <th>Comments</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="log" items="${auditLogs}">
                            <tr>
                                <td><fmt:formatDate value="${log.updatedDate}" pattern="dd-MMM-yyyy HH:mm"/></td>
                                <td>${log.updatedBy}</td>
                                <td>${log.oldStatus}</td>
                                <td>${log.newStatus}</td>
                                <td>${log.comments}</td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty auditLogs}">
                            <tr><td colspan="5" class="text-center text-muted py-3">No audit history available.</td></tr>
                        </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
