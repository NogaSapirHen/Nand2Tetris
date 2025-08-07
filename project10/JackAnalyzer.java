import java.io.File;
import java.io.FileWriter;

public class JackAnalyzer {

    FileWriter fw;
    JackTokenizer tokenizer;

    public JackAnalyzer(File file, File output)
    {
         try {
            fw = new FileWriter(output);
            tokenizer = new JackTokenizer(file);
            CompilationEngine ce = new CompilationEngine(file, output);
            ce.compileClass();
            
        } catch (Exception e) {
            System.out.println("An error occurred while constructing jackAnalyzer");
        }
       // tokenizer = new JackTokenizer(file);
    }

    public void VersionZero () {
       // SYMBOL STRING_CONST  KEYWORD  INT_CONST  IDENTIFIER  

        try {
            fw.write("<tokens>\n");
            while (tokenizer.hasMoreTokens()) {
                String type = tokenizer.tokenType();
                System.out.println("Token type: " + type);
                if (type.equals("SYMBOL")) {
                    fw.write ("<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                }
                else if (type.equals("STRING_CONST")) {
                    fw.write ("<stringConstant> "+ tokenizer.stringVal() +" </stringConstant>\n");
                }
                else if (type.equals("KEYWORD")) {
                    fw.write ("<keyword> "+ tokenizer.keyWord() +" </keyword>\n");
                }
                else if (type.equals("INT_CONST")) {
                    fw.write ("<integerConstant> "+ tokenizer.intVal() +" </integerConstant>\n");
                }
                else fw.write("<identifier> " + tokenizer.identifier() + " </identifier>\n");
                tokenizer.advance();
            }
            fw.write("</tokens>\n");
            fw.close();
        } catch (Exception e) {
        }
    }
    
}
