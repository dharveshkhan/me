package com.company.crtracker.dao;

import com.company.crtracker.model.AuditLog;
import com.company.crtracker.model.ChangeRequest;
import com.company.crtracker.model.CrSearchCriteria;
import com.company.crtracker.model.DashboardSummary;
import com.company.crtracker.model.ReportCount;
import com.company.crtracker.util.DateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ChangeRequestDao {

    private static final Logger log = LoggerFactory.getLogger(ChangeRequestDao.class);

    private static final String BASE_SELECT = """
            SELECT CR_ID, CR_TITLE, QBR, TRIBE, SECTOR, CURRENT_STATUS,
                   BRSD_COMPLETED_DATE, DESIGN_START_DATE, DESIGN_COMPLETED_DATE,
                   DEVELOPMENT_START_DATE, DEVELOPMENT_COMPLETED_DATE,
                   SIT_START_DATE, SIT_COMPLETED_DATE, UAT_START_DATE, UAT_COMPLETED_DATE,
                   GO_LIVE_DATE, DESIGNER_NAME, DEVELOPER_NAME, TESTER_NAME,
                   BUSINESS_OWNER, REMARKS, CREATED_DATE, LAST_UPDATED_DATE
            FROM CR_TRACKER
            """;

    private final JdbcTemplate jdbcTemplate;

    public ChangeRequestDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<ChangeRequest> findById(String crId) {
        String sql = BASE_SELECT + " WHERE CR_ID = ?";
        try {
            List<ChangeRequest> results = jdbcTemplate.query(sql, (rs, rowNum) -> mapRow(rs), crId);
            return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
        } catch (Exception e) {
            log.error("Error finding CR by id: {}", crId, e);
            throw new RuntimeException("Failed to fetch change request", e);
        }
    }

    public List<ChangeRequest> search(CrSearchCriteria criteria) {
        QueryBuilder builder = buildWhereClause(criteria);
        String sortColumn = resolveSortColumn(criteria.getSortBy());
        String sortDir = "ASC".equalsIgnoreCase(criteria.getSortDir()) ? "ASC" : "DESC";

        String sql = BASE_SELECT + builder.whereClause()
                + " ORDER BY " + sortColumn + " " + sortDir
                + " OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        List<Object> params = new ArrayList<>(builder.params());
        params.add(criteria.getOffset());
        params.add(criteria.getPageSize());

        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> mapRow(rs), params.toArray());
        } catch (Exception e) {
            log.error("Error searching CRs", e);
            throw new RuntimeException("Failed to search change requests", e);
        }
    }

    public int count(CrSearchCriteria criteria) {
        QueryBuilder builder = buildWhereClause(criteria);
        String sql = "SELECT COUNT(*) FROM CR_TRACKER" + builder.whereClause();
        try {
            Integer count = jdbcTemplate.queryForObject(sql, Integer.class, builder.params().toArray());
            return count != null ? count : 0;
        } catch (Exception e) {
            log.error("Error counting CRs", e);
            throw new RuntimeException("Failed to count change requests", e);
        }
    }

    public void insert(ChangeRequest cr) {
        String sql = """
                INSERT INTO CR_TRACKER (
                    CR_ID, CR_TITLE, QBR, TRIBE, SECTOR, CURRENT_STATUS,
                    BRSD_COMPLETED_DATE, DESIGN_START_DATE, DESIGN_COMPLETED_DATE,
                    DEVELOPMENT_START_DATE, DEVELOPMENT_COMPLETED_DATE,
                    SIT_START_DATE, SIT_COMPLETED_DATE, UAT_START_DATE, UAT_COMPLETED_DATE,
                    GO_LIVE_DATE, DESIGNER_NAME, DEVELOPER_NAME, TESTER_NAME,
                    BUSINESS_OWNER, REMARKS, CREATED_DATE, LAST_UPDATED_DATE
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE, SYSDATE)
                """;
        try {
            jdbcTemplate.update(sql,
                    cr.getCrId(), cr.getCrTitle(), cr.getQbr(), cr.getTribe(), cr.getSector(),
                    cr.getCurrentStatus(),
                    DateUtil.toSqlDate(cr.getBrsdCompletedDate()),
                    DateUtil.toSqlDate(cr.getDesignStartDate()),
                    DateUtil.toSqlDate(cr.getDesignCompletedDate()),
                    DateUtil.toSqlDate(cr.getDevelopmentStartDate()),
                    DateUtil.toSqlDate(cr.getDevelopmentCompletedDate()),
                    DateUtil.toSqlDate(cr.getSitStartDate()),
                    DateUtil.toSqlDate(cr.getSitCompletedDate()),
                    DateUtil.toSqlDate(cr.getUatStartDate()),
                    DateUtil.toSqlDate(cr.getUatCompletedDate()),
                    DateUtil.toSqlDate(cr.getGoLiveDate()),
                    cr.getDesignerName(), cr.getDeveloperName(), cr.getTesterName(),
                    cr.getBusinessOwner(), cr.getRemarks());
        } catch (Exception e) {
            log.error("Error inserting CR: {}", cr.getCrId(), e);
            throw new RuntimeException("Failed to create change request", e);
        }
    }

    public void update(ChangeRequest cr) {
        String sql = """
                UPDATE CR_TRACKER SET
                    CR_TITLE = ?, QBR = ?, TRIBE = ?, SECTOR = ?, CURRENT_STATUS = ?,
                    BRSD_COMPLETED_DATE = ?, DESIGN_START_DATE = ?, DESIGN_COMPLETED_DATE = ?,
                    DEVELOPMENT_START_DATE = ?, DEVELOPMENT_COMPLETED_DATE = ?,
                    SIT_START_DATE = ?, SIT_COMPLETED_DATE = ?, UAT_START_DATE = ?, UAT_COMPLETED_DATE = ?,
                    GO_LIVE_DATE = ?, DESIGNER_NAME = ?, DEVELOPER_NAME = ?, TESTER_NAME = ?,
                    BUSINESS_OWNER = ?, REMARKS = ?, LAST_UPDATED_DATE = SYSDATE
                WHERE CR_ID = ?
                """;
        try {
            jdbcTemplate.update(sql,
                    cr.getCrTitle(), cr.getQbr(), cr.getTribe(), cr.getSector(), cr.getCurrentStatus(),
                    DateUtil.toSqlDate(cr.getBrsdCompletedDate()),
                    DateUtil.toSqlDate(cr.getDesignStartDate()),
                    DateUtil.toSqlDate(cr.getDesignCompletedDate()),
                    DateUtil.toSqlDate(cr.getDevelopmentStartDate()),
                    DateUtil.toSqlDate(cr.getDevelopmentCompletedDate()),
                    DateUtil.toSqlDate(cr.getSitStartDate()),
                    DateUtil.toSqlDate(cr.getSitCompletedDate()),
                    DateUtil.toSqlDate(cr.getUatStartDate()),
                    DateUtil.toSqlDate(cr.getUatCompletedDate()),
                    DateUtil.toSqlDate(cr.getGoLiveDate()),
                    cr.getDesignerName(), cr.getDeveloperName(), cr.getTesterName(),
                    cr.getBusinessOwner(), cr.getRemarks(),
                    cr.getCrId());
        } catch (Exception e) {
            log.error("Error updating CR: {}", cr.getCrId(), e);
            throw new RuntimeException("Failed to update change request", e);
        }
    }

    public DashboardSummary getDashboardSummary(CrSearchCriteria criteria) {
        QueryBuilder builder = buildWhereClause(criteria);
        String sql = """
                SELECT
                    COUNT(*) AS TOTAL_CRS,
                    SUM(CASE WHEN CURRENT_STATUS IN ('Design In Progress', 'Design Completed') THEN 1 ELSE 0 END) AS CRS_IN_DESIGN,
                    SUM(CASE WHEN CURRENT_STATUS IN ('Development In Progress', 'Development Completed') THEN 1 ELSE 0 END) AS CRS_IN_DEV,
                    SUM(CASE WHEN CURRENT_STATUS IN ('SIT In Progress', 'SIT Completed') THEN 1 ELSE 0 END) AS CRS_IN_SIT,
                    SUM(CASE WHEN CURRENT_STATUS IN ('UAT In Progress', 'UAT Completed') THEN 1 ELSE 0 END) AS CRS_IN_UAT,
                    SUM(CASE WHEN CURRENT_STATUS IN ('Ready for Go-Live', 'Live') THEN 1 ELSE 0 END) AS CRS_COMPLETED,
                    SUM(CASE WHEN CURRENT_STATUS = 'On Hold' THEN 1 ELSE 0 END) AS CRS_ON_HOLD
                FROM CR_TRACKER
                """ + builder.whereClause();

        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                DashboardSummary summary = new DashboardSummary();
                summary.setTotalCrs(rs.getInt("TOTAL_CRS"));
                summary.setCrsInDesign(rs.getInt("CRS_IN_DESIGN"));
                summary.setCrsInDevelopment(rs.getInt("CRS_IN_DEV"));
                summary.setCrsInSit(rs.getInt("CRS_IN_SIT"));
                summary.setCrsInUat(rs.getInt("CRS_IN_UAT"));
                summary.setCrsCompletedOrLive(rs.getInt("CRS_COMPLETED"));
                summary.setCrsOnHold(rs.getInt("CRS_ON_HOLD"));
                return summary;
            }, builder.params().toArray());
        } catch (Exception e) {
            log.error("Error fetching dashboard summary", e);
            throw new RuntimeException("Failed to fetch dashboard summary", e);
        }
    }

    public List<ReportCount> countByQbr() {
        return countByColumn("QBR");
    }

    public List<ReportCount> countByTribe() {
        return countByColumn("TRIBE");
    }

    public List<ReportCount> countByStatus() {
        return countByColumn("CURRENT_STATUS");
    }

    public List<ReportCount> countByQbrTribeStatus() {
        String sql = """
                SELECT QBR, TRIBE, CURRENT_STATUS, COUNT(*) AS CNT
                FROM CR_TRACKER
                GROUP BY QBR, TRIBE, CURRENT_STATUS
                ORDER BY QBR, TRIBE, CURRENT_STATUS
                """;
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) ->
                    new ReportCount(rs.getString("QBR"), rs.getString("TRIBE"),
                            rs.getString("CURRENT_STATUS"), rs.getInt("CNT")));
        } catch (Exception e) {
            log.error("Error generating QBR+Tribe+Status report", e);
            throw new RuntimeException("Failed to generate combined report", e);
        }
    }

    public List<ChangeRequest> findDelayedCrs() {
        String sql = BASE_SELECT + """
                 WHERE CURRENT_STATUS NOT IN ('Live', 'Cancelled')
                   AND (
                        (GO_LIVE_DATE IS NOT NULL AND GO_LIVE_DATE < TRUNC(SYSDATE))
                        OR (DESIGN_START_DATE IS NOT NULL AND DESIGN_COMPLETED_DATE IS NULL
                            AND DESIGN_START_DATE < TRUNC(SYSDATE) - 21)
                        OR (DEVELOPMENT_START_DATE IS NOT NULL AND DEVELOPMENT_COMPLETED_DATE IS NULL
                            AND DEVELOPMENT_START_DATE < TRUNC(SYSDATE) - 30)
                        OR (SIT_START_DATE IS NOT NULL AND SIT_COMPLETED_DATE IS NULL
                            AND SIT_START_DATE < TRUNC(SYSDATE) - 14)
                        OR (UAT_START_DATE IS NOT NULL AND UAT_COMPLETED_DATE IS NULL
                            AND UAT_START_DATE < TRUNC(SYSDATE) - 14)
                   )
                 ORDER BY GO_LIVE_DATE NULLS LAST, LAST_UPDATED_DATE DESC
                """;
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> mapRow(rs));
        } catch (Exception e) {
            log.error("Error fetching delayed CRs", e);
            throw new RuntimeException("Failed to fetch delayed change requests", e);
        }
    }

    public List<String> findDistinctSectors() {
        String sql = "SELECT DISTINCT SECTOR FROM CR_TRACKER WHERE SECTOR IS NOT NULL ORDER BY SECTOR";
        try {
            return jdbcTemplate.queryForList(sql, String.class);
        } catch (Exception e) {
            log.error("Error fetching sectors", e);
            throw new RuntimeException("Failed to fetch sectors", e);
        }
    }

    private List<ReportCount> countByColumn(String column) {
        String sql = "SELECT " + column + " AS LABEL, COUNT(*) AS CNT FROM CR_TRACKER GROUP BY "
                + column + " ORDER BY " + column;
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) ->
                    new ReportCount(rs.getString("LABEL"), rs.getInt("CNT")));
        } catch (Exception e) {
            log.error("Error generating report for column {}", column, e);
            throw new RuntimeException("Failed to generate report", e);
        }
    }

    private QueryBuilder buildWhereClause(CrSearchCriteria criteria) {
        StringBuilder where = new StringBuilder(" WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (criteria.getQbr() != null && !criteria.getQbr().isBlank()) {
            where.append(" AND QBR = ?");
            params.add(criteria.getQbr());
        }
        if (criteria.getTribe() != null && !criteria.getTribe().isBlank()) {
            where.append(" AND TRIBE = ?");
            params.add(criteria.getTribe());
        }
        if (criteria.getSector() != null && !criteria.getSector().isBlank()) {
            where.append(" AND SECTOR = ?");
            params.add(criteria.getSector());
        }
        if (criteria.getStatus() != null && !criteria.getStatus().isBlank()) {
            where.append(" AND CURRENT_STATUS = ?");
            params.add(criteria.getStatus());
        }
        if (criteria.getSearch() != null && !criteria.getSearch().isBlank()) {
            where.append(" AND (UPPER(CR_ID) LIKE ? OR UPPER(CR_TITLE) LIKE ?)");
            String pattern = "%" + criteria.getSearch().trim().toUpperCase() + "%";
            params.add(pattern);
            params.add(pattern);
        }

        return new QueryBuilder(where.toString(), params);
    }

    private String resolveSortColumn(String sortBy) {
        if (sortBy == null) {
            return "LAST_UPDATED_DATE";
        }
        String normalized = sortBy.toUpperCase();
        return CrSearchCriteria.SORTABLE_COLUMNS.contains(normalized) ? normalized : "LAST_UPDATED_DATE";
    }

    private ChangeRequest mapRow(java.sql.ResultSet rs) throws java.sql.SQLException {
        ChangeRequest cr = new ChangeRequest();
        cr.setCrId(rs.getString("CR_ID"));
        cr.setCrTitle(rs.getString("CR_TITLE"));
        cr.setQbr(rs.getString("QBR"));
        cr.setTribe(rs.getString("TRIBE"));
        cr.setSector(rs.getString("SECTOR"));
        cr.setCurrentStatus(rs.getString("CURRENT_STATUS"));
        cr.setBrsdCompletedDate(DateUtil.getDate(rs, "BRSD_COMPLETED_DATE"));
        cr.setDesignStartDate(DateUtil.getDate(rs, "DESIGN_START_DATE"));
        cr.setDesignCompletedDate(DateUtil.getDate(rs, "DESIGN_COMPLETED_DATE"));
        cr.setDevelopmentStartDate(DateUtil.getDate(rs, "DEVELOPMENT_START_DATE"));
        cr.setDevelopmentCompletedDate(DateUtil.getDate(rs, "DEVELOPMENT_COMPLETED_DATE"));
        cr.setSitStartDate(DateUtil.getDate(rs, "SIT_START_DATE"));
        cr.setSitCompletedDate(DateUtil.getDate(rs, "SIT_COMPLETED_DATE"));
        cr.setUatStartDate(DateUtil.getDate(rs, "UAT_START_DATE"));
        cr.setUatCompletedDate(DateUtil.getDate(rs, "UAT_COMPLETED_DATE"));
        cr.setGoLiveDate(DateUtil.getDate(rs, "GO_LIVE_DATE"));
        cr.setDesignerName(rs.getString("DESIGNER_NAME"));
        cr.setDeveloperName(rs.getString("DEVELOPER_NAME"));
        cr.setTesterName(rs.getString("TESTER_NAME"));
        cr.setBusinessOwner(rs.getString("BUSINESS_OWNER"));
        cr.setRemarks(rs.getString("REMARKS"));
        cr.setCreatedDate(DateUtil.getDate(rs, "CREATED_DATE"));
        cr.setLastUpdatedDate(DateUtil.getDate(rs, "LAST_UPDATED_DATE"));
        return cr;
    }

    private record QueryBuilder(String whereClause, List<Object> params) {}
}
