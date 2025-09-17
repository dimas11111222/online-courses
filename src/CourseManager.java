import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CourseManager {
    private List<Course> courses;
    private List<Student> students;

    public CourseManager() {
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    // Поиск студентов по курсу
    public List<Student> findStudentsByCourse(Course course) {
        return students.stream()
                .filter(student -> student.getCourses().contains(course))
                .collect(Collectors.toList());
    }

    // Фильтрация курсов по продолжительности
    public List<Course> filterCoursesByDuration(int minDuration, int maxDuration) {
        return courses.stream()
                .filter(course -> course.getDuration() >= minDuration && course.getDuration() <= maxDuration)
                .collect(Collectors.toList());
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public List<Student> getAllStudents() {
        return students;
    }
}