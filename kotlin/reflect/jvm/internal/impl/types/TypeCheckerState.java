package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public class TypeCheckerState {
   private final boolean allowedTypeVariable;
   private int argumentsDepth;
   private final boolean isErrorTypeEqualsToAnything;
   private final boolean isStubTypeEqualsToAnything;
   private final AbstractTypePreparator kotlinTypePreparator;
   private final AbstractTypeRefiner kotlinTypeRefiner;
   private ArrayDeque<SimpleTypeMarker> supertypesDeque;
   private boolean supertypesLocked;
   private Set<SimpleTypeMarker> supertypesSet;
   private final TypeSystemContext typeSystemContext;

   public TypeCheckerState(boolean var1, boolean var2, boolean var3, TypeSystemContext var4, AbstractTypePreparator var5, AbstractTypeRefiner var6) {
      Intrinsics.checkNotNullParameter(var4, "typeSystemContext");
      Intrinsics.checkNotNullParameter(var5, "kotlinTypePreparator");
      Intrinsics.checkNotNullParameter(var6, "kotlinTypeRefiner");
      super();
      this.isErrorTypeEqualsToAnything = var1;
      this.isStubTypeEqualsToAnything = var2;
      this.allowedTypeVariable = var3;
      this.typeSystemContext = var4;
      this.kotlinTypePreparator = var5;
      this.kotlinTypeRefiner = var6;
   }

   // $FF: synthetic method
   public static final int access$getArgumentsDepth(TypeCheckerState var0) {
      return var0.argumentsDepth;
   }

   // $FF: synthetic method
   public static final void access$setArgumentsDepth(TypeCheckerState var0, int var1) {
      var0.argumentsDepth = var1;
   }

   // $FF: synthetic method
   public static Boolean addSubtypeConstraint$default(TypeCheckerState var0, KotlinTypeMarker var1, KotlinTypeMarker var2, boolean var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 4) != 0) {
            var3 = false;
         }

         return var0.addSubtypeConstraint(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
      }
   }

   public Boolean addSubtypeConstraint(KotlinTypeMarker var1, KotlinTypeMarker var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "subType");
      Intrinsics.checkNotNullParameter(var2, "superType");
      return null;
   }

   public final void clear() {
      ArrayDeque var1 = this.supertypesDeque;
      Intrinsics.checkNotNull(var1);
      var1.clear();
      Set var2 = this.supertypesSet;
      Intrinsics.checkNotNull(var2);
      var2.clear();
      this.supertypesLocked = false;
   }

   public boolean customIsSubtypeOf(KotlinTypeMarker var1, KotlinTypeMarker var2) {
      Intrinsics.checkNotNullParameter(var1, "subType");
      Intrinsics.checkNotNullParameter(var2, "superType");
      return true;
   }

   public LowerCapturedTypePolicy getLowerCapturedTypePolicy(SimpleTypeMarker var1, CapturedTypeMarker var2) {
      Intrinsics.checkNotNullParameter(var1, "subType");
      Intrinsics.checkNotNullParameter(var2, "superType");
      return TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
   }

   public final ArrayDeque<SimpleTypeMarker> getSupertypesDeque() {
      return this.supertypesDeque;
   }

   public final Set<SimpleTypeMarker> getSupertypesSet() {
      return this.supertypesSet;
   }

   public final TypeSystemContext getTypeSystemContext() {
      return this.typeSystemContext;
   }

   public final void initialize() {
      this.supertypesLocked = true;
      if (this.supertypesDeque == null) {
         this.supertypesDeque = new ArrayDeque(4);
      }

      if (this.supertypesSet == null) {
         this.supertypesSet = (Set)SmartSet.Companion.create();
      }

   }

   public final boolean isAllowedTypeVariable(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      boolean var2;
      if (this.allowedTypeVariable && this.typeSystemContext.isTypeVariableType(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final boolean isErrorTypeEqualsToAnything() {
      return this.isErrorTypeEqualsToAnything;
   }

   public final boolean isStubTypeEqualsToAnything() {
      return this.isStubTypeEqualsToAnything;
   }

   public final KotlinTypeMarker prepareType(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.kotlinTypePreparator.prepareType(var1);
   }

   public final KotlinTypeMarker refineType(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.kotlinTypeRefiner.refineType(var1);
   }

   public boolean runForkingPoint(Function1<? super ForkPointContext, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "block");
      ForkPointContext.Default var2 = new ForkPointContext.Default();
      var1.invoke(var2);
      return var2.getResult();
   }

   public interface ForkPointContext {
      void fork(Function0<Boolean> var1);

      public static final class Default implements ForkPointContext {
         private boolean result;

         public void fork(Function0<Boolean> var1) {
            Intrinsics.checkNotNullParameter(var1, "block");
            if (!this.result) {
               this.result = (Boolean)var1.invoke();
            }
         }

         public final boolean getResult() {
            return this.result;
         }
      }
   }

   public static enum LowerCapturedTypePolicy {
      private static final LowerCapturedTypePolicy[] $VALUES = $values();
      CHECK_ONLY_LOWER,
      CHECK_SUBTYPE_AND_LOWER,
      SKIP_LOWER;

      // $FF: synthetic method
      private static final LowerCapturedTypePolicy[] $values() {
         return new LowerCapturedTypePolicy[]{CHECK_ONLY_LOWER, CHECK_SUBTYPE_AND_LOWER, SKIP_LOWER};
      }
   }

   public abstract static class SupertypesPolicy {
      private SupertypesPolicy() {
      }

      // $FF: synthetic method
      public SupertypesPolicy(DefaultConstructorMarker var1) {
         this();
      }

      public abstract SimpleTypeMarker transformType(TypeCheckerState var1, KotlinTypeMarker var2);

      public abstract static class DoCustomTransform extends SupertypesPolicy {
         public DoCustomTransform() {
            super((DefaultConstructorMarker)null);
         }
      }

      public static final class LowerIfFlexible extends SupertypesPolicy {
         public static final LowerIfFlexible INSTANCE = new LowerIfFlexible();

         private LowerIfFlexible() {
            super((DefaultConstructorMarker)null);
         }

         public SimpleTypeMarker transformType(TypeCheckerState var1, KotlinTypeMarker var2) {
            Intrinsics.checkNotNullParameter(var1, "state");
            Intrinsics.checkNotNullParameter(var2, "type");
            return var1.getTypeSystemContext().lowerBoundIfFlexible(var2);
         }
      }

      public static final class None extends SupertypesPolicy {
         public static final None INSTANCE = new None();

         private None() {
            super((DefaultConstructorMarker)null);
         }

         public Void transformType(TypeCheckerState var1, KotlinTypeMarker var2) {
            Intrinsics.checkNotNullParameter(var1, "state");
            Intrinsics.checkNotNullParameter(var2, "type");
            throw new UnsupportedOperationException("Should not be called");
         }
      }

      public static final class UpperIfFlexible extends SupertypesPolicy {
         public static final UpperIfFlexible INSTANCE = new UpperIfFlexible();

         private UpperIfFlexible() {
            super((DefaultConstructorMarker)null);
         }

         public SimpleTypeMarker transformType(TypeCheckerState var1, KotlinTypeMarker var2) {
            Intrinsics.checkNotNullParameter(var1, "state");
            Intrinsics.checkNotNullParameter(var2, "type");
            return var1.getTypeSystemContext().upperBoundIfFlexible(var2);
         }
      }
   }
}
