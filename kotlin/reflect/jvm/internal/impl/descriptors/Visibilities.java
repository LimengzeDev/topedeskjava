package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class Visibilities {
   private static final Public DEFAULT_VISIBILITY;
   public static final Visibilities INSTANCE = new Visibilities();
   private static final Map<Visibility, Integer> ORDERED_VISIBILITIES;

   static {
      Map var0 = MapsKt.createMapBuilder();
      PrivateToThis var1 = Visibilities.PrivateToThis.INSTANCE;
      Integer var2 = 0;
      var0.put(var1, var2);
      var0.put(Visibilities.Private.INSTANCE, var2);
      Internal var3 = Visibilities.Internal.INSTANCE;
      var2 = 1;
      var0.put(var3, var2);
      var0.put(Visibilities.Protected.INSTANCE, var2);
      var0.put(Visibilities.Public.INSTANCE, 2);
      ORDERED_VISIBILITIES = MapsKt.build(var0);
      DEFAULT_VISIBILITY = Visibilities.Public.INSTANCE;
   }

   private Visibilities() {
   }

   public final Integer compareLocal$compiler_common(Visibility var1, Visibility var2) {
      Intrinsics.checkNotNullParameter(var1, "first");
      Intrinsics.checkNotNullParameter(var2, "second");
      if (var1 == var2) {
         return 0;
      } else {
         Map var3 = ORDERED_VISIBILITIES;
         Integer var4 = (Integer)var3.get(var1);
         Integer var5 = (Integer)var3.get(var2);
         if (var4 != null && var5 != null && !Intrinsics.areEqual(var4, var5)) {
            var4 = var4 - var5;
         } else {
            var4 = null;
            var5 = (Integer)null;
         }

         return var4;
      }
   }

   public final boolean isPrivate(Visibility var1) {
      Intrinsics.checkNotNullParameter(var1, "visibility");
      boolean var2;
      if (var1 != Visibilities.Private.INSTANCE && var1 != Visibilities.PrivateToThis.INSTANCE) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static final class Inherited extends Visibility {
      public static final Inherited INSTANCE = new Inherited();

      private Inherited() {
         super("inherited", false);
      }
   }

   public static final class Internal extends Visibility {
      public static final Internal INSTANCE = new Internal();

      private Internal() {
         super("internal", false);
      }
   }

   public static final class InvisibleFake extends Visibility {
      public static final InvisibleFake INSTANCE = new InvisibleFake();

      private InvisibleFake() {
         super("invisible_fake", false);
      }
   }

   public static final class Local extends Visibility {
      public static final Local INSTANCE = new Local();

      private Local() {
         super("local", false);
      }
   }

   public static final class Private extends Visibility {
      public static final Private INSTANCE = new Private();

      private Private() {
         super("private", false);
      }
   }

   public static final class PrivateToThis extends Visibility {
      public static final PrivateToThis INSTANCE = new PrivateToThis();

      private PrivateToThis() {
         super("private_to_this", false);
      }

      public String getInternalDisplayName() {
         return "private/*private to this*/";
      }
   }

   public static final class Protected extends Visibility {
      public static final Protected INSTANCE = new Protected();

      private Protected() {
         super("protected", true);
      }
   }

   public static final class Public extends Visibility {
      public static final Public INSTANCE = new Public();

      private Public() {
         super("public", true);
      }
   }

   public static final class Unknown extends Visibility {
      public static final Unknown INSTANCE = new Unknown();

      private Unknown() {
         super("unknown", false);
      }
   }
}
