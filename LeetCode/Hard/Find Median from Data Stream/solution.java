class MedianFinder {
    PriorityQueue<Double> pq1, pq2;

    public MedianFinder() {
        pq1 = new PriorityQueue<>((a, b) -> Double.compare(b, a));
        pq2 = new PriorityQueue<>();
    }

    public void addNum(int n) {
        double num = n;
        if (pq1.isEmpty() || num <= pq1.peek()) {
            pq1.add(num);
        } else {
            pq2.add(num);
        }
        if (pq1.size() < pq2.size()) {
            pq1.add(pq2.poll());
        } else if (pq1.size() > 1 + pq2.size()) {
            pq2.add(pq1.poll());
        }
    }

    public double findMedian() {
        if (pq1.size() == pq2.size()) {
            return (pq1.peek() + pq2.peek()) / 2.0;
        } else {
            return pq1.peek();
        }
    }
}