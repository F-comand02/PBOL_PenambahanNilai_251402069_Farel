// Program ini menghitung biaya parkir untuk motor di kampus.
public class Soal3FYH {

    // Aturan tarif dipisahkan agar mudah dibaca dan dirawat.
    private static final class TarifParkir {
        // Jam pertama punya tarif sendiri.
        private static final int TARIF_JAM_PERTAMA = 3000;
        // Jam tambahan dikenai tarif yang lebih rendah.
        private static final int TARIF_JAM_BERIKUTNYA = 2000;
        // Biaya parkir dibatasi supaya tidak melewati maksimum harian.
        private static final int BATAS_BIAYA = 15000;
        // Durasi parkir menjadi dasar untuk menentukan biaya.
        private int hitungBiaya(int jam) {

            // Parkir kurang dari satu jam dianggap durasi yang tidak valid.
            if (jam <= 0) {

                // Beri pesan yang jelas kalau durasi yang diberikan salah.
                throw new IllegalArgumentException("Jam parkir harus minimal 1.");

            }

            // Mulai dari tarif jam pertama.
            int biaya = TARIF_JAM_PERTAMA;
            // Tambahkan tarif untuk setiap jam sesudah jam pertama.
            biaya += (jam - 1) * TARIF_JAM_BERIKUTNYA;
            // Ambil angka yang lebih kecil antara hasil hitung dan batas harian.
            return Math.min(biaya, BATAS_BIAYA);

        }

    }

    // Ringkasan biaya tiap motor serta pendapatan total ditampilkan di sini.
    private static void tampilkanHasil(int[] durasi, int[] biaya, int totalPendapatan) {

        // Setiap motor diproses satu per satu untuk dicetak.
        for (int i = 0; i < durasi.length; i++) {

            // Nomor motor, lama parkir, dan biayanya ditulis dalam satu baris.
            System.out.println("Motor " + (i + 1) + " (" + durasi[i] + " jam) : Rp" + biaya[i]);

        }
        // Setelah semua motor ditampilkan, tampilkan total pendapatannya.
        System.out.println("Total pendapatan : Rp" + totalPendapatan);

    }

    // main mengatur perhitungan untuk tiga motor.
    public static void main(String[] args) {

        // Durasi parkir ketiga motor disimpan dalam array.
        int[] durasi = {1, 4, 10};
        // Siapkan tempat untuk menyimpan biaya masing-masing motor.
        int[] biaya = new int[durasi.length];
        // Objek tarif digunakan untuk menghitung setiap biaya.
        TarifParkir tarif = new TarifParkir();
        // Total pendapatan dimulai dari nol.
        int totalPendapatan = 0;

        // Setiap durasi akan diproses menggunakan metode yang sama.
        for (int i = 0; i < durasi.length; i++) {

            // Hitung biaya motor yang sedang diperiksa.
            biaya[i] = tarif.hitungBiaya(durasi[i]);

            // Tambahkan biaya itu ke pendapatan keseluruhan.
            totalPendapatan += biaya[i];

        }
        // Cetak hasil perhitungan setelah semua motor selesai diproses.
        tampilkanHasil(durasi, biaya, totalPendapatan);

    }

}
