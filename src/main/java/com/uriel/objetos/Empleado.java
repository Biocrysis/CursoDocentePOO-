package com.uriel.objetos;

import java.util.ArrayList;

public class Empleado extends Persona{
    private double salarioBase;
    private double bonoTotal;
    private double descuentoTotal;
    private ArrayList<String> historialDias; // Historial diario
    private double sueldoTotalNeto;
    private int horasTrabajadas;
    private Boolean llegoTarde;
    private String tipo;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Empleado() {
    }

    public Empleado(double salarioBase, ArrayList<String> historialDias, double sueldoTotalNeto) {
        this.salarioBase = salarioBase;
        this.historialDias = historialDias;
        this.sueldoTotalNeto = sueldoTotalNeto;
    }

    public Empleado(double salarioBase, double descuentoTotal, double bonoTotal, ArrayList<String> historialDias, double sueldoTotalNeto) {
        this.salarioBase = salarioBase;
        this.descuentoTotal = descuentoTotal;
        this.bonoTotal = bonoTotal;
        this.historialDias = historialDias;
        this.sueldoTotalNeto = sueldoTotalNeto;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salario) {
        this.salarioBase = salario;
    }

    public double getBonoTotal() {
        return bonoTotal;
    }

    public void setBonoTotal(double bonoTotal) {
        this.bonoTotal = bonoTotal;
    }

    public double getDescuentoTotal() {
        return descuentoTotal;
    }

    public void setDescuentoTotal(double descuentoTotal) {
        this.descuentoTotal = descuentoTotal;
    }

    public ArrayList<String> getHistorialDias() {
        return historialDias;
    }

    public void setHistorialDias(ArrayList<String> historialDias) {
        this.historialDias = historialDias;
    }

    public double getSueldoTotalNeto() {
        return sueldoTotalNeto;
    }

    public void setSueldoTotalNeto(double sueldoTotalNeto) {
        this.sueldoTotalNeto = sueldoTotalNeto;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public Boolean getLlegoTarde() {
        return llegoTarde;
    }
    public void setLlegoTarde(Boolean llegoTarde) {
        this.llegoTarde = llegoTarde;
    }

    //    // Registrar un día de trabajo
//    public void registrarDia(int horasTrabajadas, boolean llegoTarde, double montoBono, double montoDescuento) {
//        historialDias = historialDias == null ? new ArrayList<>() : historialDias;
//        if (horasTrabajadas > 8) {
//            this.bonoTotal += montoBono;
//        }
//        if (llegoTarde) {
//            this.descuentoTotal += montoDescuento;
//        }
//
//        // Guardar registro en el historial
//        this.historialDias.add("Horas: " + horasTrabajadas +
//                ", Llegó tarde: " + llegoTarde +
//                ", Bono acumulado: " +this.bonoTotal +
//                ", Descuento acumulado: " + this.descuentoTotal);
//        this.sueldoTotalNeto  = this.calcularSueldoNeto();
//    }

    public void registrarDia(int horasTrabajadas, boolean llegoTarde, double montoBono, double montoDescuento) {
        if (historialDias == null) {
            historialDias = new ArrayList<>();
        }

        this.horasTrabajadas = horasTrabajadas;
        this.llegoTarde = llegoTarde;

        if (horasTrabajadas > 8) {
            this.bonoTotal += montoBono;
        }
        if (llegoTarde) {
            this.descuentoTotal += montoDescuento;
        }

        historialDias.add("Horas: " + horasTrabajadas +
                ", Llegó tarde: " + llegoTarde +
                ", Bono acumulado: " + bonoTotal +
                ", Descuento acumulado: " + descuentoTotal);

        this.sueldoTotalNeto = calcularSueldoNeto();
    }
public double calcularSueldoNeto() {
        return salarioBase + bonoTotal - descuentoTotal;
}
    /*// Mostrar información y historial
    public void mostrarInformacion() {
        System.out.println("\nEmpleado: " + nombre);
        System.out.println("Salario base: " + salarioBase);
        System.out.println("Bonos acumulados: " + bonoTotal);
        System.out.println("Descuentos acumulados: " + descuentoTotal);
        System.out.println("Sueldo neto: " + calcularSueldoNeto());
        System.out.println("Historial de días:");
        for (String dia : historialDias) {
            System.out.println(dia);
        }
        System.out.println("-------------------------");
    }*/

    @Override
    public String toString() {
        return "Empleado{" +
                ", salarioBase=" + salarioBase +
                ", bonoTotal=" + bonoTotal +
                ", descuentoTotal=" + descuentoTotal +
//                ", historialDias=" + historialDias +
                ", sueldoTotalNeto=" + sueldoTotalNeto +
                ", horasTrabajadas=" + horasTrabajadas +
                ", llegoTarde=" + llegoTarde +
                '}';
    }
}
