public class TheBiggestTreasure {
    public static void main(String[] args) {
        int chest1 =10,chest2=40,chest3=30;
        if (chest1>chest2 && chest1>chest3){
            System.out.println("the largest number"+chest1);
        } else if (chest2>chest1 && chest2>chest3) {
            System.out.println("the largest number"+chest2);

        }else if (chest3>chest1 && chest3>chest2){
            System.out.println("the largest number"+chest3);
        }else{
            System.out.println("two or more numbers are equal and biggest");
        }
    }
}
