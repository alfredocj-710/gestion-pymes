package com.techsolutions.gestionpymes.catalogo;

import java.util.List;
import java.util.NoSuchElementException;

// Colección
public class CatalogoProductos {
    private List<ProductoCatalogo> productos;

    public CatalogoProductos(List<ProductoCatalogo> productos) {
        this.productos = productos;
    }

    public IteradorCatalogo crearIterador(String filtro) {
        return new CatalogoIteradorFiltrado(filtro);
    }

    // Iterator Concreto (Clase interna para no exonerar la lista)
    private class CatalogoIteradorFiltrado implements IteradorCatalogo {
        private int posicion = 0;
        private String filtro;

        public CatalogoIteradorFiltrado(String filtro) {
            this.filtro = filtro != null ? filtro.toLowerCase() : "";
        }

        public boolean hasNext() {
            while (posicion < productos.size()) {
                if (productos.get(posicion).getNombre().toLowerCase().contains(filtro)) {
                    return true;
                }
                posicion++;
            }
            return false;
        }

        public ProductoCatalogo next() {
            if (hasNext()) {
                return productos.get(posicion++);
            }
            throw new NoSuchElementException();
        }
    }
}