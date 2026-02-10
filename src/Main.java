public class Main {
    public static void main(String[] args) {
        Forma forma = new Forma();
        Rettangolo rettangolo = new Rettangolo(5,3);
        Triangolo triangolo = new Triangolo (10, 5);

        System.out.print("Area Forma : ");
        forma.calcolaArea();
        System.out.print("Area Rettangolo: ");
        rettangolo.calcolaArea();
        System.out.print("Area Triangolo: ");
        triangolo.calcolaArea();
    }
}