package Day3;
import java.util.*;
public class CombinedAccessRightsChecker {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Permission code : ");
        int code = sc.nextInt();
        if(code < 1 || code > 7){
            System.out.print("Wrong Input");
            return;
        }

        String view = (code & 1) == 1 ? "Yes" : "No";
        String edit = (code & 2) == 2 ? "Yes" : "No";
        String delete = (code & 4) == 4 ? "Yes" : "No";

        System.out.print("Code " + code + " -> " + " view : " + view +" | Edit : "+ edit + " | Delete : " + delete);







    }
}
