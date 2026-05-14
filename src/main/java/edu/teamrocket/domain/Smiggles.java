package edu.teamrocket.domain;

import edu.teamrocket.types.Cereales;

public class Smiggles extends Cereales{
    private final String NOMBRE = "Smiggles";
    private final Float PVP = 30f;

    @Override
    public String nombre() {
        return this.NOMBRE;
    }

    @Override
    public Float pvp() {
    return this.PVP;
    } 
}  
