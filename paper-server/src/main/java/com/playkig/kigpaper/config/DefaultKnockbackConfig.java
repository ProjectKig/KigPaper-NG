package com.playkig.kigpaper.config;

import io.papermc.paper.configuration.ConfigurationPart;

public class DefaultKnockbackConfig extends ConfigurationPart implements KnockbackConfig {
  public double horizontalMultiplier = 1.0;
  public double verticalMultiplier = 1.0;
  public double extraHorizontalMultiplier = 1.0;
  public double extraVerticalMultiplier = 1.0;
  public double friction = 2.0;

  @Override
  public double horizontalMult() {
    return horizontalMultiplier;
  }

  @Override
  public double verticalMult() {
    return verticalMultiplier;
  }

  @Override
  public double extraHorizontalMult() {
    return extraHorizontalMultiplier;
  }

  @Override
  public double extraVerticalMult() {
    return extraVerticalMultiplier;
  }

  @Override
  public double friction() {
    return friction;
  }
}
