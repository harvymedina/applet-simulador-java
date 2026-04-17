package com.mycompany.appletsimulador;

import javax.swing.*;
import java.awt.event.*;

public class AppletSimulador extends JFrame {

    private JButton boton;
    private JLabel etiqueta;

    public AppletSimulador() {
        setTitle("Applet Simulador");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        boton = new JButton("Presionar");
        boton.setBounds(80, 30, 120, 30);

        etiqueta = new JLabel("");
        etiqueta.setBounds(50, 80, 200, 30);

        boton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                etiqueta.setText("El botón ha sido presionado");
            }
        });

        add(boton);
        add(etiqueta);
    }

    public static void main(String[] args) {
        new AppletSimulador().setVisible(true);
    }
}