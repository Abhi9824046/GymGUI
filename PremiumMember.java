package Coursework;
public class PremiumMember extends GymMember
{
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullpayment;
    private double paidAmount;
    private double discountAmount;
    
    public PremiumMember(int id , String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer)
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.premiumCharge= 50000;
        this.isFullpayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

   // Implement abstract method
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
    }

    // Method to pay due amount
    public String payDueAmount(double amount) {
        if (isFullpayment) {
            return "The full amount has already been paid!";
        }

        if (paidAmount + amount > premiumCharge) {
            return "The paid amount exceeds the premium charge!";
        }

        paidAmount += amount;
        if (paidAmount == premiumCharge) {
            isFullpayment = true;
        }

        double remainingAmount = premiumCharge - paidAmount;
        return "Payment successful! Remaining amount to be paid: " + remainingAmount;
    }

    // Method to calculate discount
    public void calculateDiscount() {
        if (isFullpayment) {
            discountAmount = 0.1 * premiumCharge;
            System.out.println("Discount applied: " + discountAmount);
        } else {
            discountAmount = 0;
            System.out.println("No discount available.");
        }
    }

    // Revert Premium Member
    public void revertPremiumMember() {
        resetMember();
        this.personalTrainer = "";
        this.isFullpayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    // Display method
    @Override
    public void displayInformation() {
        super.displayInformation();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment Status: " + isFullpayment);
        double remainingAmount = premiumCharge - paidAmount;
        System.out.println("Remaining Amount: " + remainingAmount);
        if (isFullpayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }

}
