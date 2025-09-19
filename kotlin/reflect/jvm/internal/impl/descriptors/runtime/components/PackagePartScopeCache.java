package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public final class PackagePartScopeCache {
   private final ConcurrentHashMap<ClassId, MemberScope> cache;
   private final ReflectKotlinClassFinder kotlinClassFinder;
   private final DeserializedDescriptorResolver resolver;

   public PackagePartScopeCache(DeserializedDescriptorResolver var1, ReflectKotlinClassFinder var2) {
      Intrinsics.checkNotNullParameter(var1, "resolver");
      Intrinsics.checkNotNullParameter(var2, "kotlinClassFinder");
      super();
      this.resolver = var1;
      this.kotlinClassFinder = var2;
      this.cache = new ConcurrentHashMap();
   }

   public final MemberScope getPackagePartScope(ReflectKotlinClass var1) {
      Intrinsics.checkNotNullParameter(var1, "fileClass");
      ConcurrentMap var5 = (ConcurrentMap)this.cache;
      ClassId var4 = var1.getClassId();
      Object var3 = var5.get(var4);
      Object var2 = var3;
      if (var3 == null) {
         FqName var12 = var1.getClassId().getPackageFqName();
         Intrinsics.checkNotNullExpressionValue(var12, "fileClass.classId.packageFqName");
         Collection var10;
         List var11;
         if (var1.getClassHeader().getKind() != KotlinClassHeader.Kind.MULTIFILE_CLASS) {
            var11 = CollectionsKt.listOf(var1);
         } else {
            Iterable var6 = (Iterable)var1.getClassHeader().getMultifilePartNames();
            var10 = (Collection)(new ArrayList());
            Iterator var13 = var6.iterator();

            while(var13.hasNext()) {
               ClassId var7 = ClassId.topLevel(JvmClassName.byInternalName((String)var13.next()).getFqNameForTopLevelClassMaybeWithDollars());
               Intrinsics.checkNotNullExpressionValue(var7, "topLevel(JvmClassName.by…velClassMaybeWithDollars)");
               KotlinJvmBinaryClass var16 = KotlinClassFinderKt.findKotlinClass((KotlinClassFinder)this.kotlinClassFinder, var7);
               if (var16 != null) {
                  var10.add(var16);
               }
            }

            var11 = (List)var10;
         }

         EmptyPackageFragmentDescriptor var14 = new EmptyPackageFragmentDescriptor(this.resolver.getComponents().getModuleDescriptor(), var12);
         Iterable var17 = (Iterable)var11;
         var10 = (Collection)(new ArrayList());
         Iterator var18 = var17.iterator();

         while(var18.hasNext()) {
            KotlinJvmBinaryClass var8 = (KotlinJvmBinaryClass)var18.next();
            MemberScope var20 = this.resolver.createKotlinPackagePartScope((PackageFragmentDescriptor)var14, var8);
            if (var20 != null) {
               var10.add(var20);
            }
         }

         var11 = CollectionsKt.toList((Iterable)((List)var10));
         ChainedMemberScope.Companion var19 = ChainedMemberScope.Companion;
         StringBuilder var15 = new StringBuilder();
         var15.append("package ");
         var15.append(var12);
         var15.append(" (");
         var15.append(var1);
         var15.append(')');
         var2 = var19.create(var15.toString(), (Iterable)var11);
         Object var9 = var5.putIfAbsent(var4, var2);
         if (var9 != null) {
            var2 = var9;
         }
      }

      Intrinsics.checkNotNullExpressionValue(var2, "cache.getOrPut(fileClass…ileClass)\", scopes)\n    }");
      return (MemberScope)var2;
   }
}
