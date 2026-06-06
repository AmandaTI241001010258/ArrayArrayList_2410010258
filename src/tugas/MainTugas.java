package tugas;

// Nama : Amanda Rayani
// NPM  : ISI NPM KAMU

public class MainTugas {

    public static void main(String[] args) {

        String[] mataKuliah = {
            "Pemrograman Java",
            "Basis Data",
            "Algoritma"
        };

        System.out.println("=== DAFTAR MATA KULIAH ===");

        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        System.out.println();

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Amanda", "23001", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Andi", "23002", 75));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "23003", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Citra", "23004", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Doni", "23005", 65));

        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Rata-rata Nilai : " + kelas.hitungRataRata());
        System.out.println("Jumlah Lulus : " + kelas.jumlahLulus());

        System.out.println();
        System.out.println("=== MENAMBAH DATA BARU ===");

        kelas.tambahMahasiswa(
                new Mahasiswa("Eka", "23006", 80));

        System.out.println(
                "Jumlah Mahasiswa Sekarang : "
                + kelas.jumlahMahasiswa());

        System.out.println();

        kelas.tampilkanSemua();
    }
}