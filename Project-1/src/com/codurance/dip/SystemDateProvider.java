package com.codurance.dip;

import java.time.MonthDay;

public class SystemDateProvider implements DateProvider {
    public MonthDay todayMonthDay() {
        return MonthDay.now();
    }
}