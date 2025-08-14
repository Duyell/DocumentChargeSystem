package user;

import tool.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.InputMismatchException;

/**
 * @author 53473
 */
public class Browser extends AbstractUser {
    public Browser() {
    }

    public Browser(String name, String passWord, String role) {
        super(name, passWord, role);
    }
    /**
     * 重写父类方法，增加了override
     */
    @Override
    public void showMenu(){
        System.out.println("----------------");
        System.out.println("\t\t\t\t档案浏览人员系统");
        System.out.println("\t\t\t\t1.下载档案");
        System.out.println("\t\t\t\t2.档案列表");
        System.out.println("\t\t\t\t3.修改个人密码");
        System.out.println("\t\t\t\t4.退出登录");
        System.out.println("\t\t\t\t请选择要进行的操作:");
    }

    /**
     * 重写父类方法，增加了override
     */
    @Override
    public void showMenu(int command){
        while (true) {
            showMenu();
            try {
                command = DocumentChargeSystem.Tool.sc.nextInt();
                if (command == 1) {
                    System.out.println("请输入档案号:");
                    String num = DocumentChargeSystem.Tool.sc.next();
                    super.downloadFile(num);
                } else if (command == 2) {
                    super.showFileList();
                } else if (command == 3) {
                    System.out.println("请输入新密码:");
                    String passWord = DocumentChargeSystem.Tool.sc.next();
                    changeSelfInfo(passWord);
                } else if (command == 4) {
                    exitSystem();
                } else {
                    System.out.println("无效输入，请重新输入!");
                }
            } catch (InputMismatchException e) {
                System.out.println("无效输入，请重新输入!");
                DocumentChargeSystem.Tool.sc.next();
            } catch (IOException e) {
                System.out.println("文件操作失败"+e.getMessage());
            } catch (SQLException e) {
                System.out.println("数据库操作失败"+e.getMessage());
            } catch (ClassNotFoundException e) {
                System.out.println("驱动加载失败");
            }
        }
    }
}
