/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package keranjangkantin;

/**
 *
 * @author ASUS
 */
public class ItemBelanja {
     // Atribut barang
    private String namaItem;
    private double harga;
    private int qty;

    // Konstruktor
    public ItemBelanja(String namaItem, double harga, int qty) {
        this.namaItem = namaItem;
        this.harga = harga;
        this.qty = qty;
    }

    // Method untuk menghitung subtotal
    public double getSubtotal() {
        return harga * qty;
    }

    // Method getter
    public String getNamaItem() {
        return namaItem;
    }

    public double getHarga() {
        return harga;
    }

    public int getQty() {
        return qty;
    }
}

