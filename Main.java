import java.util.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int a = Integer.parseInt(args[0]);
    int b = Integer.parseInt(args[1]);
    if (a > b){
        System.out.println(a);
    }
    else{
        System.out.println(b);
    }

    }
}