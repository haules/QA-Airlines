package Application.DataTypes;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Plane {

    private IntegerProperty planeId, firstClass, coach, economy;
    private StringProperty planeName;

    public Plane() {
        this.planeId = new SimpleIntegerProperty(0);
        this.firstClass = new SimpleIntegerProperty(0);
        this.coach = new SimpleIntegerProperty(0);
        this.economy = new SimpleIntegerProperty(0);
        this.planeName = new SimpleStringProperty("");
    }

    public Plane(int planeId, int firstClass, int coach, int economy, String planeName) {
        this.planeId = new SimpleIntegerProperty(planeId);
        this.firstClass = new SimpleIntegerProperty(firstClass);
        this.coach = new SimpleIntegerProperty(coach);
        this.economy = new SimpleIntegerProperty(economy);
        this.planeName = new SimpleStringProperty(planeName);
    }

    public int getPlaneId() {
        return planeId.get();
    }

    public IntegerProperty planeIdProperty() {
        return planeId;
    }

    public void setPlaneId(int planeId) {
        this.planeId.set(planeId);
    }

    public int getFirstClass() {
        return firstClass.get();
    }

    public IntegerProperty firstClassProperty() {
        return firstClass;
    }

    public void setFirstClass(int firstClass) {
        this.firstClass.set(firstClass);
    }

    public int getCoach() {
        return coach.get();
    }

    public IntegerProperty coachProperty() {
        return coach;
    }

    public void setCoach(int coach) {
        this.coach.set(coach);
    }

    public int getEconomy() {
        return economy.get();
    }

    public IntegerProperty economyProperty() {
        return economy;
    }

    public void setEconomy(int economy) {
        this.economy.set(economy);
    }

    public String getPlaneName() {
        return planeName.get();
    }

    public StringProperty planeNameProperty() {
        return planeName;
    }

    public void setPlaneName(String planeName) {
        this.planeName.set(planeName);
    }

    @Override
    public String toString() {
        return getPlaneId()+","+ getPlaneName()+","+getCoach()+","+getEconomy()+","+ getFirstClass()+"\n";
    }
}

