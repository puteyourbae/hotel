package Modul_3;

public class Pesanan {

    private Menu itemMenu;
    private int jumlah;


    public Pesanan(Menu itemMenu, int jumlah) {
        this.itemMenu = itemMenu;
        this.jumlah = jumlah;
    }

    public Menu getItemMenu() {
        return itemMenu;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double hitungSubtotal() {
        double subtotal = this.itemMenu.getHarga() * this.jumlah;
        return subtotal;

    }
}