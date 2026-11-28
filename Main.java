import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Membuat array untuk menyimpan 5 mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];

        // Membuat 5 objek mahasiswa
        daftar[0] = new Mahasiswa("Andi Pratama", "2440001",
                "Teknik Informatika", 3.75);

        daftar[1] = new Mahasiswa("Budi Santoso", "2440002",
                "Sistem Informasi", 3.40);

        daftar[2] = new Mahasiswa("Citra Lestari", "2440003",
                "Teknik Informatika", 3.90);

        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004",
                "Teknik Industri", 3.00);

        daftar[4] = new Mahasiswa("Bulan Suci", "2440005",
                "Akuntansi", 3.20);

        // Menampilkan data dan predikat seluruh mahasiswa
        System.out.println("===== DATA DAN PREDIKAT MAHASISWA =====");

        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampilkanInfo();
        }

        // Proses update IPK mahasiswa
        System.out.println("\n===== UPDATE IPK MAHASISWA =====");
        System.out.print("Masukkan NIM mahasiswa: ");
        String nimCari = input.nextLine();
        boolean ditemukan = false;
        // Mencari mahasiswa berdasarkan NIM
        for (int i = 0; i < daftar.length; i++) {

            if (daftar[i].getNim().equals(nimCari)) {

                ditemukan = true;

                System.out.println("Mahasiswa ditemukan!");
                System.out.print("Masukkan IPK baru: ");

                double ipkBaru = input.nextDouble();

                // Memperbarui IPK mahasiswa
                daftar[i].updateIpk(ipkBaru);

                // Menampilkan data dan predikat setelah update
                System.out.println("\n===== DATA SETELAH UPDATE =====");
                daftar[i].tampilkanInfo();
                break;
            }
        }
        // Jika mahasiswa tidak ditemukan
        if (!ditemukan) {
            System.out.println("Mahasiswa tidak ditemukan!");
        }
        input.close();
    }
}



