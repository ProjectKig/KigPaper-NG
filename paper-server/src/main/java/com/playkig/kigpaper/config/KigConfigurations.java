package com.playkig.kigpaper.config;

import io.papermc.paper.configuration.ConfigurationPart;
import io.papermc.paper.configuration.Configurations;
import io.papermc.paper.configuration.serializer.*;
import io.papermc.paper.configuration.serializer.collection.map.MapSerializer;
import io.papermc.paper.configuration.type.BooleanOrDefault;
import io.papermc.paper.configuration.type.number.DoubleOr;
import io.papermc.paper.configuration.type.number.IntOr;
import io.papermc.paper.configuration.type.number.LongOr;
import io.papermc.paper.configuration.type.time.DateTimeFormatterOrDefault;
import net.minecraft.server.dedicated.DedicatedServer;
import org.geysermc.configurate.yaml.YamlConfigurationLoader;
import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.ConfigurateException;
import org.spongepowered.configurate.ConfigurationOptions;

import java.lang.reflect.Type;
import java.nio.file.Path;

import static io.leangen.geantyref.GenericTypeReflector.erase;

public class KigConfigurations extends Configurations<KigPaperConfig, Void> {
  public KigConfigurations(final Path globalFolder) {
    super(globalFolder, KigPaperConfig.class, Void.class, "kig-paper.yml",
            "kig-world-defaults.yml", "kig-world.yml");
  }

  public void reloadConfigs(DedicatedServer server) {
    try {
      this.initializeGlobalConfiguration(createGlobalContextMap(server).build(), reloader(this.globalConfigClass, KigPaperConfig.get()));
    } catch (Exception ex) {
      throw new RuntimeException("Could not reload KigPaper configuration files", ex);
    }
  }

  @Override
  public @NonNull KigPaperConfig initializeGlobalConfiguration(@NonNull DedicatedServer server) throws ConfigurateException {
    KigPaperConfig config = super.initializeGlobalConfiguration(server);
    KigPaperConfig.setInstance(config);
    return config;
  }

  @Override
  protected boolean isConfigType(Type type) {
    return ConfigurationPart.class.isAssignableFrom(erase(type));
  }

  @Override
  protected int globalConfigVersion() {
    return 0;
  }

  @Override
  protected int worldConfigVersion() {
    return 0;
  }

  @Override
  protected YamlConfigurationLoader.Builder createLoaderBuilder() {
    return super.createLoaderBuilder()
            .defaultOptions(KigConfigurations::defaultOptions);
  }

  private static ConfigurationOptions defaultOptions(ConfigurationOptions options) {
    return options.serializers(builder -> builder
            .register(MapSerializer.TYPE, new MapSerializer(false))
            .register(new EnumValueSerializer())
            .register(new ComponentSerializer())
            .register(FloatSerializer.INSTANCE)
            .register(IntOr.Default.SERIALIZER)
            .register(IntOr.Disabled.SERIALIZER)
            .register(LongOr.Default.SERIALIZER)
            .register(DoubleOr.Default.SERIALIZER)
            .register(DoubleOr.Disabled.SERIALIZER)
            .register(BooleanOrDefault.class, BooleanOrDefault.SERIALIZER)
            .register(io.papermc.paper.configuration.type.time.Duration.SERIALIZER)
            .register(io.papermc.paper.configuration.type.time.DurationOrDisabled.SERIALIZER)
            .register(NbtPathSerializer.SERIALIZER)
            .register(IdentifierSerializer.INSTANCE)
            .register(DateTimeFormatterOrDefault.class, DateTimeFormatterOrDefault.SERIALIZER)
    );
  }
}