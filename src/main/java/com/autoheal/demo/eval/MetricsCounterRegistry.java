package com.autoheal.demo.eval;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MetricsCounterRegistry {

  private final Map<String, Long> counters = new ConcurrentHashMap<>();

  public void increment(String metricName) {
    long current = counters.getOrDefault(metricName, 0L);
    counters.put(metricName, current + 1L);
  }

  public long getCount(String metricName) {
    return counters.getOrDefault(metricName, 0L);
  }
}
