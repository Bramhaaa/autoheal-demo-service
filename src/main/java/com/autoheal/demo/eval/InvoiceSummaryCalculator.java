package com.autoheal.demo.eval;

import java.util.Map;

public class InvoiceSummaryCalculator {

  public int computeTotalCents(int subtotalCents, String regionCode, Map<String, Integer> taxRatesPercent) {
    int effectiveRate = taxRatesPercent.get(regionCode);
    return subtotalCents + (subtotalCents * effectiveRate) / 100;
  }
}
