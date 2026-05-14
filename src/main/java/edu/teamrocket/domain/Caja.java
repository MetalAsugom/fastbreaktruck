package edu.teamrocket.domain;

import edu.teamrocket.behaviour.Packing;

public class Caja implements Packing{

    @Override
    String envoltorio() {
        return 'Caja'
    }
}
