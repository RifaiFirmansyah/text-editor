import java.util.Scanner;
import java.util.Stack;

public class textEditor {
    private static String text = "";
    private static Stack<String> undoStack = new Stack<>();
    private static Stack<String> redoStack = new Stack<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String command;

        System.out.println("=== SIMPLE TEXT EDITOR ===");
        System.out.println("Perintah: write [teks], undo, redo, show, exit");
        
        while (true) {
            System.out.print("> ");
            command = scanner.nextLine();

            if (command.startsWith("write ")) {
                String newText = command.substring(6);

                // Simpan state sebelum perubahan
                undoStack.push(text);

                // Tambahkan teks
                text += newText + "\n";

                // Reset redo stack
                redoStack.clear();

            } else if (command.equals("undo")) {
                if (!undoStack.isEmpty()) {
                    redoStack.push(text);
                    text = undoStack.pop();
                } else {
                    System.out.println("isi text terlebih dahulu!");
                }

            } else if (command.equals("redo")) {
                if (!redoStack.isEmpty()) {
                    undoStack.push(text);
                    text = redoStack.pop();
                } else {
                    System.out.println("isi text terlebih dahulu!");
                }

            } else if (command.equals("show")) {
                System.out.println("isi text:\n" + text);

            } else if (command.equals("exit")) {
                break;

            } else {
                System.out.println("perintah tidak ditemukan!");
            }
        }

        scanner.close();
    }
}
