 //定义一个链式字符串类，实现字符串接口SString的功能
public class LinkString implements  SString  {
    private LinkChar head;
    private int length;
    public LinkString() {
        head = new LinkChar('\0');
        length = 0;
    }
    //通过一个字符数组
    public LinkString(char[] strArray) {
        head = new LinkChar('\0');
        LinkChar p = head;
        for (char c : strArray) {
            p.next = new LinkChar(c);
            p = p.next;
        }
        length = strArray.length;
    }

    @Override
    public void clear() {
        head = new LinkChar('\0');
        length = 0;
    }

    @Override
    public boolean isEmpty() {
        return head.next == null;
    }

    @Override
    public int length() {
        return length;
    }

    @Override
    public char charAt(int index) {
        if (index >= 0 && index < length) {
            LinkChar p = head.next;
            for (int i = 0; i < index; i++) {
                p = p.next;
            }
            return p.data;
        }
        return 0;   //return '\0'  char 和int 可以通用
    }

    @Override
    public SString substring(int begin, int end) {
        //检测参数是否在有效范围
        if(begin<0 || end>length || begin>end){
            System.out.println("参数取子串的范围错误");
            return null;
        }
        // 范围有效，取子串
        LinkChar p = this.head.next;
        for (int i = 0; i < begin; i++) {
        //    System.out.println("取子串，先跳过：" + p.data);
            p = p.next;
        }
        char[] chars = new char[end - begin];
        int j=0;
        for (int i = begin; i < end; i++) {
         //   System.out.println("取子串，添加：" + p.data);
            chars[j++] = p.data;
            p = p.next;
        }
        return new LinkString(chars);

    }

    @Override
    public void insert(int offset, SString str) {
        if (offset < 0 || offset > length) {
            System.out.println("参数范围错误");
            return;
        }
        LinkChar p = head.next;
        for (int i = 0; i < offset-1; i++) {
            System.out.println("插入，先跳过：" + p.data);
            p = p.next;
        }
        LinkChar t = p.next;
        if(str instanceof LinkString){
            LinkString linkString = (LinkString) str;
            LinkChar q=linkString.head.next;
            while (q.next!= null) {
               q = q.next;
            }
            System.out.println("要插入的字符串最后一个元素是：" + q.data);
            System.out.println("原字符串要插入位置的元素是：" + p.data);
            System.out.println("原字符串要插入位置的下一个元素是：" + t.data);
            p.next = linkString.head.next;
            q.next=t;

        }
        if(str instanceof StaticString){
            StaticString staticString = (StaticString) str;
            char[] chars = staticString.toString().toCharArray();
            for (char c : chars) {
                p.next = new LinkChar(c);
                p = p.next;
            }
            p.next = t;

        }
        length += str.length();
        System.out.println("插入后字符串的长度是：" + length);
    }

    @Override
    public void delete(int begin, int end) {
         //检测删除范围是否正确
        if(begin<0 || end>length || begin>end) {
            System.out.println("参数取子串的范围错误");
            return;
        }
        LinkChar p = head;
        for (int i = 0; i < begin; i++) {
            p = p.next;
        }
        LinkChar q = p.next;
        for (int i = begin; i < end; i++) {
            q = q.next;
        }
        p.next = q;
        length -= end - begin;
    }

    @Override
    public SString concat(SString str) {
        return null;
    }

    @Override
    public int compareTo(SString str) {
        return 0;
    }

    @Override
    public int indexOf(SString str, int begin) {
        return 0;
    }
    //重写toString方法
    @Override
    public String toString() {
        char[] chars = new char[length];
        LinkChar p = head.next;
        for (int i = 0; i < length; i++) {
            chars[i] = p.data;
            p = p.next;
        }
        return new String(chars);
    }
}
