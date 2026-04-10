package vallegrande.edu.pe.sistemadecontroldetareas.controller;
import vallegrande.edu.pe.sistemadecontroldetareas.model.Tarea;
import vallegrande.edu.pe.sistemadecontroldetareas.view.VistaTareas;

import javax.swing.*;
import java.util.ArrayList;

public class ControladorTareas {
    private VistaTareas vista;
    private ArrayList<Tarea> listaTareas;

    public ControladorTareas(VistaTareas vista) {
        this.vista = vista;
        this.listaTareas = new ArrayList<>();

        eventos();
    }

    private void eventos() {

        vista.btnAgregar.addActionListener(e -> agregarTarea());

        vista.btnEliminar.addActionListener(e -> eliminarTarea());

        vista.btnCompletar.addActionListener(e -> completarTarea());
    }

    private void agregarTarea() {
        String texto = vista.txtTarea.getText();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No puedes agregar vacío");
            return;
        }

        Tarea tarea = new Tarea(texto);
        listaTareas.add(tarea);

        vista.modeloLista.addElement(tarea.toString());
        vista.txtTarea.setText("");

        JOptionPane.showMessageDialog(null, "Tarea agregada");
    }

    private void eliminarTarea() {
        int index = vista.lista.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona una tarea");
            return;
        }

        listaTareas.remove(index);
        vista.modeloLista.remove(index);

        JOptionPane.showMessageDialog(null, "Tarea eliminada");
    }

    private void completarTarea() {
        int index = vista.lista.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona una tarea");
            return;
        }

        Tarea tarea = listaTareas.get(index);
        tarea.setCompletada(true);

        vista.modeloLista.set(index, tarea.toString());

        JOptionPane.showMessageDialog(null, "Tarea completada");
    }
}