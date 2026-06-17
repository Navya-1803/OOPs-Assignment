import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Stock {
    String name;
    double numberOfShare;
    double sharePrice;

    public Stock(String name, double numberOfShare, double sharePrice){
        this.name = name;
        this.numberOfShare = numberOfShare;
        this.sharePrice = sharePrice;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of stocks: ");
        int N = sc.nextInt();


    }


}
