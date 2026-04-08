package Mentor.Lesson8;

public class SecurityAlarm implements Device{
    private final String name;
    private boolean isOn;

    public SecurityAlarm(String name, boolean isOn) {
        this.name = name;
        this.isOn=isOn;
    }
    public String getName() {
        return name;
    }

    @Override
    public boolean turnOn() {
        if (isOn) {
            return false; // уже включено
        }
        isOn = true;
        return true; // успешно включили
    }

    @Override
    public boolean turnOff() {
        if (!isOn) {
            return false; // уже выключено
        }
        isOn = false;
        return true; // успешно выключили
    }
}
