import com.nulabinc.zxcvbn.Zxcvbn;
import com.nulabinc.zxcvbn.Strength;

public class Main {
    public static void main (String[] args){
        new UserInterface();
       //passwordTester();
    }


    public static void passwordTester(){
        Zxcvbn zxcvbn = new Zxcvbn();

        String testPassword = "A2.KAk,y";
        Strength strength = zxcvbn.measure(testPassword);

        System.out.println("Password: " + testPassword);
        System.out.println("Score: " + strength.getScore() + "/4");
        System.out.println("Crack time (offline slow): " +
                strength.getCrackTimesDisplay().getOfflineSlowHashing1e4perSecond());
    }

}
