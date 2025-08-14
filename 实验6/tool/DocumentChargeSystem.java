package tool;

import user.AbstractUser;

import java.sql.*;
import java.util.*;


/**
 * @author 53473
 */
public class DocumentChargeSystem {




    /**
     * 启动程序
     */

    public static void start() {
        String command ;
        while(true){
            System.out.println("\t\t\t\t欢迎进入档案管理系统");
            System.out.println("\t\t\t\t请进行操作");
            System.out.println("----------------");
            System.out.println("\t\t\t\t1.登录");
            System.out.println("\t\t\t\t0.退出");
            command = Tool.sc.next();
            if (Tool.False.equals(command)) {
                AbstractUser.exitSystem();
                return;
            } else if (Tool.True.equals(command)) {
                login();
                return;
            } else {
                System.out.println("\t\t\t无效输入，请重新输入!");
                System.out.println("-----------------");
            }
        }
    }



    private static void login() {
        while (true) {
            try {
                System.out.println("\t\t\t\t请输入用户名称:");
                String name = Tool.sc.next();
                System.out.println("\t\t\t\t请输入登录密码:");
                String password = Tool.sc.next();
                if(Tool.False.equals(name)|| Tool.False.equals(password)) {
                    break;
                }
                AbstractUser nowAbstractUser = DataProcessing.searchUserFromDataBase(name,password);
                if(nowAbstractUser == null){
                    System.out.println("用户名称或密码输入错误，请重新输入!");
                    continue;
                }else{
                    System.out.println("用户数据调取成功!");
                }
                nowAbstractUser.showMenu(0);
            } catch (SQLException e) {
                System.out.println("数据库错误" + e.getMessage());
            } catch (ClassNotFoundException e) {
                System.out.println("数据库驱动错误" + e.getMessage());
            }
        }
    }

    /**
     * @author 53473
     */
    public static class Tool {
        public static Scanner sc = new Scanner(System.in);
        public static String True = "1";
        public static String False = "0";
    }
}
