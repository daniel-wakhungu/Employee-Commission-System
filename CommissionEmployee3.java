public class CommissionEmployee3
{
  private final String firstName;
  private final String lastName;
  private final String socialSecurityNumber;
  private double grossSales;
  private double commissionRate;

  public CommissionEmployee3(String firstName, String lastName, String socialSecurityNumber, double grossSales, double commissionRate)
  {
    if (grossSales < 0.0)
       throw new IllegalArgumentException("Gross sales must be >= 0.0");

    if (commissionRate <= 0.0 || commissionRate >= 1.0)
       throw new IllegalArgumentException("Commission rate must be > 0.0 and < 1.0");

    this.firstName = firstName;
    this.lastName = lastName;
    this.socialSecurityNumber = socialSecurityNumber;
    this.grossSales = grossSales;
    this.commissionRate = commissionRate;
  }

  public String getFirstName()
  {
    return firstName;
  }

  public String getLastName()
  {
    return lastName;
  }

  public String getSocialSecurityNumber()
  {
    return socialSecurityNumber;
  }

  public void setGrossSales(double grossSales)
  {
    if (grossSales < 0.0)
       throw new IllegalArgumentException("Gross sales must be >= 0.0");

    this.grossSales = grossSales;
  }

  public double getGrossSales()
  {
    return grossSales;
  }

  public void setCommissionRate(double commissionRate)
  {
    if (commissionRate <= 0.0 || commissionRate >= 0.0)
       throw new IllegalArgumentException("Commission rate must be > 0.0 and < 1.0");

    this.commissionRate = commissionRate;
  }

  public double getCommissionRate()
  {
    return commissionRate;
  }

  public double earnings()
  {
    return getCommissionRate() * getGrossSales();
  }

  @Override
  public String toString()
  {
    return String.format("%s: %s %s%n%s: %s%n%s: %.2f%n%s: %.2f",
        "commission employee", getFirstName(), getLastName(),
        "social security number", getSocialSecurityNumber(),
        "gross sales", getGrossSales(),
        "commission rate", getCommissionRate());
  }
}


//second class BasePlusCommissionEmployee inheriting from CommissionEmployee3
class BasePlusCommissionEmployee extends CommissionEmployee3
{
    private double baseSalary;

    public BasePlusCommissionEmployee(String firstName, String lastName, 
        String socialSecurityNumber, double grossSales, 
        double commissionRate, double baseSalary)
    {
        super(firstName, lastName, socialSecurityNumber,
        grossSales, commissionRate);

        if (baseSalary < 0.0)                   
           throw new IllegalArgumentException(
              "Base salary must be >= 0.0");

       this.baseSalary = baseSalary;
    }

    public void setBaseSalary(double baseSalary)
    {
      if (baseSalary < 0.0)                   
         throw new IllegalArgumentException(
            "Base salary must be >= 0.0");  

      this.baseSalary = baseSalary;                
   } 

   public double getBaseSalary()
   {
      return baseSalary;
   }

   @Override
   public double earnings()
   {
     return super.earnings() + getBaseSalary();
   }

   @Override
   public String toString()
   {
      return String.format(                                          
         "%s: %s %s%n%s: %s%n%s: %.2f%n%s: %.2f%n%s: %.2f%n%s: %.2f%n",           
         "base-salaried commission employee", getFirstName(), getLastName(),    
         "social security number", getSocialSecurityNumber(),              
         "gross sales", getGrossSales(), "commission rate", getCommissionRate(),
         "base salary", getBaseSalary(), "total earnings", earnings()); 
   }
}


//A test class with the main method
class BasePlusCommissionEmployeeTest
{
  public static void main(String[] args)
  {
    BasePlusCommissionEmployee b = new BasePlusCommissionEmployee("John", "Doe", "555-55-5555", 5000.0, 0.45, 400.0);

    System.out.printf("%n%s%n", b);
  }
}