public class MagicCalender {
    public static void main(String[] args) {
        int year=2026;
        if ((year % 200 ==0) || (year % 2 ==0 && year % 100 !=0)){
            System.out.println("leap year");
        }else {
            System.out.println("not leap year");
        }
    }
}
