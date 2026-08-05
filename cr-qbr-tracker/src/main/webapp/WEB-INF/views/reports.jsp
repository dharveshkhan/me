<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>

<div class="row g-3">
    <div class="col-lg-4">
        <div class="card shadow-sm">
            <div class="card-header">CRs by QBR</div>
            <div class="card-body p-0">
                <table class="table table-sm mb-0">
                    <thead><tr><th>QBR</th><th class="text-end">Count</th></tr></thead>
                    <tbody>
                    <c:forEach var="r" items="${byQbr}">
                        <tr><td>${r.label}</td><td class="text-end">${r.count}</td></tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    <div class="col-lg-4">
        <div class="card shadow-sm">
            <div class="card-header">CRs by Tribe</div>
            <div class="card-body p-0">
                <table class="table table-sm mb-0">
                    <thead><tr><th>Tribe</th><th class="text-end">Count</th></tr></thead>
                    <tbody>
                    <c:forEach var="r" items="${byTribe}">
                        <tr><td>${r.label}</td><td class="text-end">${r.count}</td></tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    <div class="col-lg-4">
        <div class="card shadow-sm">
            <div class="card-header">CRs by Status</div>
            <div class="card-body p-0">
                <table class="table table-sm mb-0">
                    <thead><tr><th>Status</th><th class="text-end">Count</th></tr></thead>
                    <tbody>
                    <c:forEach var="r" items="${byStatus}">
                        <tr><td>${r.label}</td><td class="text-end">${r.count}</td></tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    <div class="col-12">
        <div class="card shadow-sm">
            <div class="card-header">CRs by QBR + Tribe + Status</div>
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-sm table-striped mb-0">
                        <thead>
                        <tr><th>QBR</th><th>Tribe</th><th>Status</th><th class="text-end">Count</th></tr>
                        </thead>
                        <tbody>
                        <c:forEach var="r" items="${byQbrTribeStatus}">
                            <tr>
                                <td>${r.group1}</td>
                                <td>${r.group2}</td>
                                <td>${r.label}</td>
                                <td class="text-end">${r.count}</td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
    <div class="col-12">
        <div class="card shadow-sm border-warning">
            <div class="card-header bg-warning-subtle">Delayed CRs</div>
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-sm mb-0">
                        <thead>
                        <tr>
                            <th>CR ID</th>
                            <th>Title</th>
                            <th>QBR</th>
                            <th>Tribe</th>
                            <th>Status</th>
                            <th>Go-Live Date</th>
                            <th>Last Updated</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="cr" items="${delayedCrs}">
                            <tr class="clickable-row" onclick="window.location='${pageContext.request.contextPath}/cr/${cr.crId}'">
                                <td><strong>${cr.crId}</strong></td>
                                <td>${cr.crTitle}</td>
                                <td>${cr.qbr}</td>
                                <td>${cr.tribe}</td>
                                <td>${cr.currentStatus}</td>
                                <td><fmt:formatDate value="${cr.goLiveDate}" pattern="dd-MMM-yyyy"/></td>
                                <td><fmt:formatDate value="${cr.lastUpdatedDate}" pattern="dd-MMM-yyyy"/></td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty delayedCrs}">
                            <tr><td colspan="7" class="text-center text-muted py-3">No delayed CRs found.</td></tr>
                        </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
