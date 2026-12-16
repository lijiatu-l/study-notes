public class TestHanoi {
    public static void main(String[] args) {
        hanoi(3, 1, 2, 3);
    }
    public static void hanoi(int n,int a,int b,int c){
        if(n==1){
            System.out.println(+a+"----"+c);
            return;
        }
        hanoi(n-1,a,c,b);
        System.out.println(a+"----"+c);
        hanoi(n-1,b,a,c);
    }
}
