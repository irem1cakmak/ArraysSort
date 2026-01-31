import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int temp;
        System.out.print("How many elements will the array have: ");
        int number = scanner.nextInt();
        int array[] = new int[number];
        for (int i = 0; i < array.length ; i++) {
            System.out.println("Enter the elements of the array:");
            array[i]= scanner.nextInt();
        }
        for (int i = 0; i < array.length ; i++) {
            System.out.println("array[ " + i + " ] = " + array[i]);

        }
        System.out.println("Sort Array : ");
        for (int j = 0; j < array.length-1 ; j++) {
            for (int i = 0; i < array.length-1-j ; i++) {
                if (array[i] > array[i+1]) {
                    temp=array[i];
                    array[i]=array[i+1];
                    array[i+1]=temp;
                }
            }
        }

        for (int i = 0; i < array.length ; i++) {
            System.out.println("array[ " + i + " ] = " + array[i]);
        }

    }
}