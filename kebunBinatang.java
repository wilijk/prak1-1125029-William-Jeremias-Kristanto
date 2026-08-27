abstract class hewan{
    String name;
    int age;
    String food;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getFood() {
        return food;
    }

    public void setFood(String food) {
        this.food = food;
    }

    public hewan (String name,int age,String food){
        this.name = name;
        this.age = age;
        this.food = food;
    }

    abstract String printSound();

    public String printData(){
        return "Jenis Hewan   : " + getClass().getSimpleName() + "\nNama          : " + name + "\nUmur          : " + age + " tahun \nMakanan       : " + food;
    }
}

abstract class hewanDarat extends hewan{
    int numberOfLegs;
    public hewanDarat(String name,int age,String food,int numberOfLegs){
        super(name,age,food);
        this.numberOfLegs = numberOfLegs;
    }

    public void move(){
        System.out.println("Berjalan ditanah");
    }

    @Override
    public String printData(){
        return super.printData() + "\nJumlah Kaki   : " + numberOfLegs;
    }
}

class Anjing extends hewanDarat{
    public Anjing(String name, int age, String food, int numberOfLegs){
        super(name, age, food, numberOfLegs);
    }

    @Override
    public String printSound(){
        return "Guk Guk";
    }

}
class Kucing extends hewanDarat{
    public Kucing(String name, int age, String food, int numberOfLegs){
        super(name, age, food, numberOfLegs);
    }

    @Override
    public String printSound(){
        return "Meow Meow";
    }
}
class Tikus extends hewanDarat{
    public Tikus(String name, int age, String food, int numberOfLegs){
        super(name, age, food, numberOfLegs);
    }

    @Override
    public String printSound(){
        return "Cit Cit";
    }
}

abstract class hewanLaut extends hewan{
    double depth;
    public hewanLaut(String name,int age,String food,double depth){
        super(name,age,food);
        this.depth = depth;
    }

    public void move(){
        System.out.println("Berenang");
    }

    @Override
    public String printData(){
        return super.printData() + "\nKedalaman    : " + depth + " meter";
    }
}

class Ikan extends hewanLaut{
    public Ikan(String name, int age, String food, double depth){
        super(name, age, food, depth);
    }

    @Override
    public String printSound(){
        return "Blub Blub";
    }
    
}
class Hiu extends hewanLaut{
    public Hiu(String name, int age, String food, double depth){
        super(name, age, food, depth);
    }
    
    @Override
    public String printSound(){
        return "Splash";
    }
    
}
class Paus extends hewanLaut{
    public Paus(String name, int age, String food, double depth){
        super(name, age, food, depth);
    }
    
    @Override
    public String printSound(){
        return "Whistle";
    }
    
}

abstract class hewanUdara extends hewan{
    double wingSpan;
    public hewanUdara(String name,int age,String food,double wingSpan){
        super(name,age,food);
        this.wingSpan = wingSpan;
    }

    public void move(){
        System.out.println("Terbang");
    }

    @Override
    public String printData(){
        return super.printData() + "\nPanjang Sayap : " + wingSpan + " meter";
    }
}

class Burung extends hewanUdara{
    public Burung(String name, int age, String food, double wingSpan){
        super(name, age, food, wingSpan);
    }

    @Override
    public String printSound(){
        return "Cuit Cuit";
    }
}
class Elang extends hewanUdara{
    public Elang(String name, int age, String food, double wingSpan){
        super(name, age, food, wingSpan);
    }

    @Override
    public String printSound(){
        return "Screech";
    }
}
class Bebek extends hewanUdara{
    public Bebek(String name, int age, String food, double wingSpan){
        super(name, age, food, wingSpan);
    }

    @Override
    public String printSound(){
        return "Kwek Kwek";
    }
}


public class kebunBinatang{
    public static void main(String[] args){
        hewan[] daftarHewan = new hewan[] {
            new Anjing("Doggy", 3, "Tulang", 4),
            new Kucing("Milo", 2, "Ikan", 4),
            new Tikus("Jerry", 1, "Keju", 4),
            new Ikan("Nemo", 1, "Plankton", 15.0),
            new Hiu("Megalo", 10, "Daging", 500.0),
            new Paus("Bluey", 20, "Krill", 1000.0),
            new Burung("Pipit", 1, "Biji-bijian", 0.2),
            new Elang("Garuda", 5, "Daging", 2.1),
            new Bebek("Donald", 2, "Dedak", 0.8)
        };
        for (hewan h : daftarHewan) {
            System.out.println(h.printData());
            System.out.println("Suara         : " + h.printSound());
        System.out.println("----------------------------------------");
        }
    }
}