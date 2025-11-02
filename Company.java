class Company {
    int n;

    synchronized public void produced_item(int n) {
        this.n = n;
        System.out.println("produced : " + this.n);
    }

    synchronized public int consume_item() {
        System.out.println("consume : " + this.n);
        return this.n;
    }
}
