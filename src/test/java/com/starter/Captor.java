package com.starter;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Captor<T> implements Consumer<T>, Supplier<Optional<T>> {
  private Optional<T> value;

  @Override
  public void accept(T t) {
    value = Optional.ofNullable(t);
  }

  @Override
  public Optional<T> get() {
    return value;
  }
}
