package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class NewKotlinTypeCheckerImpl implements NewKotlinTypeChecker {
   private final KotlinTypePreparator kotlinTypePreparator;
   private final KotlinTypeRefiner kotlinTypeRefiner;
   private final OverridingUtil overridingUtil;

   public NewKotlinTypeCheckerImpl(KotlinTypeRefiner var1, KotlinTypePreparator var2) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      Intrinsics.checkNotNullParameter(var2, "kotlinTypePreparator");
      super();
      this.kotlinTypeRefiner = var1;
      this.kotlinTypePreparator = var2;
      OverridingUtil var3 = OverridingUtil.createWithTypeRefiner(this.getKotlinTypeRefiner());
      Intrinsics.checkNotNullExpressionValue(var3, "createWithTypeRefiner(kotlinTypeRefiner)");
      this.overridingUtil = var3;
   }

   // $FF: synthetic method
   public NewKotlinTypeCheckerImpl(KotlinTypeRefiner var1, KotlinTypePreparator var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = (KotlinTypePreparator)KotlinTypePreparator.Default.INSTANCE;
      }

      this(var1, var2);
   }

   public boolean equalTypes(KotlinType var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      KotlinTypeRefiner var3 = this.getKotlinTypeRefiner();
      return this.equalTypes(ClassicTypeCheckerStateKt.createClassicTypeCheckerState$default(false, false, (ClassicTypeSystemContext)null, this.getKotlinTypePreparator(), var3, 6, (Object)null), var1.unwrap(), var2.unwrap());
   }

   public final boolean equalTypes(TypeCheckerState var1, UnwrappedType var2, UnwrappedType var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "a");
      Intrinsics.checkNotNullParameter(var3, "b");
      return AbstractTypeChecker.INSTANCE.equalTypes(var1, (KotlinTypeMarker)var2, (KotlinTypeMarker)var3);
   }

   public KotlinTypePreparator getKotlinTypePreparator() {
      return this.kotlinTypePreparator;
   }

   public KotlinTypeRefiner getKotlinTypeRefiner() {
      return this.kotlinTypeRefiner;
   }

   public OverridingUtil getOverridingUtil() {
      return this.overridingUtil;
   }

   public boolean isSubtypeOf(KotlinType var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "subtype");
      Intrinsics.checkNotNullParameter(var2, "supertype");
      KotlinTypeRefiner var3 = this.getKotlinTypeRefiner();
      return this.isSubtypeOf(ClassicTypeCheckerStateKt.createClassicTypeCheckerState$default(true, false, (ClassicTypeSystemContext)null, this.getKotlinTypePreparator(), var3, 6, (Object)null), var1.unwrap(), var2.unwrap());
   }

   public final boolean isSubtypeOf(TypeCheckerState var1, UnwrappedType var2, UnwrappedType var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superType");
      return AbstractTypeChecker.isSubtypeOf$default(AbstractTypeChecker.INSTANCE, var1, (KotlinTypeMarker)var2, (KotlinTypeMarker)var3, false, 8, (Object)null);
   }
}
