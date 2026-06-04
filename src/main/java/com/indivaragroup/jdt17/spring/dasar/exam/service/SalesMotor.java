package com.indivaragroup.jdt17.spring.dasar.exam.service;

public class SalesMotor implements Sales {
    String nama;
    String wilayah;

    public SalesMotor(String nama, String wilayah) {
        this.nama = nama;
        this.wilayah = wilayah;
    }

    @Override
    public String getNama() {
        return this.nama;
    }

    @Override
    public String getWilayah() {
        return this.wilayah;
    }

    @Override
    public String getTipeKendaraan() {
        return "Motor";
    }
}
