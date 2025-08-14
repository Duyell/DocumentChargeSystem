public class Browser extends User{
    public Browser() {
    }

    public Browser(String name, String passWord, String role) {
        super(name, passWord, role);
    }

    public void showMenu(){
        System.out.println("----------------");
        System.out.println("\t\t\t\t档案浏览人员系统");
        System.out.println("\t\t\t\t1.下载档案");
        System.out.println("\t\t\t\t2.档案列表");
        System.out.println("\t\t\t\t3.修改个人密码");
        System.out.println("\t\t\t\t4.退出登录");
        System.out.println("\t\t\t\t请选择要进行的操作:");
    }
}
