package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionInterfacePackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.text.StringsKt;

public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory {
   private final ModuleDescriptor module;
   private final StorageManager storageManager;

   public BuiltInFictitiousFunctionClassFactory(StorageManager var1, ModuleDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "module");
      super();
      this.storageManager = var1;
      this.module = var2;
   }

   public ClassDescriptor createClass(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      if (!var1.isLocal() && !var1.isNestedClass()) {
         String var3 = var1.getRelativeClassName().asString();
         Intrinsics.checkNotNullExpressionValue(var3, "classId.relativeClassName.asString()");
         if (!StringsKt.contains$default((CharSequence)var3, (CharSequence)"Function", false, 2, (Object)null)) {
            return null;
         } else {
            FqName var7 = var1.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(var7, "classId.packageFqName");
            FunctionClassKind.Companion.KindWithArity var4 = FunctionClassKind.Companion.parseClassName(var3, var7);
            if (var4 == null) {
               return null;
            } else {
               FunctionClassKind var10 = var4.component1();
               int var2 = var4.component2();
               Iterable var12 = (Iterable)this.module.getPackage(var7).getFragments();
               Collection var8 = (Collection)(new ArrayList());
               Iterator var13 = var12.iterator();

               Object var5;
               while(var13.hasNext()) {
                  var5 = var13.next();
                  if (var5 instanceof BuiltInsPackageFragment) {
                     var8.add(var5);
                  }
               }

               List var14 = (List)var8;
               Iterable var15 = (Iterable)var14;
               var8 = (Collection)(new ArrayList());
               Iterator var6 = var15.iterator();

               while(var6.hasNext()) {
                  var5 = var6.next();
                  if (var5 instanceof FunctionInterfacePackageFragment) {
                     var8.add(var5);
                  }
               }

               Object var9 = (FunctionInterfacePackageFragment)CollectionsKt.firstOrNull((List)var8);
               if (var9 == null) {
                  var9 = CollectionsKt.first(var14);
               }

               BuiltInsPackageFragment var11 = (BuiltInsPackageFragment)var9;
               return (ClassDescriptor)(new FunctionClassDescriptor(this.storageManager, (PackageFragmentDescriptor)var11, var10, var2));
            }
         }
      } else {
         return null;
      }
   }

   public Collection<ClassDescriptor> getAllContributedClassesIfPossible(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      return (Collection)SetsKt.emptySet();
   }

   public boolean shouldCreateClass(FqName var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      Intrinsics.checkNotNullParameter(var2, "name");
      String var5 = var2.asString();
      Intrinsics.checkNotNullExpressionValue(var5, "name.asString()");
      boolean var4 = false;
      boolean var3;
      if (!StringsKt.startsWith$default(var5, "Function", false, 2, (Object)null) && !StringsKt.startsWith$default(var5, "KFunction", false, 2, (Object)null) && !StringsKt.startsWith$default(var5, "SuspendFunction", false, 2, (Object)null)) {
         var3 = var4;
         if (!StringsKt.startsWith$default(var5, "KSuspendFunction", false, 2, (Object)null)) {
            return var3;
         }
      }

      var3 = var4;
      if (FunctionClassKind.Companion.parseClassName(var5, var1) != null) {
         var3 = true;
      }

      return var3;
   }
}
