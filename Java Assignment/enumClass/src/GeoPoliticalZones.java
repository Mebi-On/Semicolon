public enum GeoPoliticalZones{
    NORTHCENTRAL(new String [] {"Benue", "FCT", "Kogi", "Kwara", "Nasarawa", "Niger", "Plateau" }),
    NORTHEAST(new String [] {"Adamawa", "Bauchi", "Borno", "Gombe", "Taraba", "Yobe"}),
    NORTHWEST(new String [] {"Kaduna", "Katsina", "Kano", "Kebbi", "Sokoto", "Jigawa", "Zamfara"}),
    SOUTHEAST(new String [] {"Abia", "Anambra", "Ebonyi", "Enugu", "Imo"}),
    SOUTHSOUTH(new String [] {"Akwa-Ibom", "Bayelsa", "Cross-River", "Delta", "Edo", "Rivers"}),
    SOUTHWEST(new String [] {"Ekiti", "Lagos", "Osun", "Ondo", "Ogun", "Oyo"});

    private String [] states;

    GeoPoliticalZones  (String[] states){
        this.states = states;
    }

    public String [] getState() {
       return states;
    }
}