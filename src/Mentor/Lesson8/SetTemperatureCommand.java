//package Mentor.Lesson8;
//
//public class SetTemperatureCommand implements Command{
//    private final AirConditioner ac;
//    private final int temperature;
//
//    public SetTemperatureCommand(AirConditioner ac, int temperature) {
//        this.ac = ac;
//        this.temperature = temperature;
//    }
//
//    @Override
//    public void execute() {
//        if(!ac.getIsOn()){
//            Logger.error(ac.getName() + "IsOFF. Turn it on before setting temperature");
//            return;
//        }
//    }
//}
