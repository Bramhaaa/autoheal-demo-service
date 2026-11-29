package com.autoheal.demo.eval;

import java.time.Instant;

public class CouponValidator {

  public record Coupon(String code, int discountPercent, Instant expiresAt) {}

  public boolean isApplicable(Coupon coupon, Instant now) {
    if (coupon == null || coupon.code() == null || coupon.code().isBlank()) {
      return false;
    }
    return coupon.expiresAt() != null && !now.isAfter(coupon.expiresAt());
  }
}
