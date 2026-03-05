import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesite putanju do originalne datoteke: ");
        String original = sc.nextLine();
        System.out.print("Unesite putanju do destinacijske datoteke: ");
        String kopija = sc.nextLine();
        File inputFile = new File(original);
        File outputFile = new File(kopija);
        FileReader in = new FileReader(inputFile);
        FileWriter out = new FileWriter(outputFile);

        int c;
        while ((c = in.read()) != -1) {
            out.write(c);
        }
        in.close();
        out.close();
    }
}
