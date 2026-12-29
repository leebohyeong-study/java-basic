package ex11;

public class BookNotFoundException extends RuntimeException {
    BookNotFoundException(long id) {
        super("책을 찾을 수 없습니다." + id);
    }
}
