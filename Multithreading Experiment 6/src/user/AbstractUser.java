package user;

import java.io.*;
import java.sql.*;

import cs.Client;
import tool.*;

import static cs.Client.displayMessage;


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
    public void showFileList() throws SQLException, ClassNotFoundException {
        DataProcessing.listDocFromDataBase();
    }

    /**
     * TODO 下载档案文件
     * @param id 文件编号
     * @return boolean 下载是否成功
     * @throws IOException, SQLException 下载异常,数据库异常
     */
    public boolean downloadFile(String id) throws IOException, SQLException, ClassNotFoundException {
        byte[] buffer = new byte[1024];
        Document doc = DataProcessing.searchDocumentById(id);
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
    public boolean changeSelfInfo(String password) throws SQLException, IOException, ClassNotFoundException {
        if  (DataProcessing.updateUserFromDatabase(name, password, role)){
            System.out.println("修改成功");
            return true ;
        }else  {
            return false ;
        }
    }

    public boolean uploadFileExtra(Document doc, String filePath, File file) {
        try {

//            BufferedOutputStream outFile = new BufferedOutputStream(new FileOutputStream(uploadPath+doc.getFileName(),true));
//            BufferedInputStream inFile = new BufferedInputStream(new FileInputStream(file));
//            byte[] buffer = new byte[1024];
//            int len;
//            while((len = inFile.read(buffer))!= -1){
//                outFile.write(buffer,0,len);
//            }
//            inFile.close();
//            outFile.close();

            Client.sendFile(filePath);
            System.out.println("上传成功!");
            DataProcessing.insertFileToDatabase(doc);
            displayMessage("上传成功!");
            return true;
        } catch (IOException e) {
            System.out.println("文件上传失败"+e.getMessage());
            return false;
        } catch (ClassNotFoundException e) {
            System.out.println("数据库连接失败");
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
