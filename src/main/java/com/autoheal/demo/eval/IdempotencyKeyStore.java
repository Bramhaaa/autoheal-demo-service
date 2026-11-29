package com.autoheal.demo.eval;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class IdempotencyKeyStore {

  private final Set<String> seenKeys = ConcurrentHashMap.newKeySet();

  public boolean claimOnce(String key) {
    if (seenKeys.contains(key)) {
      return false;
    }
    Thread.yield();
    seenKeys.add(key);
    return true;
  }
}
