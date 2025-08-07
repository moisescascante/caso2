package casoestudiojava2;


import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author moisescascante
 */
public class Hotel {

    private AbstractStringBuilder[][] habitaciones;

    public String visualizarHabitaciones() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Estado actual del Hotel SC-202 G1 CasyCon Deluxe---\n");
        int PISOS = 5;
        for (int i = 0; i < PISOS; i++) {
            sb.append("Piso ").append(i + 1).append(":\n");
            int HABITACIONES_POR_PISO = 5;
            for (int j = 0; j < HABITACIONES_POR_PISO; j++) {
                sb.append("  ").append(this.habitaciones[i][j]).append("\n");
            }
        }
        return sb.toString();
    }

    public void modificarHabitacion(int numeroHabitacion, String nuevoEstado, String nuevoTipo, double nuevoPrecio) {
        int PISOS = 5;
        for (int i = 0; i < PISOS; i++) {
            int HABITACIONES_POR_PISO = 5;
            for (int j = 0; j < HABITACIONES_POR_PISO; j++) {
                if (this.habitaciones[i][j].getNumero() == numeroHabitacion) {
                    this.habitaciones[i][j].setEstado(nuevoEstado);
                    this.habitaciones[i][j].setTipo(nuevoTipo);
                    this.habitaciones[i][j].setPrecio(nuevoPrecio);
                    JOptionPane.showMessageDialog(null, "Habitación " + numeroHabitacion + " modificada exitosamente.", "Modificación Exitosa", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Habitación " + numeroHabitacion + " no encontrada.", "Error", JOptionPane.ERROR_MESSAGE);
    }

    public String generarResumen(AbstractStringBuilder habitaciones, AbstractStringBuilder habitacion) {
        int libres = 0;
        int ocupadas = 0;
        int sucias = 0;
        double gananciaActual = 0.0;
        int HABITACIONES_POR_PISO = 0;
        int PISOS = 0;
        int totalHabitaciones = PISOS * HABITACIONES_POR_PISO;

        for (int i = 0; i < PISOS; i++) {
            for (int j = 0; j < HABITACIONES_POR_PISO; j++) {
                Habitaciones habitaciones = null;
                habitacion = this.habitaciones[i][j];
                String estado = habitacion.getEstado();
                switch (estado) {
                    case "Libre" -> libres++;
                    case "Ocupada" -> {
                        ocupadas++;
                        gananciaActual += habitaciones.getPrecio();
                    }
                    case "Sucia" -> sucias++;
                    default -> {
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("--- Resumen del Estado del Hotel SC-202 G1 CasyCon Deluxe---\n");
        sb.append("Total de habitaciones: ").append(totalHabitaciones).append("\n");
        sb.append(String.format("Habitaciones libres: %d (%.2f%%)\n", libres, (double) libres / totalHabitaciones * 100));
        sb.append(String.format("Habitaciones ocupadas: %d (%.2f%%)\n", ocupadas, (double) ocupadas / totalHabitaciones * 100));
        sb.append(String.format("Habitaciones sucias: %d (%.2f%%)\n", sucias, (double) sucias / totalHabitaciones * 100));
        sb.append(String.format("Ganancia actual del hotel: %.2f$\n", gananciaActual));
        return sb.toString();
    }

    private static class AbstractStringBuilder {

        public AbstractStringBuilder() {
        }

        private int getNumero() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private void setEstado(String nuevoEstado) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private void setTipo(String nuevoTipo) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private void setPrecio(double nuevoPrecio) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private String getEstado() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }

    private static class Habitacion {

        public Habitacion() {
        }

        private String getEstado() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}

