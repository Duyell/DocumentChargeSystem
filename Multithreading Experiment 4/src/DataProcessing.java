import java.io.*;
import java.text.*;
import java.util.*;
import java.sql.*;
import java.util.Date;

/**
 * @author 53473
 */
public class DataProcessing {
    private static boolean connectToDB = false ;
    static final double EXCEPTION_CONNECT_PROBABILITY=0.1;
    static final double EXCEPTION_SQL_PROBABILITY=0.9;
    static Hashtable<String, AbstractUser> users;
    static Hashtable<String, Document> docs;
    public static String ADMIN = "administrator";
    public static String BRO = "browser";
    public static String OPER = "operator";

    static  {
        users = new Hashtable<String, AbstractUser>();
        docs = new Hashtable<String, Document>();

        try(BufferedReader reader = new BufferedReader(new FileReader("D:\\OOPMutilation\\user\\users.txt"))){
                    String line;
                    while((line = reader.readLine()) != null){
                        AbstractUser user = parseUser(line);
                        if (user != null) {
                            users.put(user.getName(), user);
                        }
                    }
        } catch (IOException e) {
            System.out.println("Error reading user file!");
        }

        try(BufferedReader reader = new BufferedReader(new FileReader("D:\\OOPMutilation\\docs\\doc.txt"))){
            String line;
            Document doc = null;
            while((line = reader.readLine()) != null){
                if (line.startsWith("id:")){
                        if (doc != null) {
                            docs.put(doc.getId(), doc);
                        }
                        String[] fields = line.split(" \\s+");
                        String id = null;
                        String creator = null;
                        Timestamp timestamp = null;
                        String time = null;
                        String filename = null;
                        String description = null;
                        for(String field : fields){
                            String[] keyValue = field.split(":");
                            switch (keyValue[0]) {
                                case "id":
                                    id = keyValue[1];
                                    break;
                                case "creator":
                                    creator = keyValue[1];
                                    break;
                                case "time":
                                    time = keyValue[1];
                                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
                                    Date date = sdf.parse(time);
                                    timestamp = new Timestamp(date.getTime());
                                    break;
                                case "filename":
                                    filename = keyValue[1];
                                    break;
                                default:
                            }
                        }
                        doc = new Document(id, creator, timestamp, "", filename);
                }else if (line.startsWith("description:")){
                    if (doc != null) {
                        doc.setDescription(line.substring("description:".length()).trim());
                    }
                }
            }
            if (doc != null) {
                docs.put(doc.getId(), doc);
            }
        } catch (IOException e) {
            System.out.println("Error reading user file!");
        } catch (ParseException e) {
            System.out.println("Error parsing date!");
        }
        init();

    }

    private static AbstractUser parseUser(String line) {
        String[] fields = line.split(" \\s+");

            String userName = null;
            String password = null;
            String role = null;

            for(String field : fields){
                String[] keyValue = field.split("=");
                switch (keyValue[0]) {
                    case "name":
                        userName = keyValue[1];
                        break;
                    case "passWord":
                        password = keyValue[1];
                        break;
                    case "role":
                        role = keyValue[1];
                        break;
                    default:
                        break;
                }
                if (userName != null && password != null && role != null) {
                    return switch (ROLE_ENUM.valueOf(role.toLowerCase())) {
                        case administrator -> new Administrator(userName, password, role);
                        case operator -> new Operator(userName, password, role);
                        default -> new Browser(userName, password, role);
                    };
                }
            }

        return null;
    }

    static enum ROLE_ENUM {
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

        public  String getRole() {
            return  role;
        }
    }

    /**
     * TODO 初始化，连接数据库
     */
    public static void init(){
        connectToDB = true ;
    }

    /**
     * TODO 新增文档
     * @param doc 文档对象
     * @return boolean 成功返回true，失败返回false
     * @throws SQLException 数据库异常
     */
    public static boolean insertDoc(Document doc) throws SQLException {
        if(!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        if(docs.containsKey(doc.getId())) {
            return false;
        }
        docs.put(doc.getId(), doc);
        return true;
    }

    /**
     * TODO 查询文档，根据文档ID查询文档
     * @param id 文档ID
     * @return Doc 返回文档对象
     * @throws SQLException 数据库异常
     */

    public static Document searchDoc(String id) throws SQLException {
        if(!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        if(docs.containsKey(id)) {
            Document temp = docs.get(id);
            return temp;
        }
        return null;
    }

    /**
     * TODO 登陆，验证用户名和密码是否正确
     * @param name 用户名
     * @param password 密码
     * @return 正确返回true，错误返回false
     */
    public static boolean login(String name, String password) throws SQLException {
        AbstractUser user = searchUser(name, password);
        if  (user != null) {
            return  true ;
        }else {
            return  false ;
        }
    }

    /**
     * TODO 列出所有档案信息
     * @return Enumeration<Doc> 文档列表
     * @throws SQLException 数据库异常
     */
    public static Enumeration<Document> listDoc() throws SQLException {
        if (!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        Enumeration<Document> e = docs.elements();
        return e;
    }
    /**
     * TODO 查询用户信息，根据用户名查询用户信息，返回null时表明未找到符合条件的用户
     * @param name 用户名
     * @return AbstractUser 用户信息
     * @throws SQLException 数据库异常
      */
    public static AbstractUser searchUser(String name) throws SQLException {
        if  (!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        if  (users.containsKey(name)) {
            return users.get(name);
        }
        return  null;
    }

    /**
     * TODO 按用户名、密码搜索用户，返回null时表明未找到符合条件的用户
     *
     * @param name 用户名
     * @param password 密码
     * @return AbstractUser
     */
    public static AbstractUser searchUser(String name, String password) throws SQLException {
        if  (!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        if  (users.containsKey(name)) {
            AbstractUser temp =users.get(name);
            if  ((temp.getPassWord()).equals(password)) {
                return temp;
            }
        }
        return null;
    }

    /**
     * TODO 取出所有的用户
     *
     * @return Enumeration<AbstractUser>
     */
    public  static  Enumeration<AbstractUser> listUser() throws  SQLException{
        if  (!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        Enumeration<AbstractUser> e = users.elements();
        return e;
    }


    /**
     * TODO 修改用户信息
     *
     * @param name 用户名
     * @param password 密码
     * @param role 角色
     * @throws SQLException 数据库异常
     * @return boolean true成功，false失败
     */
    public static boolean updateUser(String name, String password, String role) throws  SQLException{
        AbstractUser user;
        if  (!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        if  (users.containsKey(name)) {
            try {
                switch (ROLE_ENUM.valueOf(role.toLowerCase())) {
                    case administrator:
                        user = new Administrator(name,password, role);
                        break ;
                    case operator:
                        user = new Operator(name,password, role);
                        break ;
                    default :
                        user = new Browser(name,password, role);
                }
                users.put(name, user);
                Administrator.updateSelfInfo(users);
                return true ;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid role");
            } catch (IOException e) {
                System.out.println("Error updating user info");
            }
        }else  {
            return false ;
        }
        return false ;
    }

    /**
     * TODO 插入新用户
     *
     * @param name 用户名
     * @param password 密码
     * @param role 角色
     * @return boolean
     * @throws SQLException 数据库异常
     */
    public static boolean insertUser(String name, String password, String role) throws SQLException{
        AbstractUser user;
        if  (!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        if  (users.containsKey(name)) {
            return false ;
        }else {
            user = switch (ROLE_ENUM.valueOf(role.toLowerCase())) {
                case administrator -> new Administrator(name, password, role);
                case operator -> new Operator(name, password, role);
                default -> new Browser(name, password, role);
            };
            users.put(name, user);
            return true ;
        }
    }

    /**
     * TODO 删除指定用户
     *
     * @param name 用户名
     * @return boolean
     */
    public  static  boolean  deleteUser(String name) throws SQLException{
        if  (!connectToDB) {
            throw new SQLException("Not Connected to Database");
        }
        if  (users.containsKey(name)){
            users.remove(name);
            return true ;
        }else  {
            return false ;
        }
    }

    /**
     * TODO 关闭数据库连接
     */
    public  static  void  disconnectFromDataBase() {
        if  (connectToDB){
            try {
            } finally {
                connectToDB = false ;
            }
        }
    }



}
