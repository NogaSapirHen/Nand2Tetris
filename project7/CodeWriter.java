import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class CodeWriter {
    static final int lcl = 300;
    static int sp = 256;
    static final int temp = 5;
    static final int stPointer = 16;
    static final int arg = 400;
    static final int thisPointer = 3;
    static final int thatPointer = 4;
    static FileWriter fw;
    static HashMap<String, String> asmArtmtcs = new HashMap<>();
    static int labels = 0;

    public CodeWriter (boolean isdir, String dirName) {
        if(isdir == false){
            try {
            File output = new File("file.asm");
            boolean created = output.createNewFile();
            if (!created) {
                output.delete();
                output = new File("file.asm");
            }
            fw = new FileWriter (output, true);
            } catch (IOException e) {
                    System.out.println("An error occurred.");
            }
        }
        if(isdir == true)
        {   try {
                File output = new File(dirName+"/dir.asm");
                fw = new FileWriter (output, true);
            }
            catch (IOException e) {
                System.out.println("An error occurred.");
             }
        }
        asmArtmtcs.put("local", "@LCL");
        asmArtmtcs.put("argument", "@ARG");
        asmArtmtcs.put("this", "@THIS");
        asmArtmtcs.put("that", "@THAT");
        asmArtmtcs.put("temp", "@5");
        asmArtmtcs.put("add", "M=D+M");
        asmArtmtcs.put("sub", "M=M-D");
        asmArtmtcs.put("and", "M=D&M");
        asmArtmtcs.put("or", "M=D|M");
        asmArtmtcs.put("neg", "M=-M");
        asmArtmtcs.put("not", "M=!M");
        asmArtmtcs.put("eq", "D;JEQ");
        asmArtmtcs.put("gt", "D;JGT");
        asmArtmtcs.put("lt", "D;JLT");

    }

    public void close (){
        try {
            fw.close();
        } catch (Exception e) {
            System.out.println("An error occurred.");
        }
    }

    public void writeArithmetic (String command){
        try {
            
        if (command.equals("add") || command.equals("sub") || command.equals("and") || command.equals("or")){
            fw.write("@SP\n");
            fw.write ("AM=M-1\n");
            fw.write("D=M\n");
            fw.write ("@SP\n");
            fw.write ("A=M-1\n");
            fw.write(asmArtmtcs.get(command)+'\n');

        }
        else if (command.equals("neg") || command.equals("not")) {

            fw.write("@SP\n");
            fw.write("A=M-1\n");
            fw.write(asmArtmtcs.get(command)+'\n');

            
        }
        else { // command is eq || gt || lt
                String jump = "LABEL"+String.valueOf(labels);
                labels++;
                fw.write("@SP\n");
                fw.write("AM=M-1\n");
                fw.write("D=M\n");
                fw.write("@SP\n");
                fw.write("A=M-1\n");
                fw.write("D=M-D\n");
                fw.write("M=-1\n");
                fw.write("@"+jump+'\n');
                fw.write(asmArtmtcs.get(command)+'\n');
                fw.write("@SP\n");
                fw.write("A=M-1\n");
                fw.write("M=0\n");
                fw.write("(" + jump + ")"+'\n');

        }    
        } catch (Exception e) {
            System.out.println("An error occurred.");
            }

    }
   public void WritePushPopOld(String command, String segment, int index) {
    int addr = 0;
    String staddr = "";
    if (command.equals("C_POP")) {    //------POP------
        if (segment.equals("local"))
            addr = lcl + index;
        else if (segment.equals("pointer")) {
            if (index == 0) 
                addr = 3;
            else addr = 4;
            try { 
                fw.write("@SP\nA=M\nD=M\n@" + addr + "\nM=D\n@SP\nM=M-1\n");
            } 
            catch (Exception e) {
                System.out.println("An error occurred while writing C_POP.");
            }
        }else if (segment.equals("that"))
            staddr = index + "\nD=A\n@4\nA=D+M";
        else if (segment.equals("this"))
            staddr = index + "\nD=A\n@3\nA=D+M";
        else if (segment.equals("temp"))
            addr = temp + index;
        else if (segment.equals("static"))
            addr = stPointer + index;
        else if (segment.equals("argument"))
            addr = arg + index;
        else {
            System.out.println("Invalid segment: " + segment);
            return;
        }
        try {
            if(!segment.equals("pointer")&& !segment.equals("this") && !segment.equals("that"))
                 fw.write("@" + addr + "\nD=A\n@SP\nAM=M-1\nD=M\n@" + addr + "\nM=D\n");
            if(segment.equals("this") || segment.equals("that"))
            fw.write("@" + staddr + "\nD=A\n@SP\nAM=M-1\nD=M\n@" + staddr + "\nM=D\n");
        } catch (Exception e) {
            System.out.println("An error occurred while writing C_POP.");
        }
    }

    if (command.equals("C_PUSH")) {  //-----PUSH------
        if (segment.equals("constant")) {
            try {
                fw.write("@" + index + "\nD=A\n@SP\nAM=M+1\nA=A-1\nM=D\n"); 
                //*    (@SP\nM=M+1\n")
            } catch (Exception e) {
                System.out.println("An error occurred while writing C_PUSH constant.");
            }
        } else if (segment.equals("local"))
            addr = lcl + index;
        else if (segment.equals("pointer")) {
            if (index == 0)
                addr = 3;
            else addr = 4;  }
        else if (segment.equals("that"))
        try {
            fw.write("@"+ index + "\nD=A\n@4\nA=D+M\n");

        } catch  (Exception e) {
            System.out.println("An error occurred while writing C_PUSH constant.");
        }
        
        else if (segment.equals("this"))
            try {
            fw.write("@"+ index + "\nD=A\n@3\nA=D+M\n");

        } catch  (Exception e) {
            System.out.println("An error occurred while writing C_PUSH constant.");
        }
        else if (segment.equals("temp"))
            addr = temp + index;
        else if (segment.equals("static"))
            addr = stPointer + index;
        else if (segment.equals("argument"))
            addr = arg + index;
        else {
            System.out.println("Invalid segment: " + segment);
            return;
        }
        try {
            if (!segment.equals("constant") && !segment.equals("this") && !segment.equals("that")) {  // Skip this part for "constant"
                fw.write("@" + addr + "\nD=M\n@SP\nA=M\nM=D\n@SP\nM=M+1\n");
            }
            else if(!segment.equals("constant")) {
                fw.write("D=M\n@SP\nA=M\nM=D\n@SP\nM=M+1\n");
                }
        } catch (Exception e) {
            System.out.println("An error occurred while writing C_PUSH.");
        }
    }
    }

    public void WritePushPop(String command, String segment, int index) {
        String staddr = "";
        if (command.equals("C_PUSH")) {

            if(segment.equals("constant")){
                try {
                    fw.write("@" + index + "\nD=A\n@SP\nAM=M+1\nA=A-1\nM=D\n"); 
                    //*    (@SP\nM=M+1\n")
                } catch (Exception e) {
                    System.out.println("An error occurred while writing C_PUSH constant.");
                }
            }
            else if(segment.equals("static")){
                staddr+="@STATIC"+index+"\nD=M\n@SP\nA=M\nM=D\n@SP\nM=M+1\n";
            }
            else {
                staddr = "@"+index+"\nD=A\n"; //for all segments
                if(segment.equals("temp")) //treating temp
                {
                    staddr += asmArtmtcs.get(segment)+"\n";
                
                }   
                else if(segment.equals("pointer")) //treating pointer
                {
                    staddr+= "@3\n";
                }
                else {
                    staddr += asmArtmtcs.get(segment) + "\nA=M\n";
                }

                staddr += "A=D+A\nD=M\n@SP\nA=M\nM=D\n@SP\nM=M+1\n"; //for all segments

            }
        }

        if(command.equals("C_POP")){

            if(segment.equals("static")) //treating static
            {
                staddr +="@SP\nAM=M-1\nD=M\n@STATIC"+index+"\nM=D\n";
                
            }
            else // treating other segments
            {   
                staddr = "@"+index+"\nD=A\n"; //for all segments
                if(segment.equals("temp")) //treating temp
                {
                    staddr += asmArtmtcs.get(segment)+ "\n";
                
                }   
                else if(segment.equals("pointer")) //treating pointer
                {
                    staddr+= "@3\n";
                }
                else {
                    staddr += asmArtmtcs.get(segment) + "\nA=M\n";
                }

                staddr+= "D=D+A\n@R13\nM=D\n@SP\nAM=M-1\nD=M\n@R13\nA=M\nM=D\n";
            }
        }
        try {
            fw.write(staddr); 
        } catch (Exception e) {
            System.out.println("An error occurred");
        }
    
}


}

