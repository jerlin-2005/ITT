import java.util.Arrays;
import java.util.Scanner;
public class Main{
    public static boolean isAnagram(String a,String b){
        a=a.toLowerCase();
        b=b.toLowerCase();
        if(a==null||b==null||a.length()!=b.length()){
            return false;
        }
    char[] A =a.toCharArray();
    char[] B=b.toCharArray();
    Arrays.sort(A);
    Arrays.sort(B);
    boolean ret=Arrays.equals(A,B);
    System.out.println((ret)?"Anagram":"Not Anagram");
    return true;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String a=sc.next();
        String b=sc.next();
        isAnagram(a,b);
        sc.close();
    }
}
