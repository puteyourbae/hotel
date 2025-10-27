package Modul_3;

import java.util.ArrayList;
import java.util.List;

public class Restoran {
    // Atribut
    private String namaRestoran;
    private List<Menu> daftarMenu;    // List dari objek Menu
    private List<Pesanan> notaPesanan; // List dari objek Pesanan
    private double pajakPersen;

    /**
     * Method Konstruktor
     */
    public Restoran(String namaRestoran, double pajakPersen) {
        // Gunakan Autocomplete di IDE Anda (misalnya: 'this.namaRestoran...')
        this.namaRestoran = namaRestoran;
        this.pajakPersen = pajakPersen;
        this.daftarMenu = new ArrayList<>();
        this.notaPesanan = new ArrayList<>();
    }

    // Method untuk menambah menu
    public void tambahMenu(Menu menuBaru) {
        this.daftarMenu.add(menuBaru);
    }

    // Method untuk menampilkan menu
    public void tampilkanMenuLengkap() {
        System.out.println("\n===== Menu " + this.namaRestoran + " =====");
        for (int i = 0; i < daftarMenu.size(); i++) {
            // Gunakan Autocomplete di IDE Anda (misalnya: 'System.out.println( (i+1) + ...')
            System.out.println((i + 1) + ". " + daftarMenu.get(i).tampilkanMenu());
        }
        System.out.println("=============================");
    }

    // Method untuk menambah pesanan
    public void tambahPesanan(int nomorMenu, int jumlah) {
        if (nomorMenu > 0 && nomorMenu <= daftarMenu.size()) {
            Menu menuTerpilih = daftarMenu.get(nomorMenu - 1);
            Pesanan pesananBaru = new Pesanan(menuTerpilih, jumlah);
            this.notaPesanan.add(pesananBaru);
            System.out.println("✅ " + jumlah + "x " + menuTerpilih.getNama() + " ditambahkan ke nota.");
        } else {
            System.out.println("❌ Nomor menu tidak valid.");
        }
    }

    // Method untuk menghitung total akhir dan mengembalikan hasilnya dalam array/list (atau objek jika lebih kompleks)
    public double[] hitungTotalAkhir() {
        double totalSebelumPajak = 0;
        for (Pesanan p : this.notaPesanan) {
            totalSebelumPajak += p.hitungSubtotal();
        }
        double pajak = totalSebelumPajak * (this.pajakPersen / 100);
        double totalAkhir = totalSebelumPajak + pajak;

        return new double[]{totalSebelumPajak, pajak, totalAkhir};
        // ------------------------------------------------
    }

    // Method untuk mencetak nota
    public void cetakNota() {
        if (this.notaPesanan.isEmpty()) {
            System.out.println("\nNota kosong. Silakan buat pesanan.");
            return;
        }

        double[] totalData = hitungTotalAkhir();
        double totalSebelumPajak = totalData[0];
        double pajak = totalData[1];
        double totalAkhir = totalData[2];

        // Gunakan Autocomplete ('sout' atau 'sysout') untuk mempermudah mencetak
        System.out.println("\n\n" + "=".repeat(40));
        System.out.println("      NOTA PEMESANAN " + this.namaRestoran.toUpperCase());
        System.out.println("=".repeat(40));
        System.out.printf("%-20s %5s %10s %10s\n", "Item", "Jml", "Hrg Satuan", "Subtotal");
        System.out.println("-".repeat(40));

        for (Pesanan pesanan : this.notaPesanan) {
            double subtotal = pesanan.hitungSubtotal();
            System.out.printf("%-20s %5d %10s %10s\n",
                    pesanan.getItemMenu().getNama(),
                    pesanan.getJumlah(),
                    String.format("%,.0f", pesanan.getItemMenu().getHarga()),
                    String.format("%,.0f", subtotal));
        }

        System.out.println("-".repeat(40));
        System.out.printf("%-30s Rp %10s\n", "Total Sebelum Pajak", String.format("%,.0f", totalSebelumPajak));
        System.out.printf("Pajak (%.0f%%) %-21s Rp %10s\n", this.pajakPersen, "", String.format("%,.0f", pajak));
        System.out.println("=".repeat(40));
        System.out.printf("%-30s Rp %10s\n", "TOTAL AKHIR", String.format("%,.0f", totalAkhir));
        System.out.println("=".repeat(40));
    }
}
