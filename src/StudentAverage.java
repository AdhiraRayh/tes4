import java.util.Scanner;

/**
 * Kelas StudentAverage digunakan untuk menghitung rata-rata nilai mahasiswa
 * dan menentukan grade berdasarkan nilai rata-rata.
 *
 * <p>Program ini akan meminta input berupa nama mahasiswa, jumlah mata kuliah,
 * dan nilai dari setiap mata kuliah. Setelah itu program akan menghitung rata-rata
 * dan menampilkan grade akhir.</p>
 *
 * @author AdhiraRayh
 * @version 1.0
 */


public class StudentAverage {
    /**nilai batas nilai a*/
    public static final int Nila = 80;
    /**nilai batas nilai b*/
    public static final int Nilb = 70;
    /**nilai batas nilai c*/
    public static final int Nilc = 60;
    /**
     * Method utama untuk menjalankan program StudentAverage.
     * @param args argumen dari command line
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);



        System.out.print("Masukkan nama mahasiswa: ");
        String Nama = input.nextLine();

        System.out.print("Masukkan jumlah mata kuliah: ");
        int Jumlah = input.nextInt();

        double total = 0;
        for (int i = 1; i <= Jumlah; i++) {
            System.out.print("Masukkan nilai ke-" + i + ": ");
            double n = input.nextDouble();
            total = total + n;
        }

        double Average = HasilAverage(total, Jumlah);
        System.out.println("\nNama: " + Nama);
        System.out.println("Jumlah Mata Kuliah: " + Jumlah);
        System.out.println("Nilai Rata-rata: " + Average);

        if (Average >= Nila) {
            System.out.println("Grade: A");
        } else if (Average >= Nilb) {
            System.out.println("Grade: B");
        } else if (Average >= Nilc) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Tidak Lulus");
        }

        input.close();
    }




    /**
     * Menghitung nilai rata-rata dari total nilai yang diberikan.
     *
     * @param total jumlah seluruh nilai mata kuliah
     * @param Jumlah jumlah mata kuliah
     * @return nilai rata-rata
     */
    private static double HasilAverage(double total, int Jumlah) {
        return total / Jumlah;
    }
}
