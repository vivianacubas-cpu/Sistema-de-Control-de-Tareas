package vallegrande.edu.pe.sistemadecontroldetareas;

import vallegrande.edu.pe.sistemadecontroldetareas.controller.ControladorTareas;
import vallegrande.edu.pe.sistemadecontroldetareas.view.VistaTareas;

public class Main {
    public static void main(String[] args) {
        VistaTareas vista = new VistaTareas();
        new ControladorTareas(vista);

        vista.setVisible(true);
    }
}