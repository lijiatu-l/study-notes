import java.util.Random;

public class SStringTest {

    private static int pass = 0;   // 通过的断言数
    private static int fail = 0;   // 失败的断言数

    /** 断言两个值相等（用 equals 比较，兼容 char / int / String 的自动装箱） */
    private static void eq(String name, Object expected, Object actual) {
        if (expected == null ? actual == null : expected.equals(actual)) {
            pass++;
        } else {
            fail++;
            System.out.println("  ✗ FAIL " + name + " | 预期=" + expected + " 实际=" + actual);
        }
    }

    /** 断言条件为 true */
    private static void ok(String name, boolean cond) {
        eq(name, true, cond);
    }

    /** 断言代码抛出 IndexOutOfBoundsException：用于下标 / 区间越界用例 */
    private static void badIndex(String name, Runnable r) {
        try {
            r.run();
            fail++;
            System.out.println("  ✗ FAIL " + name + " | 预期抛出 IndexOutOfBoundsException，实际没有抛");
        } catch (IndexOutOfBoundsException e) {
            pass++;
        } catch (Throwable t) {
            fail++;
            System.out.println("  ✗ FAIL " + name + " | 抛出了错误的异常 " + t);
        }
    }

    /** 断言代码抛出 NullPointerException：用于参数为 null 的用例 */
    private static void badNull(String name, Runnable r) {
        try {
            r.run();
            fail++;
            System.out.println("  ✗ FAIL " + name + " | 预期抛出 NullPointerException，实际没有抛");
        } catch (NullPointerException e) {
            pass++;
        } catch (Throwable t) {
            fail++;
            System.out.println("  ✗ FAIL " + name + " | 抛出了错误的异常 " + t);
        }
    }

    /** 快捷造串，让测试用例读起来更接近自然语言 */
    private static SString s(String v) {
        return new StaicString(v);
    }

    /** 打印分组标题，方便定位失败发生在哪个功能点 */
    private static void group(String title) {
        System.out.println("=== " + title + " ===");
    }

    /**
     * 程序入口：依次执行 8 组测试与演示，最后打印汇总；存在失败断言时以退出码 1 结束。
     *
     * @param args 命令行参数，本测试类不使用
     */
    public static void main(String[] args) {
        basic();            // 3) 长度、2) 判空、4) 取字符、5) 截取子串
        insertCases();      // 6) 插入
        deleteAndClear();   // 7) 删除、1) 置空
        concatAndCompare(); // 8) 连接、9) 比较
        indexCases();       // 10) 子串定位
        nullCases();        // 参数为 null 的异常约定
        unicodeAndRandom(); // 中文字符 + 500 步随机操作对照
        demo();             // 打印一段用法示例，直观看到各方法效果

        System.out.println("\n断言总数=" + (pass + fail) + "  通过=" + pass + "  失败=" + fail);
        if (fail == 0) {
            System.out.println("✓ 全部通过");
        } else {
            System.out.println("✗ 存在失败用例，请按上方信息排查");
            System.exit(1);
        }
    }

    /** 第 1 组：length / isEmpty / charAt / substring，含越界与「子串独立性」 */
    private static void basic() {
        group("1. 基础操作：length / isEmpty / charAt / substring");

        SString a = s("abcdef");
        eq("length() 返回字符个数", 6, a.length());
        eq("非空串 isEmpty() 为 false", false, a.isEmpty());
        eq("charAt(0)", 'a', a.charAt(0));
        eq("charAt(5)", 'f', a.charAt(5));
        badIndex("charAt(6) 越界", () -> a.charAt(6));
        badIndex("charAt(-1) 越界", () -> a.charAt(-1));
        eq("toString() 便于打印", "abcdef", a.toString());
        eq("无参构造得到空串", 0, new StaicString().length());
        ok("无参构造 isEmpty() 为 true", new StaicString().isEmpty());

        eq("substring(1,4) 左闭右开", "bcd", a.substring(1, 4).toString());
        eq("substring(0,6) 取全串", "abcdef", a.substring(0, 6).toString());
        eq("substring(3,3) 得到空串", "", a.substring(3, 3).toString());
        badIndex("substring(2,1) 逆序区间", () -> a.substring(2, 1));
        badIndex("substring(0,7) 越过串尾", () -> a.substring(0, 7));

        // 子串必须是独立的新串：改子串不能影响原串
        SString sub = a.substring(1, 4);
        sub.delete(0, 1);
        eq("修改子串不影响原串", "abcdef", a.toString());
        eq("子串自身删除后内容", "cd", sub.toString());

        // char[] 构造要防御性拷贝，外部改数组不能污染串
        char[] arr = {'x', 'y', 'z'};
        SString fromArr = new StaicString(arr);
        arr[0] = 'Q';
        eq("char[] 构造防御性拷贝", "xyz", fromArr.toString());
    }

    /** 第 2 组：insert，重点验证头插/尾插/中间插、扩容、自插入、空串 */
    private static void insertCases() {
        group("2. 插入 insert：位置边界 / 扩容 / 自插入");

        // 用 String 构造后容量恰好等于长度，这次插入必然触发 ensureCapacity
        SString b = s("abcdef");
        b.insert(3, s("XYZ"));
        eq("中间插入", "abcXYZdef", b.toString());
        eq("插入后长度 +3", 9, b.length());
        b.insert(0, s("_"));
        eq("头插 offset=0", "_abcXYZdef", b.toString());
        b.insert(b.length(), s("!"));
        eq("尾插 offset=length()", "_abcXYZdef!", b.toString());
        b.insert(2, s(""));
        eq("插入空串不变", "_abcXYZdef!", b.toString());
        badIndex("insert(-1) 越界", () -> b.insert(-1, s("x")));
        badIndex("insert(length+1) 越界", () -> b.insert(b.length() + 1, s("x")));

        // 边界：str == this，若不先快照，边读边改会读错
        SString self = s("ab");
        self.insert(1, self);
        eq("自插入 str==this", "aabb", self.toString());

        SString intoEmpty = new StaicString();
        intoEmpty.insert(0, s("hello"));
        eq("向空串插入", "hello", intoEmpty.toString());
    }

    /** 第 3 组：delete 各位置、clear 后可继续复用 */
    private static void deleteAndClear() {
        group("3. 删除 delete 与置空 clear");

        SString c = s("abcdef");
        c.delete(1, 4);
        eq("删除中间区间 [1,4)", "aef", c.toString());
        c.delete(0, 0);
        eq("删除空区间不变", "aef", c.toString());
        c.delete(0, 1);
        eq("删除首字符", "ef", c.toString());
        c.delete(c.length() - 1, c.length());
        eq("删除尾字符", "e", c.toString());
        c.delete(0, 1);
        ok("删空后 isEmpty() 为 true", c.isEmpty());
        badIndex("delete(-1,1) 负起点", () -> c.delete(-1, 1));
        badIndex("delete(0,1) 空串越界", () -> c.delete(0, 1));

        SString d = s("clear me");
        d.clear();
        ok("clear 后判空为 true", d.isEmpty());
        eq("clear 后长度为 0", 0, d.length());
        eq("clear 后内容为空串", "", d.toString());
        d.insert(0, s("reuse"));
        eq("clear 后仍可复用对象", "reuse", d.toString());
    }

    /** 第 4 组：concat 返回新串且不改原串；compareTo 的负/零/正与前缀规则 */
    private static void concatAndCompare() {
        group("4. 连接 concat 与字典序比较 compareTo");

        SString d = s("abc");
        eq("concat 拼接", "abcdef", d.concat(s("def")).toString());
        eq("concat 不改动原串", "abc", d.toString());
        eq("concat 空串", "abc", d.concat(s("")).toString());
        eq("空串 concat", "xyz", new StaicString().concat(s("xyz")).toString());
        eq("concat 可接另一个 substring", "abcbcd", d.concat(s("abcdef").substring(1, 4)).toString());

        ok("比较：较小返回负数", s("abc").compareTo(s("abd")) < 0);
        ok("比较：较大返回正数", s("abd").compareTo(s("abc")) > 0);
        ok("比较：相等返回 0", s("abc").compareTo(s("abc")) == 0);
        ok("比较：公共前缀时短串较小", s("ab").compareTo(s("abc")) < 0);
        ok("比较：公共前缀时长串较大", s("abc").compareTo(s("ab")) > 0);
        ok("比较：空串小于非空串", s("").compareTo(s("a")) < 0);
        ok("比较：两个空串相等", s("").compareTo(s("")) == 0);
    }

    /** 第 5 组：indexOf 首次匹配、指定起点、空模式串、找不到的返回 -1 */
    private static void indexCases() {
        group("5. 子串定位 indexOf");

        SString f = s("ababcab");
        eq("首次出现位置", 2, f.indexOf(s("abc"), 0));
        eq("begin=0 从头找", 0, f.indexOf(s("ab"), 0));
        eq("begin=1 跳过开头", 2, f.indexOf(s("ab"), 1));
        eq("begin=3 继续向后找", 5, f.indexOf(s("ab"), 3));
        eq("模式串等于整串", 0, f.indexOf(s("ababcab"), 0));
        eq("找不到返回 -1", -1, f.indexOf(s("zzz"), 0));
        eq("模式串比剩余长度长返回 -1", -1, f.indexOf(s("ababcaX"), 0));
        eq("空模式串返回 begin", 2, f.indexOf(s(""), 2));
        eq("空串中查非空串返回 -1", -1, s("").indexOf(s("x"), 0));
        eq("剩余字符不足返回 -1", -1, f.indexOf(s("ab"), 6));
        badIndex("begin=-1 越界", () -> f.indexOf(s("ab"), -1));
        badIndex("begin=length+1 越界", () -> f.indexOf(s("ab"), f.length() + 1));
        eq("多次出现取首次", 3, s("abcabc").indexOf(s("abc"), 1));
    }

    /** 第 6 组：null 参数按接口约定抛 NullPointerException */
    private static void nullCases() {
        group("6. null 参数异常约定");

        SString a = s("abc");
        badNull("insert(null)", () -> a.insert(0, null));
        badNull("concat(null)", () -> a.concat(null));
        badNull("compareTo(null)", () -> a.compareTo(null));
        badNull("indexOf(null, 0)", () -> a.indexOf(null, 0));
        badNull("new StaicString((String) null)", () -> new StaicString((String) null));
        badNull("new StaicString((char[]) null)", () -> new StaicString((char[]) null));
    }

    /** 第 7 组：中文（char 为 UTF-16 码元）+ 500 步随机操作与 Java String 对照 */
    private static void unicodeAndRandom() {
        group("7. 中文字符与 500 步随机操作对照");

        SString g = s("你好世界");
        eq("中文长度按 char 计", 4, g.length());
        eq("中文子串", "好世", g.substring(1, 3).toString());
        eq("中文定位", 2, g.indexOf(s("世界"), 0));
        g.insert(2, s("中国"));
        eq("中文插入", "你好中国世界", g.toString());
        eq("中文取字符", '中', g.charAt(2));

        // 固定随机种子：结果可复现，失败时能稳定定位问题
        Random rnd = new Random(20261107L);
        SString t = s("");
        String ref = "";
        for (int step = 0; step < 500; step++) {
            int op = rnd.nextInt(5);
            if (op == 0 || ref.length() < 2) { // 插入
                int off = rnd.nextInt(ref.length() + 1);
                String ins = randStr(rnd, 1 + rnd.nextInt(5));
                t.insert(off, s(ins));
                ref = ref.substring(0, off) + ins + ref.substring(off);
            } else if (op == 1) {             // 删除
                int begin = rnd.nextInt(ref.length());
                int end = begin + 1 + rnd.nextInt(ref.length() - begin);
                t.delete(begin, end);
                ref = ref.substring(0, begin) + ref.substring(end);
            } else if (op == 2) {             // 连接（返回新串）
                String tail = randStr(rnd, rnd.nextInt(4));
                SString joined = t.concat(s(tail));
                eq("随机 concat 不改原串", ref, t.toString());
                t = joined;
                ref = ref + tail;
            } else if (op == 3) {             // 截取
                int begin = rnd.nextInt(ref.length() + 1);
                int end = begin + rnd.nextInt(ref.length() - begin + 1);
                eq("随机 substring", ref.substring(begin, end), t.substring(begin, end).toString());
            } else {                          // 定位 / 比较 / 置空
                String pat = randStr(rnd, rnd.nextInt(3));
                int begin = rnd.nextInt(ref.length() + 1);
                eq("随机 indexOf", ref.indexOf(pat, begin), t.indexOf(s(pat), begin));
                ok("随机 compareTo 符号一致",
                        Integer.signum(t.compareTo(s("mmm"))) == Integer.signum(ref.compareTo("mmm")));
                if (rnd.nextInt(20) == 0) {
                    t.clear();
                    ref = "";
                }
            }
            // 每一步都核对内容与长度，任何一步出错都会立即暴露
            eq("随机第 " + step + " 步内容", ref, t.toString());
            eq("随机第 " + step + " 步长度", ref.length(), t.length());
        }
    }

    /** 生成长度 n 的 a~f 随机小写串，作为随机操作的输入 */
    private static String randStr(Random rnd, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append((char) ('a' + rnd.nextInt(6)));
        }
        return sb.toString();
    }

    /** 用法演示：打印一次典型操作链，便于直观理解各方法的效果 */
    private static void demo() {
        group("8. 用法示例（非断言，仅打印）");

        SString text = s("abcdef");
        System.out.println("原串                     : " + text);
        System.out.println("substring(1,4)           : " + text.substring(1, 4));
        text.insert(3, s("XYZ"));
        System.out.println("insert(3, \"XYZ\")        : " + text);
        System.out.println("compareTo(\"abcXYZdeg\") : " + text.compareTo(s("abcXYZdeg")));
        System.out.println("indexOf(\"XYZ\", 0)       : " + text.indexOf(s("XYZ"), 0));
        text.delete(0, 3);
        System.out.println("delete(0,3)              : " + text);
        System.out.println("concat(\"!\")             : " + text.concat(s("!")));
        System.out.println("（concat 后原串仍为）    : " + text);
        text.clear();
        System.out.println("clear() 后 isEmpty()     : " + text.isEmpty());
    }
}
