import java.io.*;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static Menu menu = new Menu();
    static Pesanan pesanan = new Pesanan();

    public static void main(String[] args) {

        // menu awal
        menu.tambahMenu(
                new Makanan(
                        "Nasi Padang",
                        25000,
                        "Makanan Berat"));

        menu.tambahMenu(
                new Makanan(
                        "Ayam Geprek",
                        20000,
                        "Pedas"));

        menu.tambahMenu(
                new Minuman(
                        "Es Teh",
                        8000,
                        "Dingin"));

        menu.tambahMenu(
                new Minuman(
                        "Jus Alpukat",
                        15000,
                        "Jus"));

        while (true) {

            System.out.println("\n===== MENU UTAMA =====");
            System.out.println("1. Tambah Makanan");
            System.out.println("2. Tambah Minuman");
            System.out.println("3. Tambah Diskon");
            System.out.println("4. Tampilkan Menu");
            System.out.println("5. Pesan Menu");
            System.out.println("6. Cetak Struk");
            System.out.println("7. Simpan Menu");
            System.out.println("8. Muat Menu");
            System.out.println("9. Simpan Struk");
            System.out.println("10. Keluar");

            System.out.print("Pilih : ");

            try {

                int pilih =
                        Integer.parseInt(
                                input.nextLine());

                switch (pilih) {

                    case 1:
                        tambahMakanan();
                        break;

                    case 2:
                        tambahMinuman();
                        break;

                    case 3:
                        tambahDiskon();
                        break;

                    case 4:
                        menu.tampilkanMenu();
                        break;

                    case 5:
                        pesanMenu();
                        break;

                    case 6:
                        pesanan.tampilkanStruk();
                        break;

                    case 7:
                        simpanMenu();
                        break;

                    case 8:
                        muatMenu();
                        break;

                    case 9:
                        simpanStruk();
                        break;

                    case 10:
                        System.exit(0);

                    default:
                        System.out.println(
                                "Pilihan tidak valid");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input harus angka!");
            }
        }
    }

    static void tambahMakanan() {

        System.out.print("Nama : ");
        String nama = input.nextLine();

        System.out.print("Harga : ");
        double harga =
                Double.parseDouble(
                        input.nextLine());

        System.out.print("Jenis : ");
        String jenis =
                input.nextLine();

        menu.tambahMenu(
                new Makanan(
                        nama,
                        harga,
                        jenis));
    }

    static void tambahMinuman() {

        System.out.print("Nama : ");
        String nama = input.nextLine();

        System.out.print("Harga : ");
        double harga =
                Double.parseDouble(
                        input.nextLine());

        System.out.print("Jenis : ");
        String jenis =
                input.nextLine();

        menu.tambahMenu(
                new Minuman(
                        nama,
                        harga,
                        jenis));
    }

    static void tambahDiskon() {

        System.out.print("Nama Diskon : ");
        String nama =
                input.nextLine();

        System.out.print("Persentase : ");
        double diskon =
                Double.parseDouble(
                        input.nextLine());

        pesanan.tambahPesanan(
                new Diskon(
                        nama,
                        diskon));
    }

    static void pesanMenu() {

        menu.tampilkanMenu();

        try {

            System.out.print(
                    "Nomor menu : ");

            int nomor =
                    Integer.parseInt(
                            input.nextLine());

            MenuItem item =
                    menu.getMenu(
                            nomor - 1);

            pesanan.tambahPesanan(item);

            System.out.println(
                    "Pesanan berhasil ditambahkan");

        } catch (Exception e) {

            System.out.println(
                    "Menu tidak ditemukan");
        }
    }

    static void simpanMenu() {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(
                                    "menu.txt"));

            for (MenuItem item :
                    menu.getDaftarMenu()) {

                bw.write(
                        item.getNama()
                                + ";"
                                + item.getHarga()
                                + ";"
                                + item.getKategori());

                bw.newLine();
            }

            bw.close();

            System.out.println(
                    "Menu berhasil disimpan");

        } catch (IOException e) {

            System.out.println(
                    "Gagal menyimpan file");
        }
    }

    static void muatMenu() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "menu.txt"));

            String baris;

            while ((baris = br.readLine())
                    != null) {

                System.out.println(baris);
            }

            br.close();

        } catch (IOException e) {

            System.out.println(
                    "File tidak ditemukan");
        }
    }

    static void simpanStruk() {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(
                                    "struk.txt"));

            bw.write(
                    "Total : Rp"
                            + pesanan.hitungTotal());

            bw.close();

            System.out.println(
                    "Struk berhasil disimpan");

        } catch (IOException e) {

            System.out.println(
                    "Gagal menyimpan struk");
        }
    }
}