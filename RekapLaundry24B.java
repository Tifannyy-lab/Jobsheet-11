import java.util.Scanner;
public class RekapLaundry24B {
    static void inputData(Scanner sc, int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  Berat cucian " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilData(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.printf("%-14s %-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-10s", h);
        }
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-14s %-10d", layanan[i], harga[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }
    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalMax) {
                totalMax = total;
                idxMax = j;
            }
        }
        return idxMax;
    }
    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga, int jmlHari) {
        long totalSemua = 0;
        for (int i = 0; i < layanan.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            totalSemua += pendapatan;
            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("Total pendapatan selama " + jmlHari + " hari: Rp" + totalSemua);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();
        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        String[] hari = new String[jmlHari];
        int[][] data = new int[jmlLayanan][jmlHari];
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
        for (int j = 0; j < jmlHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }
        inputData(sc, data, layanan, hari);
        System.out.println("=== REKAP CUCIAN ===");
        tampilData(data, layanan, harga, hari);
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }
        layananTertinggi(data, layanan);
        System.out.println("Hari tersibuk: " + hari[hariTersibuk(data)]);
        hitungPendapatan(data, layanan, harga, jmlHari);
        sc.close();
    }
}