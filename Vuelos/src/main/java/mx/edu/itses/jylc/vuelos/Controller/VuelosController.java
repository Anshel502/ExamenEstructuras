package mx.edu.itses.jylc.vuelos.Controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.swing.JOptionPane;
import mx.edu.itses.jylc.vuelos.Model.VuelosModel;
import mx.edu.itses.jylc.vuelos.View.VuelosView;

public class VuelosController {
    private static VuelosModel model;
    private static VuelosView view;

    private static final HashMap<String, VuelosModel> vuelosMap = new HashMap<>();

    public VuelosController(VuelosModel model, VuelosView view) {
        this.model = model;
        this.view = view;
    }

    public void TablaAereoLinea() {
        view.TablaAereoLinea(model);
    }

    public static void createVuelo() {
        view.createFly(model.getOrder());
    }

    public static void readVuelo() {
        view.readFly(model);
    }

    public static void deleteVuelo() {
        int respuesta = JOptionPane.showConfirmDialog(null, "¿Estás seguro de borrar?");
        if (respuesta == 0) {
            model.emptyModel();
        }
        view.deleteVuelo(model);
    }

    public static void updateVuelo() {
        view.getTableRow(model);
        view.updateVuelo(model);
    }

    public static void saveFly(String nombre, String origen, String destino,LocalDate fechaLlegada, LocalTime horaLlegada, int cantidadPasajeros) {
        VuelosModel vuelo = new VuelosModel();
        vuelo.setNombre(nombre);
        vuelo.setOrigen(origen);
        vuelo.setDestino(destino);
        vuelo.setFechaLlegada(fechaLlegada);
        vuelo.setHoraLlegada(horaLlegada);
        vuelo.setCantidadPasajeros(cantidadPasajeros);

        vuelosMap.put(nombre, vuelo);

        view.updateTable(model);
    }

    public static VuelosModel buscarVuelo(String nombre) {
        return vuelosMap.get(nombre);
    }

    public static List<VuelosModel> getAllVuelos() {
        return new ArrayList<>(vuelosMap.values());
    }

    public static void showFly() {
        String Vuelo = "Nombre: " + model.getNombre() + "\nOrigen del vuelo: " + model.getOrigen() +
                "\nDestino del vuelo: " + model.getDestino() +
                "\nFecha de llegada: " + model.getFechaLlegada() +
                "\nHora de llegada: " + model.getHoraLlegada() +
                "\nCantidad de pasajeros: " + model.getCantidadPasajeros();
        System.out.println(Vuelo);
    }
}
