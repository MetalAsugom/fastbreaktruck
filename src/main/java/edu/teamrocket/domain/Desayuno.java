package edu.teamrocket.domain;

import java.util.ArrayList;
import java.util.List;

import edu.teamrocket.behaviour.Item;

public class Desayuno {

    private Float total = 0f;
    private List<Item> desayuno = new ArrayList();

    public List<Item> getItem() {
        return this.desayuno;
    }

    public void addItem(Item item) {
        desayuno.add(item);
    }

    public void mostrarItems() {
        getItem().forEach(System.out::println);
    }

    private Float coste() {
        getItem().forEach(item -> total += item.pvp());
        return this.total;
    }

    public Float getCoste() {
        return coste();
    }
}
