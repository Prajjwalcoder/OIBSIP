package com.reservation;

import java.util.HashMap;

public class TrainData {

    private static final HashMap<String, String> trains = new HashMap<>();

    static {

        trains.put("12345", "Rajdhani Express");
        trains.put("12001", "Shatabdi Express");
        trains.put("12627", "Karnataka Express");
        trains.put("12951", "Mumbai Rajdhani");
        trains.put("12295", "Sanghamitra Express");

    }

    public static String getTrainName(String trainNumber) {

        return trains.get(trainNumber);

    }
}