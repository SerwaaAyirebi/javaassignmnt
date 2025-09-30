public class Student {
    private String name;
    private int age;
    private String course;
    private double gpa;
    private String email;
    private int id;

    // Constructor // Constructor // Constructor
    Student(String name, int age, String course, double gpa, String email, int id) {
        this.name = name;
        this.age = age;
        this.course = course;
        this.gpa = gpa;
        this.email = email;
        this.id = id;
    }
    
    /// getters & setters ///
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", course=" + course + ", gpa=" + gpa + ", email=" + email
                + ", id=" + id + "]";
    }

    // Student(String name, int age, String course, double gpa, String email, int id) {
    //     this.name = name;
    //     this.age = age;
    //     this.course = course;
    //     this.gpa = gpa;
    //     this.email = email;
    //     this.id = id;
    // };

    // Student(){};

}


