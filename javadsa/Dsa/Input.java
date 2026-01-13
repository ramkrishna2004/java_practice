import java.util.Scanner;
public class Input {

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int ValInt = in.nextInt();
        float valFloat = in.nextFloat();
        short valShort = in.nextShort();
        long valLong = in.nextLong();
        boolean valBoolean = in.nextBoolean();
        double valDouble = in.nextDouble();
        byte valByte = in.nextByte();
        char valChar = in.next().charAt(0);
        System.out.println(ValInt);
        System.out.println(valBoolean);
        System.out.println(valDouble);
        System.out.println(valByte);
        System.out.println(valChar);
        System.out.println(valFloat);
        System.out.println(valShort);
        System.out.println(valLong);
        in.close();
    }
}
