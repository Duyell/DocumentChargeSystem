import java.io.*;
import java.sql.*;
import java.util.*;

/**
 * @author 53473
 */
public abstract class AbstractUser implements Serializable {
    private String name;
    private String passWord;
    private String role;
    String uploadPath = "D:\\OOPMutilation\\upload\\";
    String downloadPath = "D:\\OOPMutilation\\download\\";

    AbstractUser() {
    }

    AbstractUser(String name, String passWord, String role) {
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
     * @throws SQLException 数据库异常
     */
    public void showFileList() throws SQLException{
        Enumeration<Document> docs = DataProcessing.listDoc();
        Document doc;
        System.out.println("列表文件如下:");
        while (docs.hasMoreElements()) {
            doc = docs.nextElement();
            System.out.println(doc);
        }
    }

    /**
     * TODO 下载档案文件
     * @param id 文件编号
     * @return boolean 下载是否成功
     * @throws IOException, SQLException 下载异常,数据库异常
     */
    public boolean downloadFile(String id) throws IOException, SQLException {
        byte[] buffer = new byte[1024];
        Document doc = DataProcessing.searchDoc(id);
        if(doc==null){
            System.out.println("文件不存在!");
            return false ;
        }
        System.out.println("正在下载文件:" + doc.getFileName());
        File tempFile = new File(uploadPath+doc.getFileName());
        BufferedInputStream inFile = new BufferedInputStream(new FileInputStream(tempFile));
        BufferedOutputStream outFile = new BufferedOutputStream(new FileOutputStream(downloadPath+doc.getFileName(),true));
        while (true) {
            int len = inFile.read(buffer);
            if (len == -1) {
                break;
            }
            outFile.write(buffer, 0, len);
        }
        Operator.updateDocFile(DataProcessing.docs);
        System.out.println("下载完成!");
        inFile.close();
        outFile.close();
        return true ;
    }


    /**
     * TODO 修改用户自身信息
     * @param password 口令
     * @return boolean 修改是否成功
     */
    public boolean changeSelfInfo(String password) throws SQLException, IOException {
        if  (DataProcessing.updateUser(name, password, role)){
            this.passWord=password;
            Administrator.updateSelfInfo(DataProcessing.users);
            System.out.println("修改成功");
            return true ;
        }else  {
            return false ;
        }
    }

    public boolean uploadFileExtra(Document doc, File file) throws IOException {

        try {

            DataProcessing.insertDoc(doc);

            BufferedOutputStream outFile = new BufferedOutputStream(new FileOutputStream(uploadPath+doc.getFileName(),true));
            BufferedInputStream inFile = new BufferedInputStream(new FileInputStream(file));
            byte[] buffer = new byte[1024];
            int len = 0;
            while((len = inFile.read(buffer))!= -1){
                outFile.write(buffer,0,len);
            }
            Operator.updateDocFile(DataProcessing.docs);
            inFile.close();
            outFile.close();
            System.out.println("上传成功!");
            return true;
        } catch (IOException e) {
            System.out.println("文件上传失败"+e.getMessage());
            return false;
        } catch (SQLException e) {
            System.out.println("数据库操作失败+e.getMessage()");
            return false;
        }

    }

    /**
     * TODO 退出系统
     */
    public static void exitSystem(){
        System.out.println("\t\t\t\t退出成功!");
        DocumentChargeSystem.Tool.sc.close();
        System.exit(0);
    }


}
