public class RQ2 {         //(i=which number , n= base condition , sum = sum of i)
    public static void PrintSum(int i , int n ,int sum){
        if(i==n){
            sum+=i;
            System.out.println(sum);
            return ;
        }
        sum +=i; //i=1,n=5,sum=1    i=2 ,n=5,sum=3.....
        PrintSum(i+1, n, sum);
        System.out.println(i+"   sum :"+sum);
    }
    public static void main(String args[]){
        PrintSum(1, 5, 0);
    }
}
 