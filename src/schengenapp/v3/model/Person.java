package schengenapp.v3.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Person implements Serializable {

    private String name;
    private int daysLeft;
    private Set<LocalDate> reservedDates = new HashSet<>();

    public Person(String name, int daysLeft) {
        this.name = name;
        this.daysLeft = daysLeft;
    }

    public String getName() {
        return name;
    }

    public void setDaysLeft(int daysLeft) {
        this.daysLeft = daysLeft;
    }

    public Set<LocalDate> getReservedDates() {
        return reservedDates;
    }

    public void setReservedDates(Set<LocalDate> reservedDates) {
        this.reservedDates = reservedDates;
    }
    
    public int getDaysLeft() {

        LocalDate today = LocalDate.now();
        LocalDate startWindow = today.minusDays(180);

        long count = reservedDates.stream()
                .filter(d -> !d.isBefore(startWindow))
                .count();

        return 90 - (int) count;
    }
}