public class PengunjungCafe24 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(5, tamu);
        System.out.println();
        System.out.println("Total Belanja :");
        System.out.println("1 argumen : " + hitungTotalBelanja(15000));
        System.out.println("3 argumen : " + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("5 argumen : " + hitungTotalBelanja(15000, 20000, 12000, 8000, 5000));
    }
}
