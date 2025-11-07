public class EvaluationVisitor implements Visitor {
    @Override
    public void visit(Developer developer) {
        System.out.println("Developer Evaluation: " + developer.getName());
        System.out.println("Excellent technical skills");
    }

    @Override
    public void visit(Manager manager) {
        System.out.println("Manager Evaluation: " + manager.getName());
        System.out.println("Great leadership skills");
    }

    @Override
    public void visit(Marketer marketer) {
        System.out.println("Marketer Evaluation: " + marketer.getName());
        System.out.println("Excellent creativity, molodets");
    }
}
