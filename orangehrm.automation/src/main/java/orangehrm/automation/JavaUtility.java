
package orangehrm.automation;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

    // Generate Random Number
    public int getRandomNumber() {
        Random random = new Random();
        int randomCount = random.nextInt(1000);
        return randomCount;
    }

    // Get Current System Date
    public String getSystemDateYYYYDDMM() {
        Date date = new Date();
        SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
        String currentDate = sim.format(date);
        return currentDate;
    }

    // Get Required Date
    public String getRequiredDateYYYYDDMM(int day) {
        Date date = new Date();
        SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_MONTH, day);
        String requiredDate = sim.format(cal.getTime());
        return requiredDate;
    }
}

