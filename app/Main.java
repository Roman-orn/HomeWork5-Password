import java.util.Scanner;

public class Main {
    static String password;

    static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.print("Input password: ");
            password = sc.nextLine();

            if(password.contains(" ")){
                System.out.println("The password must not contain a space!");
                continue;
            }

            if(password.length() > 16){
                System.out.println("The password must not contain more than 16 characters!");
                continue;
            }

            String infoMessage = checkPassword(password);
            System.out.println("Password strength: " + infoMessage);
            break;
        }
    }

    static String checkPassword(String password){
        boolean startsWithNumber = false;
        boolean hasUpperCases = false;
        boolean hasLowerCase = false;
        boolean hasSpecialChar = false;
        boolean hasNumber = false;
        boolean hasLength = false;
        int count = 0;

        char[] chars = password.toCharArray();
        if(Character.isDigit(chars[0])) startsWithNumber = true;
        for (char c : chars){
            if(Character.isUpperCase(c)) hasUpperCases = true;
            if(Character.isLowerCase(c)) hasLowerCase = true;
            if(c == '!' || c == '@' || c == '#' || c == '$' || c == '%') hasSpecialChar = true;
            if(Character.isDigit(c)) hasNumber = true;
            if(++count >= 8) hasLength = true;
        }

        return (!startsWithNumber &&
                hasUpperCases &&
                hasLowerCase &&
                hasSpecialChar &&
                hasNumber &&
                hasLength) ? "STRONG" : "WEAK";
    }
}
