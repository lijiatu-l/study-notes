public class TestLinkString {
    public static void main(String[] args) {
        LinkString s1 = new LinkString("Hello, World!".toCharArray());
//        LinkString subs1 = (LinkString) s1.substring(4, 8);
//        System.out.println("取子串：" + subs1);
//        System.out.println("取字符：" + s1.charAt(4));
        //测试插入
        s1.insert(6, new LinkString("java".toCharArray()));
        System.out.println("插入后：" + s1);
        s1.insert(6, new StaticString(" my ".toCharArray()));
        System.out.println("插入后：" + s1);

    }
}
