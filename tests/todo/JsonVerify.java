package todo;

import java.util.List;

/**
 * Verification for Json read/write — run via:
 *   javac -d out --release 17 -sourcepath src tests/todo/JsonVerify.java
 *   java -cp out todo.JsonVerify
 */
public class JsonVerify {

    static void assertEqual(boolean cond, String msg) {
        if (!cond) throw new AssertionError("FAIL: " + msg);
    }

    static void assertThrows(Class<? extends Throwable> exc, Runnable fn, String label) {
        try {
            fn.run();
            throw new AssertionError("Expected " + exc.getSimpleName() + " for: " + label);
        } catch (Throwable t) {
            if (!exc.isInstance(t)) throw new AssertionError(label + " — wrong exception: " + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }

    public static void main(String[] args) {
        // Round-trip
        Todo t1 = Todo.of(1, "Buy milk");
        Todo t2 = Todo.of(2, "Read \"book\"").withCompleted(true);
        List<Todo> original = List.of(t1, t2);
        String json = Json.toJson(original);
        List<Todo> parsed = Json.fromJson(json);
        assertEqual(parsed.size() == 2, "should parse 2 items");
        assertEqual(parsed.get(0).text().equals("Buy milk"), "text round-trip for t1");
        assertEqual(parsed.get(1).text().equals("Read \"book\""), "escaped quotes round-trip");
        assertEqual(parsed.get(1).completed(), "completed flag round-trip");
        System.out.println("PASS: Json round-trip verified, json=" + json);

        // Empty list
        assertEqual(Json.toJson(List.of()).equals("[]"), "empty list → []");
        assertEqual(Json.fromJson("[]").isEmpty(), "fromJson '[]' → empty");

        // Invalid/malformed input returns empty (no crash)
        assertEqual(Json.fromJson("{bad").isEmpty(), "malformed input → empty");
        assertEqual(Json.fromJson("not json at all").isEmpty(), "garbage input → empty");

        System.out.println("PASS: Json edge cases verified");
    }
}
