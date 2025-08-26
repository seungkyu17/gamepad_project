package com.game_gamepad.bean;

public class Gamepad {
    private String serial_number;
    private String brand_code;
    private String connection_mode;
    private String battery;
    private String oscillatory_function;
    private String sensor;
    private int weight;
    private int polling_rate;
    private Boolean back_button;
    private String key_mapping_app;

    public Gamepad(String serial_number, String brand_code, String connection_mode, String battery, String oscillatory_function, String sensor, int weight, int polling_rate, Boolean back_button, String key_mapping_app) {
        this.serial_number = serial_number;
        this.brand_code = brand_code;
        this.connection_mode = connection_mode;
        this.battery = battery;
        this.oscillatory_function = oscillatory_function;
        this.sensor = sensor;
        this.weight = weight;
        this.polling_rate = polling_rate;
        this.back_button = back_button;
        this.key_mapping_app = key_mapping_app;
    }

    public Gamepad() {

    }

    @Override
    public String toString() {
        return "Gamepad{" +
                "serial_number='" + serial_number + '\'' +
                ", brand_code='" + brand_code + '\'' +
                ", connection_mode='" + connection_mode + '\'' +
                ", battery='" + battery + '\'' +
                ", oscillatory_function='" + oscillatory_function + '\'' +
                ", sensor='" + sensor + '\'' +
                ", weight=" + weight +
                ", polling_rate=" + polling_rate +
                ", back_button=" + back_button +
                ", key_mapping_app='" + key_mapping_app + '\'' +
                '}';
    }

    public String getSerial_number() {
        return serial_number;
    }

    public void setSerial_number(String serial_number) {
        this.serial_number = serial_number;
    }

    public String getBrand_code() {
        return brand_code;
    }

    public void setBrand_code(String brand_code) {
        this.brand_code = brand_code;
    }

    public String getConnection_mode() {
        return connection_mode;
    }

    public void setConnection_mode(String connection_mode) {
        this.connection_mode = connection_mode;
    }

    public String getBattery() {
        return battery;
    }

    public void setBattery(String battery) {
        this.battery = battery;
    }

    public String getOscillatory_function() {
        return oscillatory_function;
    }

    public void setOscillatory_function(String oscillatory_function) {
        this.oscillatory_function = oscillatory_function;
    }

    public String getSensor() {
        return sensor;
    }

    public void setSensor(String sensor) {
        this.sensor = sensor;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getPolling_rate() {
        return polling_rate;
    }

    public void setPolling_rate(int polling_rate) {
        this.polling_rate = polling_rate;
    }

    public Boolean getBack_button() {
        return back_button;
    }

    public void setBack_button(Boolean back_button) {
        this.back_button = back_button;
    }

    public String getKey_mapping_app() {
        return key_mapping_app;
    }

    public void setKey_mapping_app(String key_mapping_app) {
        this.key_mapping_app = key_mapping_app;
    }
}