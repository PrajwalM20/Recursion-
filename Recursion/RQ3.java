public class RQ3 {
    public static int Calcfactorial(int n){
        if(n==1 || n==0){
            return 1;
        }  
        int fact_num1 = Calcfactorial(n-1); // first call function will run
        int fact_n=n*fact_num1;
        return fact_n;
    }
    public static void main(String args[]){
        int n =5;
        int ans =Calcfactorial(n);
        System.out.println(ans);
    }
} 
