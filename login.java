package com.hr.test;


import java.awt.*;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;
import java.awt.SystemColor;

public class login {

	private JFrame frmHospitalManagementSzs;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login window = new login();
					window.frmHospitalManagementSzs.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public login() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmHospitalManagementSzs = new JFrame();
		frmHospitalManagementSzs.setForeground(Color.BLACK);
		frmHospitalManagementSzs.setFont(new Font("Times New Roman", Font.BOLD, 22));
		frmHospitalManagementSzs.setTitle("HOSPITAL MANAGEMENT SYSTEM");
		frmHospitalManagementSzs.getContentPane().setBackground(SystemColor.activeCaption);
		frmHospitalManagementSzs.setBackground(SystemColor.activeCaption);
		frmHospitalManagementSzs.setBounds(100, 100, 450, 300);
		frmHospitalManagementSzs.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmHospitalManagementSzs.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("Sign In");
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Sign_In frame = new Sign_In();
				frame.setVisible(true);
			}
		});
		btnNewButton.setBounds(108, 172, 99, 29);
		frmHospitalManagementSzs.getContentPane().add(btnNewButton);
		JLabel lblNewLabel = new JLabel(new ImageIcon("C:\\Users\\HP\\Downloads\\Untitled_design__4_-removebg-preview.png"));
		lblNewLabel.setBounds(143,22,213,192);
		frmHospitalManagementSzs.getContentPane().add(lblNewLabel);
		
		JButton btnNewButton_1 = new JButton("Sign Up");
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				SIGNP frame = null;
				try {
					frame = new SIGNP();
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				frame.setVisible(true);
				
				
			}
		});
		btnNewButton_1.setBounds(232, 172, 99, 29);
		frmHospitalManagementSzs.getContentPane().add(btnNewButton_1);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\HP\\Downloads\\WhatsApp Image 2024-06-15 at 8.59.39 PM.jpeg"));
		lblNewLabel_1.setBounds(-103, -15, 555, 299);
		frmHospitalManagementSzs.getContentPane().add(lblNewLabel_1);
	}
}
