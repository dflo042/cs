package mars.mips.instructions.customlangs;
import mars.simulator.*;
import mars.mips.hardware.*;
import mars.*;
import mars.util.*;
import mars.mips.instructions.*;
import java.util.Random;

/**
 * Gridiron - a football themed assembly language for MARS LE.
 * Dylan Flores, CS 240 Final Project
 *
 * The language keeps the state of one offensive drive in fixed registers
 *   $s0 = ball position (0 is my goal line, 100 is the end zone I am driving at)
 *   $s1 = down (1 to 4, 0 means there is no live drive)
 *   $s2 = yards to go for a first down
 *   $s3 = my points
 *   $v0 = result code of the last play
 *
 * Result codes left in $v0
 *   0 normal play      1 first down      2 touchdown     3 turnover on downs
 *   4 punt             5 field goal good 6 field goal missed
 *  -1 no live drive (kickoff was never called)
 */
public class Gridiron extends CustomAssembly{

    // register numbers for the drive state
    private static final int V0 = 2;
    private static final int BALL = 16;   // $s0
    private static final int DOWN = 17;   // $s1
    private static final int TOGO = 18;   // $s2
    private static final int SCORE = 19;  // $s3

    private static final Random dice = new Random();

    @Override
    public String getName(){
        return "Gridiron";
    }

    @Override
    public String getDescription(){
        return "Football themed assembly language that runs an offensive drive";
    }

    // ---------- helpers shared by the football instructions ----------

    private static void say(String s){
        SystemIO.printString(s);
    }

    private static String ordinal(int down){
        switch (down){
            case 1: return "1st";
            case 2: return "2nd";
            case 3: return "3rd";
            default: return "4th";
        }
    }

    // turns a 0 to 100 ball position into how an announcer would say it
    private static String spot(int ball){
        if (ball < 50) return "own " + ball;
        if (ball == 50) return "the 50";
        return "opp " + (100 - ball);
    }

    // true if a drive is live. Otherwise prints a message and sets $v0 to -1
    private static boolean liveDrive(){
        int down = RegisterFile.getValue(DOWN);
        if (down < 1 || down > 4){
            say("No live drive. Call kickoff first.\n");
            RegisterFile.updateRegister(V0, -1);
            return false;
        }
        return true;
    }

    // print a null terminated string that starts at the given address
    private static void printStringAt(ProgramStatement statement, int address) throws ProcessingException{
        try{
            char ch = (char) Globals.memory.getByte(address);
            while (ch != 0){
                say(String.valueOf(ch));
                address++;
                ch = (char) Globals.memory.getByte(address);
            }
        } catch (AddressErrorException e){
            throw new ProcessingException(statement, e);
        }
    }

    // Runs one play that moved the ball by the given yards and updates the whole drive
    private static void runPlay(int yards, String what){
        if (!liveDrive()) return;
        int ball = RegisterFile.getValue(BALL);
        int down = RegisterFile.getValue(DOWN);
        int togo = RegisterFile.getValue(TOGO);

        say(ordinal(down) + " and " + togo + " at " + spot(ball) + " > " + what + ". ");

        ball += yards;
        if (ball >= 100){
            // touchdown
            int score = RegisterFile.getValue(SCORE) + 6;
            RegisterFile.updateRegister(SCORE, score);
            RegisterFile.updateRegister(BALL, 100);
            RegisterFile.updateRegister(DOWN, 0);
            RegisterFile.updateRegister(TOGO, 0);
            RegisterFile.updateRegister(V0, 2);
            say("TOUCHDOWN! Points " + score + "\n");
            return;
        }
        if (ball < 1){
            // there are no safeties so the ball stops at my own 1
            // only count the yards that were really lost
            yards = 1 - (ball - yards);
            ball = 1;
        }
        RegisterFile.updateRegister(BALL, ball);

        if (yards >= togo){
            // moved the chains
            int newTogo = Math.min(10, 100 - ball);
            RegisterFile.updateRegister(DOWN, 1);
            RegisterFile.updateRegister(TOGO, newTogo);
            RegisterFile.updateRegister(V0, 1);
            say("First down at " + spot(ball) + "\n");
            return;
        }
        togo -= yards;
        down++;
        if (down > 4){
            RegisterFile.updateRegister(DOWN, 0);
            RegisterFile.updateRegister(TOGO, 0);
            RegisterFile.updateRegister(V0, 3);
            say("Turnover on downs at " + spot(ball) + "\n");
            return;
        }
        RegisterFile.updateRegister(DOWN, down);
        RegisterFile.updateRegister(TOGO, togo);
        RegisterFile.updateRegister(V0, 0);
        say("Now " + ordinal(down) + " and " + togo + "\n");
    }

    @Override
    protected void populate(){

        // ================= basic instructions =================

        instructionList.add(
                new BasicInstruction("set $t1,-100",
                "Set : load the immediate value into $t1",
                BasicInstructionFormat.I_FORMAT,
                "001001 00000 fffff ssssssssssssssss",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     RegisterFile.updateRegister(operands[0], operands[1] << 16 >> 16);
                  }
               }));

        instructionList.add(
                new BasicInstruction("gain $t1,$t2,$t3",
                "Gain : set $t1 to ($t2 plus $t3)",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 100000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int sum = RegisterFile.getValue(operands[1]) + RegisterFile.getValue(operands[2]);
                     RegisterFile.updateRegister(operands[0], sum);
                  }
               }));

        instructionList.add(
                new BasicInstruction("gaini $t1,$t2,-100",
                "Gain immediate : set $t1 to ($t2 plus the immediate value)",
                BasicInstructionFormat.I_FORMAT,
                "001000 sssss fffff tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int sum = RegisterFile.getValue(operands[1]) + (operands[2] << 16 >> 16);
                     RegisterFile.updateRegister(operands[0], sum);
                  }
               }));

        instructionList.add(
                new BasicInstruction("loss $t1,$t2,$t3",
                "Loss : set $t1 to ($t2 minus $t3)",
                BasicInstructionFormat.R_FORMAT,
                "000000 sssss ttttt fffff 00000 100010",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int diff = RegisterFile.getValue(operands[1]) - RegisterFile.getValue(operands[2]);
                     RegisterFile.updateRegister(operands[0], diff);
                  }
               }));

        instructionList.add(
                new BasicInstruction("drive target",
                "Drive : jump to the statement at the target label",
                BasicInstructionFormat.J_FORMAT,
                "000010 ffffffffffffffffffffffffff",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     Globals.instructionSet.processJump(
                        ((RegisterFile.getProgramCounter() & 0xF0000000)
                                | (operands[0] << 2)));
                  }
               }));

        instructionList.add(
                new BasicInstruction("tied $t1,$t2,label",
                "Tied : branch to the label if $t1 and $t2 are equal",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "000100 fffff sssss tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     if (RegisterFile.getValue(operands[0]) == RegisterFile.getValue(operands[1]))
                     {
                        Globals.instructionSet.processBranch(operands[2]);
                     }
                  }
               }));

        instructionList.add(
                new BasicInstruction("lead $t1,$t2,label",
                "Lead : branch to the label if $t1 is greater than $t2",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "000111 fffff sssss tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     if (RegisterFile.getValue(operands[0]) > RegisterFile.getValue(operands[1]))
                     {
                        Globals.instructionSet.processBranch(operands[2]);
                     }
                  }
               }));

        instructionList.add(
                new BasicInstruction("announce label",
                "Announce : print the string stored at the label",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "110000 00000 00000 ffffffffffffffff",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     // get the label name from the tokens then look up its address in this program
                     String label = statement.getOriginalTokenList().get(1).getValue();
                     int address = statement.getSourceMIPSprogram().getLocalSymbolTable().getAddressLocalOrGlobal(label);
                     printStringAt(statement, address);
                  }
               }));

        instructionList.add(
                new BasicInstruction("board $t1",
                "Scoreboard : print the number in $t1",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff 00000 00000 00000 110001",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     say(Integer.toString(RegisterFile.getValue(operands[0])));
                  }
               }));

        // ================= football instructions =================

        instructionList.add(
                new BasicInstruction("kickoff",
                "Kickoff : start a new drive. Ball on my own 25 and 1st and 10",
                BasicInstructionFormat.R_FORMAT,
                "000000 00000 00000 00000 00000 110010",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     RegisterFile.updateRegister(BALL, 25);
                     RegisterFile.updateRegister(DOWN, 1);
                     RegisterFile.updateRegister(TOGO, 10);
                     RegisterFile.updateRegister(V0, 0);
                     say("Kickoff. Ball at own 25\n");
                  }
               }));

        instructionList.add(
                new BasicInstruction("rush $t1",
                "Rush : run the ball for $t1 yards and update the down and distance",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff 00000 00000 00000 110011",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int yards = RegisterFile.getValue(operands[0]);
                     runPlay(yards, "rush for " + yards);
                  }
               }));

        instructionList.add(
                new BasicInstruction("pass $t1",
                "Pass : throw for $t1 yards. Complete 60 percent of the time or else no gain",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff 00000 00000 00000 110100",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int yards = RegisterFile.getValue(operands[0]);
                     if (dice.nextInt(100) < 60){
                        runPlay(yards, "pass complete for " + yards);
                     } else{
                        runPlay(0, "pass incomplete");
                     }
                  }
               }));

        instructionList.add(
                new BasicInstruction("punt",
                "Punt : kick it away 40 yards and end the drive",
                BasicInstructionFormat.R_FORMAT,
                "000000 00000 00000 00000 00000 110101",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     if (!liveDrive()) return;
                     int ball = RegisterFile.getValue(BALL) + 40;
                     if (ball >= 100) ball = 80;   // touchback
                     RegisterFile.updateRegister(BALL, ball);
                     RegisterFile.updateRegister(DOWN, 0);
                     RegisterFile.updateRegister(TOGO, 0);
                     RegisterFile.updateRegister(V0, 4);
                     say("Punt. Other team takes over at " + spot(ball) + "\n");
                  }
               }));

        instructionList.add(
                new BasicInstruction("fg",
                "Field goal : worth 3 points if the ball is at the opp 35 or closer. Ends the drive",
                BasicInstructionFormat.R_FORMAT,
                "000000 00000 00000 00000 00000 110110",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     if (!liveDrive()) return;
                     int ball = RegisterFile.getValue(BALL);
                     int distance = (100 - ball) + 17;
                     RegisterFile.updateRegister(DOWN, 0);
                     RegisterFile.updateRegister(TOGO, 0);
                     if (ball >= 65){
                        int score = RegisterFile.getValue(SCORE) + 3;
                        RegisterFile.updateRegister(SCORE, score);
                        RegisterFile.updateRegister(V0, 5);
                        say(distance + " yard field goal is GOOD. Points " + score + "\n");
                     } else{
                        RegisterFile.updateRegister(V0, 6);
                        say(distance + " yard field goal is no good\n");
                     }
                  }
               }));

        instructionList.add(
                new BasicInstruction("pat",
                "Point after : add the extra point to my score",
                BasicInstructionFormat.R_FORMAT,
                "000000 00000 00000 00000 00000 110111",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int score = RegisterFile.getValue(SCORE) + 1;
                     RegisterFile.updateRegister(SCORE, score);
                     say("Extra point is good. Points " + score + "\n");
                  }
               }));

        instructionList.add(
                new BasicInstruction("whistle",
                "Whistle : print the final score and end the program",
                BasicInstructionFormat.R_FORMAT,
                "000000 00000 00000 00000 00000 111111",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     say("Final whistle. Points " + RegisterFile.getValue(SCORE) + "\n");
                     throw new ProcessingException();   // same way the exit syscall stops MARS
                  }
               }));
    }
}
