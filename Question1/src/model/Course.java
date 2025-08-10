package model;

public class Course {
    private int courseId;
    private String courseName;
    private String courseCode;
    private String courseSchedule;
    private int facultyId;

    // Getters
    public int getCourseId() { 
        return courseId; 
    }
    
    public String getCourseName() { 
        return courseName; 
    }
    
    public String getCourseCode() { 
        return courseCode; 
    }
    
    public String getCourseSchedule() { 
        return courseSchedule; 
    }
    
    public int getFacultyId() { 
        return facultyId; 
    }

    // Setters
    public void setCourseId(int courseId) { 
        this.courseId = courseId; 
    }
    
    public void setCourseName(String courseName) { 
        this.courseName = courseName; 
    }
    
    public void setCourseCode(String courseCode) { 
        this.courseCode = courseCode; 
    }
    
    public void setCourseSchedule(String courseSchedule) { 
        this.courseSchedule = courseSchedule; 
    }
    
    public void setFacultyId(int facultyId) { 
        this.facultyId = facultyId; 
    }
}