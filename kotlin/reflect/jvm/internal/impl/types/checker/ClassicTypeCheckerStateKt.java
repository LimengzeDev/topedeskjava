package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

public final class ClassicTypeCheckerStateKt {
   public static final TypeCheckerState createClassicTypeCheckerState(boolean var0, boolean var1, ClassicTypeSystemContext var2, KotlinTypePreparator var3, KotlinTypeRefiner var4) {
      Intrinsics.checkNotNullParameter(var2, "typeSystemContext");
      Intrinsics.checkNotNullParameter(var3, "kotlinTypePreparator");
      Intrinsics.checkNotNullParameter(var4, "kotlinTypeRefiner");
      return new TypeCheckerState(var0, var1, true, (TypeSystemContext)var2, (AbstractTypePreparator)var3, (AbstractTypeRefiner)var4);
   }

   // $FF: synthetic method
   public static TypeCheckerState createClassicTypeCheckerState$default(boolean var0, boolean var1, ClassicTypeSystemContext var2, KotlinTypePreparator var3, KotlinTypeRefiner var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var1 = true;
      }

      if ((var5 & 4) != 0) {
         var2 = (ClassicTypeSystemContext)SimpleClassicTypeSystemContext.INSTANCE;
      }

      if ((var5 & 8) != 0) {
         var3 = (KotlinTypePreparator)KotlinTypePreparator.Default.INSTANCE;
      }

      if ((var5 & 16) != 0) {
         var4 = (KotlinTypeRefiner)KotlinTypeRefiner.Default.INSTANCE;
      }

      return createClassicTypeCheckerState(var0, var1, var2, var3, var4);
   }
}
