package com.autoheal.demo.eval;

public class RetryBackoffCalculator {

  public long computeDelayMs(int attempt, long baseDelayMs, long maxDelayMs) {
    if (attempt < 0 || baseDelayMs < 0 || maxDelayMs < 0) {
      throw new IllegalArgumentException("Arguments must be non-negative");
    }
    long multiplier = 1L << attempt;
    return baseDelayMs * multiplier;
  }
}
