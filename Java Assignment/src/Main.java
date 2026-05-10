import java.util.Stack;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Stack<Integer> stack = new Stack<> ();
    List<Integer> list = new ArrayList<> ();

    ListLesson.addElement(list, 43);
    ListLesson.addElement(list, 32);
    ListLesson.printList(list);
    System.out.println(ListLesson.isEmpty(list));
    System.out.println(ListLesson.getElement(list, 1));
}