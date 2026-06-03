import java. util .*;
public class Main

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

String ch = sc.next();
int flag = 0;

for (int i = 0; i < ch.length(); i++) {
flag |=(1 << (ch.charAt(i) - 'a'));

System.out.print1n((flag == ((1 << 26) - 1)) ? "y" : "n");

}