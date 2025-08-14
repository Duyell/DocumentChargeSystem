import java.io.IOException;
import java.sql.SQLException;
import java.util.InputMismatchException;

/**
 * @author 53473
 */
public class Operator extends AbstractUser {
    public Operator() {
    }

    public Operator(String name, String passWord, String role) {
        super(name, passWord, role);
    }

    public static void uploadFile() throws IOException {
        System.out.println("请输入源文件名:");
        String name = DocumentChargeSystem.sc.next();
        System.out.println("请输入档案号:");
        String id = DocumentChargeSystem.sc.next();
        System.out.println("请输入档案描述:");
        String des = DocumentChargeSystem.sc.next();
        double ranValue = Math.random();
        System.out.println("ranValue = " + ranValue);
        if  (ranValue > EXCEPTION_PROBABILITY) {
            System.out.println("上传失败!");
            throw new IOException( "Error in accessing file" );
        }
        System.out.println("上传成功!");
    }

    /**
     * 重写父类方法，增加了override
     */
    @Override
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

    /**
     * 重写父类方法，增加了override
     */
    @Override
    public void showMenu(int command){
        while (true) {
            showMenu();
            try {
                command = DocumentChargeSystem.sc.nextInt();
                if (command == 1) {
                    uploadFile();
                } else if (command == 2) {
                    System.out.println("请输入档案号:");
                    String num = DocumentChargeSystem.sc.next();
                    super.downloadFile(num);
                } else if (command == 3) {
                    super.showFileList();
                } else if (command == 4) {
                    System.out.println("请输入新密码:");
                    String passWord = DocumentChargeSystem.sc.next();
                    changeSelfInfo(passWord);
                } else if (command == 5) {
                    exitSystem();
                } else {
                    System.out.println("无效输入，请重新输入!");
                }
            } catch (InputMismatchException e) {
                System.out.println("无效输入，请重新输入!");
                DocumentChargeSystem.sc.next();
            } catch (IOException e) {
                System.out.println("文件操作失败+e.getMessage()");
            } catch (SQLException e) {
                System.out.println("数据库操作失败+e.getMessage()");
            }
        }
    }
}
