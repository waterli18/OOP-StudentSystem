package entity;

/**
 * 学生实体类，与数据库student表字段一一对应
 */
public class Student {
    private Integer id;        // 主键ID
    private String stuNo;      // 学号（唯一）
    private String stuName;    // 姓名
    private String gender;     // 性别
    private String birth;      // 出生日期
    private String politics;   // 政治面貌
    private String address;    // 家庭住址
    private String phone;      // 联系电话
    private String dorm;       // 宿舍号

    // 无参构造（创建对象必备）
    public Student() {}

    // 全参构造（快速赋值）
    public Student(String stuNo, String stuName, String gender, String birth,
                   String politics, String address, String phone, String dorm) {
        this.stuNo = stuNo;
        this.stuName = stuName;
        this.gender = gender;
        this.birth = birth;
        this.politics = politics;
        this.address = address;
        this.phone = phone;
        this.dorm = dorm;
    }

    // Getter和Setter方法
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getStuNo() { return stuNo; }
    public void setStuNo(String stuNo) { this.stuNo = stuNo; }
    public String getStuName() { return stuName; }
    public void setStuName(String stuName) { this.stuName = stuName; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getBirth() { return birth; }
    public void setBirth(String birth) { this.birth = birth; }
    public String getPolitics() { return politics; }
    public void setPolitics(String politics) { this.politics = politics; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDorm() { return dorm; }
    public void setDorm(String dorm) { this.dorm = dorm; }
}