public class Main {
    public static void main(String[] args) {
        Employee developer = new Developer("Symbat");
        Employee manager = new Manager("Zhannur");
        Employee marketer = new Marketer("Gulnaz");

        Visitor evaluationVisitor = new EvaluationVisitor();

        developer.accept(evaluationVisitor);
        manager.accept(evaluationVisitor);
        marketer.accept(evaluationVisitor);
    }
}

