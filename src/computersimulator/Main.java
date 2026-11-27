package computersimulator;

import java.util.Scanner;
public class Main {
    private static final Scanner input=new Scanner(System.in);
    private static int readInt(String prompt){
        while(true){ System.out.print(prompt); try { return Integer.parseInt(input.nextLine().trim()); } catch(NumberFormatException e){ System.out.println("Enter a valid integer."); } }
    }
    private static int positiveInt(String prompt){ int n; do { n=readInt(prompt); if(n<=0)System.out.println("Value must be positive."); }while(n<=0); return n; }
    private static double positiveDouble(String prompt){
        while(true){ System.out.print(prompt); try { double n=Double.parseDouble(input.nextLine().trim()); if(Double.isFinite(n)&&n>0)return n; }catch(NumberFormatException e){} System.out.println("Enter a positive number."); }
    }
    private static Computer createComputer(){
        System.out.print("Computer name: "); String name=input.nextLine();
        System.out.print("CPU model: "); String model=input.nextLine();
        int cores=positiveInt("CPU cores: "); double speed=positiveDouble("Clock speed (GHz): ");
        int ram=positiveInt("RAM capacity (MB): ");
        System.out.print("Storage name: "); String device=input.nextLine();
        int storage=positiveInt("Storage capacity (MB): ");
        return new Computer(name,new CPU(model,cores,speed),new RAM(ram),new Storage(device,storage));
    }
    private static void result(boolean success){ System.out.println(success?"Operation successful.":"Invalid operation. No changes made."); }
    public static void main(String[] args){
        Computer computer=createComputer();
        while(true){
            System.out.println("\n1. Power ON\n2. Shut down\n3. Specifications\n4. Power status\n5. RAM information\n6. Allocate RAM\n7. Release RAM\n8. Storage information\n9. Store data\n10. Remove data\n11. Reset CPU registers\n0. Exit");
            int choice=readInt("Choice: ");
            switch(choice){
                case 1: computer.powerOn(); computer.displayPowerStatus(); break;
                case 2: computer.shutDown(); computer.displayPowerStatus(); break;
                case 3: computer.displaySpecifications(); break;
                case 4: computer.displayPowerStatus(); break;
                case 5: computer.getRam().displaySpecifications(); break;
                case 8: computer.getStorage().displaySpecifications(); break;
                case 6: case 7: case 9: case 10: case 11:
                    if(!computer.isPoweredOn()){ System.out.println("Power on the computer first."); break; }
                    if(choice==6)result(computer.getRam().allocate(readInt("Amount (MB): ")));
                    else if(choice==7)result(computer.getRam().release(readInt("Amount (MB): ")));
                    else if(choice==9)result(computer.getStorage().storeData(readInt("Amount (MB): ")));
                    else if(choice==10)result(computer.getStorage().removeData(readInt("Amount (MB): ")));
                    else { computer.getCpu().resetRegisters(); System.out.println("Registers reset."); }
                    break;
                case 0: input.close(); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}
