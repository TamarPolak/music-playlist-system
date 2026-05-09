public interface Stack<E> {
    public Future push(E e) throws InterruptedException;
    public E pop() throws InterruptedException;
    boolean isEmpty();
    public void resolve(E e, int i);
}