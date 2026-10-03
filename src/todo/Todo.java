package todo;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public record Todo(
    int id,
    String text,
    boolean completed,
    String createdAt
) {
    public static Todo of(int id, String text) {
        return new Todo(id, text, false,
            ZonedDateTime.now().format(DateTimeFormatter.ISO_INSTANT));
    }

    public Todo withCompleted(boolean completed) {
        return new Todo(id, text, completed, createdAt);
    }
}
