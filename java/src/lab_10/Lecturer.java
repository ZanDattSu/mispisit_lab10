package lab_10;

public class Lecturer extends ResearchAssociate {
    private String academicTitle;
    private Course[] courses;

    public Lecturer(int ssNo, String name, String fieldOfStudy) {
        super(ssNo, name, fieldOfStudy);
    }

    public String getAcademicTitle() {
        return academicTitle;
    }

    public void setAcademicTitle(String academicTitle) {
        this.academicTitle = academicTitle;
    }

    public Course[] getCourses() {
        return courses;
    }

    public void setCourses(Course[] courses) {
        this.courses = courses;
    }
}