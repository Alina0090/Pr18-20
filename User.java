public class User {
    private String fullName;
    private String taxNumber;
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getTaxNumber() {
        return taxNumber;
    }
    public void setTaxNumber(String taxNumber) {
        this.taxNumber = taxNumber;
    }
    public User(String fullName, String taxNumber){//конструктор создает с нуля
        if(!CheckTaxNumber(taxNumber)) throw new IncorrectTaxNumberException("Incorrect tax number");
        this.taxNumber = taxNumber;
        this.fullName = fullName;

    }
    private boolean CheckTaxNumber(String taxNumber){
        return taxNumber.length() == 12;
    }

}
class IncorrectTaxNumberException
        extends RuntimeException{ // extends это наследование
    public IncorrectTaxNumberException(String errorMessage, Throwable err){
        super(errorMessage, err);
    }
    public IncorrectTaxNumberException(String errorMessage){
        super(errorMessage); // super вызывает конструктор класса RuntimeException
    }
}

