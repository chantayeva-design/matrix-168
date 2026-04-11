package Mentor.Lesson9.ConsoleApplication;

public class UserService {

    private User[] users;
    private int size;

    public UserService() {
        users = new User[5];
        size = 0;
    }
    public void register(User user) {
        if (size == users.length) {
            resize(users.length * 2);
        }

        users[size] = user;
        size++;
    }
    private void resize(int newCapacity) {
        User[] newArray = new User[newCapacity];

        for (int i = 0; i < size; i++) {

            newArray[i] = users[i];
        }

        users = newArray;
    }
    public User[] getAll() {
        User[] result = new User[size];

        for (int i = 0; i < size; i++) {
            result[i] = users[i];
        }

        return result;
    }
    public boolean isEmpty() {
        return size == 0;
    }
}
