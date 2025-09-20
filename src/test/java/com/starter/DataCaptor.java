package com.starter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DataCaptor implements DataPort {
  private DataPort delegate;
  private Map<String, String> cache;

  public DataCaptor(DataPort delegate) {
    this.delegate = delegate;
    cache = new HashMap<>();
  }

  @Override
  public String read(String url) throws IOException, InterruptedException {
    final String out = delegate.read(url);
    cache.put(url, out);
    return out;
  }

  public String dump() {
    return String.join(
        "\n",
        cache.entrySet().stream().map(entry -> entry.getKey() + "->" + entry.getValue()).toList());
  }
}
