import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String name;
        int age;
        double res= square(3);
        Scanner scanner=new Scanner(System.in);
        System.out.println("please inter your name :");
        name= scanner.nextLine();
        System.out.println("please inter your age :");
        age= scanner.nextInt();

      HappyBirth(name,age);
        System.out.println(res);
        System.out.println(Add(1,1));
        System.out.println(Add(1,1,1));
        System.out.println(Add(1,1,1,1,1,1,1));
        scanner.close();
    }
    static  void HappyBirth(String name ,int age){
        System.out.printf("Happy birthday to %s%n", name);
        System.out.printf("Happy birthday to %s%n", name);
        System.out.printf("happy birthday ,you are %d years old",age);

    }
     static  double  square(double num){return num*num ;}
    static  double Add(double a,double e){return e+a;}
    static  double Add(double ...nums){
        double res=0;
        for (int i=0;i<nums.length;i++){
            res +=nums[i];
        }

        return res ;}
    static  double Add(double a,double e,double c){return e+a+c ;}
}