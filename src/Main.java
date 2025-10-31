//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Book warAndWorld = new Book("Война и мир", 1863, "Лев", "Толстой");
        warAndWorld.setBookAge(1867);
        System.out.println("Книга " + warAndWorld.getName() + " ,дата публикации " + warAndWorld.getBookAge() + " ,имя фамилия автора: " + warAndWorld.getAuthor().getFullName());
    }
}