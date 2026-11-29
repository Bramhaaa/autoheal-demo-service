package com.autoheal.demo.eval;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class MoneySplitter {

  public List<BigDecimal> splitEvenly(BigDecimal totalAmount, int ways) {
    if (ways <= 0) {
      throw new IllegalArgumentException("ways must be positive");
    }
    BigDecimal share = totalAmount.divide(BigDecimal.valueOf(ways));
    List<BigDecimal> shares = new ArrayList<>(ways);
    for (int i = 0; i < ways; i++) {
      shares.add(share);
    }
    return shares;
  }
}
