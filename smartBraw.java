
package com.mycompany.pemdas;

/**
 * Sistem Smart Brawijaya Parkir V4 (mark-IV)
 * Seluruh kode dipecah menjadi method: fungsi, prosedur, overloading, dan rekursif.
 *
 * @author USER
 */
import java.util.Scanner;

public class smartBraw {

    static final int BATAS_INAP = 24;
    static final int DENDA_INAP = 50000;
    static final int DISKON_MEMBER = 2000;

    static void cetakGaris(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    static void tampilMenu() {
        System.out.println("\n=== SISTEM SMART BRAWIJAYA PARKIR V4 ===");
        System.out.println("1. Input Transaksi Parkir Keluar");
        System.out.println("2. Tampilkan Rekap & Riwayat Transaksi");
        System.out.println("3. Cari Transaksi Parkir Paling Lama & Mahal");
        System.out.println("4. Cari Transaksi berdasarkan Plat Nomor");
        System.out.println("5. Lihat Denah Slot Parkir Kampus");
        System.out.println("6. Statistik Pendapatan");
        System.out.println("7. Promo Diskon Massal");
        System.out.println("8. Simulasi Tarif per Jam");
        System.out.println("0. Keluar");
        System.out.print("Pilih Menu: ");
    }

    static boolean inputValid(int jenis, int jam) {
        return jam > 0 && (jenis == 1 || jenis == 2);
    }

    static String namaJenis(int jenis) {
        return (jenis == 1) ? "Motor" : "Mobil";
    }

    static int tarifDasar(int jenis) {
        return (jenis == 1) ? 2000 : 5000;
    }

    static int tarifLanjut(int jenis) {
        return (jenis == 1) ? 1000 : 2000;
    }

    static int hitungTarif(int jenis, int jam) {
        int denda = (jam > BATAS_INAP) ? DENDA_INAP : 0;
        return tarifDasar(jenis)
                + (jam - 1) * tarifLanjut(jenis) + denda;
    }

    static int hitungTarif(int jenis, int jam, boolean member) {
        int total = hitungTarif(jenis, jam);
        return member ? Math.max(0, total - DISKON_MEMBER) : total;
    }

  
    static int inputTransaksi(Scanner in, String[] plat, String[] jenisStr,
                              int[] lama, int[] biaya, int n) {
        if (n >= plat.length) {
            System.out.println("[WARNING] Kapasitas memori riwayat transaksi penuh!");
            return n;
        }
        System.out.print("Masukkan Plat Nomor (contoh: N1234AB): ");
        String p = in.nextLine();
        System.out.print("Masukkan Jenis Kendaraan (1=Motor, 2=Mobil): ");
        int jenis = in.nextInt();
        System.out.print("Masukkan Lama Parkir (jam): ");
        int jam = in.nextInt();
        System.out.print("Member civitas akademika? (1=Ya, 0=Tidak): ");
        int member = in.nextInt();
        in.nextLine();

        if (!inputValid(jenis, jam)) {
            System.out.println("[ERROR] Input jenis kendaraan atau lama parkir invalid!");
            return n;
        }
        int total = hitungTarif(jenis, jam, member == 1);

        plat[n] = p;
        jenisStr[n] = namaJenis(jenis);
        lama[n] = jam;
        biaya[n] = total;
        System.out.printf("--> Transaksi Berhasil Disimpan di Indeks [%d]! Total Biaya: Rp %d\n", n, total);
        return n + 1;
    }


    static void tampilRekap(String[] plat, String[] jenisStr, int[] lama, int[] biaya, int n) {
        System.out.println("\n--- REKAP RIWAYAT TRANSAKSI ---");
        if (n == 0) {
            System.out.println("Belum ada transaksi recorded.");
            return;
        }
        System.out.printf("%-5s %-12s %-10s %-10s %-12s\n", "No", "Plat Nomor", "Jenis", "Lama(Jam)", "Total Biaya");
        cetakGaris(52);
        for (int i = 0; i < n; i++) {
            System.out.printf("%-5d %-12s %-10s %-10d Rp %-10d\n", (i + 1), plat[i], jenisStr[i], lama[i], biaya[i]);
        }
    }

    static void tampilSatu(String[] plat, String[] jenisStr, int[] lama, int[] biaya, int i) {
        System.out.printf("%s (%s) | %d jam | Rp %d\n", plat[i], jenisStr[i], lama[i], biaya[i]);
    }

  

    static int indeksMaks(int[] data, int n) {
        int idx = 0;
        for (int i = 1; i < n; i++) {
            if (data[i] > data[idx]) {
                idx = i;
            }
        }
        return idx;
    }

    static void tampilTerlamaTermahal(String[] plat, String[] jenisStr, int[] lama, int[] biaya, int n) {
        if (n == 0) {
            System.out.println("Belum ada data transaksi.");
            return;
        }
        int iLama = indeksMaks(lama, n);
        int iMahal = indeksMaks(biaya, n);

        System.out.println("\n--- KENDARAAN PARKIR TERLAMA ---");
        tampilSatu(plat, jenisStr, lama, biaya, iLama);
        System.out.println("\n--- KENDARAAN PARKIR TERMAHAL ---");
        tampilSatu(plat, jenisStr, lama, biaya, iMahal);
    }


    static int cariPlat(String[] plat, int n, String cari) {
        for (int i = 0; i < n; i++) {
            if (plat[i].equalsIgnoreCase(cari)) {
                return i;
            }
        }
        return -1;
    }

    static void tampilHasilCari(Scanner in, String[] plat, String[] jenisStr,
                                int[] lama, int[] biaya, int n) {
        if (n == 0) {
            System.out.println("Belum ada data transaksi.");
            return;
        }
        System.out.print("Masukkan Plat Nomor yang dicari: ");
        String cari = in.nextLine();

        int idx = cariPlat(plat, n, cari);
        System.out.println("\n--- HASIL PENCARIAN PLAT NOMOR ---");
        if (idx == -1) {
            System.out.println("Plat nomor " + cari + " belum pernah parkir.");
        } else {
            System.out.println("Ditemukan di indeks [" + idx + "]:");
            tampilSatu(plat, jenisStr, lama, biaya, idx);
        }
    }

    static int hitungSlotKosong(int[][] slot) {
        int kosong = 0;
        for (int b = 0; b < slot.length; b++) {
            for (int c = 0; c < slot[b].length; c++) {
                if (slot[b][c] == 0) kosong++;
            }
        }
        return kosong;
    }

    static void tampilDenah(int[][] slot) {
        System.out.println("\n--- DENAH SLOT PARKIR KAMPUS (" + slot.length + "x" + slot[0].length + ") ---");
        System.out.println("[0 = Kosong/Tersedia | 1 = Terisi]");
        for (int b = 0; b < slot.length; b++) {
            System.out.print("Lantai/Baris " + b + " : | ");
            for (int c = 0; c < slot[b].length; c++) {
                System.out.print(slot[b][c] + " | ");
            }
            System.out.println();
        }
        System.out.println("Sisa Slot Parkir Kosong: " + hitungSlotKosong(slot) + " Slot");
    }

    static int totalPendapatan(int[] biaya, int n) {
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += biaya[i];
        }
        return total;
    }

    static int totalPendapatan(String[] jenisStr, int[] biaya, int n, String jenis) {
        int total = 0;
        for (int i = 0; i < n; i++) {
            if (jenisStr[i].equals(jenis)) total += biaya[i];
        }
        return total;
    }

    static int totalPendapatanRek(int[] biaya, int n) {
        if (n == 0) {
            return 0; // kasus dasar
        }
        return biaya[n - 1] + totalPendapatanRek(biaya, n - 1);
    }

    static void tampilStatistik(String[] jenisStr, int[] biaya, int n) {
        System.out.println("\n--- STATISTIK PENDAPATAN ---");
        System.out.println("Total (iteratif) : Rp " + totalPendapatan(biaya, n));
        System.out.println("Total (rekursif) : Rp " + totalPendapatanRek(biaya, n));
        System.out.println("Pendapatan Motor : Rp " + totalPendapatan(jenisStr, biaya, n, "Motor"));
        System.out.println("Pendapatan Mobil : Rp " + totalPendapatan(jenisStr, biaya, n, "Mobil"));
    }

    static void diskonMassal(int[] biaya, int n, int persen) {
        for (int i = 0; i < n; i++) {
            biaya[i] -= biaya[i] * persen / 100;
        }
    }

    static int biayaJamRek(int jenis, int jam) {
        if (jam == 1) {
            return tarifDasar(jenis);
        }
        return tarifLanjut(jenis) + biayaJamRek(jenis, jam - 1);
    }

    static void cetakRincianJam(int jenis, int jam) {
        if (jam == 0) {
            return;
        }
        cetakRincianJam(jenis, jam - 1);
        int biaya = (jam == 1) ? tarifDasar(jenis) : tarifLanjut(jenis);
        System.out.printf("Jam ke-%d : Rp %d\n", jam, biaya);
    }

    static void simulasiTarif(Scanner in) {
        System.out.print("Jenis Kendaraan (1=Motor, 2=Mobil): ");
        int jenis = in.nextInt();
        System.out.print("Lama Parkir (jam): ");
        int jam = in.nextInt();
        in.nextLine();

        if (!inputValid(jenis, jam)) {
            System.out.println("[ERROR] Input jenis kendaraan atau lama parkir invalid!");
            return;
        }
        System.out.println("\n--- SIMULASI TARIF " + namaJenis(jenis).toUpperCase() + ", " + jam + " JAM ---");
        cetakRincianJam(jenis, jam);
        System.out.println("Total (tanpa denda & diskon) : Rp " + biayaJamRek(jenis, jam));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array 1D - penyimpanan riwayat transaksi
        final int MAX_TRANSAKSI = 10; // dibatasi 10 kendaraan saja
        String[] platNomor = new String[MAX_TRANSAKSI];
        String[] jenisKendaraanStr = new String[MAX_TRANSAKSI];
        int[] lamaParkir = new int[MAX_TRANSAKSI];
        int[] totalBiaya = new int[MAX_TRANSAKSI];
        int jumlahTransaksi = 0;
        
        int[][] slotParkir = {
            {1, 0, 1, 0},
            {0, 1, 1, 0},
            {0, 0, 0, 1}
        };

        int menu;

        do {
            tampilMenu();
            menu = input.nextInt();
            input.nextLine(); // mengambil newline dari nextInt

            switch (menu) {
                case 1 -> jumlahTransaksi = inputTransaksi(input, platNomor, jenisKendaraanStr,
                        lamaParkir, totalBiaya, jumlahTransaksi);
                case 2 -> tampilRekap(platNomor, jenisKendaraanStr, lamaParkir, totalBiaya, jumlahTransaksi);
                case 3 -> tampilTerlamaTermahal(platNomor, jenisKendaraanStr, lamaParkir, totalBiaya, jumlahTransaksi);
                case 4 -> tampilHasilCari(input, platNomor, jenisKendaraanStr, lamaParkir, totalBiaya, jumlahTransaksi);
                case 5 -> tampilDenah(slotParkir);
                case 6 -> tampilStatistik(jenisKendaraanStr, totalBiaya, jumlahTransaksi);
                case 7 -> {
                    if (jumlahTransaksi == 0) {
                        System.out.println("Belum ada data transaksi.");
                    } else {
                        System.out.print("Persentase diskon (1-100): ");
                        int persen = input.nextInt();
                        input.nextLine();
                        if (persen < 1 || persen > 100) {
                            System.out.println("[ERROR] Persentase invalid!");
                        } else {
                            diskonMassal(totalBiaya, jumlahTransaksi, persen);
                            System.out.println("--> Diskon " + persen + "% diterapkan ke "
                                    + jumlahTransaksi + " transaksi.");
                        }
                    }
                }
                case 8 -> simulasiTarif(input);
                case 0 -> System.out.println("Terima kasih telah menggunakan Sistem Smart Brawijaya 4.");
                default -> System.out.println("Pilihan menu tidak valid!");
            }
        } while (menu != 0);

        input.close();
    }
}