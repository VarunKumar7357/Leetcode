class UndergroundSystem {

    private class CheckInInfo{
        String Station;
        int time;

        public CheckInInfo(String Station, int time){
            this.Station= Station;
            this.time=time;
        }
    }

    private class RouteStats{
        long totaltime=0;
        int tripCount=0;

        public void addTrip( int duration){
            totaltime+=duration;
            tripCount++;
        }
    }
    
    private final Map<Integer, CheckInInfo> Checkmap;
    private final Map<String, RouteStats> Routemap;
    public UndergroundSystem() {
        Checkmap= new HashMap<>();
        Routemap= new HashMap<>();
    }
    
    public void checkIn(int id, String stationName, int t) {
        Checkmap.put(id, new CheckInInfo(stationName , t));
    }
    
    public void checkOut(int id, String stationName, int t) {
        CheckInInfo info= Checkmap.remove(id);

        String routeKey = info.Station + "->" + stationName;
        int duration= t-info.time;

        Routemap.putIfAbsent(routeKey, new RouteStats());
        Routemap.get(routeKey).addTrip(duration);
    }
    
    public double getAverageTime(String startStation, String endStation) {
        String routeKey = startStation + "->" + endStation;
        RouteStats stats= Routemap.get(routeKey);
        return (double) stats.totaltime/stats.tripCount;
    }
}

/**
 * Your UndergroundSystem object will be instantiated and called as such:
 * UndergroundSystem obj = new UndergroundSystem();
 * obj.checkIn(id,stationName,t);
 * obj.checkOut(id,stationName,t);
 * double param_3 = obj.getAverageTime(startStation,endStation);
 */