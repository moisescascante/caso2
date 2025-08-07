/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casoestudiojava2;

/**
 *
 * @author moisescascante
 */
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Hotel miHotel = new Hotel();
        String opcionStr;
        int opcion;

        do {
            opcionStr = JOptionPane.showInputDialog(null, """
                                                          --- Sistema de Gesti\u00f3n de Reservas de Hotel SC-202 G1 CasyCon Deluxe ---
                                                          1. Visualizar estado de habitaciones
                                                          2. Modificar informacion de una habitacion
                                                          3. Ver resumen del estado del hotel
                                                          4. Salir
                                                          Seleccione una opcion:""", "Menú Principal", JOptionPane.PLAIN_MESSAGE);

            if (opcionStr == null) {
                opcion = 4; 
            } else {
                try {
                    opcion = Integer.parseInt(opcionStr);
                } catch (NumberFormatException e) {
                    opcion = -1; 
                }
            }

            switch (opcion) {
                case 1 -> {
                    String habitacionesStr = miHotel.visualizarHabitaciones();
                    JOptionPane.showMessageDialog(null, habitacionesStr, "Estado de Habitaciones", JOptionPane.INFORMATION_MESSAGE);
                }
                case 2 -> {
                    String numStr = JOptionPane.showInputDialog("Ingrese el número de la habitación a modificar:");
                    if (numStr != null) {
                        try {
                            int num = Integer.parseInt(numStr);
                            String nuevoEstado = JOptionPane.showInputDialog("Ingrese el nuevo estado (Libre, Ocupada, Sucia):");
                            String nuevoTipo = JOptionPane.showInputDialog("Ingrese el nuevo tipo (Sencilla, Doble):");
                            String nuevoPrecioStr = JOptionPane.showInputDialog("Ingrese el nuevo precio:");
                            if (nuevoPrecioStr != null && nuevoEstado != null && nuevoTipo != null) {
                                double nuevoPrecio = Double.parseDouble(nuevoPrecioStr);
                                miHotel.modificarHabitacion(num, nuevoEstado, nuevoTipo, nuevoPrecio);
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
                case 3 -> {
                    String resumenStr = miHotel.generarResumen();
                    JOptionPane.showMessageDialog(null, resumenStr, "Resumen del Hotel SC-202 G1 CasyCon Deluxe", JOptionPane.INFORMATION_MESSAGE);
                }
                case 4 -> JOptionPane.showMessageDialog(null, "Saliendo del sistema. ¡Gracias por escoger el Hotel SC-202 G1 " ,"CasyCon Deluxe", JOptionPane.INFORMATION_MESSAGE);
                default -> JOptionPane.showMessageDialog(null, "Opción no válida. Por favor, intente de nuevo.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } while (opcion != 4);
    }

    private static class Hotel {

        public Hotel() {
        }

        private String visualizarHabitaciones() {
            throw new UnsupportedOperationException("Not supported yet."); 
        }

        private void modificarHabitacion(int num, String nuevoEstado, String nuevoTipo, double nuevoPrecio) {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        private String generarResumen() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
}