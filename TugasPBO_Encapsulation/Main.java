import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SIMULASI PROGRAM OOP ENCAPSULATION ===\n");

        // Input Student
        System.out.print("Masukkan nama Mahasiswa: ");
        String namaSiswa = scanner.nextLine();
        System.out.print("Masukkan alamat Mahasiswa: ");
        String alamatSiswa = scanner.nextLine();

        Student siswa = new Student(namaSiswa, alamatSiswa);

        // Input Teacher
        System.out.print("\nMasukkan nama Dosen: ");
        String namaDosen = scanner.nextLine();
        System.out.print("Masukkan alamat Dosen: ");
        String alamatDosen = scanner.nextLine();

        Teacher dosen = new Teacher(namaDosen, alamatDosen);

        System.out.println("\n=== DATA BERHASIL DIBUAT ===\n");
        System.out.println(siswa);
        System.out.println(dosen);
        System.out.println("--------------------------------");

        // Menu Simulasi
        int pilihan;
        do {
            System.out.println("\nPilih menu:");
            System.out.println("1. Tambah Nilai Mahasiswa");
            System.out.println("2. Tampilkan Nilai Mahasiswa");
            System.out.println("3. Hitung Rata-rata Nilai");
            System.out.println("4. Tambah Mata Kuliah Dosen");
            System.out.println("5. Hapus Mata Kuliah Dosen");
            System.out.println("6. Tampilkan Mata Kuliah Dosen");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Mata Kuliah: ");
                    String mk = scanner.nextLine();
                    System.out.print("Nilai (0-100): ");
                    int nilai = scanner.nextInt();
                    scanner.nextLine();
                    siswa.addCourseGrade(mk, nilai);
                    break;

                case 2:
                    siswa.printGrades();
                    break;

                case 3:
                    System.out.printf("Rata-rata nilai %s = %.2f\n", siswa.getName(), siswa.getAverageGrade());
                    break;

                case 4:
                    System.out.print("Nama Mata Kuliah yang ditambah: ");
                    String courseAdd = scanner.nextLine();
                    if (dosen.addCourse(courseAdd)) {
                        System.out.println("Berhasil menambahkan mata kuliah.");
                    } else {
                        System.out.println("Gagal menambahkan (mata kuliah sudah ada atau maksimal).");
                    }
                    break;

                case 5:
                    System.out.print("Nama Mata Kuliah yang dihapus: ");
                    String courseRemove = scanner.nextLine();
                    if (dosen.removeCourse(courseRemove)) {
                        System.out.println("Berhasil menghapus mata kuliah.");
                    } else {
                        System.out.println("Gagal menghapus (mata kuliah tidak ditemukan).");
                    }
                    break;

                case 6:
                    dosen.printCourses();
                    break;

                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        scanner.close();
    }
}