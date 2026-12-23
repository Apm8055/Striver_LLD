package BehavioralPattern;

import java.util.Stack;

// 1. Command Interface
interface Command {
    void execute();
    void undo();
}

// 2. Receivers (AC and TV)
class AirConditioner {
    private boolean isOn = false;
    private int temperature = 24;

    public void turnOn() {
        isOn = true;
        System.out.println("AC is turned ON");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("AC is turned OFF");
    }

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("AC temperature set to " + temperature + "°C");
    }
}

class Television {
    private boolean isOn = false;

    public void turnOn() {
        isOn = true;
        System.out.println("TV is turned ON");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("TV is turned OFF");
    }
}

// 3. Concrete Commands
class TurnACOnCommand implements Command {
    private AirConditioner ac;

    public TurnACOnCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOn();
    }

    @Override
    public void undo() {
        ac.turnOff();
    }
}

class TurnACOffCommand implements Command {
    private AirConditioner ac;

    public TurnACOffCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOff();
    }

    @Override
    public void undo() {
        ac.turnOn();
    }
}

class TurnTVOnCommand implements Command {
    private Television tv;

    public TurnTVOnCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOn();
    }

    @Override
    public void undo() {
        tv.turnOff();
    }
}

class TurnTVOffCommand implements Command {
    private Television tv;

    public TurnTVOffCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOff();
    }

    @Override
    public void undo() {
        tv.turnOn();
    }
}

// 4. Invoker (Remote Control)
class RemoteControl {
    private Command command;
    private Stack<Command> commandHistory = new Stack<>();

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        if (command != null) {
            command.execute();
            commandHistory.push(command);
        }
    }

    public void pressUndo() {
        if (!commandHistory.isEmpty()) {
            Command lastCommand = commandHistory.pop();
            System.out.print("Undo -> ");
            lastCommand.undo();
        } else {
            System.out.println("Nothing to undo!");
        }
    }
}

// 5. Client Code
public class Main4 {
    public static void main(String[] args) {
        AirConditioner ac = new AirConditioner();
        Television tv = new Television();
        RemoteControl remote = new RemoteControl();

        // Turn ON AC
        remote.setCommand(new TurnACOnCommand(ac));
        remote.pressButton();

        // Turn ON TV
        remote.setCommand(new TurnTVOnCommand(tv));
        remote.pressButton();

        // Undo last action (turns OFF TV)
        remote.pressUndo();

        // Undo previous action (turns OFF AC)
        remote.pressUndo();
    }
}

