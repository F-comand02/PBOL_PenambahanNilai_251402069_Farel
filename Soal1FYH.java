// Scanner dipakai untuk menangkap jawaban dari pengguna.
import java.util.Scanner;

// Kelas ini menjadi pintu masuk program kasir.
public class Soal1FYH {

    // Perhitungan warung dibuat terpisah supaya bagian utamanya tetap rapi.
    private static final class WarungKopi {

        // Harga kopi disimpan sebagai nilai tetap.
        private static final int HARGA_KOPI = 5000;
        // Begitu juga dengan harga teh.
        private static final int HARGA_TEH = 3000;
        // Transaksi baru dapat diskon kalau sudah mencapai angka ini.
        private static final int BATAS_DISKON = 50000;
        // Besar diskonnya sepuluh persen.
        private static final int PERSEN_DISKON = 10;
        // Total dulu dihitung dari jumlah kopi dan teh yang dibeli.
        private int hitungTotalHarga(int jumlahKopi, int jumlahTeh) {
            // Jumlah masing-masing barang dikalikan dengan harganya.
            return (jumlahKopi * HARGA_KOPI) + (jumlahTeh * HARGA_TEH);

        }

        // Diskon hanya muncul saat total belanja memenuhi syarat.
        private int hitungDiskon(int totalHarga) {

            // Cek dulu apakah totalnya cukup untuk mendapat diskon.
            if (totalHarga >= BATAS_DISKON) {

                // Ambil sepuluh persen dari total sebagai diskon.
                return totalHarga * PERSEN_DISKON / 100;

            }
            // Kalau belum cukup, tidak ada diskon yang diberikan.
            return 0;

        }
        // Tagihan akhir diperoleh setelah diskon dikurangkan.
        private int hitungTotalBayar(int totalHarga, int diskon) {
            // Kurangi total belanja dengan diskon yang sudah dihitung.
            return totalHarga - diskon;

        }

    }

    // Fungsi ini memastikan jumlah yang dimasukkan berupa angka bulat dan tidak negatif.
    private static int bacaJumlah(Scanner scanner, String namaBarang) {

        // Input akan ditanya lagi sampai pengguna memberi nilai yang sesuai.
        while (true) {

            // Tampilkan nama barang agar pengguna tahu apa yang harus diisi.
            System.out.print("Jumlah " + namaBarang + " : ");

            // Scanner memeriksa apakah data berikutnya memang angka bulat.
            if (scanner.hasNextInt()) {

                // Ambil angka yang sudah dipastikan valid.
                int jumlah = scanner.nextInt();

                // Jumlah barang tidak boleh bernilai negatif.
                if (jumlah >= 0) {

                    // Nilai ini aman untuk dipakai dalam perhitungan.
                    return jumlah;

                }

                // Beri tahu pengguna kalau angka negatif tidak diterima.
                System.out.println("Jumlah tidak boleh negatif.");

            } else {
                // Buang input yang salah agar tidak mengganggu pembacaan berikutnya.
                scanner.next();
                // Tampilkan pesan singkat untuk format yang tidak sesuai.
                System.out.println("Input harus berupa bilangan bulat.");

            }

        }

    }

    // Semua hasil ditulis dengan susunan yang mudah dibaca.
    private static void tampilkanHasil(int jumlahKopi, int jumlahTeh, int totalHarga, int diskon, int totalBayar) {

        // Cetak berapa kopi yang masuk dalam pesanan.
        System.out.println("Jumlah kopi     : " + jumlahKopi);
        // Tampilkan jumlah teh pada baris berikutnya.
        System.out.println("Jumlah teh      : " + jumlahTeh);
        // Beri tahu total belanja sebelum potongan dihitung.
        System.out.println("Total harga     : Rp" + totalHarga);
        // Tunjukkan besarnya diskon yang didapat.
        System.out.println("Diskon          : Rp" + diskon);
        // Baris terakhir adalah nominal yang benar-benar harus dibayar.
        System.out.println("Total bayar     : Rp" + totalBayar);

    }

    // main mengatur seluruh alur, dari input sampai hasil akhir.
    public static void main(String[] args) {

        // Siapkan Scanner untuk membaca data yang diketik di terminal.
        Scanner scanner = new Scanner(System.in);
        // Objek ini akan menangani semua perhitungan kasir.
        WarungKopi warung = new WarungKopi();
        // Minta jumlah kopi dan pastikan datanya valid.
        int jumlahKopi = bacaJumlah(scanner, "kopi");
        // Lakukan hal yang sama untuk teh.
        int jumlahTeh = bacaJumlah(scanner, "teh");
        // Hitung total belanja berdasarkan banyaknya barang.
        int totalHarga = warung.hitungTotalHarga(jumlahKopi, jumlahTeh);
        // Tentukan apakah belanja ini berhak mendapat diskon.
        int diskon = warung.hitungDiskon(totalHarga);
        // Setelah diskon diketahui, hitung tagihan akhirnya.
        int totalBayar = warung.hitungTotalBayar(totalHarga, diskon);
        // Keluarkan ringkasan perhitungan untuk dilihat pengguna.
        tampilkanHasil(jumlahKopi, jumlahTeh, totalHarga, diskon, totalBayar);
        // Tutup Scanner setelah semua input selesai dibaca.
        scanner.close();

    }

}
