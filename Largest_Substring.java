import java.util.Scanner;
public class Main {
public static String findSubstring(String s,int k){
String small=s.substring(0,k);
String large=s.substring(0,k);
for(int i=0;i<=s.length()-k;i++){
String curr=s.substring(i,i+k);
if(curr.compareTo(small)<0){
small=curr;
}
if(curr.compareTo(large)>0){
large=curr;
}
}
return small+" "+ large;
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String s = sc.next();
int k = sc.nextInt();
sc.close();
System.out.println(findSubstring(s, k));
}
}
