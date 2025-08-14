import java.io.*;
import java.sql.*;
import java.util.*;


/**
 * @author 53473
 */
public class DocumentChargeSystem {

    public static void staticInit() throws SQLException {
            Hashtable<String, AbstractUser> users = new Hashtable<>();
            users.put("jack", new Operator("jack","123","operator"));
            users.put("rose", new Browser("rose","123","browser"));
            users.put("kate", new Administrator("kate","123","administrator"));
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter("D:/OOPMutilation/user/users.txt"));
                for (String key : users.keySet()) {
                    AbstractUser user = users.get(key);
                    writer.write(user + "\n");
                    writer.flush();
                }
                System.out.println("写入成功");
            } catch (IOException e) {
                System.out.println("未能成功调取用户信息!");
            }
            DataProcessing.init();

            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            Hashtable<String, Document> docs = new Hashtable<>();
            docs.put("0001", new Document("0001", "jack", timestamp, "Doc Source Java", "Doc.java"));
            try {
                BufferedWriter writer2= new BufferedWriter(new FileWriter("D:/OOPMutilation/docs/doc.txt"));
                for (String key : docs.keySet()) {
                    Document doc = docs.get(key);
                    writer2.write(doc + "\n");
                    writer2.flush();
                }
                System.out.println("写入成功");
            } catch (IOException e) {
                System.out.println("未能成功调取文档信息!");
            }
    }
    /*


    /**
     * 启动程序
     * @throws SQLException 数据库异常
     */

    public static void start() throws SQLException {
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
        int command;
        while (true) {
            try {
                System.out.println("\t\t\t\t请输入用户名称:");
                String name = Tool.sc.next();
                System.out.println("\t\t\t\t请输入登录密码:");
                String password = Tool.sc.next();
                if(Tool.False.equals(name)|| Tool.False.equals(password)) {
                    break;
                }
                AbstractUser nowAbstractUser = DataProcessing.searchUser(name,password);
                if(nowAbstractUser == null){
                    System.out.println("用户名称或密码输入错误，请重新输入!");
                    continue;
                }else{
                    System.out.println("用户数据调取成功!");
                }
                nowAbstractUser.showMenu(0);
            } catch (SQLException e) {
                System.out.println("数据库错误" + e.getMessage());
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
