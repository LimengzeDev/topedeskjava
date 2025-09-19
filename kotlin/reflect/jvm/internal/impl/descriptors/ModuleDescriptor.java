package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface ModuleDescriptor extends DeclarationDescriptor {
   KotlinBuiltIns getBuiltIns();

   <T> T getCapability(ModuleCapability<T> var1);

   List<ModuleDescriptor> getExpectedByModules();

   PackageViewDescriptor getPackage(FqName var1);

   Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2);

   boolean shouldSeeInternalsOf(ModuleDescriptor var1);

   public static final class DefaultImpls {
      public static <R, D> R accept(ModuleDescriptor var0, DeclarationDescriptorVisitor<R, D> var1, D var2) {
         Intrinsics.checkNotNullParameter(var1, "visitor");
         return var1.visitModuleDeclaration(var0, var2);
      }

      public static DeclarationDescriptor getContainingDeclaration(ModuleDescriptor var0) {
         return null;
      }
   }
}
