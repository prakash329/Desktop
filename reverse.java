import java.util.Scanner;
public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] word = s.split("//.");
        String res = " ";
        for( int i=word.length-1;i>=0;i--){
            res += word[i];
            if(i!=0){
                res+=".";
            }
        }
        System.out.println(res);
    }
}
