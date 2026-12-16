package org.example.model;

public class Cliente {

    // generacion de codigos automatico
    private static int contador = 1;


    // atributos
    private String codigo;
    private String nombre;
    private String tipoCliente;
    private String direccion;
    private String telefono;

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Cliente.contador = contador;
    }

    public Cliente(String nombre, String tipoCliente,
                   String direccion, String telefono) {

        this.codigo = generarCodigo();
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.direccion = direccion;
        this.telefono = telefono;
    }



    // generar codigo automaticalemte
    private String generarCodigo() {
        return "CLI-" + contador++;
    }

    @Override
    public String toString() {
        return nombre;
    }
}