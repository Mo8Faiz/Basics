public class GCD {
    static int gcd(int a,int b){
        return (b==0) ? a : gcd(b,a%b);
    }
    static int lcm(int a,int b){
        int n= (a>b)? a:b;

        while(true){
            if(n%a==0&&n%b==0) break;
            else n++;
        }
        return n;
    }
    public static void main(String[] args) {
        System.out.println(lcm(36,140));
    }
}
