package com.negocio.peluqueriacanina.igu;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.SpringLayout;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JDesktopPane;
import javax.swing.JButton;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PantallaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public PantallaPrincipal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Peluqueria Canina");
		lblNewLabel.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel.setBounds(143, 12, 243, 35);
		lblNewLabel.setFont(new Font("Dialog", Font.BOLD, 25));
		contentPane.add(lblNewLabel);

		JPanel panel = new JPanel();
		panel.setBounds(12, 50, 265, 318);
		contentPane.add(panel);
		panel.setLayout(null);

		JButton btnNewButton = new JButton("Cargar Datos");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				CargarDatos cargarDatos = new CargarDatos();//llamar ventana cargar datos en el centro de la pantalla
				cargarDatos.setLocationRelativeTo(null);				
				cargarDatos.setVisible(true);
			}
		});
		btnNewButton.setBackground(new Color(28, 113, 216));
		btnNewButton.setFont(new Font("Courier 10 Pitch", Font.BOLD, 15));
		btnNewButton.setBounds(61, 149, 142, 27);
		panel.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("Ver Datos");
		
		btnNewButton_1.setBackground(new Color(28, 113, 216));
		btnNewButton_1.setFont(new Font("Courier 10 Pitch", Font.BOLD, 15));
		btnNewButton_1.setBounds(61, 46, 142, 27);
		panel.add(btnNewButton_1);

		JButton btnNewButton_2 = new JButton("Salir");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			
			}
		});
		btnNewButton_2.setBackground(new Color(28, 113, 216));
		btnNewButton_2.setFont(new Font("Courier 10 Pitch", Font.BOLD, 15));
		btnNewButton_2.setBounds(61, 254, 142, 27);
		panel.add(btnNewButton_2);

		JLabel label = new JLabel("");
		label.setIcon(new ImageIcon("/home/agustin/eclipse-workspace/PeluqueriaPerros/src/imagenes/logo.jpg"));
		label.setBounds(280, 50, 300, 318);
		contentPane.add(label);
	}
}
