public class Pembeli {
    String namaPembeli;
    String noHP;
    String noAntrian;

    public Pembeli(String namaPembeli, String noHP, String noAntrian) {
        this.namaPembeli = namaPembeli;
        this.noHP = noHP;
        this.noAntrian = noAntrian;
    }

    public void tampil() {
        System.out.println("Nama Pembeli : " + namaPembeli);
        System.out.println("No. HP       : " + noHP);
        System.out.println("No. Antrian  : " + noAntrian);
        System.out.println("---------------------------------");
    }
}
