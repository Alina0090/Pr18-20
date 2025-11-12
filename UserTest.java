public class UserTest {
    public static void main(String[] args){
        String CorrectTaxNumber = "123456789012";
        String IncorrectTaxNumber = "777777";
        String Name = "Alis";
        try{
            User user = new User(Name, IncorrectTaxNumber);
        } catch (IncorrectTaxNumberException exception){
            System.out.println(exception.getMessage());
        }
    }

}
