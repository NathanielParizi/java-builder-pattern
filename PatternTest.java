public class PatternTest extends BuilderExample {
    public static void main(String[] args) throws Exception {
        Builder b = new Builder("/books");
        Request first = b.header("Accept", "text/plain").build();
        b.header("Accept", "application/json");
        assert first.headers.get("Accept").equals("text/plain");
        try { new Builder("bad"); throw new AssertionError(); } catch (IllegalArgumentException expected) {}
        System.out.println("Tests passed");
    }
}
