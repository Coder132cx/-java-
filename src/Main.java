import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner1 = new Scanner(System.in);
        boolean i=true;
        while(i) {
        i=false;
        double a = input1(scanner1, "请输入第一个数字：");
        System.out.println("请输入您需要的运算：");
        String s = scanner1.next();
        double b = input1(scanner1, "请输入第二个数字：");
            switch (s) {
                case "+":
                    System.out.println(a + b);
                    break;
                case "-":
                    System.out.println(a - b);
                    break;
                case "*":
                    System.out.println(a * b);
                    break;
                case "/":
                    if (b == 0) {
                        System.out.println("除数不能为0，请重新输入！！");i=true;
                    } else System.out.println(a / b);break;
            }
        }
        scanner1.close();
    }
    public static double input1(Scanner scanner1,String s) {
        System.out.println(s);
        double num = scanner1.nextDouble();
        return num;
    }
}