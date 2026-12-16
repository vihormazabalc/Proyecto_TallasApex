package org.example.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Prenda {

    // atributos principales
    private String codigo;
    private String nombre;
    private String talla;
    private double Precio;
    private String tipoTela;
    private int cantidadStock;
    private String institucion;
    private String estado = "Registrada";

    private Cliente cliente;

    private List<TallaDetalles> tallaDetalles = new ArrayList<>();

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void agregarDetalleTalla(TallaDetalles detalle) {
        tallaDetalles.add(detalle);
    }

    public List<TallaDetalles> getDetallesTalla() {
        return tallaDetalles;
    }

    // solo admite
    public static String[] tallas = {
            "S", "M", "L", "XL", "2XL"
    };

    public static String[] tipos_tela = {
            "Algodon", "Jersey", "Franela", "Pique",
            "Casimir", "Polar", "Lycra", "Dryfit"
    };

    public static String[] instituciones = {
            "Independiente", "Colegio", "Instituto",
            "Jardin", "Universidad", "Empresa", "Otro"
    };


    public Prenda(String nombre, String talla,
                  double Precio, String tipoTela,
                  int cantidadStock, String institucion) {

        this.codigo = generarCodigo();
        setNombre(nombre);
        setTalla(talla);
        setPrecio(Precio);
        setTipoTela(tipoTela);
        setCantidadStock(cantidadStock);
        setInstitucion(institucion);
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTalla() {
        return talla;
    }

    public double getPrecio() {
        return Precio;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public String getInstitucion() {
        return institucion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


    // validaciones
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre de la prenda no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public void setTalla(String talla) {
        if (!esOpcionValida(talla, tallas)) {
            throw new IllegalArgumentException("Talla no valida.");
        }
        this.talla = talla;
    }

    public void setPrecio(double Precio) {
        if (Precio <= 0) {
            throw new IllegalArgumentException(
                    "El precio debe ser mayor a $0.");
        }
        this.Precio = Precio;
    }

    public void setTipoTela(String tipoTela) {
        if (!esOpcionValida(tipoTela, tipos_tela)) {
            throw new IllegalArgumentException("Tipo de tela no valida.");
        }
        this.tipoTela = tipoTela;
    }

    public void setCantidadStock(int cantidadStock) {
        if (cantidadStock < 0) {
            throw new IllegalArgumentException(
                    "El stock no puede ser menor a 0.");
        }
        this.cantidadStock = cantidadStock;
    }

    public void setInstitucion(String institucion) {
        if (institucion == null || institucion.trim().isEmpty()) {
            this.institucion = "Independiente";
        } else {
            this.institucion = institucion;
        }
    }


    // generacion automatica de los codigos para las prendas
    private static int contador = 1;

    private String generarCodigo() {
        return "PRE-" + contador++;
    }


    // validacion de opciones
    private boolean esOpcionValida(String valor, String[] opciones) {
        if (valor == null) {
            return false;
        }

        for (String opcion : opciones) {
            if (opcion.equalsIgnoreCase(valor.trim())) {
                return true;
            }
        }

        return false;
    }


    // metodo para mostrar informacion
    @Override
    public String toString() {
        return codigo + " - " + nombre + " - " + talla + " - " + Precio
                + " - " + tipoTela + " - " + cantidadStock + " - " + institucion;
    }


    public void actualizarEstadoPorStock(int stockTotal) {
        if (!"Descontinuada".equals(estado) && stockTotal > 0) {
            estado = "Activa";
        }
    }
}