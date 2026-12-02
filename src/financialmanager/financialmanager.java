package financialmanager;
import java.util.Scanner;

public class financialmanager {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // TIPE DATA DAN VARIABEL
        double totalPemasukan = 0;
        double totalPengeluaran = 0;
        double nominal;
        double saldo;

        int pilihan;
        int jumlahTransaksi = 0;

        String keterangan;
        boolean berjalan = true;

        // MENU UTAMA
        while (berjalan) {

            System.out.println("\n==================================");
            System.out.println("     PERSONAL FINANCIAL MANAGER");
            System.out.println("==================================");
            System.out.println("1. Tambah Pemasukan");
            System.out.println("2. Tambah Pengeluaran");
            System.out.println("3. Lihat Ringkasan Keuangan");
            System.out.println("4. Keluar");
            System.out.println("----------------------------------");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    System.out.print("Keterangan pemasukan: ");
                    keterangan = input.nextLine();

                    System.out.print("Nominal pemasukan: Rp ");
                    nominal = input.nextDouble();
                    input.nextLine();

                    if (nominal > 0) {
                        totalPemasukan = totalPemasukan + nominal;
                        jumlahTransaksi++;

                        System.out.println("Pemasukan berhasil ditambahkan!");
                    } else {
                        System.out.println("Nominal harus lebih dari 0!");
                    }
                    break;

                case 2:
                    System.out.print("Keterangan pengeluaran: ");
                    keterangan = input.nextLine();

                    System.out.print("Nominal pengeluaran: Rp ");
                    nominal = input.nextDouble();
                    input.nextLine();

                    if (nominal > 0) {
                        totalPengeluaran =
                                totalPengeluaran + nominal;
                        jumlahTransaksi++;

                        System.out.println("Pengeluaran berhasil ditambahkan!");
                    } else {
                        System.out.println("Nominal harus lebih dari 0!");
                    }
                    break;

                case 3:
                    saldo = totalPemasukan - totalPengeluaran;

                    System.out.println("\n==================================");
                    System.out.println("       RINGKASAN KEUANGAN");
                    System.out.println("==================================");
                    System.out.println("Total Pemasukan    : Rp "
                            + totalPemasukan);
                    System.out.println("Total Pengeluaran  : Rp "
                            + totalPengeluaran);
                    System.out.println("Saldo Akhir        : Rp " + saldo);
                    System.out.println("Jumlah Transaksi   : "
                            + jumlahTransaksi);
                    System.out.println("==================================");
                    break;

                case 4:
                    berjalan = false;
                    System.out.println("Terima kasih telah menggunakan");
                    System.out.println("Personal Financial Manager!");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }
        }

        input.close();
    }
}
