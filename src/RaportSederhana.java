import java.util.ArrayList;
import java.util.List;

class MataPelajaran {
    private String nama;
    private double nilai;

    public MataPelajaran(String nama, double nilai) {
        this.nama = nama;
        this.nilai = nilai;
    }

    public String getNama() { return nama; }
    public double getNilai() { return nilai; }

    public String getGrade() {
        if (nilai >= 90) return "A";
        else if (nilai >= 80) return "B";
        else if (nilai >= 70) return "C";
        else if (nilai >= 60) return "D";
        else return "E";
    }
}

public class RaportSederhana {
    private String namaSiswa;
    private String kelas;
    private List<MataPelajaran> daftarMapel;

    public RaportSederhana(String namaSiswa, String kelas) {
        this.namaSiswa = namaSiswa;
        this.kelas = kelas;
        this.daftarMapel = new ArrayList<>();
    }

    public void tambahMapel(String nama, double nilai) {
        daftarMapel.add(new MataPelajaran(nama, nilai));
    }

    public void hitungRataRata() {
        System.out.println("\n=== RAPORT SEDERHANA ===");
        System.out.println("Nama Siswa: " + namaSiswa);
        System.out.println("Kelas: " + kelas);
        System.out.println("-------------------------");

        double total = 0;
        for (MataPelajaran mapel : daftarMapel) {
            System.out.println(mapel.getNama() + ": " + mapel.getNilai() + " (" + mapel.getGrade() + ")");
            total += mapel.getNilai();
        }

        double rataRata = total / daftarMapel.size();
        String gradeRata = getGrade(rataRata);

        System.out.println("-------------------------");
        System.out.println("Rata-rata: " + String.format("%.2f", rataRata));
        System.out.println("Grade: " + gradeRata);

        if (rataRata >= 70) {
            System.out.println("Status: LULUS");
        } else {
            System.out.println("Status: TIDAK LULUS");
        }
    }

    private String getGrade(double nilai) {
        if (nilai >= 90) return "A";
        else if (nilai >= 80) return "B";
        else if (nilai >= 70) return "C";
        else if (nilai >= 60) return "D";
        else return "E";
    }

    public static void main(String[] args) {
        RaportSederhana raport = new RaportSederhana("Andi Wijaya", "12 IPA 1");

        raport.tambahMapel("Matematika", 85.5);
        raport.tambahMapel("Fisika", 78.0);
        raport.tambahMapel("Kimia", 82.5);
        raport.tambahMapel("Biologi", 90.0);
        raport.tambahMapel("Bahasa Indonesia", 88.5);
        raport.tambahMapel("Bahasa Inggris", 76.0);

        raport.hitungRataRata();
    }
}