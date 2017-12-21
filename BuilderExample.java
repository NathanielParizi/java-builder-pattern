import java.util.*;

public class BuilderExample {
    static final class Request {
        final String path;
        final Map<String,String> headers;

        private Request(Builder b) {
            path = b.path;
            headers = Collections.unmodifiableMap(new HashMap<>(b.headers));
        }
    }

    static class Builder {
        private final String path;
        private final Map<String,String> headers = new HashMap<>();

        Builder(String path) {
            if (!path.startsWith("/")) throw new IllegalArgumentException("Expected absolute path");
            this.path = path;
        }

        Builder header(String key, String value) {
            headers.put(key, value);
            return this;
        }

        Request build() { return new Request(this); }
    }

    public static void main(String[] args) throws Exception {
        System.out.println(new Builder("/books").header("Accept", "text/plain").build().headers);
    }
}
