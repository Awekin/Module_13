import java.io.IOException;

class Main {
    static void main() throws IOException {
        UserService service = new UserService();

        String postResponse = service.createUser("src/user.json");
        System.out.println(postResponse + "\n");

        String putResponse = service.putUser("src/user2.json", 10);
        System.out.println(putResponse + "\n");

        boolean deleted = service.deleteUser(5);
        System.out.println("Видалено: " + deleted + "\n");

        String getResponse = service.getUsers();
        System.out.println(getResponse + "\n");

        String getUserIdResponse = service.getUserByID(1);
        System.out.println(getUserIdResponse + "\n");

        String getUserResponse = service.getUserByUsername("Antonette");
        System.out.println(getUserResponse + "\n");

        String getUserResponseNotFound = service.getUserByUsername("Antonette123123");
        System.out.println(getUserResponseNotFound + "\n");

        // Завдання 2

        String comments = service.getLastComments(1);
        System.out.println("Готово, збережено у файл." + "\n");

        // 3

        String openTodos = service.getTodos(1);
    }
}