package edu.teamrocket.domain;

import edu.teamrocket.behaviour.Packing;

public class Tubo implements Packing{
    @Override
    public String envoltorio() {
        return "Tubo";
    }
}
