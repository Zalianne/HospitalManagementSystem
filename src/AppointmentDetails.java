public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = validate(date);
        this.time = validate(time);
        this.room = validate(room);
    }

    private String validate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "Not assigned";
        }
        return value.trim();
    }

    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getRoom() { return room; }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}
