import java.util.Arrays;
import java.util.Objects;

/**
 * 顺序存储实现的串：用一个 char 数组连续存放所有字符，实现 SString 接口。
 *
 * <p>三个核心不变量（理解全部代码的关键）：</p>
 * <pre>
 *   data          —— 真正存字符的数组，data.length 是「容量」，可以比实际字符多
 *   length        —— 「逻辑长度」，只有 data[0 .. length-1] 是有效字符
 *   length &lt;= data.length —— 容量不够时由 ensureCapacity 扩容
 * </pre>
 *
 * <p>这样设计的好处：取字符是 O(1) 随机访问；缺点是插入/删除要搬移元素，O(n)。</p>
 * <p>注：类名沿用原文件的 StaicString（拼写有误，应为 StaticString），改名会破坏已有引用。</p>
 */
public class StaicString implements SString {

    private char[] data;   // 字符仓库：data.length 为当前容量，尾部可能是空闲位置
    private int length;    // 有效字符个数，也是下一次尾插的位置

    /**
     * 构造一个空串，预分配 100 个字符的容量，减少前期插入时的扩容次数。
     */
    public StaicString() {
        data = new char[100];
        length = 0;
        // ↑ 数组已分配但 length 为 0，因此对外仍然表现为空串
    }

    /**
     * 用 Java 字符串构造，方便直接写 new StaicString("abc")。
     * 注意：此时容量恰好等于长度，没有空闲空间，第一次插入必然触发扩容。
     *
     * @param str 源字符串，不能为 null
     */
    public StaicString(String str) {
        if (str == null) {
            throw new NullPointerException("str");
            // ↑ 提前拦截 null，避免后面 toCharArray() 抛出含义不明的异常
        }
        data = str.toCharArray();
        length = data.length;
    }

    /**
     * 用字符数组构造，主要用于接收一段已有的字符数据。
     *
     * @param str 源字符数组，不能为 null；内容会被复制，之后修改原数组不影响本串
     */
    public StaicString(char[] str) {
        // 防御性拷贝：否则外部修改原数组会悄悄改变本串的内容
        // Objects.requireNonNull 在参数为 null 时抛 NPE；this(...) 必须是构造方法的第一条语句，
        // 所以把判空写进参数里，而不是写在方法体中
        this(Arrays.copyOf(Objects.requireNonNull(str, "str"), str.length), str.length);
    }

    /**
     * 私有构造：直接「接管」一块已经独立拥有的数组，省掉一次拷贝。
     * 只供本类的 substring / concat 使用（它们传入的都是刚 new 出来的数组）。
     */
    private StaicString(char[] buf, int len) {
        data = buf;
        length = len;
    }

    /**
     * 保证容量至少能装下 minCapacity 个字符，供 insert 调用。
     * 用处：解决「构造后容量刚好等于长度」导致插入越界的问题。
     */
    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) {
            return;
            // ↑ 已有空间够用，不必扩容，避免无谓的数组复制
        }
        int newCapacity = Math.max(minCapacity, data.length * 2 + 2);
        // ↑ 约 2 倍增长摊还插入成本；+2 保证容量从 0 开始也能增长；
        //   取 max 是为了让「一次插入超长串」也能直接满足需求
        data = Arrays.copyOf(data, newCapacity);
        // ↑ 换新数组并保留原有字符，新增位置暂时是 '\0'
    }

    /**
     * 统一校验 [begin, end) 区间，供 substring / delete 调用。
     * 用处：把越界判断集中在一处，保证各方法行为一致、报错信息可读。
     */
    private void checkRange(int begin, int end) {
        if (begin < 0 || end < begin || end > length) {
            // ↑ 三个条件分别排除：负起点、逆序区间、越过串尾
            throw new IndexOutOfBoundsException(
                    "Range [" + begin + ", " + end + ") out of bounds for length " + length);
        }
    }

    /**
     * 1) 置空：把有效区清零并把长度归 0。
     * 用处：重置串对象以便复用，数组本身保留，后续插入不必重新分配。
     */
    @Override
    public void clear() {
        Arrays.fill(data, 0, length, '\0');
        // ↑ 抹掉旧内容（否则调试时仍能在数组里看到已删除的字符）
        length = 0;
        // ↑ 只改逻辑长度即可，data[length..] 之后的内容对外不可见
    }

    /**
     * 2) 判空：直接看逻辑长度是否为 0，O(1)。
     */
    @Override
    public boolean isEmpty() {
        return length == 0;
    }

    /**
     * 3) 求长度：返回逻辑长度，不是数组容量。
     */
    @Override
    public int length() {
        return length;
    }

    /**
     * 4) 取字符：数组随机访问，O(1)；越界时明确抛异常而不是返回乱码。
     */
    @Override
    public char charAt(int index) {
        if (index >= 0 && index < length) {
            return data[index];
        }
        throw new IndexOutOfBoundsException("Index: " + index + ", Length: " + length);
        // ↑ 有效区只有 [0, length)，data[length..] 是空闲位，不允许读取
    }

    /**
     * 5) 截取子串：复制 [begin, end) 生成独立新串，原串不变。
     * 用处：取前/后缀、拆分串；因为是新数组，改子串不会牵连原串。
     */
    @Override
    public SString substring(int begin, int end) {
        checkRange(begin, end);
        // ↑ 先校验区间，非法下标在拷贝之前就被拦下
        return new StaicString(Arrays.copyOfRange(data, begin, end), end - begin);
        // ↑ copyOfRange 本身就是左闭右开，正好对应 [begin, end)；
        //   用私有构造接管新数组，避免再拷贝一次
    }

    /**
     * 6) 插入：把 str 插到 offset 处，之后的元素整体右移。
     * 用处：文本编辑；offset == length() 即尾插，offset == 0 即头插。
     */
    @Override
    public void insert(int offset, SString str) {
        if (str == null) {
            throw new NullPointerException("str");
        }
        if (offset < 0 || offset > length) {
            // ↑ 注意插入允许 offset == length（尾插），所以这里是 > 而不是 >=
            throw new IndexOutOfBoundsException("Offset: " + offset + ", Length: " + length);
        }
        int n = str.length();
        if (n == 0) {
            return;
            // ↑ 插空串等于什么都没做，直接返回省掉后续搬移
        }

        char[] buf = new char[n];
        for (int i = 0; i < n; i++) {
            buf[i] = str.charAt(i);
            // ↑ 只通过接口方法取字符，因此 str 可以是任意 SString 实现
        }
        // ↑ 上面先做「快照」是关键：若 str == this（自插入），
        //   后面移动和写入会改动本串，边读边改会读错内容

        ensureCapacity(length + n);
        // ↑ 先把地盘扩够，否则右移时会数组越界
        System.arraycopy(data, offset, data, offset + n, length - offset);
        // ↑ 把 [offset, length) 整体右移 n 位腾出空位；arraycopy 能正确处理同一数组内的重叠拷贝
        System.arraycopy(buf, 0, data, offset, n);
        // ↑ 把快照填进刚腾出的空位
        length += n;
        // ↑ 逻辑长度增加 n，新字符才对外可见
    }

    /**
     * 7) 删除：去掉 [begin, end)，后面的字符左移覆盖，O(n)。
     * 用处：删除片段；配合 indexOf + substring 可实现查找替换。
     */
    @Override
    public void delete(int begin, int end) {
        checkRange(begin, end);
        int count = end - begin;
        // ↑ 要删掉的字符个数，也是尾部需要清理的长度
        if (count == 0) {
            return;
            // ↑ 空区间直接返回，保持原串不变
        }
        System.arraycopy(data, end, data, begin, length - end);
        // ↑ 把 [end, length) 搬到 begin 处，正好覆盖掉被删区间的字符
        Arrays.fill(data, length - count, length, '\0');
        // ↑ 清理尾部残留（它们已不在有效区内，但不清理会残留旧字符，调试时易误判）
        length -= count;
    }

    /**
     * 8) 连接：把当前串和 str 依次拷进一个全新数组，返回新串。
     * 用处：拼装结果；与 insert 不同，当前串本身完全不变。
     */
    @Override
    public SString concat(SString str) {
        if (str == null) {
            throw new NullPointerException("str");
        }
        int n = str.length();
        char[] buf = new char[length + n];
        // ↑ 一次分配到位，不需要扩容
        System.arraycopy(data, 0, buf, 0, length);
        // ↑ 先放当前串的有效区
        for (int i = 0; i < n; i++) {
            buf[length + i] = str.charAt(i);
            // ↑ 再接上 str，仍然只依赖接口方法，兼容任意实现
        }
        return new StaicString(buf, buf.length);
        // ↑ 私有构造接管新数组；当前串 data 没有任何改动
    }

    /**
     * 9) 字典序比较：逐字符比，返回第一个不同字符的码值差（或长度差）。
     * 用处：排序、判断相等；返回值的「符号」有意义，具体数值只是差值。
     */
    @Override
    public int compareTo(SString str) {
        if (str == null) {
            throw new NullPointerException("str");
        }
        int min = Math.min(length, str.length());
        // ↑ 只需比较到较短串的末尾，避免下标越界
        for (int i = 0; i < min; i++) {
            char a = data[i];
            char b = str.charAt(i);
            // ↑ 本串直接读数组更快，对方仍走接口
            if (a != b) {
                return a - b;
                // ↑ 第一个不同字符决定大小：'a'-'b' < 0 即当前串更小
            }
        }
        return length - str.length();
        // ↑ 公共前缀完全相同，则短串更小；长度相等时返回 0
    }

    /**
     * 10) 子串定位：从 begin 起用朴素匹配（BF）逐位试探，找首次完全匹配。
     * 用处：模式查找；时间复杂度 O(n*m)，教学场景够用，数据量大时可换 KMP。
     */
    @Override
    public int indexOf(SString str, int begin) {
        if (str == null) {
            throw new NullPointerException("str");
        }
        if (begin < 0 || begin > length) {
            throw new IndexOutOfBoundsException("Begin: " + begin + ", Length: " + length);
        }
        int n = str.length();
        if (n == 0) {
            return begin;
            // ↑ 约定：空模式串在任意位置都算「立即匹配」，与 Java String.indexOf 一致
        }
        if (n > length - begin) {
            return -1;
            // ↑ 剩余字符还没模式串长，不可能匹配，提前剪枝
        }

        char[] pat = new char[n];
        for (int i = 0; i < n; i++) {
            pat[i] = str.charAt(i);
        }
        // ↑ 把模式串快照成数组，避免内层循环反复调用接口方法，也兼容 str == this

        for (int i = begin; i <= length - n; i++) {
            // ↑ 最后一个可能的起点是 length - n，再往后长度不够
            int j = 0;
            while (j < n && data[i + j] == pat[j]) {
                j++;
                // ↑ 从起点 i 开始逐字符对齐比较，遇到不同立即停止
            }
            if (j == n) {
                return i;
                // ↑ 全部字符都对上，i 就是首次出现的位置
            }
        }
        return -1;
        // ↑ 所有起点都试过仍未匹配
    }

    /**
     * 附加工具：只把有效区 [0, length) 转成 Java 字符串。
     * 用处：打印、调试、与 String 的断言对比；不覆写的话 println 只会输出对象地址。
     */
    @Override
    public String toString() {
        return new String(data, 0, length);
    }
}
