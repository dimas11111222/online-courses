public class Course {
    private String name;
    private int duration; // в часах
    private Teacher teacher;

    public Course(String name, int duration, Teacher teacher) {
        this.name = name;
        this.duration = duration;
        this.teacher = teacher;
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    @Override
    public String toString() {
        return "Курс: " + name + ", Продолжительность: " + duration + " часов, Преподаватель: " + teacher.getName();
    }
}