package Application.DataTypes;

import java.util.Date;

public class Schedule {

    private  int scheduleId;
    private Date departureDate;
    private String departureTime;
    private Date arrivalDate;
    private String arrivalTime;

    public Schedule(){
        departureDate = new Date();
        arrivalDate = new Date();
        departureTime = "1:00";
        arrivalTime = "2:00";
    }

    public Schedule(int scheduleId, Date departureDate, String departureTime, Date arrivalDate, String arrivalTime) {
        this.scheduleId = scheduleId;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.arrivalDate = arrivalDate;
        this.arrivalTime = arrivalTime;
    }

    public int getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(int scheduleId) {
        this.scheduleId = scheduleId;
    }

    public Date getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(Date departureDate) {
        this.departureDate = departureDate;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public Date getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(Date arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        return "Schedule{" +
                "schedule_id=" + scheduleId +
                ", departure_date=" + departureDate +
                ", departure_time='" + departureTime + '\'' +
                ", arrival_date=" + arrivalDate +
                ", arrival_time='" + arrivalTime + '\'' +
                '}';
    }
}

