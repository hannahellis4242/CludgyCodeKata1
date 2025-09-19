package com.starter;

import java.io.IOException;

public interface DataPort {
  String read(String url) throws IOException, InterruptedException;
}
