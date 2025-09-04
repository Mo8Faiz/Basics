public class Poweight {
    static boolean isPowerEight(int n){
        if(n<=0) return false;
        while(n%8==0){
            n/=8;
        }
        return n==1;
    }
    public static void main(String[] args) {
        System.out.println(isPowerEight(582));
    }
}
