# Computer System Simulator — Phase 1

#Group Member:
1.Layan Naeem Alkomi  ID:241223
2.Noor Ghaleb Awawdeh ID:241197
3.takwa Saafin        ID:24115  
**************************************************************************************************
Java 8 or newer. Open this folder in NetBeans (Ant free-form project), then Run Project. Alternatively create a Java Application in NetBeans, create package `computersimulator`, and copy the five Java files into it. CLI: `javac -d build/classes src/computersimulator/*.java` (create build/classes first), then `java -cp build/classes computersimulator.Main`.

UML.png contains the class diagram; UML.dot is its editable Graphviz source. demonstration.txt is a sample console run.

Design choices: capacities are integer MB; CPU speed is GHz. Hardware is passed into Computer via constructor (aggregation/Has-a). The console requires power ON before modifying hardware. Shutdown changes power state only. Invalid allocation/release/storage operations return false without changing state. Constructors reject invalid capacities using standard Java exceptions; no custom exceptions or instruction execution are implemented.

