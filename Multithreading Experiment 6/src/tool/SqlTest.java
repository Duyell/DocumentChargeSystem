package tool;

import java.sql.*;

/**
 * @author 53473
 */
public class SqlTest {
    public static void main(String[] args) {
// TODO Auto-generated method stub
        Connection connection;
        Statement statement;
        Statement statementDoc;
        ResultSet resultSet;
// String driverName="com.mysql.jdbc.Driver"; // 加载数据库驱动类，MySQL5.X
// String url="jdbc:mysql://localhost:3306/document"; // 声明数据库的URL
        // 加载数据库驱动类,MySQL8.X
        //String driverName="com.cj.jdbc.Driver";
        String driverName="com.mysql.jdbc.Driver";
        // 声明数据库的URL
        //String url="jdbc:mysql://localhost:3306/document?useUnicode=true&characterEncoding=utf8&serverTimezone=GMT";
        String url="jdbc:mysql://yellow:3306/document?useUnicode=true&characterEncoding=utf8&serverTimezone=GMT";
        // 数据库用户
        String user="root";
        String password="123456";
        try {
            Class.forName(driverName);
            // 建立数据库连接
            connection = DriverManager.getConnection(url, user, password);
            statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY );
            statementDoc = connection.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY );
            String sqlUser ="select * from user_info";
            String sqlDoc ="select * from doc_info";
            resultSet = statement.executeQuery(sqlUser);
            ResultSet resultSetDoc = statementDoc.executeQuery(sqlDoc);
            while  (resultSet.next()){
                String username=resultSet.getString("username");
                String pwd=resultSet.getString("password");
                String role=resultSet.getString("role");
                System.out.println(username+","+pwd+","+role);
            }
            while  (resultSetDoc.next()){
                String docId=resultSetDoc.getString("Id");
                String creator=resultSetDoc.getString("creator");
                String timestamp=resultSetDoc.getString("timestamp");
                String description=resultSetDoc.getString("description");
                String filename=resultSetDoc.getString("filename");
                System.out.println(docId+","+creator+","+timestamp+","+description+","+filename);
            }
            resultSet.close();
            resultSetDoc.close();
            statement.close();
            statementDoc.close();
            connection.close();
        }catch (ClassNotFoundException e ){
            System.out.println("JDBC驱动加载失败：" + e.getMessage());
        }catch (SQLException e){
            System.out.println("数据库连接失败：" + e.getMessage());
        }
    }
}

