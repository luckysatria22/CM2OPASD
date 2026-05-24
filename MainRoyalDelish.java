import java.util.Scanner;

public class MainRoyalDelish {

    static int counterAntrian = 0;
    static int counterPesanan = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList ll = new LinkedList();

        ll.addAntrian("Budi Santoso",  "081111111111", nomorAntrian());
        ll.addAntrian("Ani Rahayu",    "082222222222", nomorAntrian());
        ll.addAntrian("Candra Wijaya", "083333333333", nomorAntrian());
        ll.addAntrian("Dewi Lestari",  "084444444444", nomorAntrian());

        int pilihan;
        do {
            System.out.println("\n  ===================================");
            System.out.println("     ROYAL DELISH - SISTEM ANTRIAN");
            System.out.println("  ===================================");
            System.out.println("  1. Tambah Antrian");
            System.out.println("  2. Cetak Antrian");
            System.out.println("  3. Hapus Antrian & Input Pesanan");
            System.out.println("  4. Laporan Pesanan & Total Pendapatan");
            System.out.println("  0. Keluar");
            System.out.println("  -----------------------------------");
            System.out.print("  Pilihan : ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1: {
                    System.out.print("  Nama Pembeli : ");
                    String nama = sc.nextLine();
                    System.out.print("  No. HP       : ");
                    String hp   = sc.nextLine();
                    String noAnt = nomorAntrian();
                    ll.addAntrian(nama, hp, noAnt);
                    System.out.println("  Berhasil! No. Antrian: " + noAnt);
                    break;
                }
                case 2: {
                    if (ll.isEmptyAntrian()) {
                        System.out.println("\n  Antrean kosong.");
                    } else {
                        System.out.println("\n  ======= DAFTAR ANTREAN =======");
                        ll.printAntrian();
                    }
                    break;
                }
                case 3: {
                    if (ll.isEmptyAntrian()) {
                        System.out.println("\n  Antrean kosong.");
                        break;
                    }
                    System.out.println("\n  ======= DAFTAR ANTREAN =======");
                    ll.printAntrian();
                    System.out.print("\n  No. Antrian yang dilayani : ");
                    String noAnt = sc.nextLine();
                    ll.searchAntrian(noAnt);
                    ll.removeAntrian(noAnt);
                    System.out.println("  Antrean No. " + noAnt + " selesai dilayani.");
                    System.out.println("\n  Masukkan pesanan:");
                    String lanjut = "y";
                    while (lanjut.equalsIgnoreCase("y")) {
                        System.out.print("  Nama Pesanan : ");
                        String nm  = sc.nextLine();
                        System.out.print("  Harga        : Rp ");
                        int    hrg = sc.nextInt();
                        sc.nextLine();
                        ll.addPesanan(++counterPesanan, nm, hrg);
                        System.out.println("  Pesanan dicatat.");
                        System.out.print("  Tambah pesanan lagi? (y/n) : ");
                        lanjut = sc.nextLine();
                    }
                    break;
                }
                case 4: {
                    if (ll.isEmptyPesanan()) {
                        System.out.println("\n  Belum ada pesanan.");
                        break;
                    }
                    sortPesanan(ll);
                    System.out.println("\n  ======= LAPORAN PESANAN (A-Z) =======");
                    System.out.println("  Kode | Nama Pesanan | Harga");
                    System.out.println("  ----------------------------------------");
                    ll.printPesanan();
                    System.out.println("  ----------------------------------------");
                    System.out.println("  TOTAL PENDAPATAN: Rp " + totalPendapatan(ll));
                    break;
                }
                case 0: {
                    System.out.println("\n  Program selesai.");
                    break;
                }
                default:
                    System.out.println("\n  Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        sc.close();
    }

    static String nomorAntrian() {
        counterAntrian++;
        return String.valueOf(counterAntrian);
    }

    static void sortPesanan(LinkedList ll) {
        boolean swap = true;
        while (swap) {
            swap = false;
            for (int i = 0; i < ll.sizePesanan() - 1; i++) {
                Pesanan a = ll.getIndexPesanan(i);
                Pesanan b = ll.getIndexPesanan(i + 1);
                if (a.namaPesanan.compareToIgnoreCase(b.namaPesanan) > 0) {
                    int    tmpKode  = a.kodePesanan;
                    String tmpNama  = a.namaPesanan;
                    int    tmpHarga = a.harga;
                    a.kodePesanan   = b.kodePesanan;
                    a.namaPesanan   = b.namaPesanan;
                    a.harga         = b.harga;
                    b.kodePesanan   = tmpKode;
                    b.namaPesanan   = tmpNama;
                    b.harga         = tmpHarga;
                    swap = true;
                }
            }
        }
    }

    static int totalPendapatan(LinkedList ll) {
        int total = 0;
        for (int i = 0; i < ll.sizePesanan(); i++) {
            total += ll.getIndexPesanan(i).harga;
        }
        return total;
    }
}