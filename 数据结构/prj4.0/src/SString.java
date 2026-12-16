public interface SString {
    /** 1) 置空：清空串，使其变为空串 */
    void clear();

    /** 2) 判空：空串返回 true */
    boolean isEmpty();

    /** 3) 求串的长度：返回字符个数 */
    int length();

    /** 4) 取字符元素：返回下标 index 处的字符 */
    char charAt(int index);

    /** 5) 截取子串：返回 [begin, end) 区间内的新串 */
    SString substring(int begin, int end);

    /** 6) 插入：在当前串的 offset 位置插入串 str */
    void insert(int offset, SString str);

    /** 7) 删除：删除 [begin, end) 区间内的字符 */
    void delete(int begin, int end);

    /** 8) 串的连接：返回当前串与 str 连接后的新串 */
    SString concat(SString str);

    /** 9) 串的比较：按字典序比较，返回负/零/正数 */
    int compareTo(SString str);

    /** 10) 子串定位：从 begin 起查找 str 首次出现的位置，找不到返回 -1 */
    int indexOf(SString str, int begin);
}
