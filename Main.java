import java.util.Scanner;

// Class Mahasiswa
class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor
    Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Getter dan Setter untuk IPK
    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipkBaru) {
        this.ipk = ipkBaru;
    }

    // Method untuk menampilkan informasi mahasiswa
    public void tampilkanInfo() {
        System.out.println("-----------------------------");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("NIM            : " + nim);
        System.out.println("Jurusan        : " + jurusan);
        System.out.println("IPK            : " + ipk);
        System.out.println("Status         : " + cekKelulusan());
        System.out.println("Predikat       : " + hitungPredikat());
    }

    // Method cek kelulusan
    public String cekKelulusan() {
        return (ipk >= 3.00) ? "Lulus" : "Belum Lulus";
    }

    // Method hitung predikat akademik
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    public String getNim() {
        return nim;
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membuat beberapa objek Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Rina Amelia", "2451001", "Teknik Informatika", 3.90);
        Mahasiswa mhs2 = new Mahasiswa("Dedi Kurniawan", "2451002", "Sistem Informasi", 3.40);
        Mahasiswa mhs3 = new Mahasiswa("Siti Rahma", "2451003", "Manajemen", 2.85);

        // Menampilkan data awal
        System.out.println("=== Data Mahasiswa ===");
        mhs1.tampilkanInfo();
        mhs2.tampilkanInfo();
        mhs3.tampilkanInfo();

        // Update IPK berdasarkan input pengguna
        System.out.print("\nMasukkan NIM mahasiswa yang ingin diupdate: ");
        String nimUpdate = input.nextLine();

        System.out.print("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();

        // Cari mahasiswa berdasarkan NIM
        if (nimUpdate.equals(mhs1.getNim())) {
            mhs1.setIpk(ipkBaru);
            System.out.println("\nData berhasil diperbarui!");
            mhs1.tampilkanInfo();
        } else if (nimUpdate.equals(mhs2.getNim())) {
            mhs2.setIpk(ipkBaru);
            System.out.println("\nData berhasil diperbarui!");
            mhs2.tampilkanInfo();
        } else if (nimUpdate.equals(mhs3.getNim())) {
            mhs3.setIpk(ipkBaru);
            System.out.println("\nData berhasil diperbarui!");
            mhs3.tampilkanInfo();
        } else {
            System.out.println("\nMahasiswa dengan NIM tersebut tidak ditemukan.");
        }

        input.close();
    }
}
