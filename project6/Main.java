import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class Main {
     static int address = 15;
     static Code code = new Code();
     static File output;
     public static void main(String[] args) {
          String fileName = args[0];
          File file = new File(fileName);
          SymbolTable symbolTable = new SymbolTable();
          Parser parser = new Parser(file);
          

          Initialize();
          firstPass (parser, symbolTable);
          secondPass (file, symbolTable);

     }

     public static void firstPass (Parser parser, SymbolTable symbolTable) {
          int j = 0;
          while (parser.hasMoreLines()) {
               if (parser.instructionType() == 'L') {
                    symbolTable.addEntry(parser.symbol(),j);
                    System.out.println("entry "+ parser.symbol());
                    j--;
               }
               j++; 

               parser.advance();
          }
     }
     public static void secondPass (File file, SymbolTable symbolTable) {
          Parser parser = new Parser(file);

          try (FileWriter fw = new FileWriter(output, true)) {
               boolean notend = true;
         
               while (notend) {
                    notend = parser.hasMoreLines();
                    StringBuilder line = new StringBuilder();
                    int curAddress;
                    String binaryStr ="";
                    if (parser.instructionType() == 'A') { 
                         if (parser.symbol().matches("\\d+")) { // if it's a number
                              int number = Integer.parseInt(parser.symbol());
                              binaryStr = Integer.toBinaryString(number);
                         }

                         else if (!symbolTable.contains(parser.symbol())) { // if it's a variable (and not a label)
                              int addressadded =  getNextAddress(symbolTable);
                              System.out.println("spot "+ addressadded); 
                              symbolTable.addEntry(parser.symbol(), addressadded);
                              System.out.println("added " + parser.symbol() ); 
                              curAddress = symbolTable.getAddress(parser.symbol());
                              binaryStr = Integer.toBinaryString(curAddress); 
                          }
                         else {
                              curAddress = symbolTable.getAddress(parser.symbol());
                              binaryStr = Integer.toBinaryString(curAddress); 
                            }

                         if (binaryStr.length() < 16) {
                              line.append("0".repeat(16-(binaryStr.length())));
                              line.append(binaryStr);
                              line.append("\n");
                         }
                         else {
                              line.append(binaryStr);
                              line.append("\n");
                         }
                         fw.write(line.toString()); 

                    } else if (parser.instructionType() == 'C') { 
                         line.append("111");
                         line.append(code.comp(parser.comp()));
                         line.append(code.dest(parser.dest()));
                         line.append(code.jump(parser.jump()));
                         line.append("\n");
                         fw.write(line.toString());
                    
                    }
                    parser.advance();
               }}
               catch (IOException e) {
                    System.out.println("An error occurred.");
                    }
          
          }

     public static int getNextAddress(SymbolTable symbolTable)
     {   
          address++;
          return address;
     }

     public static void Initialize(){

          try {
               output = new File("Prog.hack");
               boolean created = output.createNewFile();
               if (!created) {
                    output.delete();
                    output = new File("Prog.hack");
               }

          } catch (IOException e) {
               System.out.println("An error occurred.");
          }
     }
}