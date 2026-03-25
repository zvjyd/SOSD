package mapper;

import entity.Student;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据访问层实现类：用HashMap模拟数据库，实现StudentMapper接口的方法
 * 职责：仅处理数据存储和读取，不做任何业务校验（校验交给Service层）
 */
public class StudentMapperImpl implements StudentMapper {
    private final Map<String, Student> studentMap = new HashMap<>();

    @Override
    public boolean add(Student student) {
        String studentId = student.getStudentId();
        if (studentMap.containsKey(studentId)) {
            return false;
        }
        studentMap.put(studentId, student);
        return true;
    }
    //TODO 请在此处补全操作HashMap数据库所需的方法的实现
    /**
     * 根据学号查询学生
     * 直接利用Map的get方法，若学号不存在则返回null
     */
    @Override
    public Student getStudentByStudentId(String studentId) {
        return studentMap.get(studentId);
    }

    /**
     * 根据班级名称查询学生列表
     * 遍历所有学生，将班级名称匹配的学生加入结果列表
     * 注意：假定传入的className不为null（由Service层保证）
     */
    @Override
    public List<Student> getStudentsByClassName(String className) {
        List<Student> result = new ArrayList<>();
        Object[] studentsArray = studentMap.values().toArray();
        for (int i = 0; i < studentsArray.length; i++) {
            Student student = (Student) studentsArray[i];
            String studentClassName = student.getClassName();
            if (studentClassName != null && studentClassName.equals(className)) {
                result.add(student);
            }
        }
        return result;
    }

    /**
     * 查询所有学生
     * 返回所有学生列表的副本，防止外部直接修改内部Map
     */
    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(studentMap.values());
    }

    /**
     * 修改学生信息
     * 直接使用put方法，因为键相同会覆盖原记录，达到修改效果
     * 前提：调用前应确保学生存在，且数据已校验
     */
    @Override
    public void updateStudent(Student student) {
        studentMap.put(student.getStudentId(), student);
    }

    /**
     * 根据学号删除学生
     * 直接调用Map的remove方法，若学号不存在则无影响
     * 注意：Service层会先进行存在性校验，避免误删
     */
    @Override
    public void deleteStudent(String studentId) {
        studentMap.remove(studentId);
    }
}