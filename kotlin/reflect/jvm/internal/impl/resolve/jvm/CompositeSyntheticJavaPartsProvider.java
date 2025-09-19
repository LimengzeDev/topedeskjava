package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class CompositeSyntheticJavaPartsProvider implements SyntheticJavaPartsProvider {
   private final List<SyntheticJavaPartsProvider> inner;

   public CompositeSyntheticJavaPartsProvider(List<? extends SyntheticJavaPartsProvider> var1) {
      Intrinsics.checkNotNullParameter(var1, "inner");
      super();
      this.inner = var1;
   }

   public void generateConstructors(ClassDescriptor var1, List<ClassConstructorDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "thisDescriptor");
      Intrinsics.checkNotNullParameter(var2, "result");
      Iterator var3 = ((Iterable)this.inner).iterator();

      while(var3.hasNext()) {
         ((SyntheticJavaPartsProvider)var3.next()).generateConstructors(var1, var2);
      }

   }

   public void generateMethods(ClassDescriptor var1, Name var2, Collection<SimpleFunctionDescriptor> var3) {
      Intrinsics.checkNotNullParameter(var1, "thisDescriptor");
      Intrinsics.checkNotNullParameter(var2, "name");
      Intrinsics.checkNotNullParameter(var3, "result");
      Iterator var4 = ((Iterable)this.inner).iterator();

      while(var4.hasNext()) {
         ((SyntheticJavaPartsProvider)var4.next()).generateMethods(var1, var2, var3);
      }

   }

   public void generateStaticFunctions(ClassDescriptor var1, Name var2, Collection<SimpleFunctionDescriptor> var3) {
      Intrinsics.checkNotNullParameter(var1, "thisDescriptor");
      Intrinsics.checkNotNullParameter(var2, "name");
      Intrinsics.checkNotNullParameter(var3, "result");
      Iterator var4 = ((Iterable)this.inner).iterator();

      while(var4.hasNext()) {
         ((SyntheticJavaPartsProvider)var4.next()).generateStaticFunctions(var1, var2, var3);
      }

   }

   public List<Name> getMethodNames(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "thisDescriptor");
      Iterable var3 = (Iterable)this.inner;
      Collection var2 = (Collection)(new ArrayList());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         CollectionsKt.addAll(var2, (Iterable)((SyntheticJavaPartsProvider)var4.next()).getMethodNames(var1));
      }

      return (List)var2;
   }

   public List<Name> getStaticFunctionNames(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "thisDescriptor");
      Iterable var3 = (Iterable)this.inner;
      Collection var2 = (Collection)(new ArrayList());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         CollectionsKt.addAll(var2, (Iterable)((SyntheticJavaPartsProvider)var4.next()).getStaticFunctionNames(var1));
      }

      return (List)var2;
   }
}
