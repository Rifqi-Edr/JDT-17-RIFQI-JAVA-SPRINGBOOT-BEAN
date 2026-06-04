package com.indivaragroup.jdt17.spring.dasar.exam.model;

public class Gudang {
    String namaGudang;
    int stockBarang;

    public Gudang(String namaGudang, int stockBarang) {
        this.namaGudang = namaGudang;
        this.stockBarang = stockBarang;
    }

    public String getNamaGudang() {
        return namaGudang;
    }

    public int getStockBarang() {
        return stockBarang;
    }

    public void kurangiStock(int jumlah) {
        this.stockBarang -= jumlah;
    }
}
