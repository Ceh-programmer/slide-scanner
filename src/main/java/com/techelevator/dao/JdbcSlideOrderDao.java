package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.SlideOrder;
import com.techelevator.model.StainType;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class JdbcSlideOrderDao implements SlideOrderDao {
    private final JdbcTemplate jdbcTemplate;

    public JdbcSlideOrderDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<SlideOrder> getAllOrders() {
        String sql = "SELECT * FROM slide_order ORDER BY slide_id;";
        return querySlideOrders(sql);
    }

    @Override
    public List<SlideOrder> getOrdersByUserId(int userId) {
        String sql = "SELECT * FROM slide_order WHERE user_id = ? ORDER BY slide_id;";
        return querySlideOrdersByUser(sql, userId);
    }

    @Override
    public SlideOrder getOrderById(int slideId) {
        String sql = "SELECT * FROM slide_order WHERE slide_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, slideId);

        System.out.println("Running getOrderById for slideId: " + slideId);

        if (results.next()) {
            SlideOrder order = mapRowToSlideOrder(results);

            System.out.println("Found order: " + order.getSlideId() + " | Status: " + order.getScanStatus());

            return order;
        }
        System.out.println("No order found for slideId: " + slideId);
        return null;
    }

    @Override
    public SlideOrder createOrder(SlideOrder newOrder) {
        String sql = "INSERT INTO slide_order (user_id, notes, date_received, scan_status, date_scanned, result_url, is_returned)" +
                "VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING slide_id;";
        try {
            Integer newId = jdbcTemplate.queryForObject(sql, Integer.class, newOrder.getUserId(), newOrder.getNotes(),
                    newOrder.getDateReceived(), newOrder.getScanStatus(), newOrder.getDateScanned(), newOrder.getResultUrl(),
                    newOrder.isReturned()
            );
            return getOrderById(newId);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        } catch (DataAccessException e) {
            throw new DaoException("Unexpected DataAccessException", e);
        }
    }

    @Override
    public boolean updateOrderStatus(int slideId, String newStatus) {
        String sql = "UPDATE slide_order SET scan_status = ? WHERE slide_id = ?;";
        int rows = jdbcTemplate.update(sql, newStatus, slideId);
        return rows == 1;
    }

    private List<SlideOrder> querySlideOrders(String sql) {
        List<SlideOrder> orders = new ArrayList<>();
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
        while (results.next()) {
            SlideOrder order = mapRowToSlideOrder(results);
            orders.add(order);
        }
        return orders;
    }
    private List<SlideOrder> querySlideOrdersByUser(String sql, int userId) {
        List<SlideOrder> orders = new ArrayList<>();
        SqlRowSet results= jdbcTemplate.queryForRowSet(sql, userId);
        while (results.next()) {
            SlideOrder order = mapRowToSlideOrder(results);
            orders.add(order);
        }
        return orders;
    }

    private SlideOrder mapRowToSlideOrder(SqlRowSet row) {
        SlideOrder order= new SlideOrder();
        int slideId = row.getInt("slide_id");
        order.setSlideId(row.getInt("slide_id"));
        order.setUserId(row.getInt("user_id"));
        order.setNotes(row.getString("notes"));

        if (row.getTimestamp("date_received") != null) {
            order.setDateReceived(row.getTimestamp("date_received").toLocalDateTime());
        }

        order.setScanStatus(row.getString("scan_status"));

        if (row.getTimestamp("date_scanned") != null) {
            order.setDateScanned(row.getTimestamp("date_scanned").toLocalDateTime());
        }

        order.setResultUrl(row.getString("result_url"));
        order.setIsReturned(row.getBoolean("is_returned"));
        order.setStains(getStainsForSlide(slideId));

        return order;
    }
    private List<StainType> getStainsForSlide(int slideId) {
        List<StainType> stains = new ArrayList<>();
        String sql = "SELECT st.stain_type_id, st.name, st.description, st.cost " +
                "FROM slide_stain ss " +
                "JOIN stain_type st ON st.stain_type_id = ss.stain_type_id " +
                "WHERE ss.slide_id = ?;";
        SqlRowSet results = jdbcTemplate.queryForRowSet(sql, slideId);
        while (results.next()) {
            StainType stain = new StainType();
            stain.setStainTypeId(results.getInt("stain_type_id"));
            stain.setName(results.getString("name"));
            stain.setDescription(results.getString("description"));
            stain.setCost(results.getBigDecimal("cost"));
            stains.add(stain);
        }
        return stains;
    }

    @Override
    public boolean deleteOrder(int slideId) {
        String sql = "DELETE FROM slide_order WHERE slide_id = ?;";
        try {
            int rowsAffected = jdbcTemplate.update(sql, slideId);
            return rowsAffected == 1;
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to the database", e);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to delete order with ID: " + slideId, e);
        }

    }
    @Override
    public SlideOrder updateScanStatus(int slideId, String newStatus) {
        String sql = "UPDATE slide_order SET scan_status = ? WHERE slide_id = ?";
        jdbcTemplate.update(sql, newStatus, slideId);
        return getOrderById(slideId);
    }
}
