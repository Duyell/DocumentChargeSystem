import java.util.InputMismatchException;
import java.util.Scanner;

public class docuChargeSystem {
    public static Scanner sc = new Scanner(System.in);

    public static void start(){
        String command = "";
        while(true){
            System.out.println("\t\t\t\t欢迎进入档案管理系统");
            System.out.println("\t\t\t\t请进行操作");
            System.out.println("----------------");
            System.out.println("\t\t\t\t1.登录");
            System.out.println("\t\t\t\t0.退出");
            command = sc.next();
            switch(command){
                case "0" :
                    User.exitSystem();
                    return;
                case "1" :
                    login();
                    return;
                default :
                    System.out.println("\t\t\t\t无效输入,请重新输入!");
                    System.out.println("------------------------");
            }
        }
    }



    private static void login(){
        String command = "";
        while (true) {
            System.out.println("\t\t\t\t请输入用户名称:");
            String name = sc.next();
            System.out.println("\t\t\t\t请输入登录密码:");
            String password = sc.next();
            if(name.equals("0")||password.equals("0"))
                break;
            User nowUser = dataProcessing.search(name,password);
            if(nowUser == null){
                System.out.println("用户名称或密码输入错误，请重新输入!");
                continue;
            }else{
                System.out.println("用户数据调取成功!");
            }
            switch(nowUser.getRole()){
                case "administrator":
                    while (true) {
                        nowUser.showMenu();
                        command = sc.next();
                        switch (command){
                            case "1":
                                Administrator.addUser();
                                break;
                            case "2":
                                Administrator.delUser();
                                break;
                            case "3":
                                Administrator.changeUserInfo();
                                break;
                            case "4":
                                Administrator.listUser(dataProcessing.users);
                                break;
                            case "5":
                                System.out.println("下载成功!");
                                break;
                            case "6":
                                System.out.println("列表如下:");
                                break;
                            case "7":
                                nowUser.changeSelfInfo();
                                break;
                            case "8":
                                User.exitSystem();
                            default:
                                System.out.println("无效输入，请重新输入!");
                        }
                    }
                case "operator":
                    while (true) {
                        nowUser.showMenu();
                        command = sc.next();
                        switch(command){
                            case "1":
                                Operator.uploadFile();
                                break;
                            case "2":
                                User.downloadFile();
                                break;
                            case "3":
                                User.showFileList();
                                break;
                            case "4":
                                nowUser.changeSelfInfo();
                                break;
                            case "5":
                                User.exitSystem();
                            default:
                                System.out.println("无效输入，请重新输入!");
                        }
                    }
                case "browser":
                    while (true) {
                        nowUser.showMenu();
                        command = sc.next();
                        switch(command){
                            case "1":
                                User.downloadFile();
                                break;
                            case "2":
                                User.showFileList();
                                break;
                            case "3":
                                nowUser.changeSelfInfo();
                                break;
                            case "4":
                                User.exitSystem();
                            default:
                                System.out.println("无效输入，请重新输入!");
                        }
                    }
            }
        }
    }

}
