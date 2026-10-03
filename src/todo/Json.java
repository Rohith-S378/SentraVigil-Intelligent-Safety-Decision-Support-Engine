package todo;

import java.util.*;
import java.util.regex.*;

public class Json {
    private static final String ESCAPE_REPLACE = "\\\\\\\""; // placeholder

    public static String toJson(List<Todo> todos) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < todos.size(); i++) {
            if (i > 0) sb.append(',');
            Todo t = todos.get(i);
            sb.append('{');
            sb.append("\"id\":").append(t.id());
            sb.append(",\"text\":\"").append(escape(t.text())).append("\"");
            sb.append(",\"completed\":").append(t.completed());
            sb.append(",\"createdAt\":\"").append(escape(t.createdAt())).append("\"");
            sb.append('}');
        }
        sb.append(']');
        return sb.toString();
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public static List<Todo> fromJson(String json) {
        List<Todo> list = new ArrayList<>();
        if (json == null) return list;
        json = json.trim();
        if (json.isEmpty() || json.equals("[]")) return list;
        // Match JSON objects; text values may contain escaped quotes \"
        Pattern p = Pattern.compile(
            "\\{\\s*" +
            "\"id\"\\s*:\\s*(\\d+)\\s*,\\s*" +
            "\"text\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"\\s*,\\s*" +
            "\"completed\"\\s*:\\s*(true|false)\\s*,\\s*" +
            "\"createdAt\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"\\s*" +
            "\\}");
        Matcher m = p.matcher(json);
        while (m.find()) {
            int id = Integer.parseInt(m.group(1));
            String text = unescape(m.group(2));
            boolean completed = Boolean.parseBoolean(m.group(3));
            String createdAt = unescape(m.group(4));
            list.add(new Todo(id, text, completed, createdAt));
        }
        return list;
    }

    private static String unescape(String s) {
        if (s == null) return "";
        return s.replace("\\\\", "\\").replace("\\\"", "\"");
    }
}
