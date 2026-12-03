import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static void muatMataKuliah(String filePath, CourseGraph graph) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] parts = line.split(";");
                if (parts.length >= 5) {
                    String kode = parts[0].trim();
                    String nama = parts[1].trim();
                    int sks = Integer.parseInt(parts[2].trim());
                    int semester = Integer.parseInt(parts[3].trim());
                    String periode = parts[4].trim();

                    graph.tambahMataKuliah(new MataKuliah(kode, nama, sks, semester, periode));
                }
            }
        }
    }

    private static void muatPrasyarat(String filePath, CourseGraph graph) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] parts = line.split(";");
                if (parts.length >= 2) {
                    String kodePrasyarat = parts[0].trim();
                    String kodeTujuan = parts[1].trim();
                    graph.tambahRelasiPrasyarat(kodePrasyarat, kodeTujuan);
                }
            }
        }
    }

    private static void prosesFileMahasiswa(String filePath, CourseGraph graph) throws IOException {
        String semesterBerikutnya = "";
        CustomLinkedList<String> sudahLulus = new CustomLinkedList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.startsWith("semester_berikutnya=")) {
                    semesterBerikutnya = line.substring("semester_berikutnya=".length()).trim();
                } else if (line.startsWith("lulus=")) {
                    String daftarLulus = line.substring("lulus=".length()).trim();
                    if (!daftarLulus.isEmpty()) {
                        String[] kodeArray = daftarLulus.split(",");
                        for (String kode : kodeArray) {
                            String bersih = kode.trim();
                            if (!bersih.isEmpty() && !sudahLulus.contains(bersih)) {
                                sudahLulus.add(bersih);
                            }
                        }
                    }
                }
            }
        }

        System.out.println("\n=======================================================");
        System.out.println("File Mahasiswa      : " + filePath);
        System.out.println("Semester Berikutnya : " + semesterBerikutnya.toUpperCase());
        System.out.println("=======================================================");
        graph.tampilkanRekomendasi(semesterBerikutnya, sudahLulus);
    }

    public static void main(String[] args) {
        CourseGraph graph = new CourseGraph();

        try {
            muatMataKuliah("matakuliah.csv", graph);
            muatPrasyarat("prasyarat.csv", graph);

            Scanner scanner = new Scanner(System.in);
            System.out.println("=== SISTEM REKOMENDASI MATA KULIAH FILKOM ===");
            System.out.println("1. Uji mhs_01.txt");
            System.out.println("2. Uji mhs_02.txt");
            System.out.println("3. Uji mhs_03.txt");
            System.out.println("4. Input nama file mhs_xx.txt lain");
            System.out.print("Pilih menu (1-4): ");

            String pilihan = scanner.nextLine().trim();
            String fileMahasiswa;

            switch (pilihan) {
                case "1":
                    fileMahasiswa = "mhs_01.txt";
                    break;
                case "2":
                    fileMahasiswa = "mhs_02.txt";
                    break;
                case "3":
                    fileMahasiswa = "mhs_03.txt";
                    break;
                case "4":
                    System.out.print("Masukkan nama file (contoh: mhs_04.txt): ");
                    fileMahasiswa = scanner.nextLine().trim();
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Menjalankan default: mhs_01.txt");
                    fileMahasiswa = "mhs_01.txt";
            }

            prosesFileMahasiswa(fileMahasiswa, graph);
            scanner.close();

        } catch (IOException e) {
            System.err.println("Gagal membaca file: " + e.getMessage());
            System.err.println("Pastikan matakuliah.csv, prasyarat.csv, dan file mhs_xx.txt berada di folder yang sama.");
        }
    }
}