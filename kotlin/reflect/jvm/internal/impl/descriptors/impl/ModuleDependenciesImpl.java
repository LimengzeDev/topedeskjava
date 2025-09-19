package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

public final class ModuleDependenciesImpl implements ModuleDependencies {
   private final List<ModuleDescriptorImpl> allDependencies;
   private final Set<ModuleDescriptorImpl> allExpectedByDependencies;
   private final List<ModuleDescriptorImpl> directExpectedByDependencies;
   private final Set<ModuleDescriptorImpl> modulesWhoseInternalsAreVisible;

   public ModuleDependenciesImpl(List<ModuleDescriptorImpl> var1, Set<ModuleDescriptorImpl> var2, List<ModuleDescriptorImpl> var3, Set<ModuleDescriptorImpl> var4) {
      Intrinsics.checkNotNullParameter(var1, "allDependencies");
      Intrinsics.checkNotNullParameter(var2, "modulesWhoseInternalsAreVisible");
      Intrinsics.checkNotNullParameter(var3, "directExpectedByDependencies");
      Intrinsics.checkNotNullParameter(var4, "allExpectedByDependencies");
      super();
      this.allDependencies = var1;
      this.modulesWhoseInternalsAreVisible = var2;
      this.directExpectedByDependencies = var3;
      this.allExpectedByDependencies = var4;
   }

   public List<ModuleDescriptorImpl> getAllDependencies() {
      return this.allDependencies;
   }

   public List<ModuleDescriptorImpl> getDirectExpectedByDependencies() {
      return this.directExpectedByDependencies;
   }

   public Set<ModuleDescriptorImpl> getModulesWhoseInternalsAreVisible() {
      return this.modulesWhoseInternalsAreVisible;
   }
}
