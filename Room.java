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
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class Room extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;
    private DefaultTableModel tableModel; // Declare tableModel as an instance variable

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    Room frame = new Room();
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
    public Room() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setBounds(100, 100, 550, 600);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 530, 590);
        panel.setBackground(new Color(192, 192, 192));
        panel.setLayout(null);
        contentPane.add(panel);

        table = new JTable();
        table.setBounds(10, 40, 500, 450);
        table.setBackground(new Color(90, 156, 163));
        panel.add(table);

        JLabel label1 = new JLabel("Room no");
        label1.setBounds(12, 15, 90, 19);
        label1.setFont(new Font("Malaika", Font.BOLD, 16));
        panel.add(label1);

        JLabel label2 = new JLabel("Availability");
        label2.setBounds(133, 15, 90, 19);
        label2.setFont(new Font("Malaika", Font.BOLD, 16));
        panel.add(label2);

        JLabel label3 = new JLabel("Price");
        label3.setBounds(266, 15, 90, 19);
        label3.setFont(new Font("Malaika", Font.BOLD, 16));
        panel.add(label3);

        JLabel label4 = new JLabel("Bed type");
        label4.setBounds(366, 15, 90, 19);
        label4.setFont(new Font("Malaika", Font.BOLD, 16));
        panel.add(label4);

        JButton back = new JButton("Back");
        back.setBounds(200, 489, 120, 30);
        back.setBackground(Color.WHITE);
        back.setForeground(Color.BLACK);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                dispose(); // Dispose the frame to free up resources
            }
        });

        // Initialize the tableModel as an instance variable
        String[] columnNames = {"Room Number", "Availability", "Price", "Bed Type"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table.setModel(tableModel); // Set the table model

        // Call fetchAndDisplayData to populate the table with database data
        fetchAndDisplayData();
    }

    /**
     * Method to fetch data from the database and display in the table model.
     */
    private void fetchAndDisplayData() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "hr", "oracle");
            ps = conn.prepareStatement("SELECT Room_no, Availability, price, Bed_Type FROM ROOM");
            rs = ps.executeQuery();

            while (rs.next()) {
                int room_no = rs.getInt("Room_no");
                String availability = rs.getString("Availability");
                int price = rs.getInt("price");
                String bed_type = rs.getString("Bed_Type");

                // Now tableModel is accessible here because it's an instance variable
                tableModel.addRow(new Object[]{room_no, availability, price, bed_type}); // Adding data to the table model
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
