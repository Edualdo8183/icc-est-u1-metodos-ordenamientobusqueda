import controllers.Controller;
import controllers.SearchMethods;
import controllers.SortingMethods;
import views.View;

public class App {
    public static void main(String[] args) {
        View view = new View();
        SortingMethods sorting = new SortingMethods();
        SearchMethods searching = new SearchMethods();

        Controller controller = new Controller(view, sorting, searching);
        controller.start();
    }
}
