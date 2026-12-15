public class Course {
    private String courseName;
    private String instructor;
    private Student[] student;

    public Course(String courseName, String instructor, int capacity) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (capacity > 0) {
            this.student = new Student[capacity];
        } else {
            this.student = new Student[1];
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

    public String getInstructor(){ return instructor;}

    public void setInstructor(String instructor){
        if(instructor != null && !instructor.isBlank()){
            this.instructor = instructor;
        }
    }

    public Student[] getStudents(){
        return student;
    }

    public void addStudent(Student s, int index){
        if (s==null){
            System.out.println("Error: You can't add a null student.");
            return;
        }
        if (index<0|| index >= student.length){
            System.out.println("Error: Index " + index  + " is put of bounds for course " + courseName + "." );
            return;
        }
        student[index] = s;
    }

    public double courseAverageGPA(){
        double sum = 0.0;
        int count = 0;
        for (int i=0; i< student.length; i++){
            if(student[i] != null){
                sum+=student[i].getGpa();
                count++;
            }
        }

        if (count == 0){
            return 0.0;
        }
        return sum/ count;
    }

    public Student highestCreditStudent(){
        Student top = null;
        for (int i =0; i< student.length; i++){
            if(student[i] != null){
                if (top == null || student[i].getCredits() > top.getCredits()){
                    top = student[i];
                }
            }
        }
        return top;
    }

    @Override
    public String toString(){
        int enrolled = 0;
        for (Student s : student){
            if (s != null){
                enrolled++;
            }
        }
        return "Course{courseName='" + courseName + "', instructor='" + instructor + "', enrolled=" + enrolled + "/" + student.length + "}";
    }
    }



