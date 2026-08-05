package com.company.crtracker.dao;

import com.company.crtracker.model.AuditLog;
import com.company.crtracker.util.DateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AuditLogDao {

    private static final Logger log = LoggerFactory.getLogger(AuditLogDao.class);

    private final JdbcTemplate jdbcTemplate;

    public AuditLogDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void insert(AuditLog auditLog) {
        String sql = """
                INSERT INTO CR_AUDIT_LOG (CR_ID, OLD_STATUS, NEW_STATUS, UPDATED_BY, UPDATED_DATE, COMMENTS)
                VALUES (?, ?, ?, ?, SYSDATE, ?)
                """;
        try {
            jdbcTemplate.update(sql,
                    auditLog.getCrId(),
                    auditLog.getOldStatus(),
                    auditLog.getNewStatus(),
                    auditLog.getUpdatedBy(),
                    auditLog.getComments());
        } catch (Exception e) {
            log.error("Error inserting audit log for CR: {}", auditLog.getCrId(), e);
            throw new RuntimeException("Failed to record audit log", e);
        }
    }

    public List<AuditLog> findByCrId(String crId) {
        String sql = """
                SELECT AUDIT_ID, CR_ID, OLD_STATUS, NEW_STATUS, UPDATED_BY, UPDATED_DATE, COMMENTS
                FROM CR_AUDIT_LOG
                WHERE CR_ID = ?
                ORDER BY UPDATED_DATE DESC
                """;
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> {
                AuditLog audit = new AuditLog();
                audit.setAuditId(rs.getLong("AUDIT_ID"));
                audit.setCrId(rs.getString("CR_ID"));
                audit.setOldStatus(rs.getString("OLD_STATUS"));
                audit.setNewStatus(rs.getString("NEW_STATUS"));
                audit.setUpdatedBy(rs.getString("UPDATED_BY"));
                audit.setUpdatedDate(DateUtil.getDate(rs, "UPDATED_DATE"));
                audit.setComments(rs.getString("COMMENTS"));
                return audit;
            }, crId);
        } catch (Exception e) {
            log.error("Error fetching audit log for CR: {}", crId, e);
            throw new RuntimeException("Failed to fetch audit history", e);
        }
    }
}
