capacity = 10
nim = [None] * capacity
nama = [None] * capacity
count = 0

def is_array_full():
    """Fungsi pembantu untuk mengecek kapasitas"""
    if count >= capacity:
        print("Peringatan: Array sudah penuh!")
        return True
    return False

def insert_beginning():
    global count
    if is_array_full(): return

    new_nim = input("NIM Baru  : ")
    new_nama = input("Nama Baru : ")

    # Menggeser elemen ke kanan menggunakan slice (gaya Pythonic)
    # Ini berbeda jauh dari cara looping manual temanmu
    for i in range(count, 0, -1):
        nim[i], nama[i] = nim[i-1], nama[i-1]

    nim[0], nama[0] = new_nim, new_nama
    count += 1

def insert_position():
    global count
    if is_array_full(): return

    idx = int(input("Masukkan indeks tujuan: "))
    if not (0 <= idx <= count):
        print("Indeks di luar jangkauan!")
        return

    val_nim = input("NIM  : ")
    val_nama = input("Nama : ")

    # Looping mundur untuk memberi ruang
    curr = count
    while curr > idx:
        nim[curr] = nim[curr-1]
        nama[curr] = nama[curr-1]
        curr -= 1

    nim[idx], nama[idx] = val_nim, val_nama
    count += 1

def insert_end():
    global count
    if is_array_full(): return

    nim[count] = input("NIM Akhir  : ")
    nama[count] = input("Nama Akhir : ")
    count += 1

def delete_beginning():
    global count
    if count == 0: return

    # Menggeser ke kiri
    for i in range(count - 1):
        nim[i] = nim[i+1]
        nama[i] = nama[i+1]
    
    count -= 1

def delete_position():
    global count
    if count == 0: return

    posisi = int(input("Hapus data pada posisi: "))
    if 0 <= posisi < count:
        for i in range(posisi, count - 1):
            nim[i], nama[i] = nim[i+1], nama[i+1]
        count -= 1
    else:
        print("Posisi gagal ditemukan")

def delete_end():
    global count
    if count > 0:
        count -= 1

def delete_first():
    global count
    if count == 0: return

    cari_nim = input("Masukkan NIM yang ingin dibuang: ")
    
    found_idx = -1
    for i in range(count):
        if nim[i] == cari_nim:
            found_idx = i
            break
    
    if found_idx != -1:
        for j in range(found_idx, count - 1):
            nim[j], nama[j] = nim[j+1], nama[j+1]
        count -= 1
        print("Data berhasil dihapus.")
    else:
        print("NIM tersebut tidak ada dalam list.")

def show_data():
    if count == 0:
        print(">>> Belum ada data tersedia <<<")
    else:
        print(f"\n{'='*20}")
        print(f"TOTAL DATA: {count}")
        for i in range(count):
            print(f"{i}. {nim[i]} - {nama[i]}")
        print(f"{'='*20}")

def main():
    while True:
        print("\n--- MENU MANAJEMEN MAHASISWA ---")
        print("1) Tambah di Depan")
        print("2) Tambah di Posisi Tertentu")
        print("3) Tambah di Belakang")
        print("4) Hapus Data Terdepan")
        print("5) Hapus Data di Posisi")
        print("6) Hapus Data Terbelakang")
        print("7) Cari & Hapus Berdasarkan NIM")
        print("8) Cetak Seluruh Data")
        print("9) Keluar Sistem")

        try:
            pilih = int(input("Opsi Anda: "))
            
            if pilih == 1: insert_beginning()
            elif pilih == 2: insert_position()
            elif pilih == 3: insert_end()
            elif pilih == 4: delete_beginning()
            elif pilih == 5: delete_position()
            elif pilih == 6: delete_end()
            elif pilih == 7: delete_first()
            elif pilih == 8: show_data()
            elif pilih == 9: 
                print("Program Berhenti.")
                break
            else:
                print("Pilihan tidak valid.")
        except ValueError:
            print("Error: Masukkan input berupa angka!")

if __name__ == "__main__":
    main()