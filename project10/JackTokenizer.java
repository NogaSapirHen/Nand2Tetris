import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.StreamTokenizer;

public class JackTokenizer {
    
    BufferedReader reader;
    StreamTokenizer tokenizer;
    //String prevSVal;
    public JackTokenizer(File file)
    {
         try {
            reader = new BufferedReader(new FileReader(file));
            tokenizer = new StreamTokenizer(reader);

            tokenizer.resetSyntax();
        
        // Set up word characters including quotes
        tokenizer.wordChars('a', 'z');
        tokenizer.wordChars('A', 'Z');
        tokenizer.wordChars('_', '_');
        tokenizer.wordChars('0', '9');
       // tokenizer.wordChars('"', '"'); 

        tokenizer.quoteChar('"'); // Make quotes part of words
        
        // Handle whitespace
        tokenizer.whitespaceChars(' ', ' ');
        tokenizer.whitespaceChars('\n', '\n');
        tokenizer.whitespaceChars('\r', '\r');
        tokenizer.whitespaceChars('\t', '\t');
        
        // Handle numbers
        tokenizer.parseNumbers();
        
        // Handle comments
        tokenizer.slashStarComments(true);
        tokenizer.slashSlashComments(true);
        
        // Define symbols
        String symbols = "{}()[].,;+-*/&|<>=~";
        for (char c : symbols.toCharArray()) {
            tokenizer.ordinaryChar(c);
        }
         //   System.out.println("jackTockenizer  worked");
            
        }
        catch (IOException e){
            System.err.println("constructing JackTockenizer went wrong");
        }
    }


    public boolean  hasMoreTokens () {
        boolean hasToken = true;
        try {
            if (tokenizer.nextToken() == StreamTokenizer.TT_EOF) {
                hasToken = false;}
            tokenizer.pushBack(); 
            return hasToken;
        } catch (IOException e) {
            return false; 
        }
    }

    public void pushBack () 
    {
        //System.out.println("Before pushBack, prevSval: " + prevSVal);
        //System.out.println("Before pushBack, sval: " + tokenizer.sval);
        tokenizer.pushBack();
        //tokenizer.sval = prevSVal;
        //System.out.println("After pushBack, restored sval: " + tokenizer.sval);
    }


    public void advance () {
        if (hasMoreTokens()) {
            try {
                //prevSVal = tokenizer.sval;
                tokenizer.nextToken();
                //prevSVal = tokenizer.sval;
                String word;
                if (tokenizer.ttype == StreamTokenizer.TT_NUMBER) {
                    // Convert double to int to String
                    word = String.valueOf((int)tokenizer.nval);
                } else {
                    // For words, identifiers, and other tokens
                    word = String.valueOf((char)tokenizer.ttype);
                }
                //System.out.println(word);
            } catch (IOException e) {
                System.err.println("advance JackTockenizer went wrong");
            }
        }
    }

    public String tokenType () {
        String [] keyWords = {"class", "constructor", "function", "method", "field", "static", "var", "int", "char", "boolean", "void", "true", "false", "null", "this", "let", "do", "if", "else", "while", "return"};
        if (tokenizer.ttype == tokenizer.TT_WORD) {
            for (String word:keyWords) {
                if (tokenizer.sval.equals(word)) {
                    return "KEYWORD";
                }
            }
            return "IDENTIFIER";
        }
        if (tokenizer.ttype == '"') {  // If it's a string constant
                return "STRING_CONST";
            }
            
        if (tokenizer.ttype == tokenizer.TT_NUMBER) {       
            return "INT_CONST"; }
        return "SYMBOL";    
    }

    public String keyWord () {
        return tokenizer.sval; //.toUpperCase();
    }

    public char symbol () {
    char c = (char)tokenizer.ttype;    
        return c;
    }

    public String identifier () {
       //System.out.println("Current token type: " + tokenizer.ttype);
        //System.out.println("Current sval: " + tokenizer.sval);
        return tokenizer.sval;
    }
     
    public int intVal() { // if tokenType is a INT_CONST
        return (int)tokenizer.nval;
    }
    

    public String stringVal () { // if tockenType is a STRING_CONST
        return tokenizer.sval; //.substring(1, tokenizer.sval.length()-1); //** 
    } 

}
