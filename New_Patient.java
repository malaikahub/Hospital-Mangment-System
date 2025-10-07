package com.hr.test;

import javax.swing.*;
import com.hr.bean.addpatient;
import com.hr.dao.logindao.newpatientdao;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;

public class New_Patient {
JFrame frame;
private JTextField idField;
private JTextField nameField;
private JComboBox genderComboBox;
private JTextField diseaseField;
private JTextField moneyField;
private JButton btnAdd;
private JTextField cnumberField;
private JTextField roomField;
private Date admitdate;
private JTextField datefield;

/**
 * Launch the application.
 */
public static void main(String[] args) {
    try {
        New_Patient window = new New_Patient();
        window.frame.setVisible(true);
    } catch (Exception e) {
        e.printStackTrace();
    }
}

/**
 * Create the application.
 */
public New_Patient() {
    initialize();
}

/**
 * Initialize the contents of the frame.
 */
private void initialize() {
    frame = new JFrame();
    frame.setBounds(100, 100, 450, 350);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.getContentPane().setLayout(null);

    JLabel lblNewLabel = new JLabel("ID Number:");
    lblNewLabel.setBounds(30, 30, 80, 14);
    frame.getContentPane().add(lblNewLabel);

    idField = new JTextField();
    idField.setBounds(140, 30, 86, 20);
    frame.getContentPane().add(idField);
    idField.setColumns(10);

    JLabel lblNewLabel_1 = new JLabel("Name:");
    lblNewLabel_1.setBounds(30, 60, 80, 14);
    frame.getContentPane().add(lblNewLabel_1);

    nameField = new JTextField();
    nameField.setBounds(140, 60, 200, 20);
    frame.getContentPane().add(nameField);
    nameField.setColumns(10);

    JLabel lblNewLabel_5 = new JLabel("Contact Number:");
    lblNewLabel_5.setBounds(30, 90, 120, 14);
    frame.getContentPane().add(lblNewLabel_5);

    cnumberField = new JTextField();
    cnumberField.setBounds(140, 90, 86, 20);
    frame.getContentPane().add(cnumberField);
    cnumberField.setColumns(10);

    JLabel lblNewLabel_2 = new JLabel("Gender:");
    lblNewLabel_2.setBounds(30, 120, 80, 14);
    frame.getContentPane().add(lblNewLabel_2);

   genderComboBox = new JComboBox<>();
    genderComboBox.addItem("Male");
    genderComboBox.addItem("Female");
    genderComboBox.setBounds(140, 120, 86, 20);
    frame.getContentPane().add(genderComboBox);

    JLabel lblNewLabel_3 = new JLabel("Disease:");
    lblNewLabel_3.setBounds(30, 150, 80, 14);
    frame.getContentPane().add(lblNewLabel_3);

    diseaseField = new JTextField();
    diseaseField.setBounds(140, 150, 200, 20);
    frame.getContentPane().add(diseaseField);
    diseaseField.setColumns(10);
    
    JLabel lblNewLabel_6 = new JLabel("Room Number:");
    lblNewLabel_6.setBounds(30, 180, 100, 14);
    frame.getContentPane().add(lblNewLabel_6);

    roomField = new JTextField();
    roomField.setBounds(140, 180, 86, 20);
    frame.getContentPane().add(roomField);
    roomField.setColumns(10);
    JLabel lblNewLabel_4 = new JLabel("Money Deposited:");
    lblNewLabel_4.setBounds(30, 210, 120, 14);
    frame.getContentPane().add(lblNewLabel_4);

    moneyField = new JTextField();
    moneyField.setBounds(140, 210, 86, 20);
    frame.getContentPane().add(moneyField);
    moneyField.setColumns(10);

    JLabel lblNewLabel5 = new JLabel("Admit Date:");
    lblNewLabel5.setBounds(30, 240, 120, 14);
    frame.getContentPane().add(lblNewLabel5);

    datefield = new JTextField();
    datefield.setBounds(140, 240, 86, 20);
    frame.getContentPane().add(datefield);
    moneyField.setColumns(10);

    btnAdd = new JButton("Add Record");
    btnAdd.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
        	addPatientRecord();
        	frame.dispose();
        }
    });
    btnAdd.setBounds(120, 280, 120, 23);
    frame.getContentPane().add(btnAdd);
}

private void addPatientRecord() {
    try {
        // Retrieve values from GUI fields
        int id = Integer.parseInt(idField.getText());
        String name = nameField.getText();
        int cnumber = Integer.parseInt(cnumberField.getText());
        String gender = (String) genderComboBox.getSelectedItem();
        int room = Integer.parseInt(roomField.getText());
        String disease = diseaseField.getText();
        double moneyDeposited = Double.parseDouble(moneyField.getText());
        Date admitdate = Date.valueOf(datefield.getText());

        // Create a new patient object
        addpatient patient = new addpatient(id, name, cnumber, gender, room, disease, moneyDeposited, admitdate);

        // Call the insertPatient method from the newpatientdao class
        newpatientdao dao = new newpatientdao();
        dao.insertPatient(patient);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(frame, "Invalid input. Please enter valid values.");
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(frame, "An error occurred. Please try again.");
    }
}


}

