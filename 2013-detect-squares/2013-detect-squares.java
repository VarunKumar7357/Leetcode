class DetectSquares {
    List<int[]> points;
    int[][] count;
    public DetectSquares() {
        points= new ArrayList<>();
        count= new int[1001][1001];
    }
    
    public void add(int[] point) {
        points.add(point);
        count[point[0]][point[1]]++;
    }
    
    public int count(int[] point) {
        int qx=point[0];
        int qy=point[1];
        int total=0;

        for(int[] p: points){

            int px=p[0];
            int py=p[1];

            if(Math.abs(qx-px) != Math.abs(qy-py) || qx==px){
                continue;
            }

            total+= count[qx][py]*count[px][qy];
        }
        return total;
    }
}

/**
 * Your DetectSquares object will be instantiated and called as such:
 * DetectSquares obj = new DetectSquares();
 * obj.add(point);
 * int param_2 = obj.count(point);
 */