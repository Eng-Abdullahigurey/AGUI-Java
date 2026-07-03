public class Student {

    private int id;
    private String name;
    private String dpt;
    private String course;
    private String email;
    private int age;
    private String section;

    public Student(int id, String name, String dpt, String course,
                   String email, int age, String section) {
        this.id = id;
        this.name = name;
        this.dpt = dpt;
        this.course = course;
        this.email = email;
        this.age = age;
        this.section = section;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDpt() {
        return dpt;
    }

    public void setDpt(String dpt) {
        this.dpt = dpt;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }
}