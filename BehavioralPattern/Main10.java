package BehavioralPattern;

import java.util.Stack;

// 1. Memento: Holds the snapshot of the TextEditor's state
class Memento {
    private final String text;

    public Memento(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}

// 2. Originator: The object whose state needs to be saved and restored
class TextEditor {
    private String text;

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    // Creates a snapshot of the current state
    public Memento save() {
        return new Memento(text);
    }

    // Restores the state from a given snapshot
    public void restore(Memento memento) {
        if (memento != null) {
            this.text = memento.getText();
        }
    }
}

// 3. Caretaker: Manages the history of saved states using a Stack
class History {
    private final Stack<Memento> history = new Stack<>();

    public void saveState(TextEditor editor) {
        history.push(editor.save());
    }

    public void undo(TextEditor editor) {
        if (!history.isEmpty()) {
            history.pop(); // Remove the current state
            if (!history.isEmpty()) {
                editor.restore(history.peek()); // Restore the previous state
            } else {
                editor.setText(""); // Reset if no earlier state exists
            }
        }
    }
}

// Client / Main Class
public class Main10 {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        // State 1
        editor.setText("Hello");
        history.saveState(editor);
        System.out.println("Current Text: " + editor.getText());

        // State 2
        editor.setText("Hello, World!");
        history.saveState(editor);
        System.out.println("Current Text: " + editor.getText());

        // State 3
        editor.setText("Hello, World! Welcome to LLD.");
        history.saveState(editor);
        System.out.println("Current Text: " + editor.getText());

        // Undo to State 2
        history.undo(editor);
        System.out.println("After 1st Undo: " + editor.getText());

        // Undo to State 1
        history.undo(editor);
        System.out.println("After 2nd Undo: " + editor.getText());
    }
}
