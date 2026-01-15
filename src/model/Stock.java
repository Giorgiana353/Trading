package model;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Stock extends Asset {
    public Stock(String ticker, double price, double quantity) {
        super(ticker, price, quantity);
    }

    @Override
    public boolean isTradingOpen(LocalDateTime dateTime) {
        DayOfWeek day = dateTime.getDayOfWeek();
        LocalTime time = dateTime.toLocalTime();
        
        boolean isWeekday = (day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY);
        boolean isWorkingHours = (time.isAfter(LocalTime.of(9, 0)) && time.isBefore(LocalTime.of(18, 0)));
        
        return isWeekday && isWorkingHours;
    }
}