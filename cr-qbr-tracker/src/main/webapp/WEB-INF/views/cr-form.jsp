<%@ include file="/WEB-INF/jspf/layout-start.jspf" %>

<div class="card shadow-sm">
    <div class="card-header">${editMode ? 'Edit' : 'Add'} Change Request</div>
    <div class="card-body">
        <form method="post" action="${pageContext.request.contextPath}/cr/save">
            <input type="hidden" name="editMode" value="${editMode}">

            <div class="row g-3">
                <div class="col-md-4">
                    <label class="form-label">CR ID *</label>
                    <input type="text" name="crId" class="form-control" value="${cr.crId}"
                           ${editMode ? 'readonly' : ''} required maxlength="50">
                </div>
                <div class="col-md-8">
                    <label class="form-label">CR Title *</label>
                    <input type="text" name="crTitle" class="form-control" value="${cr.crTitle}" required maxlength="500">
                </div>
                <div class="col-md-3">
                    <label class="form-label">QBR *</label>
                    <select name="qbr" class="form-select" required>
                        <option value="">Select QBR</option>
                        <c:forEach var="q" items="${qbrOptions}">
                            <option value="${q}" ${cr.qbr == q ? 'selected' : ''}>${q}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label">Tribe *</label>
                    <select name="tribe" class="form-select" required>
                        <option value="">Select Tribe</option>
                        <c:forEach var="t" items="${tribeOptions}">
                            <option value="${t}" ${cr.tribe == t ? 'selected' : ''}>${t}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label">Sector</label>
                    <input type="text" name="sector" class="form-control" value="${cr.sector}" maxlength="100">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Current Status *</label>
                    <select name="currentStatus" class="form-select" required>
                        <c:forEach var="st" items="${statusOptions}">
                            <option value="${st}" ${cr.currentStatus == st ? 'selected' : ''}>${st}</option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <hr>
            <h6>Stage Dates</h6>
            <div class="row g-3">
                <div class="col-md-4">
                    <label class="form-label">BRSD Completed Date</label>
                    <input type="date" name="brsdCompletedDate" class="form-control"
                           value="<fmt:formatDate value='${cr.brsdCompletedDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">Design Start Date</label>
                    <input type="date" name="designStartDate" class="form-control"
                           value="<fmt:formatDate value='${cr.designStartDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">Design Completed Date</label>
                    <input type="date" name="designCompletedDate" class="form-control"
                           value="<fmt:formatDate value='${cr.designCompletedDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">Development Start Date</label>
                    <input type="date" name="developmentStartDate" class="form-control"
                           value="<fmt:formatDate value='${cr.developmentStartDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">Development Completed Date</label>
                    <input type="date" name="developmentCompletedDate" class="form-control"
                           value="<fmt:formatDate value='${cr.developmentCompletedDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">SIT Start Date</label>
                    <input type="date" name="sitStartDate" class="form-control"
                           value="<fmt:formatDate value='${cr.sitStartDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">SIT Completed Date</label>
                    <input type="date" name="sitCompletedDate" class="form-control"
                           value="<fmt:formatDate value='${cr.sitCompletedDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">UAT Start Date</label>
                    <input type="date" name="uatStartDate" class="form-control"
                           value="<fmt:formatDate value='${cr.uatStartDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">UAT Completed Date</label>
                    <input type="date" name="uatCompletedDate" class="form-control"
                           value="<fmt:formatDate value='${cr.uatCompletedDate}' pattern='yyyy-MM-dd'/>">
                </div>
                <div class="col-md-4">
                    <label class="form-label">Go-Live Date</label>
                    <input type="date" name="goLiveDate" class="form-control"
                           value="<fmt:formatDate value='${cr.goLiveDate}' pattern='yyyy-MM-dd'/>">
                </div>
            </div>

            <hr>
            <h6>Assigned People</h6>
            <div class="row g-3">
                <div class="col-md-3">
                    <label class="form-label">Designer Name</label>
                    <input type="text" name="designerName" class="form-control" value="${cr.designerName}">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Developer Name</label>
                    <input type="text" name="developerName" class="form-control" value="${cr.developerName}">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Tester Name</label>
                    <input type="text" name="testerName" class="form-control" value="${cr.testerName}">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Business Owner</label>
                    <input type="text" name="businessOwner" class="form-control" value="${cr.businessOwner}">
                </div>
                <div class="col-12">
                    <label class="form-label">Remarks</label>
                    <textarea name="remarks" class="form-control" rows="3" maxlength="2000">${cr.remarks}</textarea>
                </div>
            </div>

            <div class="mt-4">
                <button type="submit" class="btn btn-primary">Save Change Request</button>
                <a href="${pageContext.request.contextPath}/cr/list" class="btn btn-outline-secondary">Cancel</a>
            </div>
        </form>
    </div>
</div>

<%@ include file="/WEB-INF/jspf/layout-end.jspf" %>
