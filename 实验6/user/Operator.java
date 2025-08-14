package user;

import tool.*;

import java.io.*;
import java.sql.SQLException;
import java.sql.Timestamp;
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

    public boolean uploadFile() throws IOException {
        while (true) {
            try {
                System.out.println("请输入源文件名:");
                String name = DocumentChargeSystem.Tool.sc.next();
                File file = new File(name);
                if (!file.exists()) {
                    System.out.println("源文件不存在!");
                }
                String fileName = name.substring(name.lastIndexOf("\\") + 1);
                System.out.println("请输入档案号:");
                String id = DocumentChargeSystem.Tool.sc.next();
                if(DataProcessing.searchDocumentById(id)!=null){
                    System.out.println("档案号已存在!");
                    continue;
                }
                System.out.println("请输入档案描述:");
                DocumentChargeSystem.Tool.sc.nextLine();
                String des = DocumentChargeSystem.Tool.sc.nextLine();
                Timestamp timestamp = new Timestamp(System.currentTimeMillis());
                Document doc = new Document(id,this.getName(), timestamp, des, fileName);
                DataProcessing.insertFileToDatabase(doc);
                BufferedOutputStream outFile = new BufferedOutputStream(new FileOutputStream(uploadPath+fileName,true));
                BufferedInputStream inFile = new BufferedInputStream(new FileInputStream(file));
                byte[] buffer = new byte[1024];
                int len;
                while((len = inFile.read(buffer))!= -1){
                    outFile.write(buffer,0,len);
                }
                //updateDocFile(Tool.DataProcessing.docs);
                inFile.close();
                outFile.close();
                System.out.println("上传成功!");
                return true;
            } catch (IOException e) {
                System.out.println("文件上传失败"+e.getMessage());
                return false;
            } catch (SQLException e) {
                System.out.println("数据库操作失败"+e.getMessage());
                return false;
            } catch (ClassNotFoundException e) {
                System.out.println("未找到数据库驱动程序");
            }
        }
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
                command = DocumentChargeSystem.Tool.sc.nextInt();
                if (command == 1) {
                    uploadFile();
                } else if (command == 2) {
                    System.out.println("请输入档案号:");
                    String num = DocumentChargeSystem.Tool.sc.next();
                    super.downloadFile(num);
                } else if (command == 3) {
                    super.showFileList();
                } else if (command == 4) {
                    System.out.println("请输入新密码:");
                    String passWord = DocumentChargeSystem.Tool.sc.next();
                    changeSelfInfo(passWord);
                } else if (command == 5) {
                    exitSystem();
                } else {
                    System.out.println("无效输入，请重新输入!");
                }
            } catch (InputMismatchException e) {
                System.out.println("无效输入，请重新输入!");
                DocumentChargeSystem.Tool.sc.next();
            } catch (IOException e) {
                System.out.println("文件操作失败"+e.getMessage());
            } catch (SQLException e) {
                System.out.println("数据库操作失败"+e.getMessage());
            } catch (ClassNotFoundException e) {
                System.out.println("未找到数据库驱动程序");
            }
        }
    }
}
