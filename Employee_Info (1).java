package com.hr.test;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class Employee_Info extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    Employee_Info frame = new Employee_Info();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Employee_Info() {
        setTitle("Employee Information");
        setSize(800, 510);
        setLocation(300, 150);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 800, 510);
        panel.setLayout(null);
        panel.setBackground(new Color(192, 192, 192));
        contentPane.add(panel);

        String[][] data = {
                // Data can be populated here
        };

        String[] columnNames = {"Name", "Age", "Phone No", "Salary", "CNIC"};

        DefaultTableModel tableModel = new DefaultTableModel(data, columnNames);
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Malaika", Font.BOLD, 16));
        table.setBackground(new Color(195, 175, 170));
        table.setRowHeight(30);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 40, 700, 400);
        panel.add(scrollPane);

        JButton b1 = new JButton("Back");
        b1.setBounds(350, 450, 100, 30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        panel.add(b1);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                dispose(); // Dispose the frame to free up resources
            }
        });

        // Call fetchAndDisplayData to populate the table with database data
        fetchAndDisplayData(tableModel);
    }

    /**
     * Method to fetch data from the database and display in the table model.
     */
    private void fetchAndDisplayData(DefaultTableModel tableModel) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "hr", "oracle");
            ps = conn.prepareStatement("SELECT NAME, AGE, PHONE_NUMBER, SALARY, EMAIL, CNIC FROM EMPLOYEE_INFO");
            rs = ps.executeQuery();

            while (rs.next()) {
                String name = rs.getString("NAME");
                int age = rs.getInt("AGE");
                String phoneNumber = rs.getString("PHONE_NUMBER");
                int salary = rs.getInt("SALARY");
                String email = rs.getString("EMAIL");
                String cnic = rs.getString("CNIC");
                tableModel.addRow(new Object[]{name, age, phoneNumber, salary, cnic}); // Adding data to the table model
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
