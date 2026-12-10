package org.example.model;

public abstract class Prenda {

    // atributos principales
    private final String codigo;
    private String nombre;
    private String talla;
    private double Precio;
    private String tipoTela;
    private int cantidadStock;
    private String institucion;

    // solo admite
    public static final String[] TALLAS = {
            "S", "M", "L", "XL", "2XL"
    };

    public static final String[] TIPOS_TELA = {
            "Algodon", "Jersey", "Franela", "Pique",
            "Casimir", "Polar", "Lycra", "Dryfit"
    };

    public static final String[] INSTITUCIONES = {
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


    // validaciones
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre de la prenda no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    public void setTalla(String talla) {
        if (!esOpcionValida(talla, TALLAS)) {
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
        if (!esOpcionValida(tipoTela, TIPOS_TELA)) {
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
        return "Prenda{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", talla='" + talla + '\'' +
                ", Precio=" + Precio +
                ", tipoTela='" + tipoTela + '\'' +
                ", cantidadStock=" + cantidadStock +
                ", institucion='" + institucion + '\'' +
                '}';
    }
}
