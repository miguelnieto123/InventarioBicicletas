package model;


public class Bicicletas {
    private int id;
    private String marca;
    private String modelo;
    private String color;
    private double precio;
    private String estado; 
    private int cantidad;  

    public Bicicletas() {}

    public Bicicletas(int id, String marca, String modelo, String color, double precio, String estado, int cantidad) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.precio = precio;
        this.estado = estado;
        this.cantidad = cantidad;
    }

    public Bicicletas(String marca, String modelo, String color, double precio, String estado, int cantidad) {
        this(0, marca, modelo, color, precio, estado, cantidad);
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    @Override
    public String toString() {
        return String.format(
            "ID: %d | %s %s | Color: %s | Precio: %.2f | Estado: %s | Stock: %d",
            id, marca, modelo, color, precio, estado, cantidad
        );
    }
}
