package com.indivaragroup.jdt17.spring.dasar.exam;

import com.indivaragroup.jdt17.spring.dasar.exam.model.Gudang;
import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;

import java.util.Arrays;
import java.util.List;

public class DistribusiService {
    public Gudang gudang;
    public List<Sales> allSales;

    public DistribusiService(Gudang gudang, Sales motor1, Sales motor2, Sales motor3, Sales mobil1, Sales mobil2) {
        this.gudang = gudang;
        this.allSales = Arrays.asList(motor1, motor2, motor3, mobil1, mobil2);
    }

    public void distribusiBarang() {
        for (Sales sales : allSales) {
            gudang.kurangiStock(50);
            System.out.printf("[DISTRIBUSI] Sales: %s | Wilayah: %s | Kendaraan: %s | Gudang: %s (stok: %d)%n",
                    sales.getNama(),
                    sales.getWilayah(),
                    sales.getTipeKendaraan(),
                    gudang.getNamaGudang(),
                    gudang.getStockBarang()
            );

            System.out.println();
            System.out.printf("[SISA STOK] %s: %d unit%n", gudang.getNamaGudang(), gudang.getStockBarang());
        }
    }
}
