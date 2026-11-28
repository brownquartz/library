package com.learning2.library.enums;

public enum LoanDuration {
    DAY_3(3),
    WEEK_1(7),
    WEEK_2(14),
    MONTH_1(30);

    private final int day;

    LoanDuration(int day) {
        this.day = day;
    }

    public int getDay() {
        return this.day;
    }
}
