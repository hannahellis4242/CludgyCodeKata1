package com.starter;

import static com.starter.Matchers.Snapshot.snapshot;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.IOException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
  private static final String testName = "MainTest";
  Captor<String> captor;

  // private static final SnapshotOld snapshot = new SnapshotFile("MainTest");
  // private static final DataCaptor dataPort = new DataCaptor(new ApiDataCore(), snapshot);

  @BeforeEach
  void setup() {
    captor = new Captor<>();
    Main.setOutputConsumer(captor);
    // Main.setDataPort(dataPort);
  }

  @AfterEach
  void teardown() throws JsonProcessingException {
    Main.setOutputConsumer((out) -> System.out.println());
  }

  @Test
  void itRuns() throws IOException, InterruptedException {
    String[] input = {};
    assertDoesNotThrow(() -> Main.main(input));
    assertThat(captor.get().isPresent(), is(true));
    assertThat(captor.get().get(), is(snapshot(testName, "itRuns")));
  }

  @Test
  void itRunsAgain() throws IOException, InterruptedException {
    String[] input = {"1"};
    assertDoesNotThrow(() -> Main.main(input));
    assertThat(captor.get().isPresent(), is(true));
    assertThat(captor.get().get(), is(snapshot(testName, "itRunsAgain")));
  }

  @Test
  void itRunsAgainAgain() throws IOException, InterruptedException {
    String[] input = {"1", "true"};
    assertDoesNotThrow(() -> Main.main(input));
    assertThat(captor.get().isPresent(), is(true));
    assertThat(captor.get().get(), is(snapshot(testName, "itRunsAgainAgain")));
  }
}
