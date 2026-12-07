package cse213.finalexam_3564783_7;

import java.io.Serializable;
import java.time.LocalDate;

public class IUBSmartCard implements Serializable {
    private String userId;
    private String name;
    private String userType;
    private LocalDate dateOfBirth, dateOfExpiry;
    private String bloodGroup;
    private boolean isEmployee;

    public IUBSmartCard(String userId, String name, String userType, LocalDate dateOfBirth, LocalDate dateOfExpiry, String bloodGroup, boolean isEmployee) {
        this.userId = userId;
        this.name = name;
        this.userType = userType;
        this.dateOfBirth = dateOfBirth;
        this.dateOfExpiry = dateOfExpiry;
        this.bloodGroup = bloodGroup;
        this.isEmployee = isEmployee;
    }

    public IUBSmartCard() {
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getUserType() {
        return userType;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public LocalDate getDateOfExpiry() {
        return dateOfExpiry;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public boolean isEmployee() {
        return isEmployee;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getAttendanceRule(){
        if (userType.equals("Student")){
            return userId + "can enter IUB anytime, need to tap separately for classroom/Gym/Lib.";
        } else if (userType.equals("Faculty")) {
            return userId + "can enter IUB anytime, adhere to their class/office schedule.";
        } else if (userType.equals("NonFaculty")) {
            return userId + " needs to enter IUB by 9 AM, late attendance applicable.";
        } else if (userType.equals("Trustee")){
            return userId + "can enter IUB anytime, without any restriction.";
        } else {
            return "";
        }
    }

    @Override
    public String toString() {
        return "IUBSmartCard{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", userType='" + userType + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", dateOfExpiry=" + dateOfExpiry +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", isEmployee=" + isEmployee +
                '}';
    }
}
