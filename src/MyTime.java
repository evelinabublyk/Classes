public class MyTime {
    private int hours;
    private int minutes;
    private int seconds;

    public MyTime(h, m, s){
        if (h < 0 || h > 23) throw new IllegalArgumentException("Години 0..23");
        if (m < 0 || m > 59) throw new IllegalArgumentException("Хвилини 0..59");
        if (s < 0 || s > 59) throw new IllegalArgumentException("Секунди 0..59");
        this.hours = h;
        this.minutes = m;
        this.seconds = s;
    }
}
