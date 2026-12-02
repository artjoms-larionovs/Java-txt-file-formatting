

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {




        try {
            while (true) {
                Scanner sc = new Scanner(System.in);
                System.out.println("input command:");
                String command = sc.next();
                String fileName;
                //check the command
                switch (command) {
                    case "print":
                        //output the contents of the file
                        fileName = sc.next();
                        sc = new Scanner(new FileReader(fileName));
                        String s;
                        while (sc.hasNext()) {
                            s = sc.nextLine();
                            System.out.println(s);
                        }
                        break;
                    case "format":
                        //rewrites the file content in the correct format.
                        fileName = sc.next();
                        sc = new Scanner(new FileReader(fileName));
                        String a;
                        String[] mas;
                        int i=0;
                        char word;
                        while (sc.hasNext()) {
                            a=sc.nextLine();
                            i++;
                        }
                        sc.close();
                        sc = new Scanner(new FileReader(fileName));
                        mas = new String[i];
                        i=0;
                        int center=0;
                        while (sc.hasNext()) {

                            a = sc.nextLine();
                            if (a.isEmpty())  {
                                continue;
                            }
                            else {
                                mas[i]=a;
                                i++;
                                if (a.length()>center) {
                                    center=a.length();
                                }
                            }

                        }
                        for (int j=0;j<i;j++){
                            word=Character.toUpperCase(mas[j].charAt(0));
                            mas[j]=word+mas[j].substring(1);
                        }
                        sc.close();
                        FileWriter writer = new FileWriter(fileName);
                        int enter=0;
                        for (String format : mas) {
                            if (format==null) continue;
                            int left = ((center)-format.length())/2;
                            int right = center-format.length()-left;
                            String centered = " ".repeat(left) + format + " ".repeat(right);
                            if (enter%2==0 && enter !=0) {
                                writer.write("\n");
                                writer.write(centered);
                                writer.write("\n");
                                enter++;
                            }
                            else {
                                writer.write(centered);
                                writer.write("\n");
                                enter++;
                            }


                        }
                        writer.close();
                        break;

                    case "exit":
                        break;
                }
                if (command.startsWith("exit")) {
                    sc.close();
                    break;
                }
            }
        }
        catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

    }

}