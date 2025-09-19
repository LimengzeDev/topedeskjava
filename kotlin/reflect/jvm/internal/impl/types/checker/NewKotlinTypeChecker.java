package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

public interface NewKotlinTypeChecker extends KotlinTypeChecker {
   Companion Companion = NewKotlinTypeChecker.Companion.$$INSTANCE;

   KotlinTypeRefiner getKotlinTypeRefiner();

   OverridingUtil getOverridingUtil();

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();
      private static final NewKotlinTypeCheckerImpl Default;

      static {
         Default = new NewKotlinTypeCheckerImpl((KotlinTypeRefiner)KotlinTypeRefiner.Default.INSTANCE, (KotlinTypePreparator)null, 2, (DefaultConstructorMarker)null);
      }

      private Companion() {
      }

      public final NewKotlinTypeCheckerImpl getDefault() {
         return Default;
      }
   }
}
