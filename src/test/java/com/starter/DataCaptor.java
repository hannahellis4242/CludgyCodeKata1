package com.starter;

import java.io.IOException;

public class DataCaptor implements DataPort {
  private DataPort delegate;
  private Snapshot snapshot;

  public DataCaptor(DataPort delegate, Snapshot snapshot) {
    this.delegate = delegate;
    this.snapshot = snapshot;
  }

  @Override
  public String read(String url) throws IOException, InterruptedException {
    if (snapshot.refresh()) {
      final String out = delegate.read(url);
      snapshot.write(url, out);
      return out;
    }
    return snapshot.read(url);
  }
}
