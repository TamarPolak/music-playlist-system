public final class OP {
    public static  int ADD = 1;
    public static  int REMOVE = 2;

    private  int op;

    public OP(int op) {
        if (op != ADD && op != REMOVE) {
            throw new IllegalArgumentException("op must be 1 (ADD) or 2 (REMOVE)");
        }
        this.op = op;
    }

    public int getOp() { return op; }

    @Override
    public String toString() {
        return "OP{op=" + (op == ADD ? "ADD" : "REMOVE") + "}";
    }
}
