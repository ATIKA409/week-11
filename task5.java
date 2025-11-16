// Device.java
interface Device {
    void powerOn();
}

// SmartDevice.java
interface SmartDevice extends Device {
    void connectWiFi();
}

// SmartPhone.java
class SmartPhone implements SmartDevice {
    @Override
    public void powerOn() {
        System.out.println("SmartPhone is powered on.");
    }

    @Override
    public void connectWiFi() {
        System.out.println("SmartPhone connected to WiFi.");
    }
}

// Main.java
public class task5 {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        phone.powerOn();
        phone.connectWiFi();
    }
}

