class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] days = {
            "Sunday", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday"
        };

        int[] monthDays = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        int total = 0;

        for (int i = 1971; i < year; i++) {
            if (i % 400 == 0 || (i % 4 == 0 && i % 100 != 0)) {
                total += 366;
            } else {
                total += 365;
            }
        }

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            monthDays[1] = 29;
        }

        for (int i = 0; i < month - 1; i++) {
            total += monthDays[i];
        }

        total += day;

        return days[(total + 4) % 7];
    }
}