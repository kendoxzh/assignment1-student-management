public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int capacity) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (capacity > 0) {
            this.students = new Student[capacity];
        } else {
            this.students = new Student[1];
        }
    }

    public String getCourseName(){
        return courseName;
    }

    public void setCourseName(String courseName){
        if(courseName!=null && !courseName.isBlank()){
            this.courseName = courseName;
        }
    }


    }



