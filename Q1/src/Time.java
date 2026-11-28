public class Time implements Comparable<Time> {
    private int hours;
    private int minutes;
    private int seconds;

    public Time() {
        hours = 0;
        minutes = 0;
        seconds = 0;
    }

    public Time(int h, int m, int s) {
        hours = h;
        minutes = m;
        seconds = s;
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getSeconds() {
        return seconds;
    }

    // sugkrish se auxousa seira me CompareTo
    @Override
    public int compareTo(Time other) {
        return this.totalSeconds() - other.totalSeconds();
    }

    // Equals methodos
    @Override
    public boolean equals(Object obj) {
        if (this == obj){
            return true;
        } 
            
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Time other = (Time) obj;
        return this.totalSeconds() == other.totalSeconds();
    }

    public static Time subtract(Time t1, Time t2) {
        int sec1 = t1.totalSeconds();
        int sec2 = t2.totalSeconds();
        int diff = sec1 - sec2;
        return new Time(diff);
    }

    public static Time add(Time t1, Time t2) {
        int sec1 = t1.totalSeconds();
        int sec2 = t2.totalSeconds();
        int tot = sec1 + sec2;
        return new Time(tot);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    private int totalSeconds() {
        return (seconds + minutes * 60 + hours * 3600);
    }

    private Time(int totalSeconds) {
        hours = totalSeconds / 3600;
        totalSeconds %= 3600;

        minutes = totalSeconds / 60;
        seconds = totalSeconds % 60;
    }
}
