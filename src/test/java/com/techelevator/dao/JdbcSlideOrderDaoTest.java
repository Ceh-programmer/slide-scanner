package com.techelevator.dao;

import com.techelevator.model.SlideOrder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JdbcSlideOrderDaoTest extends BaseDaoTest {
    private JdbcSlideOrderDao dao;
    private SlideOrder testOrder1;

    @BeforeEach
    public void setup() {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        dao = new JdbcSlideOrderDao(dataSource);

        SlideOrder insertedOrder = new SlideOrder();
        insertedOrder.setUserId(1);
        insertedOrder.setScanStatus("SCANNING");

        testOrder1 = dao.createOrder(insertedOrder);
    }
    @Test
    public void getOrderById_returns_correct_data() {
        SlideOrder expectedSlideOrder = new SlideOrder();
        expectedSlideOrder.setSlideId(1);
        expectedSlideOrder.setUserId(1);
        expectedSlideOrder.setNotes("Random notes");
        expectedSlideOrder.setDateReceived(LocalDateTime.of(2024, 7, 1, 0, 0));
        expectedSlideOrder.setScanStatus("COMPLETE");
        expectedSlideOrder.setDateScanned(LocalDateTime.of(2024, 7, 14, 0, 0));
        expectedSlideOrder.setResultUrl("www.aadi.com/fakeuser1");
        expectedSlideOrder.setIsReturned(true);

        SlideOrder actual = dao.getOrderById(1);

        assertEquals(expectedSlideOrder.getSlideId(), actual.getSlideId(), "Slide ID mismatch");
        assertEquals(expectedSlideOrder.getUserId(), actual.getUserId(), "User ID mismatch");
        assertEquals(expectedSlideOrder.getNotes(), actual.getNotes(), "Notes mismatch");
        assertEquals(expectedSlideOrder.getDateReceived(), actual.getDateReceived(), "Date received mismatch");
        assertEquals(expectedSlideOrder.getScanStatus(), actual.getScanStatus(), "Scan status mismatch");
        assertEquals(expectedSlideOrder.getDateScanned(), actual.getDateScanned(), "Date scanned mismatch");
        assertEquals(expectedSlideOrder.getResultUrl(), actual.getResultUrl(), "Result URL mismatch");
        assertEquals(expectedSlideOrder.isReturned(), actual.isReturned(), "IsReturned mismatch");
    }
    @Test
    public void getOrdersByUserId_returns_correct_orders() {
        List<SlideOrder> orders = dao.getOrdersByUserId(2);

        assertEquals(1, orders.size(), "Expected exactly one slide order for userId = 2");

        SlideOrder actual = orders.get(0);

        SlideOrder expected = new SlideOrder();
        expected.setSlideId(actual.getSlideId());
        expected.setUserId(2);
        expected.setNotes("Random notes2");
        expected.setDateReceived(LocalDateTime.of(2025, 7, 1, 0, 0));
        expected.setScanStatus("SCANNING");
        expected.setDateScanned(LocalDateTime.of(2025, 7, 14, 0, 0));
        expected.setResultUrl("www.aadi.com/fakeuser2");
        expected.setIsReturned(false);

        assertEquals(expected.getUserId(), actual.getUserId(), "User ID mismatch");
        assertEquals(expected.getNotes(), actual.getNotes(), "Notes mismatch");
        assertEquals(expected.getDateReceived(), actual.getDateReceived(), "Date received mismatch");
        assertEquals(expected.getScanStatus(), actual.getScanStatus(), "Scan status mismatch");
        assertEquals(expected.getDateScanned(), actual.getDateScanned(), "Date scanned mismatch");
        assertEquals(expected.getResultUrl(), actual.getResultUrl(), "Result URL mismatch");
        assertEquals(expected.isReturned(), actual.isReturned(), "IsReturned mismatch");
    }
    @Test
    public void createOrder_creates_order() {
        SlideOrder newOrder = new SlideOrder();
        newOrder.setUserId(1);
        newOrder.setNotes("New test order");
        newOrder.setDateReceived(LocalDateTime.of(2025, 7, 30, 0, 0));
        newOrder.setScanStatus("SCANNING");
        newOrder.setDateScanned(LocalDateTime.of(2025, 8, 1, 0, 0));
        newOrder.setResultUrl("www.example.com/newresult");
        newOrder.setIsReturned(false);

        SlideOrder createdOrder = dao.createOrder(newOrder);

        assertEquals(1, createdOrder.getUserId(), "User ID mismatch");
        assertEquals("New test order", createdOrder.getNotes(), "Notes mismatch");
        assertEquals(LocalDateTime.of(2025, 7, 30, 0, 0), createdOrder.getDateReceived(), "Date received mismatch");
        assertEquals("SCANNING", createdOrder.getScanStatus(), "Scan status mismatch");
        assertEquals(LocalDateTime.of(2025, 8, 1, 0, 0), createdOrder.getDateScanned(), "Date scanned mismatch");
        assertEquals("www.example.com/newresult", createdOrder.getResultUrl(), "Result URL mismatch");
        assertEquals(false, createdOrder.isReturned(), "IsReturned mismatch");
    }

    @Test
    public void getAllOrders_returns_all_orders() {
        List<SlideOrder> orders = dao.getAllOrders();

        assertEquals(4, orders.size(), "Expected 4 slide orders in the system");

        SlideOrder first = orders.get(0);
        assertEquals(1, first.getSlideId(), "First order ID mismatch");
        assertEquals(1, first.getUserId(), "First order User ID mismatch");
    }
    @Test
    public void getOrderById_returns_null_for_invalid_id() {
        SlideOrder result = dao.getOrderById(-13);
        assertNull(result, "Expected null when retrieving a non-existent slide order");
    }
    @Test
    public void updateOrderStatus_updates_status() {
        boolean updated = dao.updateOrderStatus(1, "SCANNED");

        assertTrue(updated, "Expected updateOrderStatus to return true");

        SlideOrder updatedOrder = dao.getOrderById(1);
        assertEquals("SCANNED", updatedOrder.getScanStatus(), "Scan Status was not updated correctly");
    }
    @Test
    public void deleteOrder_deletes_order() {
        SlideOrder existing = dao.getOrderById(3);
        assertNotNull(existing, "Expected slide order with ID 3 exists before deletion");

        boolean deleted = dao.deleteOrder(3);

        assertTrue(deleted, "Expected deleteOrder to return true");
        assertNull(dao.getOrderById(3), "Expected slide order to be null after deletion");

        assertTrue(deleted, "Expected deleteOrder to return true");
        assertNull(dao.getOrderById(3), "Expected slide order to be null after deletion");
    }
    @Test
    public void updateScanStatus_updates_status_correctly() {
        int slideId = testOrder1.getSlideId();

        boolean updated = dao.updateOrderStatus(slideId, "IN_PROGRESS");

        assertTrue(updated, "Expected updateOrderStatus to return true");

        SlideOrder updatedOrder = dao.getOrderById(slideId);
        assertEquals("IN_PROGRESS", updatedOrder.getScanStatus(), "Scan Status was not updated correctly");
    }
}
