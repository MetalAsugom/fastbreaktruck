package edu.teamrocket.domain;

import edu.teamrocket.behaviour.Packing;

public class Tubo implements Packing{
    @Override
    String envoltorio() {
        return 'Tubo'
    }
}
