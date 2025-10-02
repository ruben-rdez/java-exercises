package todocode;

class Counter {
    int count;

    Counter(int count) {
        this.count = count;
    }

    static void increment(Counter c) {
        c.count++;
        c = null;
    }

    public static void main(String[] args) {
        Counter c1 = new Counter(5);
        increment(c1);
        System.out.println("Counter value: " + c1.count);
    }
}

