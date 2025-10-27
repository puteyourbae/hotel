package Modul_3;

public class AplikasiNota {
    public static void main(String[] args) {
        // 1. Inisialisasi Restoran dan Menu
        Restoran restoku = new Restoran("Warung Pintar", 10.0);

        // Tambahkan Menu (Gunakan Autocomplete 'restoku.tambahMenu(new Menu(...))')
        restoku.tambahMenu(new Menu("Nasi Goreng Spesial", 25000));
        restoku.tambahMenu(new Menu("Ayam Bakar Sambal Matah", 35000));
        restoku.tambahMenu(new Menu("Es Teh Manis", 5000));
        restoku.tambahMenu(new Menu("Jus Jeruk", 12000));

        // 2. Tampilkan Menu
        restoku.tampilkanMenuLengkap();

        // 3. Proses Pemesanan
        System.out.println("\n--- Proses Pemesanan ---");
        // Pesan Nasi Goreng Spesial (No. 1) sebanyak 2 porsi
        restoku.tambahPesanan(1, 2);
        // Pesan Es Teh Manis (No. 3) sebanyak 4 gelas
        restoku.tambahPesanan(3, 4);
        // Pesan Ayam Bakar (No. 2) sebanyak 1 porsi
        restoku.tambahPesanan(2, 1);

        // 4. Cetak Nota
        restoku.cetakNota();
    }
}