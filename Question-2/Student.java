import java.util.Date;
import java.util.GregorianCalendar;
import java.text.SimpleDateFormat;

public class Student {
    private int id;
    private String name;
    private String course;
    private double mark;
    private String dateTime;

    public Student(int id, String name, String course, double mark) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.mark = mark;

        GregorianCalendar calendar = new GregorianCalendar();
        Date date = calendar.getTime();

        SimpleDateFormat format =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        dateTime = format.format(date);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getMark() {
        return mark;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String toString() {
        return "ID: " + id +
               "\nName: " + name +
               "\nCourse: " + course +
               "\nMark: " + mark +
               "\nDate Added: " + dateTime;
    }
public void setDateTime(String dateTime) {
    this.dateTime = dateTime;
}
}