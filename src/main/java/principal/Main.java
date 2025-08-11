package principal;


import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        File file = new File("C:\\Users\\gusta\\OneDrive\\Área de Trabalho\\teste\\tes.txt");
        Scanner sc  = null;

        try{
            sc = new Scanner(file);
            while(sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        }
        catch(IOException e){
            System.out.println("Error: "+e.getMessage());
        }
        finally{
            if(sc!=null){
                sc.close();
            }

        }



    }
}