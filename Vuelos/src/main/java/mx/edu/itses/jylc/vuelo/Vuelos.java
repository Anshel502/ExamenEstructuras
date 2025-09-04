package mx.edu.itses.jylc.vuelo;

import mx.edu.itses.jylc.vuelos.Model.VuelosModel;
import mx.edu.itses.jylc.vuelos.Controller.VuelosController;
import mx.edu.itses.jylc.vuelos.View.VuelosView;


public class Vuelos {
 static VuelosModel model;
    static VuelosView view;
    static VuelosController controller;

    public static void main(String[] args) {
        model = new VuelosModel();
        view = new VuelosView();
        controller = new VuelosController(model,view);
        
        controller.TablaAereoLinea();

    }
}