import java.util.Scanner;
public class Kafe24 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    public static int hitungTotalHarga24(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;
        if (kodePromo.equals("DISKON50")) {
            persenDiskon = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persenDiskon = 30;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            persenDiskon += 10;
        }
        int nominalDiskon = total * persenDiskon / 100;
        return nominalDiskon;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Apakah member? (y/n): ");
        boolean member = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjung (0-23): ");
        int jam = sc.nextInt();
        Menu(nama, member, jam);
        System.out.print("\nBerapa jenis menu yang ingin dipesan? ");
        int jumlahJenis = sc.nextInt();
        int totalHarga = 0;
        for (int i = 1; i <= jumlahJenis; i++) {
            System.out.println("\nPesanan ke-" + i);
            int pilihanMenu;
            while (true) {
                System.out.print("Masukkan nomor menu (1-6): ");
                pilihanMenu = sc.nextInt();
                if (pilihanMenu >= 1 && pilihanMenu <= 6) {
                    break;
                }
                System.out.println("Menu tidak tersedia");
            }
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();

            totalHarga += hitungTotalHarga24(pilihanMenu, banyakItem);
        }
        sc.nextLine(); // membersihkan sisa newline setelah nextInt()
        System.out.print("\nMasukkan kode promo: ");
        String kodePromo = sc.nextLine();
        int diskon = hitungDiskon(totalHarga, kodePromo, member);
        int totalBayar = totalHarga - diskon;
        System.out.println("\nTotal harga     : Rp" + totalHarga);
        System.out.println("Besar diskon    : Rp" + diskon);
        System.out.println("Total yang dibayar: Rp" + totalBayar);
        sc.close();
    }
}