package opptext3;

public class text {
    public static void main(String[] args) {
        student s = new student("张三", 20, "男", 175.5);
        System.out.println(s.getName());
        System.out.println(s.getAge());
        System.out.println(s.getSex());
        System.out.println(s.getHeight());
    }
}
