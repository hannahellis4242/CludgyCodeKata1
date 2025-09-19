package com.starter;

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
import java.util.Optional;

public class SnapshotFile implements SnapshotOld {
  private boolean refresh;
  private Map<String, String> cache;
  private File file;
  private ObjectMapper mapper;

  private void initCache(String test) {
    try {
      mapper = new ObjectMapper();
      Path path = Paths.get(".snapshots", test + ".json");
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

  public SnapshotFile(String test) {
    initCache(test);
    refresh = false;
  }

  public SnapshotFile(String test, boolean refresh) {
    initCache(test);
    this.refresh = refresh;
  }

  @Override
  public void write(String name, String snapshot) {
    if (!refresh && cache.get(name) != null) {
      return;
    }
    cache.put(name, snapshot);
    try {
      FileWriter writer = new FileWriter(file);
      writer.write(mapper.writeValueAsString(cache));
      writer.close();
    } catch (Exception e) {
      System.err.println(e.getMessage());
    }
  }

  @Override
  public String read(String name) {
    return Optional.ofNullable(cache.get(name)).orElse("");
  }

  @Override
  public boolean refresh() {
    return refresh;
  }
}
