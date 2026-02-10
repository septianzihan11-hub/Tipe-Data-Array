import java.util.Scanner;

class Mahasiswa {
    String nim;
    String nama;

    Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }
}

public class Arraymultidimensi {

    static Mahasiswa[] data = new Mahasiswa[10];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    // Menggunakan pola pengecekan kapasitas yang lebih ringkas
    static boolean isFull() {
        if (count >= 10) {
            System.out.println("Kapasitas Array sudah penuh!");
            return true;
        }
        return false;
    }

    static void insertBeginning() {
        if (isFull()) return;

        System.out.print("Input NIM  : "); String nim = sc.nextLine();
        System.out.print("Input Nama : "); String nama = sc.nextLine();

        // Menggeser data ke kanan
        System.arraycopy(data, 0, data, 1, count); 
        
        data[0] = new Mahasiswa(nim, nama);
        count++;
    }

    static void insertPosition() {
        if (isFull()) return;

        System.out.print("Input posisi : ");
        int pos = Integer.parseInt(sc.nextLine()); // Cara lebih aman dibanding nextInt

        if (pos < 0 || pos > count) {
            System.out.println("Indeks di luar jangkauan");
            return;
        }

        System.out.print("Input NIM  : "); String nim = sc.nextLine();
        System.out.print("Input Nama : "); String nama = sc.nextLine();

        // Geser data mulai dari posisi yang ditentukan
        for (int i = count; i > pos; i--) {
            data[i] = data[i - 1];
        }

        data[pos] = new Mahasiswa(nim, nama);
        count++;
    }

    static void insertEnd() {
        if (isFull()) return;

        System.out.print("Input NIM  : "); String nim = sc.nextLine();
        System.out.print("Input Nama : "); String nama = sc.nextLine();

        data[count++] = new Mahasiswa(nim, nama);
    }

    static void deleteBeginning() {
        if (count == 0) return;

        // Menggeser ke kiri dengan satu loop sederhana
        for (int i = 0; i < count - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--count] = null; // Menghapus referensi objek lama (Good Practice)
    }

    static void deletePosition() {
        if (count == 0) return;

        System.out.print("Hapus posisi ke : ");
        int pos = Integer.parseInt(sc.nextLine());

        if (pos >= 0 && pos < count) {
            for (int i = pos; i < count - 1; i++) {
                data[i] = data[i + 1];
            }
            data[--count] = null;
        } else {
            System.out.println("Posisi tidak ditemukan");
        }
    }

    static void deleteEnd() {
        if (count > 0) {
            data[--count] = null;
        }
    }

    static void deleteFirstOccurrence() {
        if (count == 0) return;

        System.out.print("Masukkan NIM target: ");
        String target = sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (data[i].nim.equalsIgnoreCase(target)) {
                // Gunakan logika penarikan data ke kiri
                for (int j = i; j < count - 1; j++) {
                    data[j] = data[j + 1];
                }
                data[--count] = null;
                System.out.println("Data berhasil dihapus.");
                return;
            }
        }
        System.out.println("NIM tidak ditemukan.");
    }

    static void showData() {
        if (count == 0) {
            System.out.println("--- Array Kosong ---");
            return;
        }

        System.out.println("\nLIST DATA MAHASISWA:");
        for (int i = 0; i < count; i++) {
            System.out.printf("%d. [%s] %s\n", (i+1), data[i].nim, data[i].nama);
        }
    }

    public static void main(String[] args) {
        String menu = "\n=== SISTEM DATA MAHASISWA ===\n" +
                      "1. Tambah di Awal\n2. Tambah di Posisi\n3. Tambah di Akhir\n" +
                      "4. Hapus Awal\n5. Hapus Posisi\n6. Hapus Akhir\n" +
                      "7. Cari & Hapus NIM\n8. Tampilkan\n9. Keluar\n" +
                      "Pilih menu: ";

        while (true) {
            System.out.print(menu);
            try {
                int pilih = Integer.parseInt(sc.nextLine());
                switch (pilih) {
                    case 1 -> insertBeginning();
                    case 2 -> insertPosition();
                    case 3 -> insertEnd();
                    case 4 -> deleteBeginning();
                    case 5 -> deletePosition();
                    case 6 -> deleteEnd();
                    case 7 -> deleteFirstOccurrence();
                    case 8 -> showData();
                    case 9 -> System.exit(0);
                    default -> System.out.println("Opsi salah!");
                }
            } catch (Exception e) {
                System.out.println("Input harus angka!");
            }
        }
    }
}