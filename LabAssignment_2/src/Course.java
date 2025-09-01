public class Course
{
    private String title;           //A String representing the title of the course
    private String description;     //A String representing the description of the course
    private String number;          //A String representing the course number

    // Constructor accepts the title, description, and course number
    public Course(String title, String description, String number)
    {
        this.title = title;
        this.description = description;
        this.number = number;
    }

    // An accessor method for the title
    public String getTitle()
    {
        return title;
    }

    // An accessor for the description
    public String getDescription()
    {
        return description;
    }

    // An accessor for  the course number
    public String getNumber()
    {
        return number;
    }
}
