/**
 * 串（字符串）的抽象数据类型接口：只规定「能做什么」，不规定「怎么存」。
 * 无论底层用字符数组、链表还是块链实现，都必须遵守以下约定：
 *   1. 下标从 0 开始，合法范围是 [0, length())；
 *   2. 区间一律左闭右开 [begin, end)，即包含 begin、不包含 end；
 *   3. 下标或区间越界抛 IndexOutOfBoundsException，参数为 null 抛 NullPointerException；
 *   4. substring / concat 返回「新串」，不改动原串；clear / insert / delete 直接改动原串。
 */
public interface SString {

    /**
     * 1) 置空：清空串，使其变为空串。
     * 用处：复用同一个串对象前先重置，避免反复 new。
     * 调用后 length() == 0、isEmpty() == true，内部存储空间保留以便继续插入。
     */
    void clear();

    /**
     * 2) 判空：判断是否为空串。
     * 用处：遍历、取首字符、删除前的保护性判断。
     *
     * @return 串中没有任何字符时返回 true
     */
    boolean isEmpty();

    /**
     * 3) 求长度：返回串中的字符个数（不是内部数组容量）。
     * 用处：循环边界、下标合法性判断；空串返回 0。
     *
     * @return 字符个数
     */
    int length();

    /**
     * 4) 取字符元素：按下标随机存取一个字符。
     * 用处：遍历、比较、匹配时读取指定位置的内容。
     *
     * @param index 下标，合法范围 [0, length())
     * @return index 处的字符
     * @throws IndexOutOfBoundsException index 为负或大于等于 length()
     */
    char charAt(int index);

    /**
     * 5) 截取子串：复制 [begin, end) 区间的字符，生成一个独立的新串。
     * 用处：拆分串、取前/后缀、作为 insert/concat/indexOf 的参数。
     * begin == end 时得到空串；修改返回结果不会影响原串。
     *
     * @param begin 起始下标（含）
     * @param end   结束下标（不含）
     * @return 长度为 end - begin 的新串
     * @throws IndexOutOfBoundsException begin &lt; 0、end &gt; length() 或 end &lt; begin
     */
    SString substring(int begin, int end);

    /**
     * 6) 插入：在当前串的 offset 位置插入串 str，原位置及其后的字符整体后移。
     * 用处：编辑文本、拼接片段；offset == 0 为头插，offset == length() 为尾插。
     * str 可以是当前串本身（自插入），也可以是另一个实现类的对象。
     *
     * @param offset 插入位置，合法范围 [0, length()]
     * @param str    要插入的串，为空串时当前串不变
     * @throws IndexOutOfBoundsException offset 越界
     * @throws NullPointerException     str 为 null
     */
    void insert(int offset, SString str);

    /**
     * 7) 删除：删掉 [begin, end) 区间的字符，其后的字符整体前移补齐。
     * 用处：删除片段、配合 indexOf 做「查找后删除」。
     * begin == end 时什么都不做；删空后 isEmpty() 为 true。
     *
     * @param begin 起始下标（含）
     * @param end   结束下标（不含）
     * @throws IndexOutOfBoundsException 区间越界或 end &lt; begin
     */
    void delete(int begin, int end);

    /**
     * 8) 串的连接：把当前串与 str 首尾相接，返回一个新串。
     * 用处：拼装结果串；与 insert 的区别是当前串本身保持不变。
     *
     * @param str 接在后面的串
     * @return 长度为 length() + str.length() 的新串
     * @throws NullPointerException str 为 null
     */
    SString concat(SString str);

    /**
     * 9) 串的比较：按字符的 Unicode 码值逐个比较（字典序）。
     * 用处：排序、判断是否相等、二分查找。
     * 遇到第一个不同字符即返回二者之差；若前面都相同，则较短的串更小，返回长度之差。
     *
     * @param str 待比较的串
     * @return 负数表示当前串更小，0 表示相等，正数表示当前串更大
     * @throws NullPointerException str 为 null
     */
    int compareTo(SString str);

    /**
     * 10) 子串定位：从 begin 起（含）查找 str 首次完全匹配的位置。
     * 用处：模式匹配、查找后替换、配合 substring 取内容。
     * str 为空串时约定返回 begin；找不到或剩余长度不足时返回 -1。
     *
     * @param str   模式串
     * @param begin 开始查找的下标，合法范围 [0, length()]
     * @return 首次匹配处的下标，找不到返回 -1
     * @throws IndexOutOfBoundsException begin 越界
     * @throws NullPointerException     str 为 null
     */
    int indexOf(SString str, int begin);
}
