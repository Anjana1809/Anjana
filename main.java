import java.util.*;
public class main{
    static int CountPrimes(int n){
        if (n<=2)
             retrun 0;
        boolean arr[] = new boolean[n];
        Arrays.fill(arr,true)
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        arr[0]=false;
        arr[1]=false;
        for(int i=2;i*i<n;i++) {
            if(arr[i]) {
                for(int j=i*i;j<n;j+=i) {
                    arr[j]=false;
                }
            }
        }
        int count=0;
        for(boolean prime:arr) {
            if(prime)
                 count++;
        }
        return count;
    }
    public static void main(string[] args) {
        Scanner sc = new Scanner(system.in);
        int n = sc.nextInt();
        System.out.println(CountPrimes(n));
    }
}