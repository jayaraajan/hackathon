import java.util.Scanner;
class Proguctbill{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double price,bill,discount,netbill;
        int quantity;

        System.out.println("enter product price");
        price=sc.nextDouble();

        System.out.println("enter  quantity");
        quantity=sc.nextInt();

        bill=price*quantity;
        if(bill>5000){
            discount= bill*10/100;
        }
        else{
            discount = 10;
        }
        netbill = bill - discount;
        System.out.println("totalbill = "+ bill);
        System.out.println("discount = "+ discount);
        System.out.println("netbill = "+ netbill);
        sc.close();
    }
}