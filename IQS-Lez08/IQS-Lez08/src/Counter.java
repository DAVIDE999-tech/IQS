public class Counter {
    private int value; // Variabile di istanza che contiene il numero di persone

    public Counter() {
        value = 0;
    }

    public Counter(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void click() {
        value++;
    }
}
