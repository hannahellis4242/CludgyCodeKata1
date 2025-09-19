package com.starter;

public interface Snapshot {
  void write(String name, String snapshot);

  String read(String name);

  boolean refresh();
}
