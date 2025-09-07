package com.negocio.peluqueriacanina.igu;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.negocio.peluqueriacanina.logica.Controller;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CargarDatos extends JFrame {

	Controller controller = new Controller();//instancia controladora

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtName;
	private JTextField txtRace;
	private JTextField txtColor;
	private JTextField txtOwnerName;
	private JTextField txtPhone;

	public CargarDatos() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 438);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBounds(12, 50, 243, 306);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblNewLabel = new JLabel("Nombre:");
		lblNewLabel.setBounds(12, 12, 60, 17);
		panel.add(lblNewLabel);

		JLabel lblRaza = new JLabel("Raza:");
		lblRaza.setBounds(12, 41, 60, 17);
		panel.add(lblRaza);

		JLabel lblColor = new JLabel("Color:");
		lblColor.setBounds(12, 70, 60, 17);
		panel.add(lblColor);

		JLabel lblAlergias = new JLabel("Alergias:");
		lblAlergias.setBounds(12, 99, 60, 17);
		panel.add(lblAlergias);

		JLabel lblAtencionEspecial = new JLabel("Atencion Especial:");
		lblAtencionEspecial.setBounds(12, 128, 108, 17);
		panel.add(lblAtencionEspecial);

		JLabel lblOwnerName = new JLabel("Nombre Dueño:");
		lblOwnerName.setBounds(12, 157, 94, 17);
		panel.add(lblOwnerName);

		JLabel lblPhone = new JLabel("Celular:");
		lblPhone.setBounds(12, 186, 60, 17);
		panel.add(lblPhone);

		JLabel lblObservaciones = new JLabel("Observaciones:");
		lblObservaciones.setBounds(12, 215, 94, 17);
		panel.add(lblObservaciones);

		txtName = new JTextField();
		txtName.setBounds(66, 10, 114, 21);
		panel.add(txtName);
		txtName.setColumns(10);

		txtRace = new JTextField();
		txtRace.setColumns(10);
		txtRace.setBounds(54, 39, 114, 21);
		panel.add(txtRace);

		txtColor = new JTextField();
		txtColor.setColumns(10);
		txtColor.setBounds(54, 70, 114, 21);
		panel.add(txtColor);

		txtOwnerName = new JTextField();
		txtOwnerName.setColumns(10);
		txtOwnerName.setBounds(112, 157, 92, 21);
		panel.add(txtOwnerName);

		txtPhone = new JTextField();
		txtPhone.setColumns(10);
		txtPhone.setBounds(66, 186, 114, 21);
		panel.add(txtPhone);

		JTextArea txtrObservations = new JTextArea();
		txtrObservations.setBounds(12, 237, 231, 57);
		panel.add(txtrObservations);

		JComboBox cmbAllergies = new JComboBox();
		cmbAllergies.setModel(new DefaultComboBoxModel(new String[] { "-", "Si", "No" }));
		cmbAllergies.setBounds(75, 94, 80, 26);
		panel.add(cmbAllergies);

		JComboBox cmbSpecialAttention = new JComboBox();
		cmbSpecialAttention.setModel(new DefaultComboBoxModel(new String[] { "-", "Si", "No" }));
		cmbSpecialAttention.setBounds(124, 123, 80, 26);
		panel.add(cmbSpecialAttention);

		JLabel lblCargaDeDatos = new JLabel("Carga de datos");
		lblCargaDeDatos.setBounds(203, 12, 187, 35);
		lblCargaDeDatos.setVerticalAlignment(SwingConstants.TOP);
		lblCargaDeDatos.setFont(new Font("Dialog", Font.BOLD, 25));
		contentPane.add(lblCargaDeDatos);

		JLabel label = new JLabel("");
		label.setIcon(new ImageIcon("/home/agustin/eclipse-workspace/PeluqueriaPerros/bin/imagenes/logo.jpg"));
		label.setBounds(256, 50, 224, 306);
		contentPane.add(label);

		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtName.setText("");
				txtRace.setText("");
				txtColor.setText("");
				txtOwnerName.setText("");
				txtPhone.setText("");
				txtrObservations.setText("");
				cmbAllergies.setSelectedIndex(0);
				cmbSpecialAttention.setSelectedIndex(0);
			}
		});
		btnLimpiar.setToolTipText("");
		btnLimpiar.setBackground(new Color(165, 29, 45));
		btnLimpiar.setIcon(new ImageIcon("/home/agustin/eclipse-workspace/PeluqueriaPerros/src/imagenes/limpiar2.png"));
		btnLimpiar.setBounds(22, 368, 109, 27);
		contentPane.add(btnLimpiar);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {//llama a la controladora.controladora llama a persistencia...desacoplamiento
				
				String namePet = txtName.getText();// variable aux
				String race = txtRace.getText();
				String color = txtColor.getText();
				String observations = txtrObservations.getText();
				String ownerName = txtOwnerName.getText();
				String phone = txtPhone.getText();

				String allergy = (String) cmbAllergies.getSelectedItem();
				String specialAttention = (String) cmbSpecialAttention.getSelectedItem();

				controller.guardar(namePet, race, color, observations, ownerName, phone, allergy, specialAttention);//llama a controladora de la logica

			}
		});
		btnGuardar.setBackground(new Color(26, 95, 180));
		btnGuardar.setIcon(new ImageIcon("/home/agustin/eclipse-workspace/PeluqueriaCanina/src/imagenes/disquete.png"));
		btnGuardar.setBounds(143, 368, 112, 27);
		contentPane.add(btnGuardar);
	}
}
