package model;

import java.time.LocalDate;

public class Precipitacao {

    private LocalDate data;
    private double precipitacao;

    public Precipitacao(LocalDate data, double precipitacao) {
        this.data = data;
        this.precipitacao = precipitacao;
    }

    public LocalDate getData() {
        return data;
    }

    public double getPrecipitacao() {
        return precipitacao;
    }

    @Override
    public String toString() {
        return "Data: " + data +
                " | Precipitação: " + precipitacao + " mm";
    }
}
