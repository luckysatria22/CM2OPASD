public class LinkedList {
    NodePesanan headPesanan;
    NodePesanan tailPesanan;
    int sizePesanan;

    NodeAntrian headAntrian;
    NodeAntrian tailAntrian;    
    int sizeAntrian;

    public LinkedList() {
        this.headPesanan = null;
        this.tailPesanan = null;
        this.sizePesanan = 0;

        this.headAntrian = null;
        this.tailAntrian = null;
        this.sizeAntrian = 0;
    }

    public boolean isEmptyPesanan() {
        return sizePesanan == 0;
    }

    public boolean isEmptyAntrian() {
        return sizeAntrian == 0;
    }

    public int sizePesanan() {
        return sizePesanan;
    }

    public int sizeAntrian() {
        return sizeAntrian;
    }

    public void addFirstPesanan(Pesanan data) {
        NodePesanan newNode = new NodePesanan(data);
        if (isEmptyPesanan()) {
            headPesanan = tailPesanan = newNode;
        } else {
            newNode.next = headPesanan;
            headPesanan.prev = newNode;
            headPesanan = newNode;
        }
        sizePesanan++;
    }

    public void addLastPesanan(Pesanan data) {
        NodePesanan newNode = new NodePesanan(data);
        if (isEmptyPesanan()) {
            headPesanan = tailPesanan = newNode;
        } else {
            tailPesanan.next = newNode;
            newNode.prev = tailPesanan;
            tailPesanan = newNode;
        }
        sizePesanan++;
    }

    public void addFirstAntrian(Pembeli data) {
        NodeAntrian newNode = new NodeAntrian(data);
        if (isEmptyAntrian()) {
            headAntrian = tailAntrian = newNode;
        } else {
            newNode.next = headAntrian;
            headAntrian.prev = newNode;
            headAntrian = newNode;
        }
        sizeAntrian++;
    }

    public void addLastAntrian(Pembeli data) {
        NodeAntrian newNode = new NodeAntrian(data);
        if (isEmptyAntrian()) {
            headAntrian = tailAntrian = newNode;
        } else {
            tailAntrian.next = newNode;
            newNode.prev = tailAntrian;
            tailAntrian = newNode;
        }
        sizeAntrian++;
    }

    public void addPesanan(int kodePesanan, String namaPesanan, int harga) {
        Pesanan newPesanan = new Pesanan(kodePesanan, namaPesanan, harga);
        addLastPesanan(newPesanan);
    }

    public void addAntrian(String namaPembeli, String noHP, String noAntrian) {
        Pembeli newPembeli = new Pembeli(namaPembeli, noHP, noAntrian);
        addLastAntrian(newPembeli);
    }

    public void addAfterPesanan(int kodePesanan, String namaPesanan, int harga, int afterKodePesanan) {
        Pesanan newPesanan = new Pesanan(kodePesanan, namaPesanan, harga);
        NodePesanan current = headPesanan;
        while (current != null && current.data.kodePesanan != afterKodePesanan) {
            current = current.next;
        }
        if (current != null) {
            NodePesanan newNode = new NodePesanan(newPesanan);
            newNode.prev = current;
            newNode.next = current.next;
            if (current.next != null) {
                current.next.prev = newNode;
            } else {
                tailPesanan = newNode;
            }
            current.next = newNode;
            sizePesanan++;
        }
    }

    public void addAfterAntrian(String namaPembeli, String noHP, String noAntrian, String afterNoAntrian) {
        Pembeli newPembeli = new Pembeli(namaPembeli, noHP, noAntrian);
        NodeAntrian current = headAntrian;
        while (current != null && !current.data.noAntrian.equals(afterNoAntrian)) {
            current = current.next;
        }
        if (current != null) {
            NodeAntrian newNode = new NodeAntrian(newPembeli);
            newNode.prev = current;
            newNode.next = current.next;
            if (current.next != null) {
                current.next.prev = newNode;
            } else {
                tailAntrian = newNode;
            }
            current.next = newNode;
            sizeAntrian++;
        }
    }

    public void removeFirstPesanan() {
        if (!isEmptyPesanan()) {
            if (headPesanan == tailPesanan) {
                headPesanan = tailPesanan = null;
            } else {
                headPesanan = headPesanan.next;
                headPesanan.prev = null;
            }
            sizePesanan--;
        }
    }

    public void removeFirstAntrian() {
        if (!isEmptyAntrian()) {
            if (headAntrian == tailAntrian) {
                headAntrian = tailAntrian = null;
            } else {
                headAntrian = headAntrian.next;
                headAntrian.prev = null;
            }
            sizeAntrian--;
        }
    }

    public void removeLastPesanan() {
        if (!isEmptyPesanan()) {
            if (headPesanan == tailPesanan) {
                headPesanan = tailPesanan = null;
            } else {
                tailPesanan = tailPesanan.prev;
                tailPesanan.next = null;
            }
            sizePesanan--;
        }
    }

    public void removeLastAntrian() {
        if (!isEmptyAntrian()) {
            if (headAntrian == tailAntrian) {
                headAntrian = tailAntrian = null;
            } else {
                tailAntrian = tailAntrian.prev;
                tailAntrian.next = null;
            }
            sizeAntrian--;
        }
    }

    public void removeAfterPesanan(int afterKodePesanan) {
        NodePesanan current = headPesanan;
        while (current != null && current.data.kodePesanan != afterKodePesanan) {
            current = current.next;
        }
        if (current != null && current.next != null) {
            NodePesanan toRemove = current.next;
            current.next = toRemove.next;
            if (toRemove.next != null) {
                toRemove.next.prev = current;
            } else {
                tailPesanan = current;
            }
            sizePesanan--;
        }
    }

    public void removeAfterAntrian(String afterNoAntrian) {
        NodeAntrian current = headAntrian;
        while (current != null && !current.data.noAntrian.equals(afterNoAntrian)) {
            current = current.next;
        }
        if (current != null && current.next != null) {
            NodeAntrian toRemove = current.next;
            current.next = toRemove.next;
            if (toRemove.next != null) {
                toRemove.next.prev = current;
            } else {
                tailAntrian = current;
            }
            sizeAntrian--;
        }
    }

    public void removePesanan(int kodePesanan) {
        NodePesanan current = headPesanan;
        while (current != null && current.data.kodePesanan != kodePesanan) {
            current = current.next;
        }
        if (current != null) {
            if (current == headPesanan) {
                removeFirstPesanan();
            } else if (current == tailPesanan) {
                removeLastPesanan();
            } else {
                current.prev.next = current.next;
                current.next.prev = current.prev;
                sizePesanan--;
            }
        }
    }

    public void removeAntrian(String noAntrian) {
        NodeAntrian current = headAntrian;
        while (current != null && !current.data.noAntrian.equals(noAntrian)) {
            current = current.next;
        }
        if (current != null) {
            if (current == headAntrian) {
                removeFirstAntrian();
            } else if (current == tailAntrian) {
                removeLastAntrian();
            } else {
                current.prev.next = current.next;
                current.next.prev = current.prev;
                sizeAntrian--;
            }
        }
    }

    public void searchPesanan(int kodePesanan) {
        NodePesanan current = headPesanan;
        while (current != null) {
            if (current.data.kodePesanan == kodePesanan) {
                current.data.tampil();
                return;
            }
            current = current.next;
        }
        System.out.println("Pesanan dengan kode " + kodePesanan + " tidak ditemukan.");
    }

    public void searchAntrian(String noAntrian) {
        NodeAntrian current = headAntrian;
        while (current != null) {
            if (current.data.noAntrian.equals(noAntrian)) {
                current.data.tampil();
                return;
            }
            current = current.next;
        }
        System.out.println("Pembeli dengan no antrian " + noAntrian + " tidak ditemukan.");
    }

    public Pembeli getFirstPembeli() {
        if (!isEmptyAntrian()) {
            return headAntrian.data;
        }
        return null;
    }

    public Pesanan getFirstPesanan() {
        if (!isEmptyPesanan()) {
            return headPesanan.data;
        }
        return null;
    }

    public Pembeli getLastPembeli() {
        if (!isEmptyAntrian()) {
            return tailAntrian.data;
        }
        return null;
    }

    public Pesanan getLastPesanan() {
        if (!isEmptyPesanan()) {
            return tailPesanan.data;
        }
        return null;
    }

    public Pembeli getIndexPembeli(int index) {
        if (index < 0 || index >= sizeAntrian) {
            return null;
        }
        NodeAntrian current = headAntrian;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public Pesanan getIndexPesanan(int index) {
        if (index < 0 || index >= sizePesanan) {
            return null;
        }
        NodePesanan current = headPesanan;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public void printPesanan() {
        NodePesanan current = headPesanan;
        while (current != null) {
            current.data.tampil();
            current = current.next;
        }
    }

    public void printAntrian() {
        NodeAntrian current = headAntrian;
        while (current != null) {
            current.data.tampil();
            current = current.next;
        }
    }

    public void printPesananReverse() {
        NodePesanan current = tailPesanan;
        while (current != null) {
            current.data.tampil();
            current = current.prev;
        }
    }

    public void printAntrianReverse() {
        NodeAntrian current = tailAntrian;
        while (current != null) {
            current.data.tampil();
            current = current.prev;
        }
    }
}