public class RQA12 {
    public static int InviteGuestss(int n ){
        if(n<=1){
            return 1;
        }


        //singal 
        int ways1 = InviteGuestss(n-1);

        //pair
        int ways2 = (n-1)*InviteGuestss(n-2);

        return ways1+ways2;
    }
    public static void main (String args[]){
        int n =4;
        System.out.println(InviteGuestss(n));
    }
}
