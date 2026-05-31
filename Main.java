import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int exit = 0;
        do {
            System.out.println("==== StudyConsole ====");
            System.out.println("1. \u79D1\u76EE\u767B\u9332");
            System.out.println("2. \u5B66\u7FD2\u8A18\u9332\u8FFD\u52A0");
            System.out.println("3. \u96C6\u8A08\u8868\u793A");
            System.out.println("0. \u7D42\u4E86");
            int choice = scanner.nextInt();
            if (choice == 1){
                System.out.println("\u79D1\u76EE\u767B\u9332");
            } else if (choice == 2){
                System.out.println("\u5B66\u7FD2\u8A18\u9332\u8FFD\u52A0");
            } else if (choice == 3){
                System.out.println("\u5B66\u7FD2\u8A18\u9332\u8FFD\u52A0");
            } else {
                System.out.println("Done");
                exit = 1;
            }
        } while ( exit != 1);
        scanner.close();
    }
}




class App {

}

class Model {

}

class Service {

}