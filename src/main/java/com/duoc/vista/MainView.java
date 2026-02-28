package com.duoc.vista;


import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {

    public MainView() {
        // Configuración básica de la ventana principal
        setTitle("Sistema de Gestión Veterinaria - PetCare");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana en la pantalla

        // Crear el contenedor de pestañas
        JTabbedPane tabbedPane = new JTabbedPane();

        // Agregar los paneles a cada pestaña
        // Nota: Estos deben ser clases que hereden de JPanel
        tabbedPane.addTab(" Mascotas", new MascotaPanel());
        tabbedPane.addTab(" Veterinarios", new VeterinarioPanel());
        tabbedPane.addTab(" Citas", new CitaPanel());

        // Personalización opcional de la fuente de las pestañas
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));

        // Agregar el TabbedPane al centro del JFrame
        add(tabbedPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Es una buena práctica iniciar Swing en el Event Dispatch Thread (EDT)
        // para evitar problemas de concurrencia en la interfaz gráfica.
        SwingUtilities.invokeLater(() -> {
            MainView app = new MainView();
            app.setVisible(true);
        });
    }
}


