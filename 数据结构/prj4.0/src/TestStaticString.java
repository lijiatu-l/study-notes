public class TestStaticString {
    public static void main(String[] args) {
        StaticString s = new StaticString("Hello, World!");
        StaticString sub=(StaticString) s.substring(0,5);
        System.out.println(sub);
    }
}
