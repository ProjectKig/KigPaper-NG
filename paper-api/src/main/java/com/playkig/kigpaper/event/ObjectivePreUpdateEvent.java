package com.playkig.kigpaper.event;

import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.scoreboard.Criteria;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

/// Fired when an objective is about to be updated for some or all scoreboards
public class ObjectivePreUpdateEvent extends Event implements Cancellable {
  private static final HandlerList HANDLER_LIST = new HandlerList();

  private final Criteria criteria;
  private final @Nullable Entity entity;
  private String name;
  private boolean nameChanged;
  private boolean cancel;

  public ObjectivePreUpdateEvent(Criteria criteria, String name, Entity entity) {
    this.criteria = criteria;
    this.name = name;
    this.entity = entity;
  }

  public Criteria getCriteria() {
    return criteria;
  }

  public @Nullable Entity getEntity() {
    return entity;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
    this.nameChanged = true;
  }

  public boolean isNameChanged() {
    return nameChanged;
  }

  @Override
  public boolean isCancelled() {
    return cancel;
  }

  @Override
  public void setCancelled(boolean cancel) {
    this.cancel = cancel;
  }

  @Override
  public @NotNull HandlerList getHandlers() {
    return HANDLER_LIST;
  }

  public static HandlerList getHandlerList() {
    return HANDLER_LIST;
  }
}
