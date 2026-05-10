import java.util.ArrayList;

class Person{
    final private String name;
    private ArrayList<Problem> problems;

    Person(String name){
        this.name = name;
        this.problems = new ArrayList<>();
    }

    public String getName(){
        return name;
    }

    public ArrayList<Problem> addProblem(Problem problem){
        problems.add(problem);
        System.out.printf("%s added to %s's problems.\n",problem.getName(), name);
        return problems;
    }

    public boolean solveProblem(String problem){
        for (Problem personsProblem : problems){
            if (personsProblem.getName().toLowerCase().equals(problem.toLowerCase())
                    && !personsProblem.isSolved()){
                personsProblem.setSolved();
                System.out.printf("%s's %s problem has been solved", name, problem); // Remove Sout
                return true;
            }
            System.out.printf("Problem %s has already been solved or not here", problem); // Remove Sout
        }
        return false;
    }

    public ArrayList<Problem> recountUnsolvedProblems (){
        ArrayList<Problem> recountUnsolvedProblems = new ArrayList<>();
        for (Problem personsProblem: problems){
            if (!personsProblem.isSolved()){
                recountUnsolvedProblems.add(personsProblem);
            }
        }
        return recountUnsolvedProblems;
    }

    public void displayProblems (ArrayList<Problem> recountUnsolved){
        if (!recountUnsolved.isEmpty()){
            System.out.printf("%s problems are: \n", name);
            for (Problem personsProblem : problems){
                System.out.println(personsProblem);
            }
        }
        else{
            System.out.printf("%s has no problems", name);
        }
    }
}