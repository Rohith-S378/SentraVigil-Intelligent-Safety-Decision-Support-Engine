package todo;

/**
 * Minimal verification for Todo record — run via:
 *   javac -d out --release 17 -sourcepath src tests/todo/TodoVerify.java
 *   java -cp out todo.TodoVerify
 */
public class TodoVerify {

    static void assertEqual(boolean cond, String msg) {
        if (!cond) throw new AssertionError("FAIL: " + msg);
    }

    public static void main(String[] args) {
        Todo t = Todo.of(1, "Buy milk");
        assertEqual(t.id() == 1, "id should be 1");
        assertEqual(t.text().equals("Buy milk"), "text should match");
        assertEqual(!t.completed(), "should not be completed initially");
        assertEqual(t.createdAt().length() > 0, "createdAt should be populated");

        Todo done = t.withCompleted(true);
        assertEqual(done.completed(), "withCompleted(true) should set completed");
        assertEqual(!t.completed(), "original should remain unchanged (immutable)");
        assertEqual(done.id() == t.id(), "id should persist through withCompleted");
        assertEqual(done.text().equals(t.text()), "text should persist through withCompleted");

        System.out.println("PASS: Todo record verified");
    }
}
