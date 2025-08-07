import java.io.File;

public class Main {
     public static boolean isdir= false;
    public static void main(String[] args) {

        String fileName = args[0];
        File file = new File(fileName);
        if (file.isDirectory())
        {
          isdir = true;
          File[] vmFiles = file.listFiles((dir1, name) -> name.endsWith(".vm"));
          for (File vmFile : vmFiles) {
               
               try {
                    Parser parser = new Parser(vmFile);
                    CodeWriter codeWriter = new CodeWriter(isdir , fileName);
                    if(vmFile.length() == 0 || ! vmFile.exists()) System.out.println("file is empty");
                    boolean hasMoreLines = true;
                         while (hasMoreLines) {
                         hasMoreLines = parser.hasMoreLines();
                         //System.out.println("loop num");
                         String command = parser.commandType();
                              if (command.equals("C_ARITHMETIC")) {
                              //  System.out.println("c arithmetic");
                                   codeWriter.writeArithmetic(parser.arg1()); }
                              else {
                                   codeWriter.WritePushPop(command, parser.arg1(), parser.arg2());
                              }    
                                   parser.advance();
                              }
                              codeWriter.close();
                              parser.closeMyReader();
                }
        
                   catch (Exception e) {
                  
               }}
           
        } 
      //  System.out.println("File exists: " + file.exists());
     //   System.out.println ("Path: " + file.getAbsolutePath());
        else {
               Parser parser = new Parser(file);
          CodeWriter codeWriter = new CodeWriter(isdir, fileName);

          boolean hasMoreLines = true;
               while (hasMoreLines) {
               hasMoreLines = parser.hasMoreLines();
               //System.out.println("loop num");
               String command = parser.commandType();
                    if (command.equals("C_ARITHMETIC")) {
                    //  System.out.println("c arithmetic");
                         codeWriter.writeArithmetic(parser.arg1()); }
                    else {
                         codeWriter.WritePushPop(command, parser.arg1(), parser.arg2());
                    }    
                         parser.advance();
                    }
                    codeWriter.close();
                    parser.closeMyReader();
               }
          }
        
    }


