package secao05.exercicio05.entities.application;

public class Student {
    String name;
    double grade1;
    double grade2;
    double grade3;

    public double gradeFinal() {
        return grade1 + grade2 + grade3;
    }

    public double missingPoints() {
        if (gradeFinal() < 60){
            return (60 - gradeFinal());
        } else {
            return 0.0;
        }
    }

}
