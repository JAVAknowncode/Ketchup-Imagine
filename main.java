import java.util.Scanner;
import java.util.HashMap;

public class Main {
    static HashMap<String, Integer> vars = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("QBASICS BESTEST Interpreter");
        System.out.println("Commands supported: PRINT, LET, REM, IF..THEN..ELSE");
        System.out.println("Type RUN to run program, EXIT to quit.\n");

        StringBuilder program = new StringBuilder();

        while (true) {
            System.out.print("> ");
            String line = sc.nextLine();

            if (line.equalsIgnoreCase("EXIT")) {
                break;
            } 
            else if (line.equalsIgnoreCase("RUN")) {
                runProgram(program.toString());
            }
            else {
                program.append(line).append("\n");
            }
        }
    }

    static void runProgram(String code) {
        String[] lines = code.split("\n");

        System.out.println("\n--- Output ---");

        for (String line : lines) {
            execute(line.trim());
        }

        System.out.println("--------------\n");
    }

    static void execute(String line) {
        if (line.isEmpty()) return;

        String upper = line.toUpperCase();

       
        if (upper.startsWith("REM")) {
            return;
        }

       
        if (upper.startsWith("LET")) {
           
            try {
                String temp = line.substring(3).trim();
                String[] parts = temp.split("=");
                String var = parts[0].trim();
                int val = Integer.parseInt(parts[1].trim());
                vars.put(var, val);
            } catch (Exception e) {
                System.out.println("Error in LET: " + line);
            }
            return;
        }

       
        if (upper.startsWith("PRINT")) {
            String content = line.substring(5).trim();

       
            if (content.startsWith("\"")) {
                content = content.replace("\"", "");
                System.out.println(content);
            }
           
            else {
                Integer val = vars.get(content);
                if (val != null) {
                    System.out.println(val);
                } else {
                    System.out.println("Undefined variable: " + content);
                }
            }
            return;
        }

       
        if (upper.startsWith("IF")) {
            
            try {
                String conditionPart;
                String thenPart;
                String elsePart = null;

                String rest = line.substring(2).trim();
                String[] thenSplit = rest.toUpperCase().split("THEN");

                conditionPart = rest.substring(0, thenSplit[0].length()).trim();
                String afterThen = rest.substring(rest.toUpperCase().indexOf("THEN") + 4).trim();

                if (afterThen.toUpperCase().contains("ELSE")) {
                    String[] elseSplit = afterThen.toUpperCase().split("ELSE");
                    thenPart = afterThen.substring(0, elseSplit[0].length()).trim();
                    elsePart = afterThen.substring(afterThen.toUpperCase().indexOf("ELSE") + 4).trim();
                } else {
                    thenPart = afterThen.trim();
                }

                boolean conditionTrue = evaluateCondition(conditionPart);

                if (conditionTrue) {
                    execute(thenPart);
                } else if (elsePart != null) {
                    execute(elsePart);
                }
            } catch (Exception e) {
                System.out.println("Error in IF statement: " + line);
            }
            return;
        }

        System.out.println("Unknown command: " + line);
    }

    static boolean evaluateCondition(String cond) {
    
        if (cond.contains("=")) {
            String[] parts = cond.split("=");
            String var = parts[0].trim();
            int val = Integer.parseInt(parts[1].trim());

            Integer stored = vars.get(var);
            return stored != null && stored == val;
        }
        return false;
    }
}