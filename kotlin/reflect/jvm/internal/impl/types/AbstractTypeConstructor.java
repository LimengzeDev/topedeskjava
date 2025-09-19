package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public abstract class AbstractTypeConstructor extends ClassifierBasedTypeConstructor {
   private final boolean shouldReportCyclicScopeWithCompanionWarning;
   private final NotNullLazyValue<Supertypes> supertypes;

   public AbstractTypeConstructor(StorageManager var1) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      super();
      this.supertypes = var1.createLazyValueWithPostCompute((Function0)(new Function0<Supertypes>(this) {
         final AbstractTypeConstructor this$0;

         {
            this.this$0 = var1;
         }

         public final Supertypes invoke() {
            return new Supertypes(this.this$0.computeSupertypes());
         }
      }), (Function1)null.INSTANCE, (Function1)(new Function1<Supertypes, Unit>(this) {
         final AbstractTypeConstructor this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Supertypes var1) {
            Intrinsics.checkNotNullParameter(var1, "supertypes");
            Collection var4 = this.this$0.getSupertypeLoopChecker().findLoopsInSupertypesAndDisconnect((TypeConstructor)this.this$0, var1.getAllSupertypes(), (Function1)(new Function1<TypeConstructor, Iterable<? extends KotlinType>>(this.this$0) {
               final AbstractTypeConstructor this$0;

               {
                  this.this$0 = var1;
               }

               public final Iterable<KotlinType> invoke(TypeConstructor var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  return (Iterable)this.this$0.computeNeighbours(var1, false);
               }
            }), (Function1)(new Function1<KotlinType, Unit>(this.this$0) {
               final AbstractTypeConstructor this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(KotlinType var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  this.this$0.reportSupertypeLoopError(var1);
               }
            }));
            boolean var2 = var4.isEmpty();
            List var5 = null;
            List var7;
            if (var2) {
               KotlinType var3 = this.this$0.defaultSupertypeIfEmpty();
               if (var3 != null) {
                  var7 = CollectionsKt.listOf(var3);
               } else {
                  var7 = null;
               }

               List var8 = var7;
               if (var7 == null) {
                  var8 = CollectionsKt.emptyList();
               }

               var4 = (Collection)var8;
            }

            if (this.this$0.getShouldReportCyclicScopeWithCompanionWarning()) {
               this.this$0.getSupertypeLoopChecker().findLoopsInSupertypesAndDisconnect((TypeConstructor)this.this$0, var4, (Function1)(new Function1<TypeConstructor, Iterable<? extends KotlinType>>(this.this$0) {
                  final AbstractTypeConstructor this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Iterable<KotlinType> invoke(TypeConstructor var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     return (Iterable)this.this$0.computeNeighbours(var1, true);
                  }
               }), (Function1)(new Function1<KotlinType, Unit>(this.this$0) {
                  final AbstractTypeConstructor this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(KotlinType var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     this.this$0.reportScopesLoopError(var1);
                  }
               }));
            }

            AbstractTypeConstructor var6 = this.this$0;
            var7 = var5;
            if (var4 instanceof List) {
               var7 = (List)var4;
            }

            var5 = var7;
            if (var7 == null) {
               var5 = CollectionsKt.toList((Iterable)var4);
            }

            var1.setSupertypesWithoutCycles(var6.processSupertypesWithoutCycles(var5));
         }
      }));
   }

   private final Collection<KotlinType> computeNeighbours(TypeConstructor var1, boolean var2) {
      AbstractTypeConstructor var3;
      if (var1 instanceof AbstractTypeConstructor) {
         var3 = (AbstractTypeConstructor)var1;
      } else {
         var3 = null;
      }

      Collection var4;
      if (var3 != null) {
         List var5 = CollectionsKt.plus(((Supertypes)var3.supertypes.invoke()).getAllSupertypes(), (Iterable)var3.getAdditionalNeighboursInSupertypeGraph(var2));
         if (var5 != null) {
            var4 = (Collection)var5;
            return var4;
         }
      }

      var4 = var1.getSupertypes();
      Intrinsics.checkNotNullExpressionValue(var4, "supertypes");
      return var4;
   }

   protected abstract Collection<KotlinType> computeSupertypes();

   protected KotlinType defaultSupertypeIfEmpty() {
      return null;
   }

   protected Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(boolean var1) {
      return (Collection)CollectionsKt.emptyList();
   }

   protected boolean getShouldReportCyclicScopeWithCompanionWarning() {
      return this.shouldReportCyclicScopeWithCompanionWarning;
   }

   protected abstract SupertypeLoopChecker getSupertypeLoopChecker();

   public List<KotlinType> getSupertypes() {
      return ((Supertypes)this.supertypes.invoke()).getSupertypesWithoutCycles();
   }

   protected List<KotlinType> processSupertypesWithoutCycles(List<KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var1, "supertypes");
      return var1;
   }

   public TypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return (TypeConstructor)(new ModuleViewTypeConstructor(this, var1));
   }

   protected void reportScopesLoopError(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
   }

   protected void reportSupertypeLoopError(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
   }

   private final class ModuleViewTypeConstructor implements TypeConstructor {
      private final KotlinTypeRefiner kotlinTypeRefiner;
      private final Lazy refinedSupertypes$delegate;
      final AbstractTypeConstructor this$0;

      public ModuleViewTypeConstructor(AbstractTypeConstructor var1, KotlinTypeRefiner var2) {
         Intrinsics.checkNotNullParameter(var2, "kotlinTypeRefiner");
         this.this$0 = var1;
         super();
         this.kotlinTypeRefiner = var2;
         this.refinedSupertypes$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<List<? extends KotlinType>>(this, var1) {
            final ModuleViewTypeConstructor this$0;
            final AbstractTypeConstructor this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final List<KotlinType> invoke() {
               return KotlinTypeRefinerKt.refineTypes(this.this$0.kotlinTypeRefiner, (Iterable)this.this$1.getSupertypes());
            }
         }));
      }

      private final List<KotlinType> getRefinedSupertypes() {
         return (List)this.refinedSupertypes$delegate.getValue();
      }

      public boolean equals(Object var1) {
         return this.this$0.equals(var1);
      }

      public KotlinBuiltIns getBuiltIns() {
         KotlinBuiltIns var1 = this.this$0.getBuiltIns();
         Intrinsics.checkNotNullExpressionValue(var1, "this@AbstractTypeConstructor.builtIns");
         return var1;
      }

      public ClassifierDescriptor getDeclarationDescriptor() {
         return this.this$0.getDeclarationDescriptor();
      }

      public List<TypeParameterDescriptor> getParameters() {
         List var1 = this.this$0.getParameters();
         Intrinsics.checkNotNullExpressionValue(var1, "this@AbstractTypeConstructor.parameters");
         return var1;
      }

      public List<KotlinType> getSupertypes() {
         return this.getRefinedSupertypes();
      }

      public int hashCode() {
         return this.this$0.hashCode();
      }

      public boolean isDenotable() {
         return this.this$0.isDenotable();
      }

      public TypeConstructor refine(KotlinTypeRefiner var1) {
         Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
         return this.this$0.refine(var1);
      }

      public String toString() {
         return this.this$0.toString();
      }
   }

   private static final class Supertypes {
      private final Collection<KotlinType> allSupertypes;
      private List<? extends KotlinType> supertypesWithoutCycles;

      public Supertypes(Collection<? extends KotlinType> var1) {
         Intrinsics.checkNotNullParameter(var1, "allSupertypes");
         super();
         this.allSupertypes = var1;
         this.supertypesWithoutCycles = CollectionsKt.listOf(ErrorUtils.INSTANCE.getErrorTypeForLoopInSupertypes());
      }

      public final Collection<KotlinType> getAllSupertypes() {
         return this.allSupertypes;
      }

      public final List<KotlinType> getSupertypesWithoutCycles() {
         return this.supertypesWithoutCycles;
      }

      public final void setSupertypesWithoutCycles(List<? extends KotlinType> var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.supertypesWithoutCycles = var1;
      }
   }
}
