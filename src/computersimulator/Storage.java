package computersimulator;

public class Storage {
    private String deviceName;
    private int totalCapacity, usedCapacity;
    public Storage(String deviceName,int totalCapacity){
        if(totalCapacity<=0)throw new IllegalArgumentException("Invalid storage capacity");
        this.deviceName=deviceName; this.totalCapacity=totalCapacity; usedCapacity=0;
    }
    public String getDeviceName(){ return deviceName; }
    public int getTotalCapacity(){ return totalCapacity; }
    public int getUsedCapacity(){ return usedCapacity; }
    public int getAvailableCapacity(){ return totalCapacity-usedCapacity; }
    public boolean storeData(int amount){ if(amount<=0 || amount>getAvailableCapacity())return false; usedCapacity+=amount; return true; }
    public boolean removeData(int amount){ if(amount<=0 || amount>usedCapacity)return false; usedCapacity-=amount; return true; }
    public void displaySpecifications(){ System.out.println(deviceName+" (MB): Total="+totalCapacity+", Used="+usedCapacity+", Available="+getAvailableCapacity()); }
}
