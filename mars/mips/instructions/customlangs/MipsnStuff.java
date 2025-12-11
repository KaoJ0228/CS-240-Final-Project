    package mars.mips.instructions.customlangs;
    import mars.simulator.*;
    import mars.mips.hardware.*;
    import mars.mips.instructions.syscalls.*;
    import mars.*;
    import mars.util.*;
    import java.util.*;
    import java.io.*;
    import mars.mips.instructions.*;
    import java.util.Random;
    
    import java.awt.Desktop;
    import java.io.IOException;
    import java.net.URI;
    import java.net.URISyntaxException;


public class MipsnStuff extends CustomAssembly{
    @Override
    public String getName(){
        return "MIPS with Stuffs";
    }

    @Override
    public String getDescription(){
        return "MIPS with Maths";
    }
    @Override
    protected void populate(){

        //set (same as addi)
        instructionList.add(
            new BasicInstruction("set $t0,$t1,12",
            	"Set $t0 to ($t1 plus signed 16-bit immediate)",
                BasicInstructionFormat.I_FORMAT,
                "111111 sssss fffff tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int placeholder = RegisterFile.getValue(operands[1]);
                     int value = operands[2] << 16 >> 16;
                     int result = placeholder + value;
                     if ((placeholder >= 0 && value >= 0 && result < 0)
                        || (placeholder < 0 && value < 0 && result >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }
                     RegisterFile.updateRegister(operands[0], result);
                    }
            }));

        //plus (same as add)
        instructionList.add(
            new BasicInstruction("plus $t0, $t1, $t2",
            	"Store the combine value in $t0",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 110000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int result = RegisterFile.getValue(operands[0]);
                    int num1 = RegisterFile.getValue(operands[1]); 
                    int num2 = RegisterFile.getValue(operands[2]); 
                     
                    result = num1 + num2;
                    SystemIO.printString("The sum of " + num1 + " and " + num2 + " is " + result + "\n");
                    RegisterFile.updateRegister(operands[0], result);
                } 
            }));
        
        //diff (same as sub)
        instructionList.add(
            new BasicInstruction("diff $t0, $t1, $t2",
            	"Store the different value in $t0",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 110001",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int result = RegisterFile.getValue(operands[0]);
                    int num1 = RegisterFile.getValue(operands[1]); 
                    int num2 = RegisterFile.getValue(operands[2]); 
                     
                    result = num1 - num2;
                    SystemIO.printString("The difference of " + num1 + " and " + num2 + " is " + result + "\n");
                    RegisterFile.updateRegister(operands[0], result);
                } 
            }));
        
        //rect (same as mult)
        instructionList.add(
            new BasicInstruction("rect $t0, $t1, $t2",
            	"Set $t0 to the area of a rectangle with the lenght of ($t1, $t2)",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 110010",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int result = RegisterFile.getValue(operands[0]);
                    int num1 = RegisterFile.getValue(operands[1]); 
                    int num2 = RegisterFile.getValue(operands[2]); 
                     
                    result = num1 * num2;
                    RegisterFile.updateRegister(operands[0], result);
                } 
            }));
                          
        //to (same as j)
        instructionList.add(
            new BasicInstruction("to LABEL",
            	"go to LABEL's line",
                BasicInstructionFormat.J_FORMAT,
                "000010 tttttttttttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    Globals.instructionSet.processBranch(operands[1]);
                } 
            }));
                          
        //ifE (same as beq)
        instructionList.add(
            new BasicInstruction("ifE $t0, $t1, LABEL",
            	"if $t0 and $t1 are equal, go to LABEL's line",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 110011",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int num1 = RegisterFile.getValue(operands[0]); 
                    int num2 = RegisterFile.getValue(operands[1]);
                    if (num1 == num2){
                        Globals.instructionSet.processBranch(operands[2]);
                    }
                } 
            }));
                                                    
        //ifNE (same as bne)
        instructionList.add(
            new BasicInstruction("ifE $t0, $t1, LABEL",
            	"if $t0 and $t1 are equal, go to LABEL's line",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 110100",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int num1 = RegisterFile.getValue(operands[0]); 
                    int num2 = RegisterFile.getValue(operands[1]);
                    if (num1 != num2){
                        Globals.instructionSet.processBranch(operands[2]);
                    }
                } 
            }));
              
        //ifB (same as bgt)
        instructionList.add(
            new BasicInstruction("ifB $t0, $t1, LABEL",
            	"if $t0 is bigger then $t1, go to LABEL's line",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 110101",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int num1 = RegisterFile.getValue(operands[0]); 
                    int num2 = RegisterFile.getValue(operands[1]);
                    if (num1 > num2){
                        Globals.instructionSet.processBranch(operands[2]);
                    }
                } 
            }));
                                            
        //ifS (same as blt)
        instructionList.add(
            new BasicInstruction("ifS $t0, $t1, LABEL",
            	"if $t0 is smaller then $t1, go to LABEL's line",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 110110",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int num1 = RegisterFile.getValue(operands[0]); 
                    int num2 = RegisterFile.getValue(operands[1]);
                    if (num1 < num2){
                        Globals.instructionSet.processBranch(operands[2]);
                    }
                } 
            }));
                                                              
        //store (same as sw)
        instructionList.add(
            new BasicInstruction("store $t0, num($sp)",
            	"Store $t0 to ($sp plus signed num)",
                BasicInstructionFormat.I_FORMAT,
                "111110 sssss fffff tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int value = operands[0] << 16 >> 16;
                     int offset = operands[1];
                     int store = operands[2];
                     store = store + offset;

                     RegisterFile.updateRegister(store, value);
                    }
            }));
             
        //sqrt
        instructionList.add(
            new BasicInstruction("sqrt $t0, $t1, 12",
            	"Set $t0 to the squareroot of ($t1 plus signed 16-bit immediate)",
                BasicInstructionFormat.I_FORMAT,
                "100000 sssss fffff tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int placeholder = RegisterFile.getValue(operands[1]);
                    int value = operands[2] << 16 >> 16;
                    int result = placeholder + value;
                    result = (int)Math.sqrt(result);
                    if ((placeholder >= 0 && value >= 0 && result < 0)
                        || (placeholder < 0 && value < 0 && result >= 0))
                    {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                    }
                    RegisterFile.updateRegister(operands[0], result);
                } 
            }));
        
        //EquilTri
        instructionList.add(
            new BasicInstruction("EquilTri $t0, $t1, 12",
            	"Set $t0 to the area of a equilateral triangle with the lenght of ($t1 plus signed 16-bit immediate)",
                BasicInstructionFormat.I_FORMAT,
                "110001 sssss fffff tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int placeholder = RegisterFile.getValue(operands[1]);
                    int value = operands[2] << 16 >> 16;
                    int result = placeholder + value;
                    result = (int)(Math.sqrt(3) * result * result / 4);
                    if ((placeholder >= 0 && value >= 0 && result < 0)
                        || (placeholder < 0 && value < 0 && result >= 0))
                    {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                    }
                    RegisterFile.updateRegister(operands[0], result);
                } 
            }));
             
        //CirA
        instructionList.add(
            new BasicInstruction("CirA $t0, $t1, 12",
            	"Set $t0 to the area of a Cricle with the diameter of ($t1 plus signed 16-bit immediate)",
                BasicInstructionFormat.I_FORMAT,
                "110010 sssss fffff tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int placeholder = RegisterFile.getValue(operands[1]);
                    int value = operands[2] << 16 >> 16;
                    int result = placeholder + value;
                    result = (int)(Math.PI * result * result / 4);
                    if ((placeholder >= 0 && value >= 0 && result < 0)
                        || (placeholder < 0 && value < 0 && result >= 0))
                    {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                    }
                    RegisterFile.updateRegister(operands[0], result);
                } 
            }));

        //CirP
        instructionList.add(
            new BasicInstruction("CirA $t0, $t1, 12",
            	"Set $t0 to the perimeter of a Cricle with the diameter of ($t1 plus signed 16-bit immediate)",
                BasicInstructionFormat.I_FORMAT,
                "110010 sssss fffff tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int placeholder = RegisterFile.getValue(operands[1]);
                    int value = operands[2] << 16 >> 16;
                    int result = placeholder + value;
                    result = (int)(Math.PI * result);
                    if ((placeholder >= 0 && value >= 0 && result < 0)
                        || (placeholder < 0 && value < 0 && result >= 0))
                    {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                    }
                    RegisterFile.updateRegister(operands[0], result);
                } 
            })); 
            
        //min
        instructionList.add(
            new BasicInstruction("min $t0, $t1, $t2",
            	"Put the smaller value in $t0",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 100000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int min = RegisterFile.getValue(operands[0]);
                    int num1 = RegisterFile.getValue(operands[1]); 
                    int num2 = RegisterFile.getValue(operands[2]); 
                     
                    min = Math.min(num1, num2);
                    SystemIO.printString("The minimum of " + num1 + " and " + num2 + " is " + min + "\n");
                    RegisterFile.updateRegister(operands[0], min);
                } 
            })); 
        
        //max
        instructionList.add(
            new BasicInstruction("max $t0, $t1, $t2",
            	"Put the larger value in $t0",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 100001",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int max = RegisterFile.getValue(operands[0]);
                    int num1 = RegisterFile.getValue(operands[1]);
                    int num2 = RegisterFile.getValue(operands[2]); 
                     
                    max = Math.max(num1, num2);
                    SystemIO.printString("The maximum of " + num1 + " and " + num2 + " is " + max + "\n");
                    RegisterFile.updateRegister(operands[0], max);
                } 
            }));

        //rand
        instructionList.add(
            new BasicInstruction("rand $t0, $t1, $t2",
            	"Generate a random number between $t1 and $t2 into $t0",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 000001",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int rand = RegisterFile.getValue(operands[0]);
                    int lower = RegisterFile.getValue(operands[1]);
                    int upper = RegisterFile.getValue(operands[2]); 
                    
                    Random random = new Random();
                    rand = random.nextInt(upper - (lower + 1)) + lower;

                    SystemIO.printString("Spawning random number...\n");
                    RegisterFile.updateRegister(operands[0],rand);
                } 
            }));
        
        //V2l
        instructionList.add(
            new BasicInstruction("V2l $t0, $t1, $t2",
            	"Get the length of a Vector2($t1,$t2) and store into $t0",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 100011",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int length = RegisterFile.getValue(operands[0]);
                    int x = RegisterFile.getValue(operands[1]);
                    int y = RegisterFile.getValue(operands[2]); 
                    
                    length = (int)(Math.sqrt(x * x + y * y));
                    SystemIO.printString("The length of Vector2(" + x + " ," + y + ") is " + length + "\n");
                    RegisterFile.updateRegister(operands[0], length);
                } 
            }));
        
        //V2a
        instructionList.add(
            new BasicInstruction("V2a $t0, $t1, $t2",
            	"Get the angle of a Vector2($t1,$t2) and store into $t0",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 100100",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    int angle = RegisterFile.getValue(operands[0]);
                    int x = RegisterFile.getValue(operands[1]);
                    int y = RegisterFile.getValue(operands[2]); 
                    
                    double length = Math.sqrt(x * x + y * y);
                    angle = (int)(Math.asin(y / length));
                    SystemIO.printString("The angle of Vector2(" + x + " ," + y + ") is " + angle + "\n");
                    RegisterFile.updateRegister(operands[0], angle);
                }
            }));     

        //youtube
        instructionList.add(
            new BasicInstruction("youtube $t0, $t1, 12",
            	"Open youtube video",
                BasicInstructionFormat.I_FORMAT,
                "111000 sssss fffff tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                    {
                    int[] operands = statement.getOperands();
                    String url = "https://www.youtube.com/watch?v=dQw4w9WgXcQ";
                    if (Desktop.isDesktopSupported()) {
                        Desktop desktop = Desktop.getDesktop();
                        if (desktop.isSupported(Desktop.Action.BROWSE)) {
                            try {
                                URI uri = new URI(url);
                                desktop.browse(uri);
                            } catch (IOException | URISyntaxException e) {
                                e.printStackTrace();
                            }
                        } 
                        else {
                            System.out.println("Desktop browsing is not supported on this platform.");
                        }
                    }
                    else {
                        System.out.println("Desktop is not supported on this platform.");
                            } 
                    }
            })); 
    }
}