package vallegrande.edu.pe.sistemadecontroldetareas.view;

import javax.swing.*;
import java.awt.*;

public class VistaTareas extends JFrame {
    public JTextField txtTarea;
    public JButton btnAgregar, btnEliminar, btnCompletar;
    public DefaultListModel<String> modeloLista;
    public JList<String> lista;

    public VistaTareas() {
        setTitle("Gestor de Tareas");
        setSize(450, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Colores modernos
        Color fondo = new Color(245, 247, 250);
        Color azul = new Color(88, 101, 242);
        Color verde = new Color(46, 204, 113);
        Color rojo = new Color(231, 76, 60);

        setLayout(new BorderLayout());
        getContentPane().setBackground(fondo);

        // 🔹 Título
        JLabel titulo = new JLabel("Mis Tareas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));

        // 🔹 Panel superior
        JPanel panelTop = new JPanel(new BorderLayout(10, 10));
        panelTop.setBackground(fondo);
        panelTop.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        txtTarea = new JTextField();
        txtTarea.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        btnAgregar = new JButton("Agregar");
        btnAgregar.setBackground(azul);
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFocusPainted(false);

        panelTop.add(txtTarea, BorderLayout.CENTER);
        panelTop.add(btnAgregar, BorderLayout.EAST);

        // 🔹 Lista
        modeloLista = new DefaultListModel<>();
        lista = new JList<>(modeloLista);
        lista.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lista.setSelectionBackground(new Color(200, 200, 255));

        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        // 🔹 Panel inferior
        JPanel panelBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBottom.setBackground(fondo);

        btnCompletar = new JButton("Completar");
        btnCompletar.setBackground(verde);
        btnCompletar.setForeground(Color.WHITE);
        btnCompletar.setFocusPainted(false);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(rojo);
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);

        panelBottom.add(btnCompletar);
        panelBottom.add(btnEliminar);

        // 🔹 Agregar todo
        add(titulo, BorderLayout.NORTH);
        add(panelTop, BorderLayout.PAGE_START);
        add(scroll, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);
    }
}