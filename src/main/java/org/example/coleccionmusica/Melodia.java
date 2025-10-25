package org.example.coleccionmusica;

public class Melodia {
    private String nombre;
    private String compositor;
    private int anioDeGrabacion;
    private String genero;
    private String cantante;
    private float precio;
    private String formato;

    public Melodia(String nombre, String compositor, String genero, String cantante, int anioDeGrabacion, float precio, String formato) {
        this.nombre = nombre;
        this.compositor = compositor;
        this.genero = genero;
        this.cantante = cantante;
        this.precio = precio;
        this.formato = formato;
        this.anioDeGrabacion = anioDeGrabacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCompositor() {
        return compositor;
    }

    public int getAñoDeGrabacion(){
        return anioDeGrabacion;
    }

    public String getGenero() {
        return genero;
    }

    public String getCantante() {
        return cantante;
    }

    public float getPrecio() {
        return precio;
    }

    public String getFormato() {
        return formato;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCompositor(String compositor) {
        this.compositor = compositor;
    }

    public void setAñoDeGrabacion(int añoDeGrabacion) {
        this.anioDeGrabacion = añoDeGrabacion;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String toString(){
        return "Nombre: " + nombre + "\n" + "Compositor: " + compositor + "\n" + "Genero: " + genero +
                "\n" + "Cantante: " + cantante + "\n" + "Precio: " + precio + "\n" + "Año de grabación: "+ anioDeGrabacion +
                "\n" + "Formato: " + formato +"\n\n";
    }
}
