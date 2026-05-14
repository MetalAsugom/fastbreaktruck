package edu.teamrocket.types;

import edu.teamrocket.behaviour.Item;
import edu.teamrocket.behaviour.Packing;
import edu.teamrocket.domain.Tubo;

public abstract class Bebida implements Item{

    @Override
    public Packing empaquetado() {
        return new Tubo();
    }

    @Override
    public String toString() {
        return """
                Item: %s, Empaquetado: %s, Precio: %f
                """.formatted(this.nombre(), this.empaquetado().envoltorio(), this.pvp());
    }

    
}
