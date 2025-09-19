package com.starter;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class SnapshotWrite implements SnapshotOld {
  private Map<String, String> cache;
  private File file;
  private ObjectMapper mapper;

  private void initCache(String test) {

    mapper = new ObjectMapper();
    Path path = Paths.get(".snapshots", test + ".json");
    file = path.toFile();
    // ensure paths required exist
    if (!file.getParentFile().exists()) {
      file.getParentFile().mkdirs();
    }
    cache = new HashMap<>();
  }

  public SnapshotWrite(String test) {
    initCache(test);
  }

  @Override
  public void write(String name, String snapshot) {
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
    return "";
  }

  @Override
  public boolean refresh() {
    return true;
  }
}
