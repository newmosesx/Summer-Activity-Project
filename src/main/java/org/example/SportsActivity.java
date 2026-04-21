package org.example;

public class SportsActivity extends Activity {
    private String sportType;
    private int skillLevel;

    public SportsActivity(
            String titleData,
            String locationData,
            String dayRangeData,
            String timeRangeData,
            double pricePerWeekData,
            String sportTypeData,
            int skillLevelData
    ) {
        super(titleData, locationData, dayRangeData,
                timeRangeData, pricePerWeekData);

        this.sportType = sportTypeData;
        this.skillLevel = skillLevelData;
    }

    public String getSportType() {
        return sportType;
    }

    public void setSportType(String sportType) {
        this.sportType = sportType;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(int skillLevel) {
        this.skillLevel = skillLevel;
    }

    @Override
    public String toString() {
        return "SportsActivity{" +
                "sportType='" + sportType + '\n' +
                ", skillLevel=" + skillLevel +
                '}';
    }
}
