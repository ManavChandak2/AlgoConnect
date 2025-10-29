package com.algoconnect.backend.dto;

public class RunRequest {
    private String algorithmName;
    private int[] input; // example simple representation

    public RunRequest() {
    }

    public String getAlgorithmName() {
        return algorithmName;
    }

    public void setAlgorithmName(String algorithmName) {
        this.algorithmName = algorithmName;
    }

    public int[] getInput() {
        return input;
    }

    public void setInput(int[] input) {
        this.input = input;
    }
}
