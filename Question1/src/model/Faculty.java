package model;

public class Faculty {
    private int facultyId;
    private String firstName;
    private String lastName;
    private int roleId;
    private String email;
    private String password;

    // Getters
    public int getFacultyId() { 
        return facultyId; 
    }
    
    public String getFirstName() { 
        return firstName; 
    }
    
    public String getLastName() { 
        return lastName; 
    }
    
    public int getRoleId() { 
        return roleId; 
    }
    
    public String getEmail() { 
        return email; 
    }
    
    public String getPassword() { 
        return password; 
    }

    // Setters
    public void setFacultyId(int facultyId) { 
        this.facultyId = facultyId; 
    }

    public void setFirstName(String firstName) { 
        this.firstName = firstName; 
    }
    
    public void setLastName(String lastName) { 
        this.lastName = lastName; 
    }
    
    public void setRoleId(int roleId) { 
        this.roleId = roleId; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    public void setPassword(String password) { 
        this.password = password; 
    }
}