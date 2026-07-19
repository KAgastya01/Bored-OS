import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class BoredOS {
    // Tracks system state like current working directory
    private String currentDirectory = "root/";
    private boolean isRunning = true;
    private final Map<String, Runnable> commands = new HashMap<>();

    public static void main(String[] args) {
        // FIXED: Instantiated BoredOS instead of 'main'
        BoredOS os = new BoredOS();
        os.boot();
    }

    public void boot() {
        System.out.println("========================================");
        System.out.println("  Initializing Bored-OS v1.0.0...        ");
        System.out.println("  Ready. Type 'help' for commands.     ");
        System.out.println("========================================");
        
        registerCommands();
        runShellLoop();
    }

    private void registerCommands() {
        commands.put("help", this::showHelp);
        commands.put("pwd", this::printWorkingDirectory);
        commands.put("exit", this::shutdown);
    }

    private void runShellLoop() {
        Scanner scanner = new Scanner(System.in);

        while (isRunning) {
            // Display prompt similar to a Linux terminal
            System.out.print("user@boredos:" + currentDirectory + "$ ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            // Split into command and arguments
            String[] tokens = input.split("\\s+");
            String command = tokens[0].toLowerCase();

            executeCommand(command, tokens);
        }
        
        scanner.close();
    }

    private void executeCommand(String command, String[] tokens) {
        if (commands.containsKey(command)) {
            commands.get(command).run();
        } else {
            System.out.println("BoredOS: command not found: " + command);
        }
    }

    // ---- Command Implementations ----

    private void showHelp() {
        System.out.println("Available commands: " + commands.keySet());
    }

    private void printWorkingDirectory() {
        System.out.println(currentDirectory);
    }

    private void shutdown() {
        System.out.println("Shutting down BoredOS... Goodbye.");
        isRunning = false;
    }
}
