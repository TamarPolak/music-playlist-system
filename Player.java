import java.util.concurrent.atomic.AtomicInteger;          
import java.util.concurrent.atomic.AtomicReference;        

public class Player {
    private static volatile Player instance;              

    private Player() { }                                    

    public static Player getInstance() {                    
        if (instance == null) {                             // first check (no lock)
            synchronized (Player.class) {                   // synchronized block for thread safety
                if (instance == null) {                     // second check (inside the lock)
                    instance = new Player();                
                }
            }
        }
        return instance;                                  
    }
    // head of a lock-free linked list
    private final AtomicReference<Link> head =             
            new AtomicReference<>(null);
    // counts total operations
    private static final AtomicInteger ORDER =              
            new AtomicInteger(0);
    // add a new song to the list
    public int add(Song s) {                                
        Link prevHead, newHead;                             
        do {                                                
            prevHead = head.get();                          
            newHead = new Link(s, prevHead);                
        } while (!head.compareAndSet(prevHead, newHead));   
        return ORDER.incrementAndGet();                    
    }

    public int remove() {                                   
        Link prevHead, newHead;                             

        while (true) {                                     
            prevHead = head.get();                         
            if (prevHead == null) {                         
                if (Thread.currentThread().isInterrupted()) { 
                    return ORDER.incrementAndGet();          
                }
                Thread.yield();                              
                continue;                                   
            }
            newHead = prevHead.getNext();                    
            // try to replace old head
            if (head.compareAndSet(prevHead, newHead)) {     
                return ORDER.incrementAndGet();              
            }
           
        }
    }
    // count all nodes in the list
    public int size() {                                   
        int count = 0;                                      
        Link current = head.get();                          
        while (current != null) {                           
            count++;                                        
            current = current.getNext();                    
        }
        return count;                                      
    }
}