package computersimulator;

public class Computer {
    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    public Computer(String name, CPU cpu, RAM ram, Storage storage){
        if(cpu==null || ram==null || storage==null)throw new IllegalArgumentException("Missing hardware");
        this.name=name; this.cpu=cpu; this.ram=ram; this.storage=storage; poweredOn=false;
    }
    public String getName(){ return name; }
    public CPU getCpu(){ return cpu; }
    public RAM getRam(){ return ram; }
    public Storage getStorage(){ return storage; }
    public boolean isPoweredOn(){ return poweredOn; }
    public void powerOn(){ if(!poweredOn){ cpu.resetRegisters(); poweredOn=true; } }
    public void shutDown(){ poweredOn=false; }
    public void displayPowerStatus(){ System.out.println("Power: "+(poweredOn?"ON":"OFF")); }
    public void displaySpecifications(){ System.out.println("Computer: "+name); displayPowerStatus(); cpu.displaySpecifications(); ram.displaySpecifications(); storage.displaySpecifications(); }
}
