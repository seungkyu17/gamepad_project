package com.game_gamepad.dao;

import com.game_gamepad.bean.Gamepad;

import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class GamepadDao extends SuperDao {
    public List<Gamepad> selectAll() {
        List<Gamepad> gamepads = new ArrayList<Gamepad>();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Connection conn = null;
        String sql = "select * from gamepads order by brand_code asc";

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Gamepad bean = new Gamepad();
                bean.setSerial_number(rs.getString("serial_number"));
                bean.setBrand_code(rs.getString("brand_code"));
                bean.setConnection_mode(rs.getString("connection_mode"));
                bean.setBattery(rs.getString("battery"));
                bean.setOscillatory_function(rs.getString("oscillatory_function"));
                bean.setSensor(rs.getString("sensor"));
                bean.setWeight(rs.getInt("weight"));
                bean.setPolling_rate(rs.getInt("polling_rate"));
                bean.setBack_button(rs.getBoolean("back_button"));
                bean.setKey_mapping_app(rs.getString("key_mapping_app"));

                gamepads.add(bean);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return gamepads;
    }

    public int insertData(Gamepad bean) {
        int cnt = -1;
        String sql = "insert into gamepads(serial_number, brand_code, connection_mode, battery, oscillatory_function, sensor, weight, polling_rate, back_button, key_mapping_app";
        sql += "values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, bean.getSerial_number());
            pstmt.setString(2, bean.getBrand_code());
            pstmt.setString(3, bean.getConnection_mode());
            pstmt.setString(4, bean.getBattery());
            pstmt.setString(5, bean.getOscillatory_function());
            pstmt.setString(6, bean.getSensor());
            pstmt.setInt(7, bean.getWeight());
            pstmt.setInt(8, bean.getPolling_rate());
            pstmt.setBoolean(9, bean.getBack_button());
            pstmt.setString(10, bean.getKey_mapping_app());

            cnt = pstmt.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                conn.rollback();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return cnt;
    }

    public int updateData(Gamepad bean) {
        int cnt = -1;
        String sql = "update gamepads set serial_number = ?, brand_code = ?, connection_mode = ?, battery = ?, oscillatory_function = ?, sensor = ?, weight = ?, polling_rate = ?, back_button = ?, key_mapping_app = ?";
        sql += "where serial_number = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, bean.getSerial_number());
            pstmt.setString(2, bean.getBrand_code());
            pstmt.setString(3, bean.getConnection_mode());
            pstmt.setString(4, bean.getBattery());
            pstmt.setString(5, bean.getOscillatory_function());
            pstmt.setString(6, bean.getSensor());
            pstmt.setInt(7, bean.getWeight());
            pstmt.setInt(8, bean.getPolling_rate());
            pstmt.setBoolean(9, bean.getBack_button());
            pstmt.setString(10, bean.getKey_mapping_app());

            cnt = pstmt.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                conn.rollback();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return cnt;
    }

    public int getSize() {
        String sql = "select count(*) as cnt from gamepads";
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Connection conn = null;
        int cnt = 0;

        try {
            conn = super.getConnection(); //접속 객체 구하기
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                cnt = rs.getInt("cnt");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return cnt;
    }

    public Gamepad getGamepadOne(String serial_number) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Gamepad bean = null;
        String sql = "select * from gamepads where serial_number = ?";

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, serial_number);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                bean = new Gamepad();
                bean.setSerial_number(rs.getString("serial_number"));
                bean.setBrand_code(rs.getString("brand_code"));
                bean.setConnection_mode(rs.getString("connection_mode"));
                bean.setBattery(rs.getString("battery"));
                bean.setOscillatory_function(rs.getString("battery"));
                bean.setOscillatory_function(rs.getString("oscillatory_function"));
                bean.setSensor(rs.getString("sensor"));
                bean.setWeight(rs.getInt("weight"));
                bean.setPolling_rate(rs.getInt("polling_rate"));
                bean.setBack_button(rs.getBoolean("back_button"));
                bean.setKey_mapping_app(rs.getString("key_mapping_app"));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return bean;
    }

    public int deleteData(String serial_number) {
        int cnt = -1;
        String sql = "delete from gamepads where serial_number = ?";
        PreparedStatement pstmt = null;
        Connection conn = null;

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, serial_number);

            cnt = pstmt.executeUpdate();

            conn.commit();
        } catch (Exception ex) {
            try {
                conn.rollback();
            } catch (Exception ex2) {
                ex2.printStackTrace();
            }
            ex.printStackTrace();
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return cnt;
    }

    public List<Gamepad> findByBrand(String brand_code) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Connection conn = null;
        String sql = "select * from gamepads where brand_code = ?";
        List<Gamepad> gamepads = new ArrayList<Gamepad>();

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, brand_code);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Gamepad bean = new Gamepad();
                bean.setSerial_number(rs.getString("serial_number"));
                bean.setBrand_code(rs.getString("brand_code"));
                bean.setConnection_mode(rs.getString("connection_mode"));
                bean.setBattery(rs.getString("battery"));
                bean.setOscillatory_function(rs.getString("oscillatory_function"));
                bean.setSensor(rs.getString("sensor"));
                bean.setWeight(rs.getInt("weight"));
                bean.setPolling_rate(rs.getInt("polling_rate"));
                bean.setBack_button(rs.getBoolean("back_button"));
                bean.setKey_mapping_app(rs.getString("key_mapping_app"));

                gamepads.add(bean);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return gamepads;
    }

    public List<Gamepad> findByPollingRate(int threshold) {
        List<Gamepad> gamepads = new ArrayList<Gamepad>();
        String sql = "select * from gamepads where polling_rate > ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, threshold);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Gamepad bean = new Gamepad();
                bean.setSerial_number(rs.getString("serial_number"));
                bean.setBrand_code(rs.getString("brand_code"));
                bean.setConnection_mode(rs.getString("connection_mode"));
                bean.setPolling_rate(rs.getInt("polling_rate"));
                gamepads.add(bean);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("DB 조회 실패: " + e.getMessage());
        }

        return gamepads;
    }

    public List<Gamepad> findModelsWithBackButton() throws SQLException {
        List<Gamepad> gamepads = new ArrayList<Gamepad>();
        String sql = "select * from gamepads where back_button = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setBoolean(1, true);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Gamepad gamepad = new Gamepad();
                gamepad.setSerial_number(rs.getString("serial_number"));
                gamepad.setBrand_code(rs.getString("brand_code"));
                gamepad.setConnection_mode(rs.getString("connection_mode"));
                gamepad.setBattery(rs.getString("battery"));
                gamepad.setOscillatory_function(rs.getString("oscillatory_function"));
                gamepad.setSensor(rs.getString("sensor"));
                gamepad.setWeight(rs.getInt("weight"));
                gamepad.setPolling_rate(rs.getInt("polling_rate"));
                gamepad.setBack_button(rs.getBoolean("back_button"));
                gamepad.setKey_mapping_app(rs.getString("key_mapping_app"));
                gamepads.add(gamepad);
            }
        } catch (SQLException e) {
            System.err.println("게임패드 조회 중 오류 발생: " + e.getMessage());
        }

        return gamepads;
    }
}