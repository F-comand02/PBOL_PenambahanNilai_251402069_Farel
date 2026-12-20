// Program ini mengolah hasil kuis milik Andi.
public class Soal2FYH {

    // Data dan cara menghitung nilainya disimpan dalam kelas khusus.
    private static final class NilaiKuis {

        // Lima nilai kuis disimpan dalam satu array.
        private final int[] nilai;
        // Saat objek dibuat, daftar nilai Andi langsung diterima.
        private NilaiKuis(int[] nilai) {

            // Salinan dibuat agar perubahan array luar tidak memengaruhi objek.
            this.nilai = nilai.clone();

        }
        // Semua nilai dijumlahkan untuk kebutuhan perhitungan berikutnya.
        private int hitungJumlah() {

            // Mulai dari nol, lalu tambahkan satu per satu.
            int jumlah = 0;

            // Lewati setiap elemen array dengan perulangan.
            for (int i = 0; i < nilai.length; i++) {

                // Tambahkan nilai yang sedang diperiksa ke jumlah sementara.
                jumlah += nilai[i];

            }

            // Setelah selesai, kirim hasil penjumlahannya.
            return jumlah;

        }
        // Rata-rata didapat dengan membagi jumlah nilai dan banyaknya data.
        private double hitungRataRata() {

            // Casting ke double membuat hasil pembagian tetap punya angka desimal.
            return (double) hitungJumlah() / nilai.length;

        }
        // Nilai terbesar dicari dengan membandingkan tiap elemen.
        private int cariNilaiTertinggi() {

            // Elemen pertama dijadikan patokan sementara.
            int tertinggi = nilai[0];

            // Mulai dari elemen kedua, bandingkan sisanya dengan patokan.
            for (int i = 1; i < nilai.length; i++) {

                // Kalau ketemu angka yang lebih besar, jadikan itu patokan baru.
                if (nilai[i] > tertinggi) {

                    // Simpan angka terbesar yang baru ditemukan.
                    tertinggi = nilai[i];

                }

            }

            // Nilai terbesar akhirnya dikembalikan ke pemanggil.
            return tertinggi;

        }
        // Untuk nilai terendah, prosesnya mirip, tetapi mencari angka paling kecil.
        private int cariNilaiTerendah() {

            // Ambil elemen pertama sebagai pembanding awal.
            int terendah = nilai[0];

            // Telusuri elemen berikutnya satu per satu.
            for (int i = 1; i < nilai.length; i++) {

                // Angka yang lebih kecil akan menggantikan pembanding lama.
                if (nilai[i] < terendah) {

                    // Catat nilai terendah yang baru.
                    terendah = nilai[i];

                }

            }

            // Kembalikan angka paling kecil yang sudah ditemukan.
            return terendah;

        }
        // Status kelulusan ditentukan dari rata-rata yang diperoleh.
        private String tentukanStatus(double rataRata) {

            // Rata-rata 70 atau lebih berarti syarat terpenuhi.
            if (rataRata >= 70.0) {

                // Jika memenuhi syarat, Andi dinyatakan lulus.
                return "Lulus";

            }

            // Nilai di bawah batas akan masuk kategori remedial.
            return "Remedial";

        }

    }
    // Ringkasan hasil ditampilkan dalam format yang mudah dibaca.
    private static void tampilkanHasil(double rataRata, int tertinggi, int terendah, String status) {
        // Tulis rata-rata kuis pada baris pertama.
        System.out.println("Rata-rata      : " + rataRata);
        // Setelah itu, tampilkan nilai paling tinggi.
        System.out.println("Nilai tertinggi: " + tertinggi);
        // Nilai terendah ditunjukkan pada baris berikutnya.
        System.out.println("Nilai terendah : " + terendah);
        // Terakhir, tampilkan apakah Andi lulus atau perlu remedial.
        System.out.println("Status         : " + status);

    }

    // main menjalankan semua proses hitung lalu mencetak hasilnya.
    public static void main(String[] args) {

        // Data kuis Andi disiapkan sesuai soal.
        int[] dataNilai = {70, 85, 90, 60, 75};
        // Buat objek untuk mengolah data tersebut.
        NilaiKuis kuis = new NilaiKuis(dataNilai);
        // Hitung rata-rata dari lima nilai yang tersedia.
        double rataRata = kuis.hitungRataRata();
        // Cari angka terbesar dalam daftar nilai.
        int tertinggi = kuis.cariNilaiTertinggi();
        // Temukan angka terkecilnya juga.
        int terendah = kuis.cariNilaiTerendah();
        // Bandingkan rata-rata dengan batas kelulusan.
        String status = kuis.tentukanStatus(rataRata);
        // Cetak semua hasil yang sudah dihitung.
        tampilkanHasil(rataRata, tertinggi, terendah, status);

    }

}
