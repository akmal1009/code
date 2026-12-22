import java.util.Scanner;

public class Quizz {
    static String[] namaKendaraan = { "Toyota Avanza", "Honda Brio", "Honda Beat", "Yamaha R15", "Kawasaki Ninja" };
    static String[] jenisKendaraan = { "Mobil", "Mobil", "Motor", "Motor", "Motor" };
    static String[] infoKendaraan = { "7 kursi", "5 kursi", "Matic", "Sport", "Sport" };
    static int[] hargaSewa = { 350000, 300000, 80000, 150000, 200000 };
    static int[] stokUnit = { 3, 0, 5, 2, 2 };
    static String[] kondisiKendaraan = { "Baik", "Baik", "Baik", "Rusak", "Baik" };

    static void tampilkanDaftar() {
        System.out.printf("%-3s %-16s %-7s %-9s %-10s %-6s %-8s%n",
                "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");
        for (int i = 0; i < namaKendaraan.length; i++) {
            System.out.printf("%-3d %-16s %-7s %-9s %-10d %-6d %-8s%n",
                    (i + 1), namaKendaraan[i], jenisKendaraan[i], infoKendaraan[i],
                    hargaSewa[i], stokUnit[i], kondisiKendaraan[i]);
        }
    }

    static int hitungBiaya(int harga, int hari) {
        int total = harga * hari;
        if (hari >= 5) {
            total = total - (total / 10);
        }
        return total;
    }

    static int hitungBiaya(int harga, int hari, int tambahan) {
        return hitungBiaya(harga + tambahan, hari);
    }

    static String cekSyarat(int indeks, int hari) {
        if (indeks < 0 || indeks >= namaKendaraan.length) {
            return "Nomor kendaraan tidak valid";
        }
        if (stokUnit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (!kondisiKendaraan[indeks].equals("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }
        if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    static void tampilkanRekap(int berhasil, int gagal, int pendapatan) {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.println("Transaksi berhasil: " + berhasil);
        System.out.println("Transaksi gagal   : " + gagal);
        System.out.println("Total pendapatan  : Rp" + pendapatan);
    }

    static int sewaKendaraan(Scanner input) {
        System.out.print("Nama pelanggan  : ");
        String pelanggan = input.nextLine();
        System.out.print("Nomor kendaraan : ");
        int nomor = input.nextInt();
        System.out.print("Lama sewa (hari): ");
        int hari = input.nextInt();
        input.nextLine();

        int indeks = nomor - 1;
        String status = cekSyarat(indeks, hari);

        System.out.println("Pelanggan: " + pelanggan);
        if (indeks >= 0 && indeks < namaKendaraan.length) {
            System.out.println("Kendaraan: " + namaKendaraan[indeks]
                    + " (" + jenisKendaraan[indeks] + ", " + infoKendaraan[indeks] + ")");
        }

        if (status.equals("OK")) {
            int total;
            if (jenisKendaraan[indeks].equals("Mobil") && infoKendaraan[indeks].equals("7 kursi")) {
                total = hitungBiaya(hargaSewa[indeks], hari, 50000);
            } else if (jenisKendaraan[indeks].equals("Motor") && infoKendaraan[indeks].equals("Sport")) {
                total = hitungBiaya(hargaSewa[indeks], hari, 25000);
            } else {
                total = hitungBiaya(hargaSewa[indeks], hari);
            }

            stokUnit[indeks]--;

            System.out.println("Status   : BERHASIL");
            System.out.println("Total    : Rp" + total);
            System.out.println("Sisa unit: " + stokUnit[indeks]);
            return total;
        } else {
            System.out.println("Status   : GAGAL");
            System.out.println("Alasan   : " + status);
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int berhasil = 0;
        int gagal = 0;
        int pendapatan = 0;

        System.out.print("Nama petugas: ");
        String petugas = input.nextLine();

        int menu;
        do {
            System.out.println("\n=== RENTAL KENDARAAN (Petugas: " + petugas + ") ===");
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    int hasil = sewaKendaraan(input);
                    if (hasil >= 0) {
                        berhasil++;
                        pendapatan += hasil;
                    } else {
                        gagal++;
                    }
                    break;
                case 3:
                    tampilkanRekap(berhasil, gagal, pendapatan);
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
        } while (menu != 0);

        input.close();
    }
}