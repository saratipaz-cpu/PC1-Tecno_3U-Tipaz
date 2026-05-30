package main;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.*;

public class Login extends JFrame {

    private JLabel label1;
    private JLabel label2;
    private JLabel label3;

    private JTextField textField1;
    private JPasswordField textField2;

    private JButton boton1;

    private Conexion_DB conexion = new Conexion_DB();

    public Login() {
        iniciarComponentes();
    }

    private void iniciarComponentes() {

        // Configuración de la ventana
        setTitle("Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Título
        label1 = new JLabel("LOGIN");
        label1.setBounds(120, 20, 200, 50);
        label1.setFont(new Font("Arial", Font.BOLD, 30));
        add(label1);

        // Usuario
        label2 = new JLabel("Usuario:");
        label2.setBounds(50, 90, 100, 30);
        add(label2);

        textField1 = new JTextField();
        textField1.setBounds(150, 90, 150, 30);
        add(textField1);

        // Contraseña
        label3 = new JLabel("Contraseña:");
        label3.setBounds(50, 140, 100, 30);
        add(label3);

        textField2 = new JPasswordField();
        textField2.setBounds(150, 140, 150, 30);
        add(textField2);

        // Botón
        boton1 = new JButton("Ingresar");
        boton1.setBounds(130, 200, 120, 35);
        add(boton1);

        boton1.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                validarUsuario();
            }
        });

        setVisible(true);
    }

    private void validarUsuario() {

        String usuario = textField1.getText();
        String pass = String.valueOf(textField2.getPassword());

        try {

            Connection cn = conexion.getConnection();

            String sql =
                    "SELECT * FROM usuarios WHERE usuario=? AND pass=?";

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        Login.this,
                        "Bienvenido " + usuario
                );

            } else {

                JOptionPane.showMessageDialog(
                        Login.this,
                        "Usuario o contraseña incorrectos"
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    Login.this,
                    "Error: " + ex.getMessage()
            );
        }
    }
}
