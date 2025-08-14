import java.util.Hashtable;

public class Administrator extends User {
    public Administrator() {
    }

    public Administrator(String name, String passWord, String role) {
        super(name, passWord, role);
    }

    public static void changeUserInfo(){
        while (true) {
            System.out.println("请输入要修改的用户名称:");
            String name = docuChargeSystem.sc.next();
            System.out.println("请输入要修改的用户密码:");
            String pass = docuChargeSystem.sc.next();
            System.out.println("请输入要修改的用户职位:");
            String role = docuChargeSystem.sc.next();
            if(dataProcessing.searchUser(name)!=null){
                dataProcessing.update(name,pass,role);
                System.out.println("修改成功!");
                break;
            }else{
                System.out.println("不存在该用户无法修改!");
            }
        }

    }
    public static void delUser(){
        System.out.println("------删除成员------");
        System.out.println("请输入要删除的用户的名称:");
        String name = docuChargeSystem.sc.next();
        User a = dataProcessing.users.remove(name);
        if(a != null){
            System.out.println("删除成功!");
        }else{
            System.out.println("删除失败!");
        }
    }
    public static void addUser(){
        int flag = 0;
        System.out.println("请输入添加用户名称:");
        String name = docuChargeSystem.sc.next();
        System.out.println("请输入添加用户密码:");
        String pass = docuChargeSystem.sc.next();
        while (flag == 0) {
            System.out.println("请输入添加用户职位:");
            String role = docuChargeSystem.sc.next();
            switch (role){
                case "browser":
                    dataProcessing.users.put(name,new Browser(name,pass,role));
                    flag = 1;
                    break;
                case "operator":
                    dataProcessing.users.put(name,new Operator(name,pass,role));
                    flag = 1;
                    break;
                case "adminstrator":
                    dataProcessing.users.put(name,new Administrator(name,pass,role));
                    flag = 1;
                    break;
                default:
                    System.out.println("输入的职位有误!");
            }
        }

        System.out.println("添加成功!");
    }
    public static void listUser(Hashtable<String, User> users){
        System.out.println("用户列表如下:");
        users.forEach((k,v) -> System.out.println(v));
    }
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
}
