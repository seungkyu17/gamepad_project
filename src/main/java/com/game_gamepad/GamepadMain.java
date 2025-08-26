package com.game_gamepad;

import java.sql.SQLException;
import java.util.Scanner;

public class GamepadMain {
    public static void main(String[] args) throws SQLException {
        Scanner scan = new Scanner(System.in);
        DataManager manager = new DataManager();

        while(true){
            System.out.println("게임 패드 스펙 관리 메뉴 선택");
            System.out.println("0 : 종료, 1 : 전체 목록 조회, 2 : 신규 게임 패드 등록, 3 : 게임 패드 정보 수정, 4 : 총 등록된 게임 패드 수, 5 : 게임 패드 삭제, 6 : 특정 게임 패드 정보 조회, 7 : 특정 브랜드 조회, 8 : 고 폴링 레이트 모델만 조회, 9 : 백 버튼 있는 모델만 조회");

            int gamepadmenu = scan.nextInt();
            switch(gamepadmenu) {
                case 0:
                    System.out.println("시스템을 종료합니다.");
                    System.exit(0);
                case 1:
                    manager.selectAll();
                    System.out.println("전체 게임 패드 목록을 조회합니다.");
                    break;
                case 2:
                    manager.insertData();
                    System.out.println("신규 게임 패드를 등록합니다.");
                    break;
                case 3:
                    manager.updateData();
                    System.out.println("게임 패드 정보를 수정합니다.");
                    break;
                case 4:
                    manager.getSize();
                    System.out.println("총 게임 패드 수를 계산합니다.");
                    break;
                case 5:
                    manager.deleteData();
                    System.out.println("게임 패드를 삭제합니다.");
                    break;
                case 6:
                    manager.getGamepadOne();
                    System.out.println("특정 게임 패드 정보를 조회합니다.");
                    break;
                case 7:
                    manager.findByBrand();
                    System.out.println("특정 브랜드를 조회합니다.");
                    break;
                case 8:
                    manager.findByPollingRate();
                    System.out.println("폴링 레이트가 높은 모델만 필터링합니다.");
                    break;
                case 9:
                    manager.findModelsWithBackButton();
                    System.out.println("백 버튼이 있는 모델만 조회합니다.");
                    break;
            }
        }
    }
}
