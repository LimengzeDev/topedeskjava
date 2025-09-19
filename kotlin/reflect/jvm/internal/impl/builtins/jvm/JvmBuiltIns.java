package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class JvmBuiltIns extends KotlinBuiltIns {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;")))};
   private final NotNullLazyValue customizer$delegate;
   private final Kind kind;
   private Function0<Settings> settingsComputation;

   public JvmBuiltIns(StorageManager var1, Kind var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "kind");
      super(var1);
      this.kind = var2;
      this.customizer$delegate = var1.createLazyValue((Function0)(new Function0<JvmBuiltInsCustomizer>(this, var1) {
         final StorageManager $storageManager;
         final JvmBuiltIns this$0;

         {
            this.this$0 = var1;
            this.$storageManager = var2;
         }

         public final JvmBuiltInsCustomizer invoke() {
            ModuleDescriptorImpl var1 = this.this$0.getBuiltInsModule();
            Intrinsics.checkNotNullExpressionValue(var1, "builtInsModule");
            return new JvmBuiltInsCustomizer((ModuleDescriptor)var1, this.$storageManager, (Function0)(new Function0<Settings>(this.this$0) {
               final JvmBuiltIns this$0;

               {
                  this.this$0 = var1;
               }

               public final Settings invoke() {
                  Function0 var1 = this.this$0.settingsComputation;
                  if (var1 != null) {
                     Object var2 = var1.invoke();
                     JvmBuiltIns var3 = this.this$0;
                     Settings var4 = (Settings)var2;
                     var3.settingsComputation = null;
                     return var4;
                  } else {
                     throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                  }
               }
            }));
         }
      }));
      int var3 = JvmBuiltIns.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
      if (var3 != 2) {
         if (var3 == 3) {
            this.createBuiltInsModule(true);
         }
      } else {
         this.createBuiltInsModule(false);
      }

   }

   protected AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
      return (AdditionalClassPartsProvider)this.getCustomizer();
   }

   protected List<ClassDescriptorFactory> getClassDescriptorFactories() {
      Iterable var2 = super.getClassDescriptorFactories();
      Intrinsics.checkNotNullExpressionValue(var2, "super.getClassDescriptorFactories()");
      StorageManager var1 = this.getStorageManager();
      Intrinsics.checkNotNullExpressionValue(var1, "storageManager");
      ModuleDescriptorImpl var3 = this.getBuiltInsModule();
      Intrinsics.checkNotNullExpressionValue(var3, "builtInsModule");
      return CollectionsKt.plus(var2, new JvmBuiltInClassDescriptorFactory(var1, (ModuleDescriptor)var3, (Function1)null, 4, (DefaultConstructorMarker)null));
   }

   public final JvmBuiltInsCustomizer getCustomizer() {
      return (JvmBuiltInsCustomizer)StorageKt.getValue((NotNullLazyValue)this.customizer$delegate, this, $$delegatedProperties[0]);
   }

   protected PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
      return (PlatformDependentDeclarationFilter)this.getCustomizer();
   }

   public final void initialize(ModuleDescriptor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "moduleDescriptor");
      this.setPostponedSettingsComputation((Function0)(new Function0<Settings>(var1, var2) {
         final boolean $isAdditionalBuiltInsFeatureSupported;
         final ModuleDescriptor $moduleDescriptor;

         {
            this.$moduleDescriptor = var1;
            this.$isAdditionalBuiltInsFeatureSupported = var2;
         }

         public final Settings invoke() {
            return new Settings(this.$moduleDescriptor, this.$isAdditionalBuiltInsFeatureSupported);
         }
      }));
   }

   public final void setPostponedSettingsComputation(Function0<Settings> var1) {
      Intrinsics.checkNotNullParameter(var1, "computation");
      this.settingsComputation = var1;
   }

   public static enum Kind {
      private static final Kind[] $VALUES = $values();
      FALLBACK,
      FROM_CLASS_LOADER,
      FROM_DEPENDENCIES;

      // $FF: synthetic method
      private static final Kind[] $values() {
         return new Kind[]{FROM_DEPENDENCIES, FROM_CLASS_LOADER, FALLBACK};
      }
   }

   public static final class Settings {
      private final boolean isAdditionalBuiltInsFeatureSupported;
      private final ModuleDescriptor ownerModuleDescriptor;

      public Settings(ModuleDescriptor var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "ownerModuleDescriptor");
         super();
         this.ownerModuleDescriptor = var1;
         this.isAdditionalBuiltInsFeatureSupported = var2;
      }

      public final ModuleDescriptor getOwnerModuleDescriptor() {
         return this.ownerModuleDescriptor;
      }

      public final boolean isAdditionalBuiltInsFeatureSupported() {
         return this.isAdditionalBuiltInsFeatureSupported;
      }
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[JvmBuiltIns.Kind.values().length];
         var0[JvmBuiltIns.Kind.FROM_DEPENDENCIES.ordinal()] = 1;
         var0[JvmBuiltIns.Kind.FROM_CLASS_LOADER.ordinal()] = 2;
         var0[JvmBuiltIns.Kind.FALLBACK.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
