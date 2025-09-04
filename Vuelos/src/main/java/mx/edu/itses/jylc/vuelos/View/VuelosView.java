package mx.edu.itses.jylc.vuelos.View;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import mx.edu.itses.jylc.vuelos.Controller.VuelosController;
import mx.edu.itses.jylc.vuelos.Model.VuelosModel;
import java.util.List;

public class VuelosView {
    private static TablaAereoLinea vistaAreolinea;
    private static final String CSV_FILE = "VuelosGuardadosPalExamen.csv";
    private static boolean running = true;

    public void TablaAereoLinea(VuelosModel model) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                vistaAreolinea = new TablaAereoLinea(model);
                vistaAreolinea.setVisible(true);

                startAutoSaveThread();
            }
        });
    }

    public void createFly(String order[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegisterVuelo(order).setVisible(true);
            }
        });
    }

    public static void saveFly(String nombre, String origen, String destino, String fechaTexto, String horaTexto, String cantidadTexto) {
        DateTimeFormatter fechaFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); 
        LocalDate fechaLlegada = LocalDate.parse(fechaTexto, fechaFormatter);

        DateTimeFormatter horaFormatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime horaLlegada = LocalTime.parse(horaTexto, horaFormatter);

        int cantidadPasajeros = Integer.parseInt(cantidadTexto);

        VuelosController.saveFly(nombre, origen, destino, fechaLlegada, horaLlegada, cantidadPasajeros);
    }

    public void readFly(VuelosModel model) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ViewVuelo(model).setVisible(true);
            }
        });
    }

    public static void deleteVuelo(VuelosModel model) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EliminadorDeVuelo(model).setVisible(true);
            }
        });
    }

    
    public static void updateVuelo(VuelosModel model) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UpdateVuelo(model).setVisible(true);
            }
        });
    }

    
    public static void mensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }

 
    public void updateTable(VuelosModel model) {
        vistaAreolinea.updateTabla(model);
    }

    
    public void getTableRow(VuelosModel model) {
        vistaAreolinea.getTableRow(model);
    }


    private void startAutoSaveThread() {
        Thread hiloGuardado = new Thread(() -> {
            while (running) {
                try {
                    guardarVuelosEnCSV();
                    Thread.sleep(60000); 
                } catch (InterruptedException e) {
                    System.out.println("hilo interrumpido");
                    break;
                }
            }
        });
        hiloGuardado.setDaemon(true);
        hiloGuardado.start();
    }

    private void guardarVuelosEnCSV() {
        List<VuelosModel> listaVuelos = VuelosController.getAllVuelos();

        try (FileWriter writer = new FileWriter(CSV_FILE)) {
            writer.write("Nombre,Origen,Destino,FechaLlegada,HoraLlegada,CantidadPasajeros\n");

            for (VuelosModel vuelo : listaVuelos) {
                writer.write(
                    vuelo.getNombre() + "," +
                    vuelo.getOrigen() + "," +
                    vuelo.getDestino() + "," +
                    vuelo.getFechaLlegada() + "," +
                    vuelo.getHoraLlegada() + "," +
                    vuelo.getCantidadPasajeros() + "\n"
                );
            }

            System.out.println("Vuelos guardados" + CSV_FILE);
        } catch (IOException e) {
            System.err.println("Error al guardar vuelo: " + e.getMessage());
        }
    }

 
}
