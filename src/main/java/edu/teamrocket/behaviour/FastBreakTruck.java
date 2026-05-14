package edu.teamrocket.behaviour;

import edu.teamrocket.domain.Desayuno;
import edu.teamrocket.domain.Eyeholes;
import edu.teamrocket.domain.FleebJuice;
import edu.teamrocket.domain.Smiggles;
import edu.teamrocket.domain.TurbulentJuice;

public class FastBreakTruck {

    public FastBreakTruck() {
    } 

    public static Desayuno prepararEyeHoles() {
        Desayuno desayuno = new Desayuno();
        desayuno.addItem(new Eyeholes());
        desayuno.addItem(new TurbulentJuice());
        return desayuno;
    }

    public static Desayuno prepararSmiggles() {
        Desayuno desayuno = new Desayuno();
        desayuno.addItem(new Smiggles());
        desayuno.addItem(new FleebJuice());
        return desayuno;
    }
}
