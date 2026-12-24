package entities;

public class Student {
    public String name;
    public double notaA;
    public double notaB;
    public double notaC;

    public double notaCalc() {
        return notaA + notaB + notaC;
    }

    public double missing() {
        return 60.0 - notaCalc();
    }

    public String aprove() {
        if (notaCalc() >= 60.00) {
            return "PASS";
        } else {
            return "FAILED";
        }
    }

    @Override
    public String toString() {
        String texto = "FINAL GRADE = " + String.format("%.2f", notaCalc()) + "\n" + aprove();

        if (notaCalc() < 60.00) {
            texto += "\nMISSING " + String.format("%.2f", missing()) + " POINTS";
        }

        return texto;
    }
}
