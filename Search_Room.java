package com.hr.test;

import java.awt.Choice;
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

public class Search_Room extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private DefaultTableModel tableModel; // Declare tableModel as an instance variable

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    Search_Room frame = new Search_Room(); // Create an instance of Search_Room frame
                    frame.setVisible(true); // Make the frame visible
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Search_Room() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 500); // Set proper size
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 490);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        contentPane.add(panel);

        JLabel lblSearchForRoom = new JLabel("Search For Room");
        lblSearchForRoom.setBounds(250, 11, 186, 31);
        lblSearchForRoom.setForeground(Color.white);
        lblSearchForRoom.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(lblSearchForRoom);

        JLabel lblStatus = new JLabel("Status :");
        lblStatus.setBounds(70, 70, 80, 20);
        lblStatus.setForeground(Color.white);
        lblStatus.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblStatus);

        Choice choice = new Choice();
        choice.setBounds(170, 70, 120, 20);
        choice.add("Available");
        choice.add("Occupied");
        panel.add(choice);

        JTable table = new JTable();
        table.setBounds(0, 187, 700, 210);
        table.setBackground(new Color(90, 156, 163));
        table.setForeground(Color.white);
        panel.add(table);

        JLabel lblRoomNumber = new JLabel("Room Number");
        lblRoomNumber.setBounds(0, 162, 150, 20);
        lblRoomNumber.setForeground(Color.white);
        lblRoomNumber.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblRoomNumber);

        JLabel lblAvailability = new JLabel("Availability");
        lblAvailability.setBounds(142, 162, 150, 20);
        lblAvailability.setForeground(Color.white);
        lblAvailability.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblAvailability);

        JLabel lblPrice = new JLabel("Price");
        lblPrice.setBounds(286, 162, 150, 20);
        lblPrice.setForeground(Color.white);
        lblPrice.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblPrice);

        JLabel lblBedType = new JLabel("Bed Type");
        lblBedType.setBounds(395, 157, 150, 20);
        lblBedType.setForeground(Color.white);
        lblBedType.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblBedType);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBounds(200, 420, 120, 25);
        btnSearch.setBackground(Color.black);
        btnSearch.setForeground(Color.white);
        panel.add(btnSearch);
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Add search functionality here
                setVisible(false);
            }
        });

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(380, 420, 120, 25);
        btnBack.setBackground(Color.black);
        btnBack.setForeground(Color.white);
        panel.add(btnBack);
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        // Initialize the tableModel
        String[] columnNames = {"Status", "Room Number", "Availability", "Price", "Bed Type"};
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
            ps = conn.prepareStatement("SELECT  Room_Number, Availability, price, Bed_Type from Search_Room");
            rs = ps.executeQuery();

            while (rs.next()) {
                
                int room_number = rs.getInt("Room_Number");
                String availability = rs.getString("Availability");
                int price = rs.getInt("price");
                String bed_type = rs.getString("Bed_Type");

                tableModel.addRow(new Object[]{ room_number, availability, price, bed_type}); // Adding data to the table model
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
