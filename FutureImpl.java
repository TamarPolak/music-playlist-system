public final class FutureImpl implements Future {
    private int value;
    private boolean resolved = false;

    public synchronized int get() {
        while (!resolved) {
            try { wait(); }
            catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
        }
        return value;
    }

    public synchronized void resolve(int val) {
        if (resolved) return;
        value = val;
        resolved = true;
        notifyAll();
    }
}
