package user;

import cs.*;
import tool.*;

import java.io.*;
import java.sql.*;
import java.util.*;
/**
 * @author 53473
 */
public class Administrator extends AbstractUser {
    public Administrator() {
    }

    public Administrator(String name, String passWord, String role) {
        super(name, passWord, role);
    }

    public static void changeUserInfo() throws SQLException, ClassNotFoundException, InvalidRoleException, IOException {
        while (true) {
            System.out.println("请输入要修改的用户名称:");
            String name = DocumentChargeSystem.Tool.sc.next();
            System.out.println("请输入要修改的用户密码:");
            String pass = DocumentChargeSystem.Tool.sc.next();
            System.out.println("请输入要修改的用户职位:");
            String role = DocumentChargeSystem.Tool.sc.next();
            checkRole(role);
            if(DataProcessing.searchUserFromDataBase(name)!=null){
                boolean flag = DataProcessing.updateUserFromDatabase(name,pass,role);
                if(flag) {
                    System.out.println("修改成功!");
                    Client.sendMessage("CHANGE_USER_INFO");
                }else {
                    System.out.println("修改失败!");
                }
                break;
            }else{
                System.out.println("不存在该用户无法修改!");
            }
        }

    }
    public static void delUser() throws IOException, ClassNotFoundException, SQLException {
        System.out.println("------删除成员------");
        System.out.println("请输入要删除的用户的名称:");
        String name = DocumentChargeSystem.Tool.sc.next();
        AbstractUser a = DataProcessing.searchUserFromDataBase(name);
        if(a != null){
            DataProcessing.deleteUserByUsername(name);
            System.out.println("删除成功!");
            Client.sendMessage("DELETE_USER");
        }else{
            System.out.println("未查询到该用户!");
        }
    }

    public static void addUser() throws IOException {
        int flag = 0;
        while (flag == 0) {
            try {
                System.out.println("请输入添加用户名称:");
                String name = DocumentChargeSystem.Tool.sc.next();
                System.out.println("请输入添加用户密码:");
                String pass = DocumentChargeSystem.Tool.sc.next();
                if(name == null || pass == null){
                    System.out.println("输入的用户名或密码为空!");
                    continue;
                }
                System.out.println("请输入添加用户职位:");
                String role = DocumentChargeSystem.Tool.sc.next();
                checkRole(role);
                switch (role){
                    case "browser":
                        DataProcessing.insertUserInfo(new Browser(name,pass,role));
                        flag = 1;
                        break;
                    case "operator":
                        DataProcessing.insertUserInfo(new Operator(name,pass,role));
                        flag = 1;
                        break;
                    case "administrator":
                        DataProcessing.insertUserInfo(new Administrator(name,pass,role));
                        flag = 1;
                        break;
                    default:
                }

            } catch (InvalidRoleException e) {
                System.out.println(e.getMessage());
            } catch (Exception e){
                System.out.println("添加用户时发生异常: "+e.getMessage());
            }
        }
        //updateSelfInfo(Tool.DataProcessing.users);
        Client.sendMessage("ADD_USER");
        System.out.println("添加成功!");
    }



    private static void checkRole(String role) throws InvalidRoleException {
        if(!DataProcessing.ADMIN.equals(role)&&!DataProcessing.OPERA.equals(role)&&!DataProcessing.BRO.equals(role)){
            throw new InvalidRoleException("无效职位,请重新输入!(operator\\administrator\\browser)");
        }
    }
    /**
     * 重写父类方法，增加了override
     */
    @Override
    public void showMenu(){
        System.out.println("----------------");
        System.out.println("\t\t\t\t文档管理人员系统");
        System.out.println("\t\t\t\t1.新增用户");
        System.out.println("\t\t\t\t2.删除用户");
        System.out.println("\t\t\t\t3.修改用户");
        System.out.println("\t\t\t\t4.用户列表");
        System.out.println("\t\t\t\t5.下载档案");
        System.out.println("\t\t\t\t6.档案列表");
        System.out.println("\t\t\t\t7.修改个人密码");
        System.out.println("\t\t\t\t8.退出登录");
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
                    Administrator.addUser();
                } else if (command == 2) {
                    Administrator.delUser();
                } else if (command == 3) {
                    Administrator.changeUserInfo();
                } else if (command == 4) {
                    DataProcessing.listUser();
                } else if (command == 5) {
                    System.out.println("请输入档案号:");
                    String num = DocumentChargeSystem.Tool.sc.next();
                    super.downloadFile(num);
                } else if (command == 6) {
                    super.showFileList();
                } else if (command == 7) {
                    System.out.println("请输入新密码:");
                    String passWord = DocumentChargeSystem.Tool.sc.next();
                    changeSelfInfo(passWord);
                } else if (command == 8) {
                    exitSystem();
                } else {
                    System.out.println("无效输入，请重新输入!");
                }
            } catch (InputMismatchException e) {
                System.out.println("无效输入，请重新输入!");
                DocumentChargeSystem.Tool.sc.next();
            } catch (IOException e) {
                System.out.println("文件访问错误"+e.getMessage());
            } catch (SQLException e) {
                System.out.println("数据库访问错误"+e.getMessage());
            } catch (ClassNotFoundException e) {
                System.out.println("数据库驱动错误");
            } catch (InvalidRoleException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
