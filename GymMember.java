package Coursework;

public abstract class GymMember
{  
    // Protected attributes
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    
    
    // Constructor
    public GymMember(int id1, String name1, String location1, String phone1, String email1, String gender1, String DOB1, String membershipStartDate1)
    {
        this. id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0;
        this.activeStatus = activeStatus;
        
        
    }
    
         //Accessor methods
         public int getiD()
         {
            return this.id;
         }
         public String getName()
         {
            return this.name; 
         }
         public String getlocation()
         {
             return this.location;
         }
         public String getphone()
         {
             return this.phone;
         }
         public String getEmail()
         {
             return this.email;
         }
         public String getGender()
         {
            return this.gender; 
         }
         public String getDOB()
         {
             return this.DOB;
         }
         public String getmembershipStartDate()
         {
             return this.membershipStartDate;
         }
         public int getAttendance()
         {
             return this.attendance;
         }
         public double getLoyaltyPoints()
         {
             return this.loyaltyPoints;
         }
         public boolean isActiveStatus()
         {
             return this.activeStatus;
         }
         
         //Abstract method
         public abstract void markAttendance();
         
         public void activateMembership()
         {
             this.activeStatus = true;
    
         }
         
         //Method to activate membership
         public void deactivateMembership() 
         {
             if (this.activeStatus) {
                 this.activeStatus = false;
             }else{
                 System.out.println("The Membership has not been activated yet");
             }
         }
         
         //Reset member details
         public void resetMember() 
         {
             this.activeStatus = false;
             this.attendance = 0;
             this.loyaltyPoints = 0;
             
         }
         
         //Display method
        public void displayInformation() 
        {
           System.out.println("iD: " + id);
           System.out.println("Name: " + name);
           System.out.println("location: " + location);
           System.out.println("phone: " + phone);
           System.out.println("Email: " + email);
           System.out.println("Gender: " + gender);
           System.out.println("DOB: " + DOB);
           System.out.println(":membershipStartDate " + membershipStartDate);
           System.out.println("Attendance: " + attendance);
           System.out.println("LoyaltyPoints: " + loyaltyPoints);
           System.out.println("ActiveStatus: " + activeStatus);

        }
}

    
    

  
