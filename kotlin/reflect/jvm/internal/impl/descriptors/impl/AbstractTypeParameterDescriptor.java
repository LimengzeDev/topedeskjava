package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public abstract class AbstractTypeParameterDescriptor extends DeclarationDescriptorNonRootImpl implements TypeParameterDescriptor {
   private final NotNullLazyValue<SimpleType> defaultType;
   private final int index;
   private final boolean reified;
   private final StorageManager storageManager;
   private final NotNullLazyValue<TypeConstructor> typeConstructor;
   private final Variance variance;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         case 12:
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
            var1 = 2;
            break;
         case 12:
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "containingDeclaration";
            break;
         case 2:
            var3[0] = "annotations";
            break;
         case 3:
            var3[0] = "name";
            break;
         case 4:
            var3[0] = "variance";
            break;
         case 5:
            var3[0] = "source";
            break;
         case 6:
            var3[0] = "supertypeLoopChecker";
            break;
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
            break;
         case 12:
            var3[0] = "bounds";
            break;
         default:
            var3[0] = "storageManager";
      }

      switch (var0) {
         case 7:
            var3[1] = "getVariance";
            break;
         case 8:
            var3[1] = "getUpperBounds";
            break;
         case 9:
            var3[1] = "getTypeConstructor";
            break;
         case 10:
            var3[1] = "getDefaultType";
            break;
         case 11:
            var3[1] = "getOriginal";
            break;
         case 12:
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
            break;
         case 13:
            var3[1] = "processBoundsWithoutCycles";
            break;
         case 14:
            var3[1] = "getStorageManager";
      }

      switch (var0) {
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
            break;
         case 12:
            var3[2] = "processBoundsWithoutCycles";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
            var4 = new IllegalStateException(var2);
            break;
         case 12:
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   protected AbstractTypeParameterDescriptor(StorageManager var1, DeclarationDescriptor var2, Annotations var3, Name var4, Variance var5, boolean var6, int var7, SourceElement var8, SupertypeLoopChecker var9) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var5 == null) {
         $$$reportNull$$$0(4);
      }

      if (var8 == null) {
         $$$reportNull$$$0(5);
      }

      if (var9 == null) {
         $$$reportNull$$$0(6);
      }

      super(var2, var3, var4, var8);
      this.variance = var5;
      this.reified = var6;
      this.index = var7;
      this.typeConstructor = var1.createLazyValue(new Function0<TypeConstructor>(this, var1, var9) {
         final AbstractTypeParameterDescriptor this$0;
         final StorageManager val$storageManager;
         final SupertypeLoopChecker val$supertypeLoopChecker;

         {
            this.this$0 = var1;
            this.val$storageManager = var2;
            this.val$supertypeLoopChecker = var3;
         }

         public TypeConstructor invoke() {
            return this.this$0.new TypeParameterTypeConstructor(this.this$0, this.val$storageManager, this.val$supertypeLoopChecker);
         }
      });
      this.defaultType = var1.createLazyValue(new Function0<SimpleType>(this, var4) {
         final AbstractTypeParameterDescriptor this$0;
         final Name val$name;

         {
            this.this$0 = var1;
            this.val$name = var2;
         }

         public SimpleType invoke() {
            return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(TypeAttributes.Companion.getEmpty(), this.this$0.getTypeConstructor(), Collections.emptyList(), false, new LazyScopeAdapter(new Function0<MemberScope>(this) {
               final <undefinedtype> this$1;

               {
                  this.this$1 = var1;
               }

               public MemberScope invoke() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("Scope for type parameter ");
                  var1.append(this.this$1.val$name.asString());
                  return TypeIntersectionScope.create(var1.toString(), this.this$1.this$0.getUpperBounds());
               }
            }));
         }
      });
      this.storageManager = var1;
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitTypeParameterDescriptor(this, var2);
   }

   public SimpleType getDefaultType() {
      SimpleType var1 = (SimpleType)this.defaultType.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   public int getIndex() {
      return this.index;
   }

   public TypeParameterDescriptor getOriginal() {
      TypeParameterDescriptor var1 = (TypeParameterDescriptor)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   public StorageManager getStorageManager() {
      StorageManager var1 = this.storageManager;
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return var1;
   }

   public final TypeConstructor getTypeConstructor() {
      TypeConstructor var1 = (TypeConstructor)this.typeConstructor.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   public List<KotlinType> getUpperBounds() {
      List var1 = ((TypeParameterTypeConstructor)this.getTypeConstructor()).getSupertypes();
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   public Variance getVariance() {
      Variance var1 = this.variance;
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public boolean isCapturedFromOuterDeclaration() {
      return false;
   }

   public boolean isReified() {
      return this.reified;
   }

   protected List<KotlinType> processBoundsWithoutCycles(List<KotlinType> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   protected abstract void reportSupertypeLoopError(KotlinType var1);

   protected abstract List<KotlinType> resolveUpperBounds();

   private class TypeParameterTypeConstructor extends AbstractTypeConstructor {
      private final SupertypeLoopChecker supertypeLoopChecker;
      final AbstractTypeParameterDescriptor this$0;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4 && var0 != 5 && var0 != 8) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4 && var0 != 5 && var0 != 8) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         switch (var0) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
               var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
               break;
            case 6:
               var3[0] = "type";
               break;
            case 7:
               var3[0] = "supertypes";
               break;
            case 9:
               var3[0] = "classifier";
               break;
            default:
               var3[0] = "storageManager";
         }

         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     if (var0 != 5) {
                        if (var0 != 8) {
                           var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                        } else {
                           var3[1] = "processSupertypesWithoutCycles";
                        }
                     } else {
                        var3[1] = "getSupertypeLoopChecker";
                     }
                  } else {
                     var3[1] = "getBuiltIns";
                  }
               } else {
                  var3[1] = "getDeclarationDescriptor";
               }
            } else {
               var3[1] = "getParameters";
            }
         } else {
            var3[1] = "computeSupertypes";
         }

         switch (var0) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
               break;
            case 6:
               var3[2] = "reportSupertypeLoopError";
               break;
            case 7:
               var3[2] = "processSupertypesWithoutCycles";
               break;
            case 9:
               var3[2] = "isSameClassifier";
               break;
            default:
               var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4 && var0 != 5 && var0 != 8) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public TypeParameterTypeConstructor(AbstractTypeParameterDescriptor var1, StorageManager var2, SupertypeLoopChecker var3) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         this.this$0 = var1;
         super(var2);
         this.supertypeLoopChecker = var3;
      }

      protected Collection<KotlinType> computeSupertypes() {
         List var1 = this.this$0.resolveUpperBounds();
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }

      protected KotlinType defaultSupertypeIfEmpty() {
         return ErrorUtils.createErrorType(ErrorTypeKind.CYCLIC_UPPER_BOUNDS);
      }

      public KotlinBuiltIns getBuiltIns() {
         KotlinBuiltIns var1 = DescriptorUtilsKt.getBuiltIns(this.this$0);
         if (var1 == null) {
            $$$reportNull$$$0(4);
         }

         return var1;
      }

      public ClassifierDescriptor getDeclarationDescriptor() {
         AbstractTypeParameterDescriptor var1 = this.this$0;
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return var1;
      }

      public List<TypeParameterDescriptor> getParameters() {
         List var1 = Collections.emptyList();
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return var1;
      }

      protected SupertypeLoopChecker getSupertypeLoopChecker() {
         SupertypeLoopChecker var1 = this.supertypeLoopChecker;
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return var1;
      }

      public boolean isDenotable() {
         return true;
      }

      protected boolean isSameClassifier(ClassifierDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(9);
         }

         boolean var3 = var1 instanceof TypeParameterDescriptor;
         boolean var2 = true;
         if (!var3 || !DescriptorEquivalenceForOverrides.INSTANCE.areTypeParametersEquivalent(this.this$0, (TypeParameterDescriptor)var1, true)) {
            var2 = false;
         }

         return var2;
      }

      protected List<KotlinType> processSupertypesWithoutCycles(List<KotlinType> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         var1 = this.this$0.processBoundsWithoutCycles(var1);
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         return var1;
      }

      protected void reportSupertypeLoopError(KotlinType var1) {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         this.this$0.reportSupertypeLoopError(var1);
      }

      public String toString() {
         return this.this$0.getName().toString();
      }
   }
}
