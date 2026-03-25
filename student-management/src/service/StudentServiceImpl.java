package service;
import entity.Student;
import mapper.StudentMapper;
import java.util.List;

/**
 * 业务逻辑层实现类：实现具体业务逻辑，依赖Mapper层进行数据操作
 * 职责：处理数据校验、业务规则，调用Mapper层方法完成数据操作
 */
public class StudentServiceImpl implements StudentService {
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @Override
    public String addStudent(Student student) {
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            return "新增失败：学号不能为空！";
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            return "新增失败：姓名不能为空！";
        }
        if (!"男".equals(student.getGender()) && !"女".equals(student.getGender())) {
            return "新增失败：性别必须为'男'或'女'！";
        }
        if (student.getAge() < 18 || student.getAge() > 25) {
            return "新增失败：年龄必须在18-25岁之间！";
        }
        boolean isSuccess = studentMapper.add(student);
        if (isSuccess)
        {
            return "新增成功！";
        }
        else
        {
            return "新增失败：学号已存在！";
        }
    }

    @Override
    public String getStudentByStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return "查询失败：学号不能为空！";
        }
        Student student = studentMapper.getStudentByStudentId(studentId);
        if (student == null) {
            return "未找到学号为 " + studentId + " 的学生！";
        }
        return formatStudent(student);
    }

    @Override
    public String getStudentsByClassName(String className) {
        if (className == null || className.trim().isEmpty()) {
            return "查询失败：班级名称不能为空！";
        }
        List<Student> students = studentMapper.getStudentsByClassName(className);
        if (students.isEmpty()) {
            return "班级 " + className + " 暂无学生！";
        }
        return formatStudentList(students);
    }

    @Override
    public String getAllStudents() {
        List<Student> students = studentMapper.getAllStudents();
        if (students.isEmpty()) {
            return "暂无学生数据！";
        }
        return formatStudentList(students);
    }

    @Override
    public String updateStudent(Student student) {
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            return "修改失败：学号不能为空！";
        }
        Student existing = studentMapper.getStudentByStudentId(student.getStudentId());
        if (existing == null) {
            return "修改失败：学号为 " + student.getStudentId() + " 的学生不存在！";
        }
        if (student.getName() != null && !student.getName().trim().isEmpty()) {
            existing.setName(student.getName());
        }
        if (student.getGender() != null && !student.getGender().trim().isEmpty()) {
            String gender = student.getGender();
            if (!"男".equals(gender) && !"女".equals(gender)) {
                return "修改失败：性别只能为'男'或'女'！";
            }
            existing.setGender(gender);
        }
        if (student.getAge() != 0) {
            int age = student.getAge();
            if (age < 18 || age > 25) {
                return "修改失败：年龄必须在18-25岁之间！";
            }
            existing.setAge(age);
        }
        if (student.getClassName() != null) {
            existing.setClassName(student.getClassName());
        }
        if (student.getMajor() != null) {
            existing.setMajor(student.getMajor());
        }
        studentMapper.updateStudent(existing);
        return "修改成功！";
    }

    @Override
    public String deleteStudent(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return "删除失败：学号不能为空！";
        }
        Student existing = studentMapper.getStudentByStudentId(studentId);
        if (existing == null) {
            return "删除失败：学号为 " + studentId + " 的学生不存在！";
        }
        studentMapper.deleteStudent(studentId);
        return "删除成功！";
    }

    /**
     * 格式化单个学生信息（用于展示）
     */
    private String formatStudent(Student student) {
        return String.format("学号：%s，姓名：%s，性别：%s，年龄：%d，班级：%s，专业：%s",
                student.getStudentId(),
                student.getName(),
                student.getGender(),
                student.getAge(),
                student.getClassName(),
                student.getMajor());
    }

    /**
     * 格式化学生列表信息（用于展示）
     */
    private String formatStudentList(List<Student> students) {
        StringBuilder sb = new StringBuilder("共找到 " + students.size() + " 名学生：\n");
        for (Student s : students) {
            sb.append(formatStudent(s)).append("\n");
        }
        return sb.toString();
    }
}