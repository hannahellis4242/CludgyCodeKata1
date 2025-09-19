package com.starter;

public interface SnapshotOld {
  void write(String name, String snapshot);

  String read(String name);

  boolean refresh();
}
