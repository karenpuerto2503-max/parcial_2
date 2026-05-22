public class NodoAnimal {

    // Atributos
    private int codigoChapeta;
    private String raza;
    private double pesoKg;
    private int edadMeses;

    // Referencias a hijos
    private NodoAnimal izquierdo;
    private NodoAnimal derecho;

    // Constructor
    public NodoAnimal(int codigoChapeta, String raza, double pesoKg, int edadMeses) {
        this.codigoChapeta = codigoChapeta;
        this.raza = raza;
        this.pesoKg = pesoKg;
        this.edadMeses = edadMeses;
        this.izquierdo = null;
        this.derecho = null;
    }

    // Getters y Setters

    public int getCodigoChapeta() {
        return codigoChapeta;
    }

    public void setCodigoChapeta(int codigoChapeta) {
        this.codigoChapeta = codigoChapeta;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public int getEdadMeses() {
        return edadMeses;
    }

    public void setEdadMeses(int edadMeses) {
        this.edadMeses = edadMeses;
    }

    public NodoAnimal getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoAnimal izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoAnimal getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoAnimal derecho) {
        this.derecho = derecho;
    }
}