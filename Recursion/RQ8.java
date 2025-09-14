import java.util.HashSet;

public class RQ8 {
    public static String[] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};

    public static void PrintComb(String str, int idx ,String Combination){
        if (idx == str.length()){
            System.out.println(Combination);
            return;
        } 

        char currChar = str.charAt(idx);
        String mapping = keypad[currChar - '0'];

        for(int i =0 ; i<mapping.length();i++){
            PrintComb(str, idx+1, Combination+mapping.charAt(i));
        }
    }
    public static void main(String args[]){
        String str = "23";
        PrintComb(str, 0, "");
    }
     
}
