import java.util.Scanner;

public class NilaiMhs1 {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilaiValid(Scanner sc, String label) {
        double nilai;
        while (true) {
            System.out.print("Masukkan nilai " + label + " (0-100): ");
            nilai = sc.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid! Harus antara 0 - 100.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String lanjut;

        do {
            System.out.print("\nMasukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Kuis");
            double uts = inputNilaiValid(sc, "UTS");
            double uas = inputNilaiValid(sc, "UAS");

            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                tugas[i] = inputNilaiValid(sc, "Tugas ke-" + (i + 1));
                totalTugas += tugas[i];
            }
            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.printf("Hasil %s -> Nilai Akhir: %.2f | Status: %s\n", nama, na, status);

            sc.nextLine();
            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP KELULUSAN KELAS ===");
        System.out.println("Jumlah mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);
    }
}