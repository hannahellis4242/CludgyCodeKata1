package com.starter.Matchers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import org.hamcrest.Description;
import org.hamcrest.TypeSafeMatcher;

public class Snapshot extends TypeSafeMatcher<String> {
  private String testBankName;
  private String testName;
  private boolean refresh;
  private File file;
  private Map<String, String> cache;

  private void initCache() {
    try {
      final var mapper = new ObjectMapper();
      Path path = Paths.get(".snapshots", testBankName + ".json");
      file = path.toFile();
      if (Files.exists(path)) {
        final String content = Files.readString(path);
        cache = mapper.readValue(content, new TypeReference<Map<String, String>>() {});
        cache = new HashMap<>(cache);
      }
      // ensure paths required exist
      if (!file.getParentFile().exists()) {
        file.getParentFile().mkdirs();
      }
    } catch (IOException e) {
      e.printStackTrace();
    } finally {
      if (cache == null) {
        cache = new HashMap<>();
      }
    }
  }

  private Snapshot(String testBankName, String testName, boolean refresh) {
    this.testBankName = testBankName;
    this.testName = testName;
    this.refresh = refresh;
    initCache();
  }

  public static Snapshot snapshot(String testBankName, String testName) {
    return new Snapshot(testBankName, testName, false);
  }

  public static Snapshot snapshot(String testBankName, String testName, boolean refresh) {
    return new Snapshot(testBankName, testName, refresh);
  }

  @Override
  public void describeTo(Description description) {
    description.appendText("matches snapshot");
  }

  private void writeToCache(String value) {
    cache.put(testName, value);
    try {
      FileWriter writer = new FileWriter(file);
      writer.write(new ObjectMapper().writeValueAsString(cache));
      writer.close();
    } catch (Exception e) {
      System.err.println(e.getMessage());
    }
  }

  @Override
  protected boolean matchesSafely(String item) {
    final var expected = cache.get(testName);
    if (refresh || expected == null) {
      writeToCache(item);
      return true;
    }
    return item.equals(expected);
  }
}
