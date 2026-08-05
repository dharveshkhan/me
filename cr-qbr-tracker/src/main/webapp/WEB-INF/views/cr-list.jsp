<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>
<c:set var="filterAction" value="${pageContext.request.contextPath}/cr/list" scope="request"/>
<%@ include file="/WEB-INF/jspf/filter-bar.jspf" %>

<div class="card shadow-sm">
    <div class="card-header d-flex justify-content-between align-items-center">
        <span>Change Requests (${total} records)</span>
        <a href="${pageContext.request.contextPath}/cr/add" class="btn btn-sm btn-primary">Add CR</a>
    </div>
    <div class="card-body p-0">
        <div class="table-responsive">
            <table class="table table-hover table-striped mb-0 cr-table">
                <thead>
                <tr>
                    <th><a href="?qbr=${criteria.qbr}&tribe=${criteria.tribe}&sector=${criteria.sector}&status=${criteria.status}&search=${criteria.search}&sortBy=CR_ID&sortDir=${criteria.sortBy == 'CR_ID' && criteria.sortDir == 'ASC' ? 'DESC' : 'ASC'}">CR ID</a></th>
                    <th><a href="?qbr=${criteria.qbr}&tribe=${criteria.tribe}&sector=${criteria.sector}&status=${criteria.status}&search=${criteria.search}&sortBy=CR_TITLE&sortDir=${criteria.sortBy == 'CR_TITLE' && criteria.sortDir == 'ASC' ? 'DESC' : 'ASC'}">Title</a></th>
                    <th><a href="?qbr=${criteria.qbr}&tribe=${criteria.tribe}&sector=${criteria.sector}&status=${criteria.status}&search=${criteria.search}&sortBy=QBR&sortDir=${criteria.sortBy == 'QBR' && criteria.sortDir == 'ASC' ? 'DESC' : 'ASC'}">QBR</a></th>
                    <th><a href="?qbr=${criteria.qbr}&tribe=${criteria.tribe}&sector=${criteria.sector}&status=${criteria.status}&search=${criteria.search}&sortBy=TRIBE&sortDir=${criteria.sortBy == 'TRIBE' && criteria.sortDir == 'ASC' ? 'DESC' : 'ASC'}">Tribe</a></th>
                    <th>Sector</th>
                    <th><a href="?qbr=${criteria.qbr}&tribe=${criteria.tribe}&sector=${criteria.sector}&status=${criteria.status}&search=${criteria.search}&sortBy=CURRENT_STATUS&sortDir=${criteria.sortBy == 'CURRENT_STATUS' && criteria.sortDir == 'ASC' ? 'DESC' : 'ASC'}">Status</a></th>
                    <th>BRSD Done</th>
                    <th>Design Done</th>
                    <th>Dev Done</th>
                    <th>SIT Done</th>
                    <th>UAT Done</th>
                    <th>Go-Live</th>
                    <th>Designer</th>
                    <th>Developer</th>
                    <th>Tester</th>
                    <th><a href="?qbr=${criteria.qbr}&tribe=${criteria.tribe}&sector=${criteria.sector}&status=${criteria.status}&search=${criteria.search}&sortBy=LAST_UPDATED_DATE&sortDir=${criteria.sortBy == 'LAST_UPDATED_DATE' && criteria.sortDir == 'ASC' ? 'DESC' : 'ASC'}">Last Updated</a></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="cr" items="${crs}">
                    <tr class="clickable-row" onclick="window.location='${pageContext.request.contextPath}/cr/${cr.crId}'">
                        <td><strong>${cr.crId}</strong></td>
                        <td>${cr.crTitle}</td>
                        <td>${cr.qbr}</td>
                        <td>${cr.tribe}</td>
                        <td>${cr.sector}</td>
                        <td><span class="badge status-badge">${cr.currentStatus}</span></td>
                        <td><fmt:formatDate value="${cr.brsdCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><fmt:formatDate value="${cr.designCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><fmt:formatDate value="${cr.developmentCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><fmt:formatDate value="${cr.sitCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><fmt:formatDate value="${cr.uatCompletedDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><fmt:formatDate value="${cr.goLiveDate}" pattern="dd-MMM-yyyy"/></td>
                        <td>${cr.designerName}</td>
                        <td>${cr.developerName}</td>
                        <td>${cr.testerName}</td>
                        <td><fmt:formatDate value="${cr.lastUpdatedDate}" pattern="dd-MMM-yyyy"/></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty crs}">
                    <tr><td colspan="16" class="text-center text-muted py-4">No change requests found.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
    <c:if test="${totalPages > 1}">
        <div class="card-footer">
            <nav>
                <ul class="pagination pagination-sm mb-0 justify-content-center">
                    <c:forEach begin="1" end="${totalPages}" var="p">
                        <li class="page-item ${p == currentPage ? 'active' : ''}">
                            <a class="page-link" href="?qbr=${criteria.qbr}&tribe=${criteria.tribe}&sector=${criteria.sector}&status=${criteria.status}&search=${criteria.search}&sortBy=${criteria.sortBy}&sortDir=${criteria.sortDir}&page=${p}">${p}</a>
                        </li>
                    </c:forEach>
                </ul>
            </nav>
        </div>
    </c:if>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
