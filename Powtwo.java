public class Powtwo {
    static boolean isPowerTwo(int n){
        if(n==0) return false;
        if(n!=1&&n%2!=0) return false;
        while(n>0){
            if(n==1) return true;
            if(n%2==0){
                n/=2;
            }else break;
        }
        return false;
    }
    static boolean kyaDoKaPower(int n){
        return n>0 && (n&(n-1))==0;
    }
    public static void main(String[] args) {
        System.out.println(kyaDoKaPower(1));
    }
}
