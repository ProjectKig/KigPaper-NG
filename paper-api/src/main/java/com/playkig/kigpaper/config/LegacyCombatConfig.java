package com.playkig.kigpaper.config;

import org.jspecify.annotations.NonNull;

public interface LegacyCombatConfig {
  boolean disableSweepingAttacks();
  boolean allowSprintCriticals();
  boolean legacyProjectiles();
  boolean legacyHitSounds();
  boolean disableDamageParticles();
  boolean airborneVerticalKnockback();
  boolean zeroDamageHits();
  boolean independentExtraKnockback();
  @NonNull KnockbackConfig knockbackConfig();
}