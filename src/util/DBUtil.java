package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * 适配JDK17 + MySQL8.0的数据库连接工具类
 */
public class DBUtil {
    // 适配MySQL8.0的驱动类路径
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    // 连接地址：必须指定时区，否则JDK17会报错
    private static final String URL = "jdbc:mysql://localhost:3306/studentdb?serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true";
    // 替换为你的MySQL账号和密码
    private static  final String USER = "root";
    private static final String PASSWORD = "123456";

    // 静态代码块：项目启动时加载驱动
    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.err.println("数据库驱动加载失败，请检查驱动包是否正确！");
        }
    }

    /**
     * 获取数据库连接
     * @return Connection 连接对象
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("数据库连接失败，请检查账号密码和MySQL服务是否启动！");
        }
        return conn;
    }

    /**
     * 关闭数据库资源
     * @param conn 连接对象
     * @param pstmt 预编译SQL对象
     * @param rs 结果集对象
     */
    public static void close(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}