package com.game_gamepad.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SuperDao{
    public SuperDao(){
        //드라이버 관련 OracleDriver 클래스는 ojdbc6.jar 파일에 포함되어 있는 자바 클래스입니다.
        String driver = "oracle.jdbc.driver.OracleDriver";

        try {
            Class.forName(driver); //동적 객체 생성하는 문법입니다.

        } catch (ClassNotFoundException e) {
            System.out.println("해당 드라이버가 존재하지 않습니다.");
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        Connection conn = null; // (interface) 접속 객체

        String url = "jdbc:oracle:thin:@localhost:1521:xe"; //개인 PC 에서는 거의 쓸일이 없음.
        String id = "gamepad";
        String password = "xr2bh796#";

        try {
            conn = DriverManager.getConnection(url, id, password);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return conn;
    }
}