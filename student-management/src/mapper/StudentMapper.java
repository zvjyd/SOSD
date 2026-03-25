package mapper;

import entity.Student;
import java.util.List;

/**
 * 数据访问层接口：定义学生数据的CRUD操作规范
 * 职责：仅声明数据操作方法，不涉及业务逻辑和实现
 */
public interface StudentMapper {

    /**
     * 新增学生
     * @param student 学生对象
     * @return 成功返true，失败返false
     */
    boolean add(Student student);

    //TODO 请在此处补全操作HashMap所需的方法
    /**
     * 根据学号查询学生
     * @param studentId 学号（唯一）
     * @return 学生对象，不存在返回null
     */
    Student getStudentByStudentId(String studentId);

    /**
     * 根据班级名称查询学生列表
     * @param className 班级名称
     * @return 该班级的所有学生列表，可能为空
     */
    List<Student> getStudentsByClassName(String className);

    /**
     * 查询所有学生
     * @return 所有学生列表，可能为空
     */
    List<Student> getAllStudents();

    /**
     * 修改学生信息
     * @param student 包含完整更新后信息的学生对象（学号必须已存在）
     */
    void updateStudent(Student student);

    /**
     * 根据学号删除学生
     * @param studentId 学号
     */
    void deleteStudent(String studentId);
}