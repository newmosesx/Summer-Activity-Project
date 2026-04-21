package org.example;

public class MusicActivity extends Activity{
    private String instrument;
    private int grade;

    public MusicActivity(
            String titleData,
            String locationData,
            String dayRangeData,
            String timeRangeData,
            double pricePerWeekData,
            String instrumentData,
            int gradeData
    ){
        super(titleData, locationData, dayRangeData,
                timeRangeData, pricePerWeekData);

        this.instrument = instrumentData;
        this.grade = gradeData;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getInstrument() {
        return instrument;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
    }

    @Override
    public String toString() {
        return "MusicActivity{" +
                "title="+ super.getTitle() + '\n' +
                "location="+ super.getLocation() + '\n' +
                "dayRange="+ super.getDayRange() + '\n' +
                "timeRange="+ super.getTimeRange() + '\n' +
                "pricePerWeek="+ super.getPricePerWeek() + '\n' +
                "instrument='" + instrument + '\n' +
                ", grade=" + grade +
                '}';
    }
}
