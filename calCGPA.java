public class calCGPA {
    public static void main(String[] args) {
        int subject1 = 45;
        int subject2 = 70;
        int subject3 = 90;
        float cgpa = (((subject1 + subject2 + subject3)/300.0f)*100)/10;
        System.out.println(cgpa);
    }
    
}
