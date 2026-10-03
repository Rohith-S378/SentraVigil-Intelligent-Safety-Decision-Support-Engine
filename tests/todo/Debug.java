package todo;

public class Debug {
    public static void main(String[] args) {
        Todo t1 = Todo.of(1, "Buy milk");
        Todo t2 = Todo.of(2, "Read \"book\"").withCompleted(true);
        String json = Json.toJson(java.util.List.of(t1, t2));
        System.out.println("JSON: " + json);
        var parsed = Json.fromJson(json);
        System.out.println("Parsed size: " + parsed.size());
        for (Todo t : parsed) {
            System.out.println("  id=" + t.id() + " text=" + t.text() + " completed=" + t.completed());
        }
    }
}
