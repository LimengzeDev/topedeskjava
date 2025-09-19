package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public enum DescriptorRendererModifier {
   private static final DescriptorRendererModifier[] $VALUES;
   ACTUAL;

   public static final Set<DescriptorRendererModifier> ALL;
   public static final Set<DescriptorRendererModifier> ALL_EXCEPT_ANNOTATIONS;
   ANNOTATIONS,
   CONST;

   public static final Companion Companion;
   DATA,
   EXPECT,
   FUN,
   INLINE,
   INNER,
   LATEINIT,
   MEMBER_KIND,
   MODALITY,
   OVERRIDE,
   VALUE,
   VISIBILITY;

   private final boolean includeByDefault;

   // $FF: synthetic method
   private static final DescriptorRendererModifier[] $values() {
      return new DescriptorRendererModifier[]{VISIBILITY, MODALITY, OVERRIDE, ANNOTATIONS, INNER, MEMBER_KIND, DATA, INLINE, EXPECT, ACTUAL, CONST, LATEINIT, FUN, VALUE};
   }

   static {
      int var0 = 0;
      VISIBILITY = new DescriptorRendererModifier("VISIBILITY", 0, true);
      MODALITY = new DescriptorRendererModifier("MODALITY", 1, true);
      OVERRIDE = new DescriptorRendererModifier("OVERRIDE", 2, true);
      ANNOTATIONS = new DescriptorRendererModifier("ANNOTATIONS", 3, false);
      INNER = new DescriptorRendererModifier("INNER", 4, true);
      MEMBER_KIND = new DescriptorRendererModifier("MEMBER_KIND", 5, true);
      DATA = new DescriptorRendererModifier("DATA", 6, true);
      INLINE = new DescriptorRendererModifier("INLINE", 7, true);
      EXPECT = new DescriptorRendererModifier("EXPECT", 8, true);
      ACTUAL = new DescriptorRendererModifier("ACTUAL", 9, true);
      CONST = new DescriptorRendererModifier("CONST", 10, true);
      LATEINIT = new DescriptorRendererModifier("LATEINIT", 11, true);
      FUN = new DescriptorRendererModifier("FUN", 12, true);
      VALUE = new DescriptorRendererModifier("VALUE", 13, true);
      $VALUES = $values();
      Companion = new Companion((DefaultConstructorMarker)null);
      DescriptorRendererModifier[] var2 = values();
      Collection var3 = (Collection)(new ArrayList());

      for(int var1 = var2.length; var0 < var1; ++var0) {
         DescriptorRendererModifier var4 = var2[var0];
         if (var4.includeByDefault) {
            var3.add(var4);
         }
      }

      ALL_EXCEPT_ANNOTATIONS = CollectionsKt.toSet((Iterable)((List)var3));
      ALL = ArraysKt.toSet(values());
   }

   private DescriptorRendererModifier(boolean var3) {
      this.includeByDefault = var3;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
