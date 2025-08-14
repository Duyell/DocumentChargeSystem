package tool;

import user.*;

import java.util.*;
import java.sql.*;

/**
 * @author 53473
 */
public class DataProcessing {

    public static String ADMIN = "administrator";
    public static String BRO = "browser";
    public static String OPERA = "operator";
    private static Connection connection;
    private static Statement statement;
    private static PreparedStatement preparedStatement;
    private static ResultSet resultSet;
    private static boolean connectedToDataBase = false ;
    private static final String DRIVER_NAME ="com.mysql.jdbc.Driver";
    private static final String URL ="jdbc:mysql://yellow:3306/document?useUnicode=true&characterEncoding=utf8&serverTimezone=GMT";
    private static final String USER ="root";
    private static final String PASSWORD ="123456";
    static  {
        try {
            init();
        } catch (SQLException e) {
            System.out.println("Error connecting to database!");
        } catch (ClassNotFoundException e) {
            System.out.println("Error loading database driver!");
        }

    }

    enum ROLE_ENUM {
        /**
         * administrator
         */
        administrator("administrator"),
        /**
         * operator
         */
        operator("operator"),
        /**
         * browser
         */
        browser("browser");

        private final String role;

        ROLE_ENUM(String role) {
            this.role = role;
        }

        public String getRole() {
            return  role;
        }
    }

    /**
     * TODO 初始化，连接数据库
     */
    public static void init() throws SQLException, ClassNotFoundException {
        connectToDataBase();
    }






    public static void connectToDataBase() throws SQLException, ClassNotFoundException {
        Class.forName(DRIVER_NAME);
        connection = DriverManager.getConnection(URL, USER, PASSWORD);
        connectedToDataBase = true ;
    }

    /**
     * TODO 关闭数据库连接
     */
    public static void disconnectFromDataBase() {
        if  (connectedToDataBase){
            try {
                resultSet.close();
                preparedStatement.close();
                statement.close();
                connection.close();
            } catch (SQLException e) {
                System.out.println("数据库关闭失败！");
            } finally {
                connectedToDataBase = false ;
            }
        }
    }

    public static Document searchDocumentById(String id) throws SQLException, ClassNotFoundException {
        Document doc = null;
        init();
        if  (!connectedToDataBase) {
            throw new SQLException("数据库连接失败！");
        }
        statement = connection.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);
        String sql = "SELECT * FROM doc_info WHERE Id = '" + id + "'";
        resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            String creator = resultSet.getString("creator");
            Timestamp timestamp = resultSet.getTimestamp("timestamp");
            String filename = resultSet.getString("filename");
            String description = resultSet.getString("description");
            doc = new Document(id, creator, timestamp, description, filename);
        }
        resultSet.close();
        statement.close();
        return doc;
    }

    public static AbstractUser searchUserFromDataBase(String name,String password) throws SQLException, ClassNotFoundException {
        AbstractUser user = null;
        init();
        if  (!connectedToDataBase) {
            throw new SQLException("数据库连接失败！");
        }
        statement = connection.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);
        String sql = "SELECT * FROM user_info WHERE username = '" + name + "'" + " AND password = '" + password + "'";
        resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            String role = resultSet.getString("role");
            user = switch (ROLE_ENUM.valueOf(role.toLowerCase())) {
                case administrator -> new Administrator(name, password, role);
                case operator -> new Operator(name, password, role);
                default -> new Browser(name, password, role);
            };
        }

        resultSet.close();
        statement.close();
        return user;
    }

    public static AbstractUser searchUserFromDataBase(String name) throws SQLException, ClassNotFoundException {
        AbstractUser user = null;
        init();
        if  (!connectedToDataBase) {
            throw new SQLException("数据库连接失败！");
        }
        statement = connection.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);
        String sql = "SELECT * FROM user_info WHERE username = '" + name + "'" ;
        resultSet = statement.executeQuery(sql);
        if (resultSet.next()) {
            String password = resultSet.getString("password");
            String role = resultSet.getString("role");
            user = switch (ROLE_ENUM.valueOf(role.toLowerCase())) {
                case administrator -> new Administrator(name, password, role);
                case operator -> new Operator(name, password, role);
                default -> new Browser(name, password, role);
            };
        }

        resultSet.close();
        statement.close();
        return user;
    }

    public static boolean loginFromDataBase(String name, String password) throws SQLException, ClassNotFoundException {
        AbstractUser user = searchUserFromDataBase(name, password);
        return user != null;
    }

    public static void listDocFromDataBase() throws SQLException, ClassNotFoundException {
        init();

        if (!connectedToDataBase) {
            throw new SQLException("Not Connected to Database");
        } else{
            try {
                statement = connection.createStatement(
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_READ_ONLY );
                String sqlDoc ="select * from doc_info";
                ResultSet resultSetDoc = statement.executeQuery(sqlDoc);
                while  (resultSetDoc.next()){
                    String docId=resultSetDoc.getString("Id");
                    String creator=resultSetDoc.getString("creator");
                    Timestamp timestamp=resultSetDoc.getTimestamp("timestamp");
                    String description=resultSetDoc.getString("description");
                    String filename=resultSetDoc.getString("filename");
                    Document doc=new Document(docId,creator,timestamp,description,filename);
                    System.out.println(doc);
                }
                resultSet.close();
                statement.close();
                connection.close();
            } catch (SQLException e){
                System.out.println("数据库连接失败：" + e.getMessage());
            }
        }
    }

    public static boolean insertUserInfo(AbstractUser user) throws ClassNotFoundException, SQLException {
        Class.forName(DRIVER_NAME);
        // 建立数据库连接
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            // 构造插入数据的SQL语句，这里向user_info表插入数据

            String sql = "INSERT INTO user_info (username, password, role) VALUES (?,?,?)";
            preparedStatement = connection.prepareStatement(sql);
            // 遍历Hashtable中的每个AbstractUser对象，并将其数据插入数据库
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getPassWord());
            preparedStatement.setString(3, user.getRole());
            // 执行插入语句，每次插入一条用户数据
            preparedStatement.executeUpdate();

            System.out.println("数据插入成功");
            return true;
        } catch (SQLException e) {
            System.out.println("数据插入失败：" + e.getMessage());
            return false;
        } finally {
            try {
                if (preparedStatement!= null) {
                    preparedStatement.close();
                }
                if (connection!= null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.out.println("关闭资源时出错：" + e.getMessage());
            }
        }
    }

    public static boolean deleteUserByUsername(String username) throws ClassNotFoundException {
        Class.forName(DRIVER_NAME);
        // 建立数据库连接
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            // 构造删除数据的SQL语句，根据用户名从user_info表删除对应数据
            String sql = "DELETE FROM user_info WHERE username =?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            // 执行删除语句
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("用户 " + username + " 删除成功");
                return true;
            } else {
                System.out.println("未找到用户名是 " + username + " 的用户，删除操作未执行");
                return false;
            }
        } catch (SQLException e) {
            System.out.println("删除用户失败：" + e.getMessage());
            return false;
        } finally {
            try {
                if (preparedStatement!= null) {
                    preparedStatement.close();
                }
                if (connection!= null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.out.println("关闭资源时出错：" + e.getMessage());
            }
        }
    }

    public static void insertFileToDatabase(Document doc) throws ClassNotFoundException {
        Class.forName(DRIVER_NAME);
        // 建立数据库连接
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            // 构造插入数据的SQL语句，这里向user_info表插入数据

            String sql = "INSERT INTO doc_info (Id,creator,timestamp,description,filename) VALUES (?,?,?,?,?)";
            preparedStatement = connection.prepareStatement(sql);
            // 遍历Hashtable中的每个AbstractUser对象，并将其数据插入数据库
            preparedStatement.setString(1, doc.getId());
            preparedStatement.setString(2, doc.getCreator());
            preparedStatement.setTimestamp(3, doc.getTimestamp());
            preparedStatement.setString(4, doc.getDescription());
            preparedStatement.setString(5, doc.getFileName());
            // 执行插入语句，每次插入一条用户数据
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("数据插入失败：" + e.getMessage());
        } finally {
            try {
                if (preparedStatement!= null) {
                    preparedStatement.close();
                }
                if (connection!= null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.out.println("关闭资源时出错：" + e.getMessage());
            }
        }
    }

    public static void listUser() {
        try {
            Class.forName(DRIVER_NAME);
            // 建立数据库连接
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            String sqlUser ="select * from user_info";
            ResultSet resultSet = statement.executeQuery(sqlUser);
            while  (resultSet.next()){
                String username= resultSet.getString("username");
                String pwd= resultSet.getString("password");
                String role= resultSet.getString("role");
                switch (DataProcessing.ROLE_ENUM.valueOf(role.toLowerCase())) {
                    case administrator -> System.out.println(new Administrator(username, pwd, role));
                    case operator -> System.out.println(new Operator(username, pwd, role));
                    default -> System.out.println(new Browser(username, pwd, role));
                }
            }
            resultSet.close();
            statement.close();
            connection.close();
        }catch (ClassNotFoundException e ){
            System.out.println("JDBC驱动加载失败：" + e.getMessage());
        }catch (SQLException e){
            System.out.println("数据库连接失败：" + e.getMessage());
        }
    }
    public static List<String[]> listUserFrame() {
        List<String[]> userList = new ArrayList<>();
        try {
            Class.forName(DRIVER_NAME);
            // 建立数据库连接
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            String sqlUser = "select * from user_info";
            ResultSet resultSet = statement.executeQuery(sqlUser);
            while (resultSet.next()) {
                String username = resultSet.getString("username");
                String pwd = resultSet.getString("password");
                String role = resultSet.getString("role");
                String[] userData = {username, pwd, role};
                userList.add(userData);
            }
            resultSet.close();
            statement.close();
            connection.close();
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC驱动加载失败：" + e.getMessage());
        } catch (SQLException e) {
            System.out.println("数据库连接失败：" + e.getMessage());
        }
        return userList;
    }

    public static List<String[]> listDocFrame() {
        List<String[]> userList = new ArrayList<>();
        try {
            Class.forName(DRIVER_NAME);
            // 建立数据库连接
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            String sqlUser = "select * from doc_info";
            ResultSet resultSet = statement.executeQuery(sqlUser);
            while (resultSet.next()) {

                String id = resultSet.getString("Id");
                String creator = resultSet.getString("creator");
                Timestamp timestamp = resultSet.getTimestamp("timestamp");
                String description = resultSet.getString("description");
                String filename = resultSet.getString("filename");
                String[] userData = {id, creator, timestamp.toString(), description, filename};
                userList.add(userData);
            }
            resultSet.close();
            statement.close();
            connection.close();
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC驱动加载失败：" + e.getMessage());
        } catch (SQLException e) {
            System.out.println("数据库连接失败：" + e.getMessage());
        }
        return userList;
    }

    public static boolean updateUserFromDatabase(String username, String password, String role) throws ClassNotFoundException {
        Class.forName(DRIVER_NAME);
        // 建立数据库连接
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            // 构造删除数据的SQL语句，根据用户名从user_info表删除对应数据
            String sql = "UPDATE user_info SET password =?, role =? WHERE username =?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, password);
            preparedStatement.setString(2, role);
            preparedStatement.setString(3, username);
            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("删除用户失败：" + e.getMessage());
        } finally {
            try {
                if (preparedStatement!= null) {
                    preparedStatement.close();
                }
                if (connection!= null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.out.println("关闭资源时出错：" + e.getMessage());
            }
        }
        return false;
    }
}
