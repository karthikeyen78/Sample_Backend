class StudentSetGet {

    private int rollno;
    private String name;
    private int mark;

    // Setter 

    public void setRollno(int r) {
        rollno = r;
    }

    public void setName(String n) {
        name = n;
    }

    public void setMark(int m) {
        mark = m;
    }

    // Getter 

    public int getRollno() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public int getMark() {
        return mark;
    }

    public static void main(String[] args) {

        Student s = new Student();

        s.setRollno(101);
        s.setName("Karthik");
        s.setMark(90);


        System.out.println("Roll No: " + s.getRollno());

        System.out.println("Name: " + s.getName());

        System.out.println("Mark: " + s.getMark());
    }
}