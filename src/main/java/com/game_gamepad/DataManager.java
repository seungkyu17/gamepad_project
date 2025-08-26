package com.game_gamepad;

import com.game_gamepad.bean.Gamepad;
import com.game_gamepad.dao.GamepadDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataManager {
    private GamepadDao gdao = null;
    private Scanner scan = null;

    public DataManager() {
        this.gdao = new GamepadDao();
        this.scan = new Scanner(System.in);
    }

    public void selectAll() {
        List<Gamepad> gamepads = gdao.selectAll();
        System.out.println("시리얼 넘버\t브랜드 코드\t호환성");
        for (Gamepad bean : gamepads) {
            String serial_number = bean.getSerial_number();
            String brand_code = bean.getBrand_code();
            String connection_mode = bean.getConnection_mode();
            String message = serial_number + "\t" + brand_code + "\t" + connection_mode;
            System.out.println(message);
        }
    }

    public void insertData() {
        Gamepad bean = new Gamepad();
        int cnt = -1;

        System.out.println("시리얼 넘버 입력 : ");
        String serial_number = scan.next();

        System.out.println("브랜드 코드 입력 : ");
        String brand_code = scan.next();

        bean.setSerial_number(serial_number);
        bean.setBrand_code(brand_code);
        bean.setConnection_mode("ps5");
        bean.setBattery("pass-through");
        bean.setOscillatory_function("unsupported");
        bean.setSensor("pass-through");
        bean.setWeight(138);
        bean.setPolling_rate(125);
        bean.setBack_button(false);
        bean.setKey_mapping_app("backbone");

        cnt = gdao.insertData(bean);

        if (cnt == -1) {
            System.out.println("게임 패드 등록 실패");
        } else if (cnt == 1) {
            System.out.println("게임 패드 " + serial_number + "로 등록 성공");
        } else {

        }
    }

    public void updateData() {
        int cnt = -1;

        System.out.println("수정하고자 하는 게임 패드 serial_number 입력 : ");
        String findSerial_number = scan.next();

        Gamepad bean = gdao.getGamepadOne(findSerial_number);

        System.out.println("브랜드 코드 입력 : ");
        String serial_number = scan.next();

        System.out.println("배터리 여부 입력 : ");
        String battery = scan.next();

        bean.setBrand_code("BBK");
        bean.setConnection_mode("ps5");
        bean.setBattery("pass-through");
        bean.setOscillatory_function("unsupported");
        bean.setSensor("pass-through");
        bean.setWeight(138);
        bean.setPolling_rate(125);
        bean.setBack_button(false);
        bean.setKey_mapping_app("backbone");
    }

    public void getSize() {
        int cnt = gdao.getSize();
        String message;
        if (cnt == 0) {
            message = "검색된 게임 패드가 존재하지 않습니다.";
        } else {
            message = "검색된 게임 패드는 총 " + cnt + "개 입니다.";
        }
        System.out.println(message);
    }

    public void deleteData() {
        String serial_number = "BB20230901";
        int cnt = -1;
        cnt = gdao.deleteData(serial_number);

        if (cnt == -1) {
            System.out.println("게임 패드 삭제 실패(접속, 네트워크 오류)");
        } else if (cnt == 0) {
            System.out.println("삭제할 게임 패드가 존재하지 않습니다.");
        } else if (cnt > 0) {
            System.out.println("게임 패드 삭제 완료");
        } else {
        }
    }

    public void getGamepadOne() {
        String findSerial_number = "BB20230901";
        Gamepad someone = gdao.getGamepadOne(findSerial_number);

        if (someone == null) {
            System.out.println("찾으시는 게임 패드가 존재하지 않습니다.");
        } else {
            String serial_number = someone.getSerial_number();
            String brand_code = someone.getBrand_code();
            String battery = someone.getBattery();
            String oscillatory_function = someone.getOscillatory_function();
            String sensor = someone.getSensor();
            int weight = someone.getWeight();
            int polling_rate = someone.getPolling_rate();
            Boolean back_button = someone.getBack_button();
            String key_mapping_app = someone.getKey_mapping_app();
            String message = serial_number + "\t" + brand_code + "\t" + battery + "\t" + oscillatory_function + "\t" + sensor + "\t" + weight + "\t" + polling_rate + "\t" + back_button + "\t" + key_mapping_app;
            System.out.println(message);
        }
    }

    public void findByBrand() {
        String brand_code = "BBK";
        List<Gamepad> mybrand = gdao.findByBrand(brand_code);

        for (Gamepad bean : mybrand) {
            String message = "이 게임 패드의 브랜드는 " + bean.getBrand_code() + "입니다.";
            System.out.println(message);
        }
    }

    public void findByPollingRate() {
        List<Gamepad> gamepads = gdao.findByPollingRate(125);
        int threshold = 125;
        System.out.println("고 폴링 레이트(" + threshold + "Hz 초과) 게임패드 목록:");

        for (Gamepad gamepad : gamepads) {
            if (gamepad.getPolling_rate() > threshold) {
                String message = "- " + gamepad.getBrand_code() + " (" + gamepad.getPolling_rate() + "Hz)";
                System.out.println(message);
            }
        }
    }

    public void findModelsWithBackButton() throws SQLException {
        List<Gamepad> gamepads = gdao.findModelsWithBackButton();
        System.out.println("백 버튼이 있는 게임 패드 목록 :");

        for (Gamepad gamepad : gamepads) {
            String message = "- 브랜드 코드 : " + gamepad.getBrand_code() + ", 폴링 레이트 : " + gamepad.getPolling_rate() + "Hz" + ", 백 버튼 있음 : " + gamepad.getBack_button();
            System.out.println(message);
        }
    }
}