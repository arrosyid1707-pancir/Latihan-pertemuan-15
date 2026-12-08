import java.util.Scanner;

public class Pegawai_1 {
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maks = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > maks) {
                maks = jamPegawai[i];
            }
        }
        return maks;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja Hari " + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== REKAP JAM KERJA PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println(namaPegawai[i] + " -> Total: " + totalJam + " jam | Terbanyak: " + terbanyak + " jam | Status: " + status);
        }

        System.out.println("\n=== REKAP TOTAL JAM KERJA PER HARI ===");
        int hariTertinggi = 1;
        int maksTotalHari = -1;

        for (int j = 0; j < 5; j++) {
            int totalPerHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + " : " + totalPerHari + " jam");

            if (totalPerHari > maksTotalHari) {
                maksTotalHari = totalPerHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + hariTertinggi + " (" + maksTotalHari + " jam)");
    }
}