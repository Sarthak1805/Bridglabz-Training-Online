import java.util.Scanner;

public class problem5 {
    public static void main(String[] args) {
        
        int code = 7;
        int remaining = code;

        String delete = "No";
        String edit = "No";
        String view = "No";

        if (remaining >= 4) {
            delete = "Yes";
            remaining -= 4;
        }
        if (remaining >= 2) {
            edit = "Yes";
            remaining -= 2;
        }
        if (remaining >= 1) {
            view = "Yes";
            remaining -= 1;
        }

    
        System.out.println("Delete: " + delete);
        System.out.println("Edit: " + edit);
        System.out.println("View: " + view);
    }
}