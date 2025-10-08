
package cerbo_firstexamination;

public class Students {
    String name;
    String address;
    String gender;
    int gradeLevel;
    float GWA;
    String remarks;
    
    public Students(String name,String address,int gradeLevel,float GWA, String gender){
        this.name = name;
        this.address = address;
        this.gender = gender;
        this.gradeLevel = gradeLevel;
        this.GWA = GWA;
        if(GWA>=75){
            this.remarks = "Passed";
        } else this.remarks = "Failed";
    }
    
    
    public String toString(){
        return "\n==========Student List===========" + 
                "\nName: " + name + 
                "\nAddress: " + address + 
                "\nGender: " + gender +
                "\nGrade Level: " + gradeLevel + 
                "\nGWA: " + GWA + 
                "\nRemark: " + remarks + 
                "\n==========Student List==========";
    }
}
