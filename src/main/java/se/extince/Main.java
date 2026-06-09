package se.extince;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    int myNumber=0;
    Scanner scanner = new Scanner(System.in);
    IO.println("Enter a number: ");
    myNumber = scanner.nextInt();

    for(int i=0;i<=10;i++)
    {
        IO.println(myNumber + " x " + i + "="+myNumber*i);
    }


    }


}
