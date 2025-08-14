import java.sql.SQLException;
import java.util.Scanner;

/**
 * @author 53473
 */
public class DocumentChargeSystem {
    public static Scanner sc = new Scanner(System.in);
    static String TRUE = "1";
    static String FALSE = "0";
    public static void start() throws InvalidRoleException, SQLException {
        String command ;
        while(true){
            System.out.println("\t\t\t\t欢迎进入档案管理系统");
            System.out.println("\t\t\t\t请进行操作");
            System.out.println("----------------");
            System.out.println("\t\t\t\t1.登录");
            System.out.println("\t\t\t\t0.退出");
            command = sc.next();
            if (FALSE.equals(command)) {
                AbstractUser.exitSystem();
                return;
            } else if (TRUE.equals(command)) {
                login();
                return;
            } else {
                System.out.println("\t\t\t无效输入，请重新输入!");
                System.out.println("-----------------");
            }
        }
    }



    private static void login() throws SQLException {
        int command;
        while (true) {
            try {
                System.out.println("\t\t\t\t请输入用户名称:");
                String name = sc.next();
                System.out.println("\t\t\t\t请输入登录密码:");
                String password = sc.next();
                if(FALSE.equals(name)|| FALSE.equals(password)) {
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

}
