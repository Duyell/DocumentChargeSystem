import java.io.IOException;
import java.sql.SQLException;

/**
 * @author 53473
 */
public abstract class AbstractUser {
    private String name;
    private String passWord;
    private String role;
    static final double EXCEPTION_PROBABILITY=0.5;


    public AbstractUser() {
    }

    public AbstractUser(String name, String passWord, String role) {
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

    /**
     * TODO 显示菜单,须要子类加以覆盖
     */
    public abstract void showMenu();

    /**
     * 显示确认职位后的操作
     * @param command 操作数编号，必须为正整数1-8
     */
    public abstract void showMenu(int command);

    /**
     * TODO 展示档案文件列表
     */
    public  void  showFileList() throws  SQLException{
        double  ranValue = Math.random();
        if  (ranValue > EXCEPTION_PROBABILITY) {
            throw  new  SQLException( "Error in accessing file DB" );
        }
        System.out.println("列表... ...");
    }

    /**
     * TODO 下载档案文件
     * @param filename 文件名
     * @return boolean 下载是否成功
     */
    public  boolean  downloadFile(String filename) throws IOException {
        double ranValue = Math.random();
        System.out.println("ranValue = " + ranValue);
        if  (ranValue > EXCEPTION_PROBABILITY) {
            throw new IOException( "Error in accessing file" );
        }
        System.out.println("下载文件... ...");
        return true ;
    }


    /**
     * TODO 修改用户自身信息
     * @param password 口令
     * @return boolean 修改是否成功
     */
    public boolean changeSelfInfo(String password) throws SQLException {
        if  (DataProcessing.updateUser(name, password, role)){
            this.passWord=password;
            System.out.println("修改成功");
            return  true ;
        }else  {
            return  false ;
        }
    }

    /**
     * TODO 退出系统
     */
    public static void exitSystem(){
        System.out.println("\t\t\t\t退出成功!");
        System.exit(0);
    }


}
