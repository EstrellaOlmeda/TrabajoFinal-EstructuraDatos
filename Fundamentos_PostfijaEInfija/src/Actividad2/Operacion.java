package Actividad2;

public class Operacion {

    // Atributos
    private int id;
    private String tipo;
    private double monto;
    private String estado;

    // Constructor
    public Operacion(int id, String tipo, double monto, String estado) {

        this.id = id;
        this.tipo = tipo;
        this.monto = monto;
        this.estado = estado;

    }

    // Obtener identificador
    public int getId() {
        return id;
    }

    // Obtener tipo de operacion
    public String getTipo() {

        return tipo;
    }

    // Obtener monto
    public double getMonto() {

        return monto;
    }

    // Obtener estado
    public String getEstado() {


        return estado;
    }

    // Modificar estado
    public void setEstado(String estado) {

       this.estado = estado;

    }

    // Mostrar informacion de la operacion
    @Override
    public String toString() {

        return "ID: " + id
                + " | Tipo: " + tipo
                + " | Monto: $" + monto
                + " | Estado: " + estado;

    }
}
