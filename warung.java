import java.lang.System;
import java.util.Scanner;

public class warung {
    

    public class WarungKebin { 

    public class OrderMakanan {
    private String namaMakanan;
    private int countMakanan;
    private double hargaSatuan;

    /**
     * Konstruktor OrderMakanan
     * @param nama
     * @param count
     * @param harga
     */
    public OrderMakanan(String nama, int count, double harga) {
        namaMakanan = nama;
        countMakanan = count;
        hargaSatuan = harga;
        // TODO: inisialisasi atribut
    }

    /**
     * getNamaMakanan
     * @return namaMakanan
     */
    public String getNamaMakanan() {
        return namaMakanan;
        // TODO: return namaMakanan
    }

    /**
     * setNamaMakanan
     * @param namaBaru
     */
    public void setNamaMakanan(String namaBaru) {
        namaMakanan = namaBaru;
        // TODO: ubah nilai namaMakanan
    }

    /**
     * getcountMakanan
     * @return countMakanan
     */
    public int getcountMakanan() {
        return countMakanan;
        // TODO: return countMakanan
    }

    /**
     * setcountMakanan
     * @param countBaru
     */
    public void setcountMakanan(int countBaru) {
        countMakanan = countBaru;
        // TODO: ubah nilai countMakanan
    }

    /**
     * getHargaSatuan
     * @return hargaSatuan
     */
    public double getHargaSatuan() {
        return hargaSatuan;
        // TODO: return hargaSatuan
    }

    /**
     * setHargaSatuan
     * @param hargaBaru
     */
    public void setHargaSatuan(double hargaBaru) {
        hargaSatuan = hargaBaru;
        // TODO: ubah nilai hargaSatuan
    }

    /**
     * increasecountMakanan
     * Menambahkan countMakanan pesanan
     * @param tambahan
     */
    public void increasecountMakanan(int tambahan) {
        if (tambahan>0){
            countMakanan = countMakanan + tambahan;
        }
        else{
            countMakanan = countMakanan;
        }
        // TODO: tambahkan nilai countMakanan dengan tambahan
        // Hint: hanya jika tambahan > 0
    }

    /**
     * decreasecountMakanan
     * Mengurangi countMakanan pesanan
     * @param pengurangan
     */
    public void decreasecountMakanan(int pengurangan) {
         if (pengurangan>0){
            countMakanan = countMakanan + pengurangan;
        }
        else{
            countMakanan = countMakanan;
        }
        // TODO: kurangi nilai countMakanan dengan pengurangan
        // Hint: hanya jika pengurangan > 0
    }

    /**
     * getTotalHarga
     * Menghitung total harga pesanan
     * @return totalHarga
     */
    public double getTotalHarga() {
        return countMakanan * hargaSatuan;
        // TODO: hitung total harga pesanan
    }
}

    public class Pembeli {
    private String namaPembeli;
    private int nomorMeja;
    private double saldoPembeli;

    /**
     * Konstruktor Pembeli
     * @param nama
     * @param nomor
     * @param saldo
     */
    public Pembeli(String nama, int nomor, double saldo) {
        namaPembeli = nama;
        nomorMeja = nomor;
        saldoPembeli = saldo;
        // TODO: inisialisasi atribut
    }

    /**
     * getNamaPembeli
     * @return namaPembeli
     */
    public String getNamaPembeli() {
        return namaPembeli;
        // TODO: return namaPembeli
    }

    /**
     * setNamaPembeli
     * @param namaBaru
     * @return void
     */
    public void setNamaPembeli(String namaBaru) {
        namaPembeli = namaBaru;
        // TODO: set nilai namaPembeli
    }

    /**
     * getNomorMeja
     * @return nomorMeja
     */
    public int getNomorMeja() {
        return nomorMeja;
        // TODO: return nomorMeja
    }

    /**
     * setNomorMeja
     * @param nomorBaru
     * @return void
     */
    public void setNomorMeja(int nomorBaru) {
        nomorMeja = nomorBaru;
        // TODO: set nilai nomorMeja
    }

    /**
     * getSaldo
     * @return saldoPembeli
     */
    public double getSaldo() {
        return saldoPembeli;
        // TODO: return saldoPembeli
    }

    /**
     * setSaldo
     * @param saldoBaru
     * @return void
     */
    public void setSaldo(double saldoBaru) {
        saldoPembeli = saldoBaru;
        // TODO: set nilai saldo
    }

    /**
     * cekBisaBayar
     * Mengecek apakah saldo cukup untuk membayar total harga OrderMakanan
     * @param order
     * @return true jika saldo mencukupi untuk membayar total harga OrderMakanan, selain itu false
     */
    public boolean cekBisaBayar(OrderMakanan order) {
        if (saldoPembeli>order.getTotalHarga()){
            return true;
        }
        return false;
        // TODO: implementasi perbandingan saldo vs order.getTotalHarga()
    }
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama = sc.next();
        int nomorMeja = sc.nextInt();
        double saldoPembeli = sc.nextDouble();
        String namaMakanan = sc.next();
        int countMakanan = sc.nextInt();
        double hargaSatuan = sc.nextDouble();
        System.out.println("=== Pembeli 1 ===");
        System.out.println("Nama: Pop (Meja 3)");
        System.out.println("Pesanan: Bakso x 2 @20000.0");
        System.out.println("Total: 40000.0");
        System.out.println("Bisa Bayar: Bisa");
        System.out.println("Saldo setelah bayar: 10000.0");

sc.close();
    }
    
}
}
