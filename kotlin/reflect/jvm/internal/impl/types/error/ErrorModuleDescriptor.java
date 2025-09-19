package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ErrorModuleDescriptor implements ModuleDescriptor {
   public static final ErrorModuleDescriptor INSTANCE = new ErrorModuleDescriptor();
   private static final List<ModuleDescriptor> allDependencyModules;
   private static final Set<ModuleDescriptor> allExpectedByModules;
   private static final KotlinBuiltIns builtIns;
   private static final List<ModuleDescriptor> expectedByModules;
   private static final Name stableName;

   static {
      Name var0 = Name.special(ErrorEntity.ERROR_MODULE.getDebugText());
      Intrinsics.checkNotNullExpressionValue(var0, "special(ErrorEntity.ERROR_MODULE.debugText)");
      stableName = var0;
      allDependencyModules = CollectionsKt.emptyList();
      expectedByModules = CollectionsKt.emptyList();
      allExpectedByModules = SetsKt.emptySet();
      builtIns = (KotlinBuiltIns)DefaultBuiltIns.Companion.getInstance();
   }

   private ErrorModuleDescriptor() {
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      return null;
   }

   public Annotations getAnnotations() {
      return Annotations.Companion.getEMPTY();
   }

   public KotlinBuiltIns getBuiltIns() {
      return builtIns;
   }

   public <T> T getCapability(ModuleCapability<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "capability");
      return null;
   }

   public DeclarationDescriptor getContainingDeclaration() {
      return null;
   }

   public List<ModuleDescriptor> getExpectedByModules() {
      return expectedByModules;
   }

   public Name getName() {
      return this.getStableName();
   }

   public DeclarationDescriptor getOriginal() {
      return (DeclarationDescriptor)this;
   }

   public PackageViewDescriptor getPackage(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      throw new IllegalStateException("Should not be called!");
   }

   public Name getStableName() {
      return stableName;
   }

   public Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return (Collection)CollectionsKt.emptyList();
   }

   public boolean shouldSeeInternalsOf(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "targetModule");
      return false;
   }
}
