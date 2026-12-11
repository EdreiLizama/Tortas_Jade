package com.torteria;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Inventario {
    private final Map<Integer, Torta> catalogo;

    public Inventario() {
        this.catalogo = new LinkedHashMap<>();
        cargarCatalogoInicial();
    }

    private void cargarCatalogoInicial() {
        agregarTorta(new Torta(1, "Torta de Cochinita Pibil", 45.00, true));
        agregarTorta(new Torta(2, "Torta de Lechón al Horno", 50.00, true));
        agregarTorta(new Torta(3, "Torta Cubana Especial", 65.00, true));
        agregarTorta(new Torta(4, "Torta de Milanesa de Pollo", 48.00, true));
        agregarTorta(new Torta(5, "Torta de Jamón y Queso", 35.00, true));
    }

    public void agregarTorta(Torta torta) {
        catalogo.put(torta.getId(), torta);
    }

    public Collection<Torta> obtenerTodas() {
        return catalogo.values();
    }

    public Torta buscarPorId(int id) {
        return catalogo.get(id);
    }
}
