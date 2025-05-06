package sit707_week5_2C;

import java.util.Date;

public class SystemClockProvider implements ClockProvider {
    public Date now() {
        return new Date();
    }
}