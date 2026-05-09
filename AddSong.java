public class AddSong implements Runnable {

    @Override
    public void run() {
        OPStack opStack = OPStack.getInstance();
        Player musicPlayer = Player.getInstance();

        while (!Thread.currentThread().isInterrupted()) {
            try {
                // Fetch an operation from the stack
                OP operation = opStack.pop();

                if (operation.getOp() == OP.ADD) {
                    // If it's an ADD operation, add a new song to the player
                    int sequence = musicPlayer.add(new Song());
                    opStack.resolve(operation, sequence); // Mark the operation as completed
                } else {
                    // If it's not an ADD operation, push it back onto the stack
                    opStack.push(operation);
                    Thread.yield();
                }
            } catch (InterruptedException e) {
                // Preserve the interruption status and stop the loop
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
