public class Operator extends User{
    public Operator() {
    }

    public Operator(String name, String passWord, String role) {
        super(name, passWord, role);
    }

    public static void uploadFile(){
        System.out.println("请输入源文件名:");
        String name = docuChargeSystem.sc.next();
        System.out.println("请输入档案号:");
        String id = docuChargeSystem.sc.next();
        System.out.println("请输入档案描述:");
        String des = docuChargeSystem.sc.next();
        System.out.println("上传成功!");
    }

    public void showMenu(){
        System.out.println("----------------");
        System.out.println("\t\t\t\t档案录入人员系统");
        System.out.println("\t\t\t\t1.上传档案");
        System.out.println("\t\t\t\t2.下载档案");
        System.out.println("\t\t\t\t3.档案列表");
        System.out.println("\t\t\t\t4.修改个人密码");
        System.out.println("\t\t\t\t5.退出登录");
        System.out.println("\t\t\t\t请选择要进行的操作:");
    }
}
