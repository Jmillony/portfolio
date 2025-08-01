package com.jmillony.wo;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WorkOrderDao {
    private final Db db;
    public WorkOrderDao(Db db) { this.db = db; }

    public WorkOrder insert(WorkOrder w) throws Exception {
        String sql = "INSERT INTO work_orders(title, status, created_at) VALUES(?,?,?)";
        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, w.getTitle());
            ps.setString(2, w.getStatus());
            ps.setTimestamp(3, Timestamp.from(w.getCreatedAt()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) w.setId(rs.getLong(1));
            }
        }
        return w;
    }

    public Optional<WorkOrder> findById(long id) throws Exception {
        String sql = "SELECT id, title, status, created_at FROM work_orders WHERE id=?";
        try (Connection c = db.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
            }
        }
        return Optional.empty();
    }

    public List<WorkOrder> listAll() throws Exception {
        String sql = "SELECT id, title, status, created_at FROM work_orders ORDER BY id";
        List<WorkOrder> list = new ArrayList<>();
        try (Connection c = db.getConnection(); PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public int updateStatus(long id, String status) throws Exception {
        String sql = "UPDATE work_orders SET status=? WHERE id=?";
        try (Connection c = db.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setLong(2, id);
            return ps.executeUpdate();
        }
    }

    public int delete(long id) throws Exception {
        String sql = "DELETE FROM work_orders WHERE id=?";
        try (Connection c = db.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate();
        }
    }

    private WorkOrder map(ResultSet rs) throws SQLException {
        WorkOrder w = new WorkOrder();
        w.setId(rs.getLong("id"));
        w.setTitle(rs.getString("title"));
        w.setStatus(rs.getString("status"));
        Timestamp ts = rs.getTimestamp("created_at");
        w.setCreatedAt(ts != null ? ts.toInstant() : Instant.now());
        return w;
    }
}
