public class TheRobotAssistant {
    public static void main(String[] args) {
        int a=6,b=10;
        int oper=3;
        if (oper==1){
            System.out.println(a+b);
        } else if (oper==2) {
            System.out.println(a-b);

        } else if (oper==3) {
            System.out.println(a*b);

        } else if (oper==4) {
            if (b != 0) {
                System.out.println(a / b);
            } else {
                System.out.println("division by zero is not allowed");
            }
        }else {
                System.out.println("invalid operation");

            }


        }
    }

