//package Mentor.Lesson8;
//
//public class AirConditioner implements Device {
//    private final String name;
//    private boolean isOn;
//    private int temperature;
//
//    public AirConditioner(String name, boolean isOn, int temperature) {
//        this.name = name;
//        this.isOn = isOn;
//        this.temperature = 24;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public int getTemperature() {
//        return temperature;
//    }
//
//    public boolean getIsOn() {
//        return isOn;
//    }
//
//    @Override
//    public boolean turnOn() {
//        if (isOn) {
//            Logger.error(getName()+"is already On"); // уже включено
//        }
//        isOn = true;
//        Logger.success(getName()+"Turned on"); // успешно включили
//    }
//
//    @Override
//    public boolean turnOff() {
//        if (!isOn) {
//            return false; // уже выключено
//        }
//        isOn = false;
//        return true; // успешно выключили
//    }
//}
