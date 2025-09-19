package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public class ClassTypeConstructorImpl extends AbstractClassTypeConstructor implements TypeConstructor {
   private final ClassDescriptor classDescriptor;
   private final List<TypeParameterDescriptor> parameters;
   private final Collection<KotlinType> supertypes;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "parameters";
            break;
         case 2:
            var3[0] = "supertypes";
            break;
         case 3:
            var3[0] = "storageManager";
            break;
         case 4:
         case 5:
         case 6:
         case 7:
            var3[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
            break;
         default:
            var3[0] = "classDescriptor";
      }

      if (var0 != 4) {
         if (var0 != 5) {
            if (var0 != 6) {
               if (var0 != 7) {
                  var3[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
               } else {
                  var3[1] = "getSupertypeLoopChecker";
               }
            } else {
               var3[1] = "computeSupertypes";
            }
         } else {
            var3[1] = "getDeclarationDescriptor";
         }
      } else {
         var3[1] = "getParameters";
      }

      if (var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7) {
         var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public ClassTypeConstructorImpl(ClassDescriptor var1, List<? extends TypeParameterDescriptor> var2, Collection<KotlinType> var3, StorageManager var4) {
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

      super(var4);
      this.classDescriptor = var1;
      this.parameters = Collections.unmodifiableList(new ArrayList(var2));
      this.supertypes = Collections.unmodifiableCollection(var3);
   }

   protected Collection<KotlinType> computeSupertypes() {
      Collection var1 = this.supertypes;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public ClassDescriptor getDeclarationDescriptor() {
      ClassDescriptor var1 = this.classDescriptor;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public List<TypeParameterDescriptor> getParameters() {
      List var1 = this.parameters;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   protected SupertypeLoopChecker getSupertypeLoopChecker() {
      SupertypeLoopChecker.EMPTY var1 = SupertypeLoopChecker.EMPTY.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public boolean isDenotable() {
      return true;
   }

   public String toString() {
      return DescriptorUtils.getFqName(this.classDescriptor).asString();
   }
}
