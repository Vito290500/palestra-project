package palestra;

public class PostiEsauritiException extends IllegalStateException {
    public PostiEsauritiException(String messaggio) {
        super(messaggio);
    }
}