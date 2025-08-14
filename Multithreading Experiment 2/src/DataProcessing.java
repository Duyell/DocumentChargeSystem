import java.util.*;
import  java.sql.*;

/**
 * @author 53473
 */
public class DataProcessing {
    private static boolean connectToDB = false ;
    static final double EXCEPTION_CONNECT_PROBABILITY=0.1;
    static final double EXCEPTION_SQL_PROBABILITY=0.9;
    static Hashtable<String, AbstractUser> users;

    public static String ADMIN = "administrator";
    public static String BRO = "browser";
    public static String OPER = "operator";

    static  {
        users = new Hashtable<>();
        users.put("jack", new Operator("jack","123","operator"));
        users.put("rose", new Browser("rose","123","browser"));
        users.put("kate", new Administrator("kate","123","administrator"));
        init();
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

        private  String role;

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
        // update database connection status
        double ranValue = Math.random();
        if  (ranValue > EXCEPTION_CONNECT_PROBABILITY) {
            connectToDB = true ;
        }else  {
            connectToDB = false ;
        }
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
     * TODO 查询用户信息，根据用户名查询用户信息
     * @param name 用户名
     * @return AbstractUser 用户信息
     * @throws SQLException 数据库异常
      */
    public static AbstractUser searchUser(String name) throws SQLException {
        if  (!connectToDB) {
            init();
            throw new SQLException("Not Connected to Database");
        }
        double ranValue = Math.random();
        if  (ranValue > EXCEPTION_SQL_PROBABILITY) {
            ranValue = Math.random();
            throw new SQLException("Error in executing Query");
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
    public  static  AbstractUser searchUser(String name, String password) throws SQLException {
        if  (!connectToDB) {
            init();
            throw new SQLException("Not Connected to Database");
        }
        double ranValue = Math.random();
        if  (ranValue > EXCEPTION_SQL_PROBABILITY) {
            throw new SQLException("Error in executing Query");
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
            init();
            throw new SQLException("Not Connected to Database");
        }
        double ranValue = Math.random();
        if  (ranValue > EXCEPTION_SQL_PROBABILITY) {
            throw new SQLException("Error in executing Query");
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
     * @return boolean
     */
    public static boolean updateUser(String name, String password, String role) throws  SQLException{
        AbstractUser user;
        if  (!connectToDB) {
            init();
            throw new SQLException("Not Connected to Database");
        }
        double ranValue = Math.random();
        if  (ranValue > EXCEPTION_SQL_PROBABILITY) {
            ranValue = Math.random();
            throw new SQLException("Error in executing Update");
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
                return true ;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid role");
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
     */
    public static boolean insertUser(String name, String password, String role) throws SQLException{
        AbstractUser user;
        if  (!connectToDB) {
            init();
            throw new SQLException("Not Connected to Database");
        }
        double  ranValue=Math.random();
        if  (ranValue>EXCEPTION_SQL_PROBABILITY) {
            throw new SQLException("Error in executing Insert");
        }
        if  (users.containsKey(name)) {
            return  false ;
        }else {
            switch (ROLE_ENUM.valueOf(role.toLowerCase())) {
                case  administrator:
                    user = new  Administrator(name,password, role);
                    break ;
                case  operator:
                    user = new  Operator(name,password, role);
                    break ;
                default :
                    user = new  Browser(name,password, role);
            }
            users.put(name, user);
            return  true ;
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
            init();
            throw  new  SQLException("Not Connected to Database");
        }
        double  ranValue = Math.random();
        if  (ranValue > EXCEPTION_SQL_PROBABILITY) {
            throw new SQLException("Error in executing Delete");
        }
        if  (users.containsKey(name)){
            users.remove(name);
            return  true ;
        }else  {
            return  false ;
        }
    }

    /**
     * TODO 关闭数据库连接
     */
    public  static  void  disconnectFromDataBase() {
        if  (connectToDB){
            // close Statement and Connection
            try {
                if  (Math.random()>EXCEPTION_SQL_PROBABILITY) {
                    throw  new  SQLException( "Error in disconnecting DB" );
                }
            }catch  (SQLException sqlException){
                sqlException.printStackTrace();
            }finally {
                connectToDB = false ;
            }
        }
    }



}
