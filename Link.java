public class Link {
    private Link next;
    private Song song;  

    public Link() {}

    public Link(Song s, Link n) {
        this.song = s;
        this.next = n;
    }

    public Link getNext() { return next; }
    public void setNext(Link next) { this.next = next; }

    public Song getSong() { return song; }
    public void setSong(Song song) { this.song = song; }
}
