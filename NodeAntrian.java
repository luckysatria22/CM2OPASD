public class NodeAntrian {
    Pembeli data;
    NodeAntrian prev, next;

    public NodeAntrian(Pembeli data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
