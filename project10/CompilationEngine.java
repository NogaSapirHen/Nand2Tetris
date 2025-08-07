import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class CompilationEngine {

    String indentation = "";
    FileWriter fw;
    JackTokenizer tokenizer;
    String stIdentifier;

    public CompilationEngine (File input, File output){

        try {
            fw = new FileWriter(output, true);
            tokenizer = new JackTokenizer(input);
            
        } catch (Exception e) {
            System.out.println("An error occurred while constructing");
        }
        
    }

    public void compileClass () {
        try {
            tokenizer.advance(); //testing
            fw.write("<class>\n");
             indentation += "\t"; //add tab
            fw.write(indentation + "<keyword> " + tokenizer.keyWord() + " </keyword>\n");
           // System.out.println("Wrote class keyword");
            tokenizer.advance();
            fw.write(indentation + "<identifier> " + tokenizer.identifier() + " </identifier>\n");
            tokenizer.advance();
           // System.out.println("Wrote class name");
            fw.write(indentation + "<symbol> " + tokenizer.symbol() + " </symbol>\n");
            tokenizer.advance();
           // System.out.println("Wrote opening brace");
           // System.out.println("Before classVarDec, token type: " + tokenizer.tokenType());
           // System.out.println("Before classVarDec, token: " + 
           // (tokenizer.tokenType().equals("KEYWORD") ? tokenizer.keyWord() : "not a keyword"));
            if ((tokenizer.tokenType().equals("KEYWORD")) && ( tokenizer.keyWord().equals("field") || tokenizer.keyWord().equals("static"))) {
                compileClassVarDec(); }
        
            while (tokenizer.tokenType().equals("KEYWORD") && 
            (tokenizer.keyWord().equals("constructor") || 
             tokenizer.keyWord().equals("function") || 
             tokenizer.keyWord().equals("method"))) {
               // System.out.println("Found subroutine: " + tokenizer.keyWord());
                compileSubroutine();
            } 
            fw.write(indentation + "<symbol> " + tokenizer.symbol() + " </symbol>\n");
            tokenizer.advance();
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</class>" + '\n');
            fw.flush();
            fw.close();
        } catch (Exception e) {
            System.out.println("couldn't complie class");
        }

    }

    public void compileClassVarDec () {
       //  indentation += "  "; //add tab
        try {
            if (tokenizer.tokenType().equals("KEYWORD")){
                 while (tokenizer.keyWord().equals ("static") || tokenizer.keyWord().equals ("field")) { 
                    fw.write(indentation + "<classVarDec>" + '\n');
                     indentation += "\t"; //add tab
                  //  tokenizer.advance();
                    fw.write(indentation + "<keyword> " + tokenizer.keyWord () + " </keyword>\n");
                    tokenizer.advance();

                    if (tokenizer.tokenType().equals ("KEYWORD") && (tokenizer.keyWord().equals ("char") ||
                     tokenizer.keyWord().equals ("int") || 
                     tokenizer.keyWord().equals ("boolean"))) {
                        fw.write (indentation + "<keyword> " + tokenizer.keyWord() + " </keyword>\n");
                        }
                    else {
                        fw.write (indentation + "<identifier> " + tokenizer.identifier() + " </identifier>\n");
                      }
                    tokenizer.advance(); 

                    fw.write (indentation + "<identifier> "+ tokenizer.identifier() +" </identifier>\n");
                    tokenizer.advance();
                    if (tokenizer.tokenType().equals("SYMBOL")) {
                        while (tokenizer.symbol() == ',') {
                            fw.write (indentation + "<symbol> " + tokenizer.symbol() + " </symbol>\n");
                            tokenizer.advance();
                            fw.write (indentation + "<identifier> "+ tokenizer.identifier() +" </identifier>\n");
                            tokenizer.advance(); } }
                    fw.write (indentation + "<symbol> " + tokenizer.symbol() + " </symbol>\n");        
                    tokenizer.advance();
                    indentation = indentation.substring(0, indentation.length()-1); //remove tab
                    fw.write(indentation + "</classVarDec>" + '\n');
                }     
            }
       

        } catch (Exception e) {
            System.out.println("can't compile 'compileClassVarDec'");
        }
    }

    public void compileSubroutine () {
        
        try{
            fw.write(indentation + "<subroutineDec>" + '\n');
             indentation += "\t"; //add tab
            //tokenizer.advance();
            fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n");
            tokenizer.advance();

            if (tokenizer.tokenType().equals ("KEYWORD") && (tokenizer.keyWord().equals ("char") ||
                     tokenizer.keyWord().equals ("int") || 
                     tokenizer.keyWord().equals ("boolean")||
                     tokenizer.keyWord().equals ("void"))) {
                        fw.write (indentation + "<keyword> " + tokenizer.keyWord() + " </keyword>\n");
                        }
            else {
                        fw.write (indentation + "<identifier> " + tokenizer.identifier() + " </identifier>\n");
                      }
            tokenizer.advance(); 

            fw.write (indentation + "<identifier> "+ tokenizer.identifier() +" </identifier>\n");
            tokenizer.advance();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            compileParameterList();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            compileSubroutineBody();
            indentation = indentation.substring(0, indentation.length()-1); // remove tab
            fw.write(indentation + "</subroutineDec>" + '\n');
        }
        catch(Exception e) {
            System.out.println("can't compile 'Subroutine'");
        }
    }

    public void compileParameterList () {

        try {
            fw.write(indentation + "<parameterList>" + '\n');
             indentation += "\t"; //add tab
            while(!tokenizer.tokenType().equals("SYMBOL") && tokenizer.symbol()!=')' )
            {
                fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n");
                tokenizer.advance();
                fw.write (indentation + "<identifier> "+ tokenizer.identifier() +" </identifier>\n");
                tokenizer.advance();
                if(tokenizer.symbol() == ','){
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                }
            }
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</parameterList>" + '\n');
        }
        catch(Exception e) {
            System.out.println("can't compile 'compileParameterList'");
        }

    }

    public void compileSubroutineBody () {
        try {
            fw.write(indentation + "<subroutineBody>" + '\n');
             indentation += "\t"; //add tab
            //tokenizer.advance();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            while(tokenizer.tokenType().equals("KEYWORD")&& tokenizer.keyWord().equals("var"))
            {
                complieVarDec();
            }
            compileStatements();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</subroutineBody>" + '\n');
        }
        catch (Exception e) {
            System.out.println("can't compile 'SubroutineBody'");
        }

    }

    public void complieVarDec () {
        while (tokenizer.keyWord().equals("var")) {
            try {
              //  fw.write(indentation + "<varDec>\n");
                //tokenizer.advance();
                while (tokenizer.keyWord().equals("var")) {
                    fw.write(indentation + "<varDec>\n");
                     indentation += "\t"; //add tab
                    fw.write (indentation + "<keyword> " + tokenizer.keyWord() + " </keyword>\n"); // var
                    tokenizer.advance();
                    
                    if (tokenizer.tokenType().equals ("KEYWORD") && (tokenizer.keyWord().equals ("char") ||
                     tokenizer.keyWord().equals ("int") || 
                     tokenizer.keyWord().equals ("boolean"))) {
                        fw.write (indentation + "<keyword> " + tokenizer.keyWord() + " </keyword>\n");
                        }
                    else {
                        fw.write (indentation + "<identifier> " + tokenizer.identifier() + " </identifier>\n");
                      }
                    tokenizer.advance(); 
                    fw.write (indentation + "<identifier> " + tokenizer.identifier() + " </identifier>\n"); 
                    tokenizer.advance();
                    while (tokenizer.symbol() != ';') {
                        fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                        tokenizer.advance();
                        fw.write (indentation + "<identifier> " + tokenizer.identifier() + " </identifier>\n");
                        tokenizer.advance();
                    }
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                    indentation = indentation.substring(0, indentation.length()-1); //remove tab
                    fw.write(indentation + "</varDec>" + '\n');
                } 
            } catch (Exception e) {
            System.out.println("can't compile 'varDec'");
        }
        }
    }
    
    public boolean isStatement()
    {
        String [] keyWords = {"if","while","let","do","return"};
        for(int i =0; i < keyWords.length; i++)
        {
            if(tokenizer.keyWord().equals(keyWords[i]))
                return true;
        }
        return false;
    }

    public void compileStatements () {

        try{
            fw.write(indentation + "<statements>" + '\n');
             indentation += "\t"; //add tab
          //  tokenizer.advance();
            while(tokenizer.tokenType() == "KEYWORD" && isStatement())
            {
                if(tokenizer.keyWord().equals("if"))
                    compileIf();
                else if(tokenizer.keyWord().equals("while"))
                    compileWhile();
                else if(tokenizer.keyWord().equals("do"))
                    compileDo();
                else if(tokenizer.keyWord().equals("let"))
                    compileLet();
                else if(tokenizer.keyWord().equals("return"))
                    compileReturn();
                
            }
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</statements>\n");
        }
        catch(Exception e) {
            System.out.println("can't compile 'statements'");
        }
        
    }

    public void compileLet () {
        try {
            fw.write(indentation + "<letStatement>" + '\n');
             indentation += "\t"; // add tab
            fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n"); // let
            tokenizer.advance();
            fw.write (indentation + "<identifier> "+ tokenizer.identifier() +" </identifier>\n");
            tokenizer.advance();
            if (tokenizer.symbol() == ('[')) { // x[expression]
                fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n"); // [
                tokenizer.advance();
                compileExpression();
                fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n"); // ]
                tokenizer.advance();
            }
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n"); // =
            tokenizer.advance(); 
            // fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
           // tokenizer.advance();
            compileExpression();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n"); // ;
            tokenizer.advance();
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</letStatement>\n");

        }
        catch (Exception e) {
            System.out.println("can't compile 'let'");
        }
            
    }

    public void compileIf () {

        try { 
            
            fw.write(indentation + "<ifStatement>" + '\n');
             indentation += "\t";//add tab
            fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n");
            tokenizer.advance();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            compileExpression();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            compileStatements();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n"); // }
            tokenizer.advance();
            if(tokenizer.tokenType().equals("KEYWORD")&& tokenizer.keyWord().equals("else")){
                fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n");//else
                tokenizer.advance();
                fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");//{
                tokenizer.advance();
                compileStatements();
                fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n"); // }
                tokenizer.advance();
            } 
            indentation = indentation.substring(0, indentation.length()-1); //remove tab

            fw.write(indentation + "</ifStatement>\n");

        } catch (Exception e) {
            System.out.println("can't compile 'if'");
        }
         
    }

    public void compileWhile () {
         try { 
             indentation += "\t";//add tab

            fw.write(indentation + "<whileStatement>" + '\n');
            fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n");
            tokenizer.advance();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            compileExpression();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            compileStatements();
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            tokenizer.advance();
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</whileStatement>\n");

        } catch (Exception e) {
            System.out.println("can't compile 'while'");
        }

    }

    public void compileSubroutineCall () {
        try {
            System.out.println(tokenizer.tokenType());
            fw.write(indentation + "<identifier> " + stIdentifier + " </identifier>\n");
            tokenizer.advance();
        if (tokenizer.symbol() == '.') {
            fw.write (indentation + "<symbol> " + tokenizer.symbol() + " </symbol>\n");
            tokenizer.advance();
            fw.write (indentation + "<identifier> " + tokenizer.identifier() + " </identifier>\n");
            tokenizer.advance();
        }
        fw.write(indentation + "<symbol> " + tokenizer.symbol() + " </symbol>\n"); // (
        tokenizer.advance();
        compileExpressionList();
        fw.write(indentation + "<symbol> " + tokenizer.symbol() + " </symbol>\n"); // )
        tokenizer.advance();
        } catch (Exception e){
            System.out.println("can't compile 'subRoutineCall'");
        }

    }

    public void compileDo () {
    try {
        fw.write (indentation + "<doStatement>\n");
         indentation += "\t"; //add tab
        fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n"); // do 
        tokenizer.advance();
        stIdentifier = tokenizer.identifier();
        compileSubroutineCall(); 
        fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n"); // ;
        tokenizer.advance();
        indentation = indentation.substring(0, indentation.length()-1); //remove tab
        fw.write(indentation + "</doStatement>\n");
    
        } catch (Exception e){
            System.out.println("can't compile 'do'");
        }

    }

    public void compileReturn () {

        try { 
            fw.write(indentation + "<returnStatement>\n");
             indentation += "\t";//add tab
            fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n");
            tokenizer.advance();
            
            if(!tokenizer.tokenType().equals("SYMBOL") && tokenizer.symbol() != ';')
            {
                compileExpression();
            }
            fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</returnStatement>\n");
            tokenizer.advance();
        }
        catch(Exception e){
            System.out.println("can't compile 'return'");
        }
        
    }

    public void compileExpression () {
        try {
            char [] op = {'+', '-','*','/','<','>','=','&','|'};
            fw.write(indentation + "<expression>\n");
             indentation += "\t";//add tab
            compileTerm();
            for (char c:op) {
                if (tokenizer.tokenType().equals("SYMBOL")) {
                while (tokenizer.symbol() == c) {
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                    compileTerm();
                } }
            }
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</expression>\n");

        } catch (Exception e) {
            System.out.println("can't compile 'expression'");
        }
    }

    public boolean isKeywordConst()
    {
        String [] keywordConst = {"true", "this", "null", "false"};
        for(String word : keywordConst)
        {
            if(tokenizer.keyWord().equals(word))
                return true;
        }
        
        return false;
    }

    public void compileTerm () {

        try { 
            fw.write(indentation + "<term>\n");
             indentation += "\t";//add tab
            if(tokenizer.tokenType().equals("IDENTIFIER"))
            {   
                stIdentifier = tokenizer.identifier();
                tokenizer.advance();
                if(tokenizer.tokenType().equals("SYMBOL") && (tokenizer.symbol() == '.' || tokenizer.symbol() == '('))
                {
                   // tokenizer.pushBack();
                    tokenizer.pushBack();
                    compileSubroutineCall();
                }
                else if(tokenizer.tokenType().equals("SYMBOL") && tokenizer.symbol()== '[')
                {
                    tokenizer.pushBack();
                    fw.write (indentation + "<identifier> "+ stIdentifier +" </identifier>\n");
                    tokenizer.advance();
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                    compileExpression();
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                }
                else {
                    tokenizer.pushBack();
                    fw.write (indentation + "<identifier> "+ stIdentifier +" </identifier>\n");
                    tokenizer.advance();
                }
            }
            else if(tokenizer.tokenType().equals("KEYWORD") && isKeywordConst())
            {
                fw.write (indentation + "<keyword> "+ tokenizer.keyWord() +" </keyword>\n");
                tokenizer.advance();
            }
            else if(tokenizer.tokenType().equals("STRING_CONST"))
            {
                fw.write (indentation + "<stringConstant> "+ tokenizer.stringVal() +" </stringConstant>\n");
                tokenizer.advance();
            }
            else if(tokenizer.tokenType().equals("INT_CONST"))
            {
                fw.write (indentation + "<integerConstant> "+ tokenizer.intVal() +" </integerConstant>\n");
                tokenizer.advance();
            }
            else if(tokenizer.tokenType().equals("SYMBOL"))
            {
                if(tokenizer.symbol() == '-'|| tokenizer.symbol()== '~')
                {
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                    compileTerm();
                }
                else
                {
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                    compileExpression();
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                }
            }

            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</term>\n");


        }
        catch(Exception e){
            System.out.println("can't compile 'term'");
        }
        
        
    }

    public int compileExpressionList () {
        try{
            int i=0;
            fw.write(indentation + "<expressionList>\n");
            indentation += "\t";//add tab
            while(!tokenizer.tokenType().equals("SYMBOL") || (tokenizer.tokenType().equals("SYMBOL") && tokenizer.symbol()!=')'))
            {
                compileExpression();
                i++;
                if(tokenizer.symbol()==',')
                {
                    fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
                    tokenizer.advance();
                }
                
            }
            //fw.write (indentation + "<symbol> "+ tokenizer.symbol() +" </symbol>\n");
            //tokenizer.advance();
            indentation = indentation.substring(0, indentation.length()-1); //remove tab
            fw.write(indentation + "</expressionList>\n");
            return i;
        }
        catch(Exception e)
        {
            System.out.println("can't compile 'expressionList'");
        }
        return -1;
    }
    

}
