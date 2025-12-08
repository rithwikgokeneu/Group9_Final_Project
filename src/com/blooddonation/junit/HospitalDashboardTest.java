
package com.blooddonation.junit;
//Hospital Dashboard created
import com.blooddonation.model.BloodRequest;
import com.blooddonation.model.BloodUnit;
import com.blooddonation.model.Role;
import com.blooddonation.model.User;
import com.blooddonation.service.DataStore;
import com.blooddonation.ui.panels.HospitalDashboard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;


public class HospitalDashboardTest {

    private HospitalDashboard dashboard;
    private java.util.List<BloodUnit> inventory;
private Field field; 
    @BeforeEach
    void setUp() {
       
 inventory = new ArrayList<>();
        // Add some test data
        DataStore.getInstance().addRequest(new BloodRequest("REQ-001", "Test Hospital", "O+", 2, "High"));
                // Initial Inventory
        inventory.add(new BloodUnit("U-101", "A+", LocalDate.now().minusDays(5), "Central Bank"));
        inventory.add(new BloodUnit("U-102", "O-", LocalDate.now().minusDays(10), "Central Bank"));

        dashboard = new HospitalDashboard(new User("5", "volunteer", "password", "Valerie Volunteer", Role.VOLUNTEER_ORGANIZER, "val@vol.com"));
        
    }

    @Test
    void testRequestTablePopulated() {
        JTable requestTable = getPrivateRequestTable();
        DefaultTableModel model = (DefaultTableModel) requestTable.getModel();

        assertTrue(model.getRowCount() > 0, "Request table should have rows populated");
        assertEquals("REQ-001", model.getValueAt(0, 0));
    }

    @Test
    void testInventoryTablePopulated() {
        JTable inventoryTable = getPrivateInventoryTable();
        DefaultTableModel model = (DefaultTableModel) inventoryTable.getModel();

        assertEquals(2, model.getRowCount(), "Inventory table should have 2 rows");
        assertEquals("U001", model.getValueAt(0, 0));
    }

    @Test
    void testUpdateChartsAddsComponents() {
        JPanel dashboardPanel = getPrivateDashboardPanel();
        assertTrue(dashboardPanel.getComponentCount() >= 2, "Dashboard panel should contain charts");
    }

    // --- Helpers to access private fields ---
    private JTable getPrivateRequestTable() {
        try {
             field = HospitalDashboard.class.getDeclaredField("requestTable");
            field.setAccessible(true);
            return (JTable) field.get(dashboard);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private JTable getPrivateInventoryTable() {
        try {
             field = HospitalDashboard.class.getDeclaredField("inventoryTable");
            field.setAccessible(true);
            return (JTable) field.get(dashboard);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private JPanel getPrivateDashboardPanel() {
        try {
             field = HospitalDashboard.class.getDeclaredField("dashboardPanel");
            field.setAccessible(true);
            return (JPanel) field.get(dashboard);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

