import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class Parser {
    
    String cmd;
    static BufferedReader reader;


    public Parser(File source) {
        try {
            reader = new BufferedReader(new FileReader(source));
            System.out.println(source.getName());
            advance();
        }
        catch (IOException e){
            System.err.println("something went wrong - bufferReader " + source.getName());
            //if(reader == null) System.err.println("reader");
        }

    }
    
    public void closeMyReader() {
        try {
            reader.close();
        } catch (IOException e) { 
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public boolean hasMoreLines() {
        try {
            reader.mark(1000);
            if (reader.readLine() != null) {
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
            cmd = reader.readLine();
            cmd = cmd.trim();
            while(cmd.trim().isEmpty() || cmd.trim().startsWith("// ")) {
                //if(cmd == null) break;
                cmd = reader.readLine();
                cmd = cmd.trim(); }
            }
           // System.out.println(cmd+'\n');
        }
        catch (IOException e){
            System.err.println("something went wrong - advance");
        }
    }

    public String commandType() {
        if (cmd.substring(0, 2).equals("po")) {
            return "C_POP";
        }
        else if (cmd.substring(0, 2).equals("pu")) {
            return "C_PUSH";
        }
        else return "C_ARITHMETIC";
    }

    public String arg1 () {

        String str[] = cmd.split(" ");

        if (this.commandType().equals("C_ARITHMETIC")) {
            return str[0];
        }
        else return str[1];

    }

    public int arg2 () {
        // only push and pop commands
        String str[] = cmd.split(" ");
     //   System.out.println(Integer.parseInt(str[2]));
        return Integer.parseInt(str[2]);

    }
}
