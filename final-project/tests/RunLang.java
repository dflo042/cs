import mars.*;
import mars.mips.instructions.*;

// Test helper. Turns on one custom language by name (same thing the Language Switcher does)
// and then runs MARS from the command line with the rest of the arguments.
// usage: java RunLang "Gridiron" nc file.asm
public class RunLang{
    public static void main(String[] args){
        Globals.initialize(false);
        boolean found = false;
        for (CustomAssembly c : LanguageLoader.assemblyList){
            c.enabled = c.getName().equals(args[0]);
            if (c.enabled) found = true;
        }
        if (!found){
            System.out.println("language not found: " + args[0]);
            System.exit(2);
        }
        Globals.instructionSet.populate();
        String[] rest = new String[args.length - 1];
        System.arraycopy(args, 1, rest, 0, rest.length);
        new MarsLaunch(rest);
    }
}
