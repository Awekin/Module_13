import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserService {

    // -------- 1. createUser --------
    public String createUser(String filePath) throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/users");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setDoOutput(true);

        byte[] fileBytes = Files.readAllBytes(new File(filePath).toPath());

        OutputStream outputStream = connection.getOutputStream();
        outputStream.write(fileBytes);
        outputStream.close();

        int responseCode = connection.getResponseCode();
        System.out.println("POST response code: " + responseCode);

        if (responseCode >= 200 && responseCode < 300) {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            return response.toString();
        } else {
            return "error: " + responseCode;
        }
    }

    // -------- 2. putUser --------
    public String putUser(String filePath, int id) throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/users/" + id);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("PUT");

        connection.setRequestProperty("Content-Type", "application/json");
        connection.setDoOutput(true);

        byte[] fileBytes = Files.readAllBytes(new File(filePath).toPath());

        OutputStream outputStream = connection.getOutputStream();
        outputStream.write(fileBytes);
        outputStream.close();

        int responseCode = connection.getResponseCode();
        System.out.println("PUT response code: " + responseCode);

        if (responseCode >= 200 && responseCode < 300) {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            return response.toString();
        } else {
            return "error: " + responseCode;
        }
    }

    // -------- 3. deleteUser --------
    public boolean deleteUser(int id) throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/users/" + id);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("DELETE");

        int responseCode = connection.getResponseCode();
        System.out.println("DELETE response code: " + responseCode);

        return responseCode >= 200 && responseCode < 300;
    }

    // -------- 4. getUsers --------
    public String getUsers() throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/users");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        int responseCode = connection.getResponseCode();

        System.out.println("GET response code: " + responseCode);
        // ------------------------------------------------------
        if (responseCode >= 200 && responseCode < 300) {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            return response.toString();
        } else {
            return "error: " + responseCode;
        }

    }

    // -------- 5. getUserByID --------
    public String getUserByID(int id) throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/users/" + id);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        int responseCode = connection.getResponseCode();

        System.out.println("GET User response code: " + responseCode);
        // ------------------------------------------------------
        if (responseCode >= 200 && responseCode < 300) {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            return response.toString();
        } else {
            return "error: " + responseCode;
        }
    }

    // -------- 6. getUserByUsername --------
    public String getUserByUsername(String username) throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/users?username=" + username);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        int responseCode = connection.getResponseCode();

        System.out.println("GET response code: " + responseCode);
        if (responseCode >= 200 && responseCode < 300) {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            if (!response.toString().equals("[]")) {
                return response.toString();
            } else {
                return "error: username not found";
            }

        } else {
            return "error: " + responseCode;
        }
    }

    // ----------- завдання 2 ------------

    // -------- 7. getLastComments --------
    public String getLastComments(int userId) throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/users/" + userId + "/posts");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        int responseCode = connection.getResponseCode();

        System.out.println("GET posts response code: " + responseCode);
        if (responseCode < 200 || responseCode >= 300) {
            return "error: " + responseCode;
        }

        BufferedReader postsReader = new BufferedReader(
                new InputStreamReader(connection.getInputStream()));
        StringBuilder postsResponse = new StringBuilder();
        String postsLine;
        while ((postsLine = postsReader.readLine()) != null) {
            postsResponse.append(postsLine);
        }
        postsReader.close();

        Pattern pattern = Pattern.compile("\"id\":\\s*(\\d+)");
        Matcher matcher = pattern.matcher(postsResponse.toString());
        int lastPostId = Integer.MIN_VALUE;
        while (matcher.find()) {
            int id = Integer.parseInt(matcher.group(1));
            if (id > lastPostId) {
                lastPostId = id;
            }
        }

        URL commentsUrl = new URL("https://jsonplaceholder.typicode.com/posts/" + lastPostId + "/comments");
        HttpURLConnection commentsConnection = (HttpURLConnection) commentsUrl.openConnection();
        commentsConnection.setRequestMethod("GET");
        int commentsResponseCode = commentsConnection.getResponseCode();

        System.out.println("GET comments response code: " + commentsResponseCode);
        if (commentsResponseCode < 200 || commentsResponseCode >= 300) {
            return "error: " + commentsResponseCode;
        }

        BufferedReader commentsReader = new BufferedReader(
                new InputStreamReader(commentsConnection.getInputStream()));
        StringBuilder commentsResponse = new StringBuilder();
        String commentsLine;
        while ((commentsLine = commentsReader.readLine()) != null) {
            commentsResponse.append(commentsLine);
        }
        commentsReader.close();

        System.out.println(commentsResponse);

        String fileName = "user-" + userId + "-post-" + lastPostId + "-comments.json";
        Files.writeString(Path.of(fileName), commentsResponse.toString());

        return commentsResponse.toString();
    }

    // Завдання 3

    // -------- 8. getTodos --------
    public String getTodos(int userId) throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/users/" + userId + "/todos");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        int responseCode = connection.getResponseCode();

        System.out.println("GET posts response code: " + responseCode);
        if (responseCode < 200 || responseCode >= 300) {
            return "error: " + responseCode;
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream()));
        StringBuilder response = new StringBuilder();
        String commentsLine;
        while ((commentsLine = reader.readLine()) != null) {
            response.append(commentsLine);
        }
        reader.close();

        Pattern objPattern = Pattern.compile("\\{[^{}]*}");
        Pattern openPattern = Pattern.compile("\"completed\":\\s*false");
        Matcher objmatcher = objPattern.matcher(response.toString());

        StringBuilder openTodos = new StringBuilder("[");
        boolean first = true;
        while (objmatcher.find()) {
            String todo = objmatcher.group();
            if (openPattern.matcher(todo).find()) {
                if (!first) {
                    openTodos.append(",");
                }
                openTodos.append(todo);
                first = false;
            }
        }
        openTodos.append("]");

        System.out.println(openTodos);
        return openTodos.toString();

    }
}