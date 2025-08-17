public class Criminal {
    public int id;
    public String name;
    public int age;
    public String gender;
    public String crimeType;
    public String crimeDescription;
    public String arrestDate;
    public int prisonTerm;

    // Constructor
    public Criminal(int id, String name, int age, String gender, String crimeType,
                    String crimeDescription, String arrestDate, int prisonTerm) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.crimeType = crimeType;
        this.crimeDescription = crimeDescription;
        this.arrestDate = arrestDate;
        this.prisonTerm = prisonTerm;
    }

    // Display criminal info
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Crime Type: " + crimeType);
        System.out.println("Crime Description: " + crimeDescription);
        System.out.println("Arrest Date: " + arrestDate);
        System.out.println("Prison Term: " + prisonTerm + " years");
        System.out.println("-----------------------------");
    }
}