package com.starter;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.IOException;
import org.junit.jupiter.api.Test;

public class MainTest {

  @Test
  void itRuns() throws IOException, InterruptedException {
    String[] input = {};
    assertDoesNotThrow(() -> Main.main(input));
  }

  @Test
  void itRunsAgain() throws IOException, InterruptedException {
    String[] input = {"1"};
    assertDoesNotThrow(() -> Main.main(input));
  }

  @Test
  void itRunsAgainAgain() throws IOException, InterruptedException {
    String[] input = {"1", "true"};
    assertDoesNotThrow(() -> Main.main(input));
  }
}
