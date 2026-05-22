import java.util.Scanner;

public class PasswordGenerator {
    private String password = "";

    private String alphabet = "abcdefghijklmnopqrstuvwxyz";
    private String characterPool;
    private String uppercaseAlphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private String numbers = "1234567890";
    private  String specializedCharacters = "!@#$%^&*(),.<>?";
    private int passwordLength;


   public void setCharacterPool(boolean includeUpper, boolean includeNumber, boolean includeSpecial) {
       characterPool = alphabet;

       if(includeUpper){
           characterPool += uppercaseAlphabet;
       }

       if(includeNumber){
           characterPool += numbers;
       }

       if(includeSpecial){
           characterPool += specializedCharacters;
       }


   }

   public String generatePassword(int passwordLength, boolean includeUpper, boolean includeNumber, boolean includeSpecial){
       password = ""; //Reset the password each time

       if(includeUpper && !uppercaseAlphabet.isEmpty()){
           int randomIndex = (int) (Math.random() * uppercaseAlphabet.length());
           password += uppercaseAlphabet.charAt(randomIndex);
       }
       if(includeNumber && !numbers.isEmpty()){
           int randomIndex = (int) (Math.random() * numbers.length());
           password += numbers.charAt(randomIndex);
       }
       if(includeSpecial && !specializedCharacters.isEmpty()){
           int randomIndex = (int) (Math.random() * specializedCharacters.length());
           password += specializedCharacters.charAt(randomIndex);
       }

       for(int i = 0; i < passwordLength; i++){
           int randomCharacter = (int) (Math.random() * characterPool.length());
           password += characterPool.charAt(randomCharacter);
       }
       return password;
   }

   public boolean isStrong(String password, boolean includeUpper, boolean includeNumber, boolean includeSpecial) {
       if(password.length() < 8 || password.length() > 32){
           return false;
       }

       boolean hasUpper = false;
       boolean hasNumber = false;
       boolean hasSpecial = false;

       // Check for each character in the String password
       for(char c : password.toCharArray()){
           if(includeUpper && uppercaseAlphabet.indexOf(c) >= 0){
               hasUpper = true;
           }
           if(includeNumber && numbers.indexOf(c) >= 0){
               hasNumber = true;
           }
           if(includeSpecial && specializedCharacters.indexOf(c) >= 0){
               hasSpecial = true;
           }
       }

       // Return true if all required types are present
       return (!includeUpper || hasUpper)
               && (!includeNumber || hasNumber)
               && (!includeSpecial || hasSpecial);

   }}
