package view;

import dao.StudentDao;
import entity.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class MainFrame extends JFrame {
    private JTextField txtStuNo, txtStuName, txtGender, txtBirth, txtPolitics, txtAddress, txtPhone, txtDorm;
    private JTable stuTable;
    private DefaultTableModel tableModel;
    private final StudentDao studentDao = new StudentDao();

    public MainFrame() {
        this.setTitle("学生信息管理系统（JDK17+MySQL8版）");
        this.setSize(900, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);

        // ========= 原有界面组件（完全保留，未改动） =========
        JLabel lblStuNo = new JLabel("学号：");
        lblStuNo.setBounds(30, 30, 60, 25);
        this.add(lblStuNo);
        txtStuNo = new JTextField();
        txtStuNo.setBounds(90, 30, 150, 25);
        this.add(txtStuNo);

        JLabel lblStuName = new JLabel("姓名：");
        lblStuName.setBounds(30, 70, 60, 25);
        this.add(lblStuName);
        txtStuName = new JTextField();
        txtStuName.setBounds(90, 70, 150, 25);
        this.add(txtStuName);

        JLabel lblGender = new JLabel("性别：");
        lblGender.setBounds(30, 110, 60, 25);
        this.add(lblGender);
        txtGender = new JTextField();
        txtGender.setBounds(90, 110, 150, 25);
        this.add(txtGender);

        JLabel lblBirth = new JLabel("生日：");
        lblBirth.setBounds(30, 150, 60, 25);
        this.add(lblBirth);
        txtBirth = new JTextField();
        txtBirth.setBounds(90, 150, 150, 25);
        this.add(txtBirth);

        JLabel lblPolitics = new JLabel("政治面貌：");
        lblPolitics.setBounds(30, 190, 70, 25);
        this.add(lblPolitics);
        txtPolitics = new JTextField();
        txtPolitics.setBounds(100, 190, 140, 25);
        this.add(txtPolitics);

        JLabel lblAddress = new JLabel("住址：");
        lblAddress.setBounds(30, 230, 60, 25);
        this.add(lblAddress);
        txtAddress = new JTextField();
        txtAddress.setBounds(90, 230, 150, 25);
        this.add(txtAddress);

        JLabel lblPhone = new JLabel("电话：");
        lblPhone.setBounds(30, 270, 60, 25);
        this.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(90, 270, 150, 25);
        this.add(txtPhone);

        JLabel lblDorm = new JLabel("宿舍：");
        lblDorm.setBounds(30, 310, 60, 25);
        this.add(lblDorm);
        txtDorm = new JTextField();
        txtDorm.setBounds(90, 310, 150, 25);
        this.add(txtDorm);

        JButton btnAdd = new JButton("添加");
        btnAdd.setBounds(30, 360, 80, 30);
        this.add(btnAdd);

        JButton btnDelete = new JButton("删除");
        btnDelete.setBounds(120, 360, 80, 30);
        this.add(btnDelete);

        JButton btnUpdate = new JButton("修改");
        btnUpdate.setBounds(30, 410, 80, 30);
        this.add(btnUpdate);

        JButton btnQuery = new JButton("查询全部");
        btnQuery.setBounds(120, 410, 80, 30);
        this.add(btnQuery);

        JButton btnClear = new JButton("清空输入");
        btnClear.setBounds(60, 460, 100, 30);
        this.add(btnClear);

        String[] columnNames = {"学号", "姓名", "性别", "生日", "政治面貌", "住址", "电话", "宿舍"};
        tableModel = new DefaultTableModel(columnNames, 0);
        stuTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(stuTable);
        scrollPane.setBounds(280, 30, 580, 500);
        this.add(scrollPane);

        // ========= 新增功能：表格点击自动回填数据（核心优化） =========
        stuTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int rowIndex = stuTable.getSelectedRow();
                if (rowIndex < 0) return;

                // 从表格取值，填充到输入框
                txtStuNo.setText(tableModel.getValueAt(rowIndex, 0).toString());
                txtStuName.setText(tableModel.getValueAt(rowIndex, 1).toString());
                txtGender.setText(tableModel.getValueAt(rowIndex, 2).toString());
                txtBirth.setText(tableModel.getValueAt(rowIndex, 3).toString());
                txtPolitics.setText(tableModel.getValueAt(rowIndex, 4).toString());
                txtAddress.setText(tableModel.getValueAt(rowIndex, 5).toString());
                txtPhone.setText(tableModel.getValueAt(rowIndex, 6).toString());
                txtDorm.setText(tableModel.getValueAt(rowIndex, 7).toString());

                // 回填后锁定学号，禁止修改（学号为唯一标识，严谨性要求）
                txtStuNo.setEditable(false);
            }
        });

        // ========= 按钮事件（全部重构，增加校验、确认、精准提示） =========
        // 添加学生
        btnAdd.addActionListener(e -> {
            String stuNo = txtStuNo.getText().trim();
            String stuName = txtStuName.getText().trim();

            // 基础非空校验
            if (stuNo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "学号不能为空！");
                return;
            }
            if (stuName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "姓名不能为空！");
                return;
            }
            // 判断学号是否已存在
            if (studentDao.findStudentByStuNo(stuNo) != null) {
                JOptionPane.showMessageDialog(this, "该学号已存在，请勿重复添加！");
                return;
            }
            // 封装对象并添加
            Student student = new Student(
                    stuNo, stuName,
                    txtGender.getText().trim(),
                    txtBirth.getText().trim(),
                    txtPolitics.getText().trim(),
                    txtAddress.getText().trim(),
                    txtPhone.getText().trim(),
                    txtDorm.getText().trim()
            );
            int result = studentDao.addStudent(student);
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "添加成功！");
            } else {
                JOptionPane.showMessageDialog(this, "添加失败，请检查数据！");
            }
            refreshTable();
            clearInput();
        });
        // 删除学生（增加二次确认 + 学号校验）
        btnDelete.addActionListener(e -> {
            String stuNo = txtStuNo.getText().trim();
            // 1. 判空
            if (stuNo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请先填写要删除的学号！");
                return;
            }
            // 2. 判断学号是否存在
            Student existStu = studentDao.findStudentByStuNo(stuNo);
            if (existStu == null) {
                JOptionPane.showMessageDialog(this, "该学号不存在，删除无效！");
                return;
            }
            // 3. 二次确认，防止误删
            int select = JOptionPane.showConfirmDialog(this,
                    "确定要删除学号为【" + stuNo + "】的学生吗？",
                    "删除确认",
                    JOptionPane.YES_NO_OPTION);
            if (select != JOptionPane.YES_OPTION) {
                return; // 选择否，取消删除
            }
            // 执行删除
            int result = studentDao.deleteStudent(stuNo);
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "删除成功！");
            } else {
                JOptionPane.showMessageDialog(this, "删除失败！");
            }
            refreshTable();
            clearInput();
        });
        // 修改学生（增加学号校验）
        // 修改学生（终极加固版，按ID更新，杜绝串记录）
        btnUpdate.addActionListener(e -> {
            String stuNo = txtStuNo.getText().trim();
            String stuName = txtStuName.getText().trim();

            // 1. 基础校验
            if (stuNo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "学号不能为空！");
                return;
            }
            if (stuName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "姓名不能为空！");
                return;
            }
            // 2. 先按学号查询学生，拿到主键ID
            Student existStu = studentDao.findStudentByStuNo(stuNo);
            if (existStu == null) {
                JOptionPane.showMessageDialog(this, "该学号不存在，无法修改！");
                return;
            }

            // 3. 封装对象，带上主键ID
            Student student = new Student(
                    stuNo, stuName,
                    txtGender.getText().trim(),
                    txtBirth.getText().trim(),
                    txtPolitics.getText().trim(),
                    txtAddress.getText().trim(),
                    txtPhone.getText().trim(),
                    txtDorm.getText().trim()
            );
            // 把查询到的主键ID设置进去
            student.setId(existStu.getId());

            // 4. 按主键ID更新，绝对不会串记录
            int result = studentDao.updateStudentById(student);
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "修改成功！");
            } else {
                JOptionPane.showMessageDialog(this, "修改失败！");
            }
            refreshTable();
            clearInput();
        });
        // 查询全部
        btnQuery.addActionListener(e -> refreshTable());
        // 清空输入（解除学号锁定）
        btnClear.addActionListener(e -> clearInput());
        // 窗口启动时加载数据
        refreshTable();
    }
    // 刷新表格数据（保证界面与数据库同步）
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Student> list = studentDao.findAllStudents();
        for (Student stu : list) {
            Object[] row = {
                    stu.getStuNo(), stu.getStuName(), stu.getGender(),
                    stu.getBirth(), stu.getPolitics(), stu.getAddress(),
                    stu.getPhone(), stu.getDorm()
            };
            tableModel.addRow(row);
        }
    }
    // 清空所有输入框 + 解除学号锁定
    private void clearInput() {
        txtStuNo.setText("");
        txtStuName.setText("");
        txtGender.setText("");
        txtBirth.setText("");
        txtPolitics.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
        txtDorm.setText("");
        txtStuNo.setEditable(true); // 清空后恢复学号可编辑，用于新增
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}