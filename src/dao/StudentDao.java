package dao;

import entity.Student;
import util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * 增强版学生数据访问层，新增学号校验方法
 */
public class StudentDao {
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    /**
     * 添加学生信息
     * @param stu 学生对象
     * @return 受影响行数
     */
    public int addStudent(Student stu) {
        conn = DBUtil.getConnection();
        String sql = "INSERT INTO student(stu_no, stu_name, gender, birth, politics, address, phone, dorm) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, stu.getStuNo());
            pstmt.setString(2, stu.getStuName());
            pstmt.setString(3, stu.getGender());
            pstmt.setString(4, stu.getBirth());
            pstmt.setString(5, stu.getPolitics());
            pstmt.setString(6, stu.getAddress());
            pstmt.setString(7, stu.getPhone());
            pstmt.setString(8, stu.getDorm());
            return pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    /**
     * 根据学号删除学生
     * @param stuNo 学号
     * @return 受影响行数
     */
    public int deleteStudent(String stuNo) {
        conn = DBUtil.getConnection();
        String sql = "DELETE FROM student WHERE stu_no = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, stuNo);
            return pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    /**
     * 修改学生信息
     * @param stu 学生对象
     * @return 受影响行数
     */
    public int updateStudent(Student stu) {
        conn = DBUtil.getConnection();
        // 字段顺序和下面的setter顺序严格对应，一个都不能错
        String sql = "UPDATE student SET " +
                "stu_name = ?, " +
                "gender = ?, " +
                "birth = ?, " +
                "politics = ?, " +
                "address = ?, " +
                "phone = ?, " +
                "dorm = ? " +
                "WHERE stu_no = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            // 严格按SQL字段顺序设置参数，100%对应
            pstmt.setString(1, stu.getStuName());
            pstmt.setString(2, stu.getGender());
            pstmt.setString(3, stu.getBirth());
            pstmt.setString(4, stu.getPolitics());
            pstmt.setString(5, stu.getAddress());
            pstmt.setString(6, stu.getPhone());
            pstmt.setString(7, stu.getDorm());
            // WHERE条件的学号放在最后
            pstmt.setString(8, stu.getStuNo());
            return pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    /**
     * 终极加固版：按主键ID更新（绝对不会串记录）
     * @param stu 学生对象
     * @return 受影响行数
     */
    public int updateStudentById(Student stu) {
        conn = DBUtil.getConnection();
        String sql = "UPDATE student SET " +
                "stu_no = ?, " +
                "stu_name = ?, " +
                "gender = ?, " +
                "birth = ?, " +
                "politics = ?, " +
                "address = ?, " +
                "phone = ?, " +
                "dorm = ? " +
                "WHERE id = ?";
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, stu.getStuNo());
            pstmt.setString(2, stu.getStuName());
            pstmt.setString(3, stu.getGender());
            pstmt.setString(4, stu.getBirth());
            pstmt.setString(5, stu.getPolitics());
            pstmt.setString(6, stu.getAddress());
            pstmt.setString(7, stu.getPhone());
            pstmt.setString(8, stu.getDorm());
            pstmt.setInt(9, stu.getId());
            return pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    /**
     * 查询所有学生
     * @return 学生集合
     */
    public List<Student> findAllStudents() {
        List<Student> studentList = new ArrayList<>();
        conn = DBUtil.getConnection();
        String sql = "SELECT * FROM student";
        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Student stu = new Student();
                stu.setId(rs.getInt("id"));
                stu.setStuNo(rs.getString("stu_no"));
                stu.setStuName(rs.getString("stu_name"));
                stu.setGender(rs.getString("gender"));
                stu.setBirth(rs.getString("birth"));
                stu.setPolitics(rs.getString("politics"));
                stu.setAddress(rs.getString("address"));
                stu.setPhone(rs.getString("phone"));
                stu.setDorm(rs.getString("dorm"));
                studentList.add(stu);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return studentList;
    }

    // ========= 新增核心方法：根据学号查询单个学生（用于校验学号是否存在） =========
    public Student findStudentByStuNo(String stuNo) {
        conn = DBUtil.getConnection();
        String sql = "SELECT * FROM student WHERE stu_no = ?";
        Student stu = null;
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, stuNo);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                stu = new Student();
                stu.setId(rs.getInt("id"));
                stu.setStuNo(rs.getString("stu_no"));
                stu.setStuName(rs.getString("stu_name"));
                stu.setGender(rs.getString("gender"));
                stu.setBirth(rs.getString("birth"));
                stu.setPolitics(rs.getString("politics"));
                stu.setAddress(rs.getString("address"));
                stu.setPhone(rs.getString("phone"));
                stu.setDorm(rs.getString("dorm"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
         return stu;
     }
 }