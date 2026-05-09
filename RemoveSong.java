public class RemoveSong implements Runnable {

    @Override
    public void run() {
        OPStack opStack = OPStack.getInstance();
        Player musicPlayer = Player.getInstance();

        while (!Thread.currentThread().isInterrupted()) {
            try {
                // Fetch an operation from the stack
                OP operation = opStack.pop();

                if (operation.getOp() == OP.REMOVE) {
                    // If it's a REMOVE operation, remove the head from the player
                    int sequence = musicPlayer.remove();
                    opStack.resolve(operation, sequence); // Mark completion with the sequence/order
                } else {
                    // Not a REMOVE operation → push it back and let others run
                    opStack.push(operation);
                    Thread.yield();
                }
            } catch (InterruptedException e) {
                // Preserve interruption status and exit the loop
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
