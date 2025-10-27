package Modul_3;

public class Menu {
    // Atribut (Fields)
    private String nama;
    private double harga; // Menggunakan double untuk harga

    public Menu(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String tampilkanMenu() {
        return this.nama + " (Rp " + String.format("%,.0f", this.harga) + ")";
    }
}
