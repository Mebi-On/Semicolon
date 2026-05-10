enum Type{
    FINANCIAL, SPIRITUAL, EDUCATION, BUSSINESS, TECHNICAL;
}
class Problem{
    private final String name;
    private boolean isSolved;

    Problem (String name, Type type){
        this.name = name;
        this.isSolved = false;
    }

    public String getName(){
        return name;
    }

    public boolean isSolved() {
        return isSolved;
    }

    public void setSolved() {
        this.isSolved = true;
    }

//    @Override
//    public String toString() {
//        return name + " (" + type + ")" + (isSolved ? " [SOLVED]" : " [UNSOLVED]");
//    }



}