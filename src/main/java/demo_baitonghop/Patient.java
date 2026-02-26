package demo_baitonghop;

public class Patient {
    private int id;
    private String fullName;
    private int age;
    private String gender;
    private String pathology;

    public Patient() {
    }

    public Patient(int id, String fullName, int age, String gender, String pathology) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.pathology = pathology;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPathology() {
        return pathology;
    }

    public void setPathology(String pathology) {
        this.pathology = pathology;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", pathology='" + pathology + '\'' +
                '}';
    }
}
