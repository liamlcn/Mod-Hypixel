package cn.flowerinsnow.greatscrollabletooltips.util;

import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class Lazy<T> {
   private T value;
   private final Supplier<T> supplier;
   private boolean supplied;

   public Lazy(Supplier<T> supplier) {
      this.supplier = (Supplier)Objects.requireNonNull(supplier);
   }

   public T get() {
      if (this.supplied) {
         return this.value;
      } else {
         this.supplied = true;
         return this.value = (T)this.supplier.get();
      }
   }
}
