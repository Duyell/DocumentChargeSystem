public abstract class User {
    private String name;
    private String passWord;
    private String role;

    public User() {
    }

    public User(String name, String passWord, String role) {
        this.name = name;
        this.passWord = passWord;
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "name=" + name +"    "+"passWord=" + passWord + "    "+ "role=" + role;
    }

    public abstract void showMenu();
    public static void showFileList(){
        System.out.println("档案列表如下:");
    }
    public static void downloadFile(){
        System.out.println("请输入档案编号:");
        String IndexDoc = docuChargeSystem.sc.next();
        System.out.println("下载成功!");
    }

    public void changeSelfInfo(){
        System.out.println("------修改本人密码------");
        System.out.println("请输入新密码:");
        this.passWord = docuChargeSystem.sc.next();
        System.out.println("修改成功!");
    }

    public static void exitSystem(){
        System.out.println("\t\t\t\t退出成功!");
        System.exit(0);
    }
}
