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

    public static void changeUserInfo() throws SQLException {
        while (true) {
            System.out.println("请输入要修改的用户名称:");
            String name = DocumentChargeSystem.Tool.sc.next();
            System.out.println("请输入要修改的用户密码:");
            String pass = DocumentChargeSystem.Tool.sc.next();
            System.out.println("请输入要修改的用户职位:");
            String role = DocumentChargeSystem.Tool.sc.next();
            if(DataProcessing.searchUser(name)!=null){
                boolean flag = DataProcessing.updateUser(name,pass,role);
                if(flag) {
                    System.out.println("修改成功!");
                }else {
                    System.out.println("修改失败!");
                }
                break;
            }else{
                System.out.println("不存在该用户无法修改!");
            }
        }

    }
    public static void delUser() throws IOException {
        System.out.println("------删除成员------");
        System.out.println("请输入要删除的用户的名称:");
        String name = DocumentChargeSystem.Tool.sc.next();
        AbstractUser a = DataProcessing.users.remove(name);
        if(a != null){
            updateSelfInfo(DataProcessing.users);
            System.out.println("删除成功!");
        }else{
            System.out.println("删除失败!");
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
                        DataProcessing.users.put(name,new Browser(name,pass,role));
                        flag = 1;
                        break;
                    case "operator":
                        DataProcessing.users.put(name,new Operator(name,pass,role));
                        flag = 1;
                        break;
                    case "administrator":
                        DataProcessing.users.put(name,new Administrator(name,pass,role));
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
        updateSelfInfo(DataProcessing.users);
        System.out.println("添加成功!");
    }

    public static void listUser(Hashtable<String, AbstractUser> users){
        System.out.println("用户列表如下:");
        users.forEach((k,v) -> System.out.println(v));
    }

    private static void checkRole(String role) throws InvalidRoleException {
        if(!DataProcessing.ADMIN.equals(role)&&!DataProcessing.OPER.equals(role)&&!DataProcessing.BRO.equals(role)){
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
                    Enumeration<AbstractUser> userType = DataProcessing.listUser();
                    while (userType.hasMoreElements()) {
                        AbstractUser user = userType.nextElement();
                        System.out.println(user);
                    }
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
            }
        }
    }

    public static void updateSelfInfo(Hashtable<String,AbstractUser> users) throws IOException {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("D:/OOPMutilation/user/users.txt"));
            for(String key : users.keySet()){
                AbstractUser user = users.get(key);
                writer.write(user +"\n");
            }
            writer.flush();
            writer.close();
        } catch (IOException e) {
            System.out.println("文件写入失败!");
        }
    }
}
