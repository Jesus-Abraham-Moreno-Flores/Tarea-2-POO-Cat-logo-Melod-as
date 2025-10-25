package org.example.coleccionmusica;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Catalogo {
    private ArrayList<Melodia> misMelodias;

    public Catalogo(){
        misMelodias = new ArrayList<>();
    }

    public boolean agregarMelodias(Melodia melodia){
        boolean existe = misMelodias.stream()
                .anyMatch(m -> m.getCantante().equalsIgnoreCase(melodia.getCantante())
                        && m.getAñoDeGrabacion() == melodia.getAñoDeGrabacion());

        if (existe) {
            return false;
        }
        misMelodias.add(melodia);
        return true;
    }


    public String getListaMelodias(){
        String melodias = "";
        for(Melodia melodia : misMelodias){
            melodias += melodia + "\n";
        }
        return melodias;
    }

    public double getPrecioMelodias(){
        double precio = 0;
        for(Melodia melodia : misMelodias){
            precio += melodia.getPrecio();
        }
        return precio;
    }

    public double precioMelodias(){
        double precio = misMelodias.stream().mapToDouble(Melodia ::getPrecio).sum();
        return precio;
    }

    public List<String> getCantantesMelodias(){
        return misMelodias.stream().map(Melodia::getCantante).distinct().collect(Collectors.toList());
    }

    public List<String> getGenerosMelodias(){
        return misMelodias.stream().map(Melodia::getGenero).distinct().collect(Collectors.toList());
    }

    public List<String> getNombreMelodias(){
        return misMelodias.stream().map(Melodia::getNombre).collect(Collectors.toList());
    }

    public ArrayList<Melodia> getMisMelodias() {
        return misMelodias;
    }


    public boolean eliminarMelodia(String nombre) {
        return misMelodias.removeIf(m -> m.getNombre().equals(nombre));
    }

    public Melodia getMelodia(int index) {
        if (index >= 0 && index < misMelodias.size()) {
            return misMelodias.get(index);
        }
        return null;
    }


}
