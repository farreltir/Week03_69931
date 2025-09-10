import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;
        int option;

        System.out.print("Masukkan Nama Anda : ");
        input = scanner.nextLine();
        System.out.println("------------------------------");
        System.out.println("String anda : " + input);

        System.out.println("1. charAt \t\t2. length");
        System.out.println("3. substring(n) \t4. substring(m,n)");
        System.out.println("5. contains \t\t6. concat");
        System.out.println("7. replace \t\t8. split");
        System.out.println("9. lowerCase \t\t10. upperCase");

        System.out.print("Pilih menu : ");
        option = scanner.nextInt();

        switch (option) {
            case 1:
                System.out.println("---------charAt---------");
                System.out.println("Nama : " + input);
                System.out.print("Input : ");
                int input_charAt;
                input_charAt = scanner.nextInt();

                if (input_charAt >= 0 && input_charAt < input.length()) {
                    char result = input.charAt(input_charAt);
                    System.out.println("Hasil : " + result);
                } else {
                    System.out.println("Indeks tidak valid!");
                }
                break;

            case 2:
                System.out.println("---------length---------");
                System.out.println("Nama : " + input);
                int length = input.length();
                System.out.println("Hasil : " + length);
                break;

            case 3:
                System.out.println("---------substring(n)---------");
                System.out.println("Nama : " + input);
                System.out.print("Input : ");
                int startIndex = scanner.nextInt();

                if (startIndex >= 0 && startIndex < input.length()) {
                    String substring = input.substring(startIndex);
                    System.out.println("Hasil : " + substring);
                } else {
                    System.out.println("Indeks tidak valid!");
                }
                break;

            case 4:
                System.out.println("---------substring(m,n)---------");
                System.out.println("Nama : " + input);
                System.out.print("Input mulai : ");
                int startIndexSubstring = scanner.nextInt();
                System.out.print("Input akhir: ");
                int endIndexSubstring = scanner.nextInt();

                if (startIndexSubstring >= 0 && endIndexSubstring > startIndexSubstring
                        && endIndexSubstring <= input.length()) {
                    String substring = input.substring(startIndexSubstring, endIndexSubstring);
                    System.out.println("Hasil : " + substring);
                } else {
                    System.out.println("Indeks tidak valid!");
                }
                break;

            case 5:
                System.out.println("---------contains---------");
                System.out.println("Nama : " + input);
                System.out.print("Input : ");
                String searchWord = scanner.next();

                if (input.contains(searchWord)) {
                    System.out.println("Hasil : true");
                } else {
                    System.out.println("Hasil : false");
                }
                break;

            case 6:
                System.out.println("---------concat---------");
                System.out.println("Nama : " + input);
                System.out.print("Input : ");
                scanner.nextLine();
                String secondString = scanner.nextLine();

                String concatenatedString = input.concat(secondString);
                System.out.println("Hasil : " + concatenatedString);
                break;

            case 7:
                System.out.println("---------replace---------");
                System.out.println("Nama : " + input);
                System.out.print("Input kata yang diganti : ");
                String targetString = scanner.next();
                System.out.print("Input kata pengganti : ");
                String replacementString = scanner.next();

                String replacedString = input.replace(targetString, replacementString);
                System.out.println("Hasil : " + replacedString);
                break;

            case 8:
                System.out.println("---------split---------");
                System.out.println("Nama : " + input);
                System.out.print("Input : ");
                String delimiter = scanner.next();

                String[] splittedStrings = input.split(delimiter);
                for (String str : splittedStrings) {
                    System.out.print("Hasil : ");
                    System.out.println(str);
                }
                break;

            case 9:
                System.out.println("---------lowerCase---------");
                System.out.println("Nama : " + input);
                String lowerCaseString = input.toLowerCase();
                System.out.println("Hasil : " + lowerCaseString);
                break;

            case 10:
                System.out.println("---------upperCase---------");
                System.out.println("Nama : " + input);
                String upperCaseString = input.toUpperCase();
                System.out.println("Hasil : " + upperCaseString);
                break;

            default:
                System.out.println("INVALID INPUT !!");
                break;
        }
        scanner.close();
    }
}
