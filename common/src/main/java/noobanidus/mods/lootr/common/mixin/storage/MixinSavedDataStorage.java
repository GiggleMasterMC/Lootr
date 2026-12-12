package noobanidus.mods.lootr.common.mixin.storage;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.level.storage.SavedDataStorage;
import noobanidus.mods.lootr.common.data.Section;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;
import java.util.Optional;

@Mixin(SavedDataStorage.class)
public class MixinSavedDataStorage {
  @WrapOperation(method = "set", at = @At(value = "INVOKE",
      target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"))
  private Object lootr$invalidateReplacedSection(Map<?, ?> cache, Object key, Object value, Operation<Object> put) {
    Object previous = put.call(cache, key, value);
    if (previous instanceof Optional<?> oldData && oldData.orElse(null) instanceof Section section
        && ((Optional<?>) value).orElse(null) != section) {
      section.invalidateStorage();
    }
    return previous;
  }
}
