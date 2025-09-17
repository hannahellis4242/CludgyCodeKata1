package com.starter;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class Main {

  private static Consumer<String> printOutputConsumer = Main::printOutput;

  public static void main(String[] args) throws IOException, InterruptedException {
    Integer index = null;
    Boolean excludeCompleted = false;
    if (args.length == 1) {
      index = Integer.parseInt(args[0]);
    }
    if (args.length == 2) {
      index = Integer.parseInt(args[0]);
      excludeCompleted = Boolean.parseBoolean(args[1]);
    }

    HttpClient client = HttpClient.newHttpClient();
    String url = "https://jsonplaceholder.typicode.com/todos";

    if (index != null) {
      url = "https://jsonplaceholder.typicode.com/todos/" + index;
    }
    HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    String out = "";
    ObjectMapper mapper = new ObjectMapper();
    if (index == null) {

      List<Map<String, Object>> lines =
          mapper.readValue(response.body(), new TypeReference<List<Map<String, Object>>>() {});

      if (excludeCompleted) {
        out += "userId,id,title\n";
      } else {
        out += "userId,id,title,completed\n";
      }

      for (int i = 0; i < lines.size(); ++i) {
        Map<String, Object> data = lines.get(i);
        String newLine = null;
        if (excludeCompleted) {
          newLine =
              String.format("%s, %s, %s", data.get("userId"), data.get("id"), data.get("title"));
        } else {
          newLine =
              String.format(
                  "%s, %s, %s, %s",
                  data.get("userId"), data.get("id"), data.get("title"), data.get("completed"));
        }
        out += newLine + "\n";
      }
    } else {
      Map<String, Object> data =
          mapper.readValue(response.body(), new TypeReference<Map<String, Object>>() {});
      if (excludeCompleted) {
        out += "userId,id,title\n";
      } else {
        out += "userId,id,title,completed\n";
      }

      String newLine = null;
      if (excludeCompleted) {
        newLine =
            String.format("%s, %s, %s", data.get("userId"), data.get("id"), data.get("title"));
      } else {
        newLine =
            String.format(
                "%s, %s, %s, %s",
                data.get("userId"), data.get("id"), data.get("title"), data.get("completed"));
      }
      out += newLine + "\n";
    }
    printOutputConsumer.accept(out);
  }

  public static void printOutput(String out) {
    System.out.println(out);
  }

  public static void setOutputConsumer(Consumer<String> value) {
    printOutputConsumer = value;
  }
}
