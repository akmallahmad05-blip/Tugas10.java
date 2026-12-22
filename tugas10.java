
import java.util.Scanner;

public class RentalKendaraan {

    static Scanner input = new Scanner(System.in);

    static String[] nama = {
        "Toyota Avanza", "Honda Brio", "Honda Beat",
        "Yamaha R15", "Kawasaki Ninja"
    };

    static String[] jenis = {
        "Mobil", "Mobil", "Motor", "Motor", "Motor"
    };

    static String[] info = {
        "7 kursi", "5 kursi", "Matic", "Sport", "Sport"
    };

    static int[] harga = {350000, 300000, 80000, 150000, 200000};
    static int[] unit = {3, 0, 5, 2, 2};

    static String[] kondisi = {
        "Baik", "Baik", "Baik", "Rusak", "Baik"
    };

    static int berhasil = 0, gagal = 0, pendapatan = 0;

    // Menampilkan daftar kendaraan
    static void tampilkanDaftar() {
        System.out.println("\n=== DAFTAR KENDARAAN ===");

        for (int i = 0; i < 5; i++) {
            System.out.println(
                (i + 1) + ". " + nama[i] +
                " | " + jenis[i] +
                " | " + info[i] +
                " | Rp" + harga[i] +
                " | Unit: " + unit[i] +
                " | " + kondisi[i]
            );
        }
    }

    // Menghitung biaya sewa
    static int hitungBiaya(int indeks, int hari) {
        int tambahan = 0;

        if (info[indeks].equals("7 kursi")) {
            tambahan = 50000;
        } else if (info[indeks].equals("Sport")) {
            tambahan = 25000;
        }

        int total = (harga[indeks] + tambahan) * hari;

        if (hari >= 5) {
            total = total * 90 / 100;
        }

        return total;
    }

    // Mengecek syarat penyewaan
    static boolean cekSyarat(int indeks, int hari) {
        return unit[indeks] > 0 &&
               kondisi[indeks].equals("Baik") &&
               hari >= 1 && hari <= 30;
    }

    // Menampilkan rekap
    static void tampilkanRekap() {
        System.out.println("\n=== REKAP TRANSAKSI ===");
        System.out.println("Berhasil   : " + berhasil);
        System.out.println("Gagal      : " + gagal);
        System.out.println("Pendapatan : Rp" + pendapatan);
    }

    public static void main(String[] args) {

        System.out.print("Nama petugas: ");
        String petugas = input.nextLine();

        int pilih;

        do {
            System.out.println("\n=== RENTAL KENDARAAN ===");
            System.out.println("Petugas: " + petugas);
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            pilih = input.nextInt();

            switch (pilih) {

                case 1:
                    tampilkanDaftar();
                    break;

                case 2:
                    input.nextLine();

                    System.out.print("Nama pelanggan: ");
                    String pelanggan = input.nextLine();

                    System.out.print("Nomor kendaraan: ");
                    int nomor = input.nextInt();

                    System.out.print("Lama sewa: ");
                    int hari = input.nextInt();

                    if (nomor < 1 || nomor > 5) {
                        System.out.println("Nomor kendaraan tidak valid!");
                        gagal++;
                        break;
                    }

                    int indeks = nomor - 1;

                    if (cekSyarat(indeks, hari)) {
                        int total = hitungBiaya(indeks, hari);

                        unit[indeks]--;
                        berhasil++;
                        pendapatan += total;

                        System.out.println("\n=== TRANSAKSI BERHASIL ===");
                        System.out.println("Pelanggan : " + pelanggan);
                        System.out.println("Kendaraan : " + nama[indeks]);
                        System.out.println("Total     : Rp" + total);
                        System.out.println("Sisa unit : " + unit[indeks]);

                    } else {
                        gagal++;
                        System.out.println("\nTransaksi gagal!");

                        if (unit[indeks] == 0) {
                            System.out.println("Unit tidak tersedia.");
                        } else if (!kondisi[indeks].equals("Baik")) {
                            System.out.println("Kendaraan rusak.");
                        } else {
                            System.out.println("Jumlah hari tidak valid.");
                        }
                    }
                    break;

                case 3:
                    tampilkanRekap();
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilih != 0);

        input.close();
    }
}

