public class StaticString implements SString {
    private char[] data;
    private int length;

    public StaticString() {
        data = new char[100];
        length = 0;
    }

    public StaticString(String str) {
        data = str.toCharArray();
        length = data.length;
    }

    public StaticString(char[] str) {
        // 【可选改成深拷贝，防止外部数组篡改】
        data = new char[str.length];
        System.arraycopy(str, 0, data, 0, str.length);
        length = str.length;
    }

    @Override
    public void clear() {
        length = 0;
    }

    @Override
    public boolean isEmpty() {
        return length == 0;
    }

    @Override
    public int length() {
        return length;
    }

    @Override
    public char charAt(int index) {
        if (index >= 0 && index < length) {
            return data[index];
        }
        System.out.println("Index: " + index + ", Length: " + length());
        //throw new IndexOutOfBoundsException("Index: " + index + ", Length: " + length());
        return'\0';
    }

    @Override
    public SString substring(int begin, int end) {
        if (begin >= 0 && end <= length && begin <= end) {
            char[] subData = new char[end - begin];
            for (int i = begin; i < end; i++) {
                subData[i - begin] = data[i];
            }
            return new StaticString(subData);
        }
        throw new IndexOutOfBoundsException("begin:" + begin + ", end:" + end + ", Length: " + length());
    }

    @Override
    public void insert(int offset, SString str) {
        if (offset < 0 || offset > length) {
            throw new IndexOutOfBoundsException("offset非法");
        }
        char[] strArray;
        if (str instanceof StaticString) {
            strArray = ((StaticString) str).data;
        } else {
            strArray = str.toString().toCharArray();
        }
        int insertLen = strArray.length;
        int newTotalLen = length + insertLen;

        // 容量不够则扩容
        if (newTotalLen > data.length) {
            char[] newData = new char[newTotalLen];
            for (int i = 0; i < length; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
        // 从后往前移，避免覆盖
        for (int i = length - 1; i >= offset; i--) {
            data[i + insertLen] = data[i];
        }
        // 写入插入内容
        for (int i = 0; i < insertLen; i++) {
            data[offset + i] = strArray[i];
        }
        length = newTotalLen;
    }

    @Override
    public void delete(int begin, int end) {
        if (begin < 0 || end > length || begin > end) {
            throw new IndexOutOfBoundsException("删除区间非法");
        }
        int delLen = end - begin;
        if (delLen == 0) {
            return;
        }
        // 后面字符向前覆盖
        for (int i = end; i < length; i++) {
            data[i - delLen] = data[i];
        }
        length = length - delLen;
    }

    // ========== 修复concat：不修改原串，返回新串 ==========
    @Override
    public SString concat(SString str) {
        if (str == null || str.isEmpty()) {
            return new StaticString(this.data, this.length);
        }
        int totalLen = this.length + str.length();
        char[] newData = new char[totalLen];
        // 复制当前串
        for (int i = 0; i < this.length; i++) {
            newData[i] = data[i];
        }
        // 复制待拼接串
        for (int i = 0; i < str.length(); i++) {
            newData[this.length + i] = str.charAt(i);
        }
        return new StaticString(newData, totalLen);
    }

    // 新增构造，给concat/substring内部使用
    private StaticString(char[] arr, int len) {
        data = new char[len];
        System.arraycopy(arr, 0, data, 0, len);
        length = len;
    }

    // ========== 字典序比较 compareTo ==========
    @Override
    public int compareTo(SString str) {
        if (str == null) {
            return 1;
        }
        int minLen = Math.min(this.length, str.length());
        for (int i = 0; i < minLen; i++) {
            char c1 = this.charAt(i);
            char c2 = str.charAt(i);
            if (c1 != c2) {
                return c1 - c2;
            }
        }
        // 前面全部相等，比较长度
        return this.length - str.length();
    }

    // ========== BF朴素模式匹配 indexOf [begin, 末尾) ==========
    @Override
    public int indexOf(SString str, int begin) {
        if (str == null) {
            return -1;
        }
        int n = this.length;
        int m = str.length();
        if (m == 0 || begin < 0 || begin >= n || m > n - begin) {
            return -1;
        }
        // i：主串指针，j：子串指针
        int i = begin;
        int j = 0;
        while (i < n && j < m) {
            if (this.charAt(i) == str.charAt(j)) {
                i++;
                j++;
            } else {
                // 匹配失败，回退：i回到下一个起始位置，j归零
                i = i - j + 1;
                j = 0;
            }
        }
        // 匹配成功
        if (j >= m) {
            return i - j;
        }
        return -1;
    }

    @Override
    public String toString() {
        return new String(data, 0, length);
    }
}
