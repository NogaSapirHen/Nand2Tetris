import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {

    String line;
    //static int i = 0;
    static BufferedReader reader;


    public Parser(File source) {
        try {
            reader = new BufferedReader(new FileReader(source));
           // System.out.println("Parser construct worked");
            advance();
        }
        catch (IOException e){}

    }

    public boolean hasMoreLines() {
        try {
            reader.mark(1000);
            if (reader.readLine() != null) {
                //System.out.println("Parser hasmorelines worked");
                reader.reset();
                return true; }

            return false;
        }
        catch (IOException e){
            return false;
        }
    }

    public void advance() {
        try {
            if (hasMoreLines())
            {
            line = reader.readLine();
            line = line.trim();
            while(line.trim().isEmpty() || line.trim().startsWith("// ")) {
                line = reader.readLine();
                line = line.trim(); }
            //i++ ;
            }
        }
        catch (IOException e){
            System.err.println("something went wrong");
        }
    }

    //public int getI(){
//return i;
   // }

    public char instructionType() {
        //System.out.println(line);
        if (line.charAt(0) == '@')
            return 'A';
        else if (line.charAt(0) == '(')
            return 'L';
        else return 'C';
    }

    public String symbol() {
        if (instructionType() == 'A') {
            return line.substring(1);
        } else if (instructionType() == 'L') {
            return line.substring(1, line.length() - 1);
        } //else throw new Exception("Not a Label or 'A' instruction!");
        else return null;
    }

    public String dest() {
        //if(instructionType() != 'C')
          //  throw new Exception("Not a 'C' instruction!");
        int i = line.indexOf('=');
        if (i != -1){
            return line.substring(0, i);
        }
        return null;
    }

    public String comp() {
        //if(line.instructionType != 'C')
           // throw new Exception("Not a 'C' instruction!");
        int i = line.indexOf('=');
        int j = line.indexOf(';');
        if (j != -1) {
            return line.substring(i+1,j);
        }
        return line.substring(i+1);
    }

    public String jump() {
        //if(line.instructionType != 'C')
           // throw new Exception("Not a 'C' instruction!");
        int i = line.indexOf(';');
        if(i == -1)
            return null;
        return line.substring(i+1);
    }
}