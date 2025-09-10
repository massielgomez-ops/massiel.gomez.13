package vallegrande.edu.pe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        VentanaBienvenida ventana = new VentanaBienvenida();
        ventana.mostrar();
    }
}

class VentanaBienvenida {

    private JFrame ventana;
    private JButton botonSaludo;

    public VentanaBienvenida() {
        ventana = new JFrame("Bienvenid@");
        ventana.setSize(400, 250);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(null);

        // Cambiar color de fondo de la ventana
        ventana.getContentPane().setBackground(new Color(121, 166, 225)); // azul claro

        // Cargar y poner el ícono en la ventana
        ImageIcon icono = null;
        try {
            icono = new ImageIcon(getClass().getResource("/descarga.jpeg"));
            ventana.setIconImage(icono.getImage());
        } catch (Exception e) {
            System.out.println("No se pudo cargar la imagen del ícono");
        }

        // Crear el botón con colores llamativos
        botonSaludo = new JButton("Mostrar saludo");
        botonSaludo.setBounds(120, 90, 160, 40);
        botonSaludo.setBackground(new Color(12, 118, 218)); // azul fuerte
        botonSaludo.setForeground(Color.WHITE);
        botonSaludo.setFont(new Font("Arial", Font.BOLD, 16));
        botonSaludo.setFocusPainted(false);
        botonSaludo.setBorderPainted(false);

        botonSaludo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = JOptionPane.showInputDialog(null, "¿Cuál es tu nombre?");
                if (nombre != null && !nombre.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "¡Hola, " + nombre + "! ¡Buen trabajo!");
                } else {
                    JOptionPane.showMessageDialog(null, "Por favor, ingresa un nombre válido.");
                }
            }
        });

        ventana.add(botonSaludo);
    }

    public void mostrar() {
        ventana.setVisible(true);
    }
}
