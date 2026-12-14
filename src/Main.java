public class Main {
    public static void main(String[] args){
        Student s1 = new Student("Maria Robinson","S001",  "Big Data Analysis");
        s1.setGpa(3.92);
        s1.addCredits(30);

        Student s2 = new Student("William Shakespeare","S002",  "Digital Journalism");
        s2.setGpa(3.85);
        s2.addCredits(24);

        Student s3 = new Student("Alina Gorbunova","S003",  "Software Engineering");
        s3.setGpa(3.40);
        s3.addCredits(18);

        Student s4 = new Student("Kim Kardashian","S004",  "Digital Jurisprudence");
        s4.setGpa(3.95);
        s4.addCredits(31);

        Student s5 = new Student("Justin Bieber","S005",  "Media Technologies");
        s5.setGpa(3.15);
        s5.addCredits(21);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("---All students---");
        for (Student s : students){
            System.out.println(s);
        }

        Course oopCourse = new Course("Object-Oriented Programming", "Aidynkyzy Aidana", 5);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);
        oopCourse.addStudent(s5, 4);

        System.out.println("---Course Summary---");
            System.out.println(oopCourse);
            System.out.println("Course Average GPA: " + oopCourse.courseAverageGPA());
            System.out.println("Highest Credit Student: " + oopCourse.highestCreditStudent());

            System.out.println("---Student Array Analytics---");
            System.out.println("Top GPA Student: " + findTopStudentByGpa(students));
            System.out.println("Honors Student Count: " + countHonorsStudents(students));
            System.out.println("Find ID S002: " + findStudentByID(students, "S002"));
            System.out.println("Find ID S999: " + findStudentByID(students, "S999"));
        }

        public static Student findTopStudentByGpa(Student[] arr){
            if (arr == null || arr.length == 0){
                return null;
            }
            Student best = null;
            for (Student s: arr){
                if(s != null){
                    if (best == null || s.getGpa() > best.getGpa()){
                        best = s;
                    }
                }
            }
            return best;
    }

    public static int countHonorsStudents(Student[] arr){
        if (arr==null || arr.length == 0){
            return 0;
        }
        int count = 0;
        for (Student s: arr){
            if ( s != null && s.isHonors()){
                count++;
            }
        }
        return count;
    }

    public static Student findStudentByID(Student[] arr, String targetId){
        if ( arr==null|| targetId == null){
            return null;
        }
        for (Student s: arr){
            if (s!=null && targetId.equals(s.getId())){
                return s;
            }
        }
        return null;
    }
}
