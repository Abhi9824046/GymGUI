package Coursework;


   public class RegularMember extends GymMember {
      private final int attendanceLimit = 30;
      private boolean isEligibleForUpgrade;
      private  String removalReason;
      private String referralSource;
      private String plan;
      private double price;
     
 
 // Constructor
  public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource)
  {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.isEligibleForUpgrade = false;
        this.removalReason ="" ;
        this.referralSource = referralSource;
        this.plan = "basic";
        this.price = 6500;
 }

   

    //Implement abstract method
    @Override
    public void markAttendance() {
        attendance++;
        loyaltyPoints += 5;
        if (attendance >= attendanceLimit) {
            isEligibleForUpgrade= true;
        }
    }

    // Method to get plan price
    public double getPlanPrice(String plan)
    {
        switch (plan.toLowerCase()) {
            case "basic": return 6500;
            case "standard" : return 12500;
            case "deluxe" : return 18500;
            default : return -1;
        }
    }
     
    //Method to Upgrade plan
      public String upgradePlan(String newPlan) {
        if (this.attendance >= attendanceLimit) {
            this.isEligibleForUpgrade = true;
            double newPrice = getPlanPrice(newPlan);
            if (newPrice == -1) {
                return "Invalid plan!";
            }
            if (this.plan.equals(newPlan)) {
                return "You are already subscribed to this plan.";
            }
            this.plan = newPlan;
            this.price = newPrice;
            return "Plan upgraded to: " + newPlan;
        } else {
            return "Attendance limit not met for upgrade.";
        }
    }
 
    
    //Revert Regular Member to default Values
    public void revertRegularMember(String removalReason)
    {
        resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }
    //Display method
    
    @Override
    public void displayInformation()
    {
        super.displayInformation();
        System.out.println("plan: " + plan);
        System.out.println("price: " + price);
        if (!removalReason.isEmpty()) 
        {
            System.out.println("Removal Reason:" + removalReason);
        }
    }
}
    
