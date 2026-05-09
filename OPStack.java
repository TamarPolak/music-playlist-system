import java.util.ArrayList;
import java.util.List;

public class OPStack implements Stack<OP> {
    private static volatile OPStack singleton; // holds the single shared instance

    private OPStack() { } // private constructor to enforce singleton pattern

    public static OPStack getInstance() {
        // double-checked locking for thread-safe singleton
        if (singleton == null) {
            synchronized (OPStack.class) {
                if (singleton == null) {
                    singleton = new OPStack();
                }
            }
        }
        return singleton;
    }

    // main stack that stores OP objects
    private List<OP> operations = new ArrayList<>();

    // lists used to link each OP with its FutureImpl
    private final List<OP> registeredOps = new ArrayList<>();
    private final List<FutureImpl> relatedFutures = new ArrayList<>();

    @Override
    public synchronized FutureImpl push(OP op) {
        // find if this OP already exists in the registry
        int index = -1;
        for (int i = 0; i < registeredOps.size(); i++) {
            if (registeredOps.get(i) == op) {
                index = i;
                break;
            }
        }

        // if found, use its existing Future; otherwise create a new one
        FutureImpl future;
        if (index >= 0) {
            future = relatedFutures.get(index);
        } else {
            future = new FutureImpl();
            registeredOps.add(op);
            relatedFutures.add(future);
        }

        // add OP to the stack and wake up waiting threads
        operations.add(op);
        notifyAll();
        return future;
    }

    @Override
    public synchronized OP pop() throws InterruptedException {
        // wait until there is at least one OP in the stack
        while (operations.isEmpty()) {
            wait();
        }
        // remove and return the last element (LIFO)
        int lastIdx = operations.size() - 1;
        return operations.remove(lastIdx);
    }

    @Override
    public synchronized boolean isEmpty() {
        // check if the stack is empty
        return operations.isEmpty();
    }

    @Override
    public void resolve(OP op, int val) {
        // find the matching FutureImpl for this OP
        FutureImpl future = null;
        for (int i = 0; i < registeredOps.size(); i++) {
            if (registeredOps.get(i) == op) {
                future = relatedFutures.get(i);
                break;
            }
        }
        // if found, resolve it with the given value
        if (future != null) {
            future.resolve(val);
        }
    }
}
