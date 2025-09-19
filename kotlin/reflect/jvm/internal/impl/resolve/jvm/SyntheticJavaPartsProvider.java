package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface SyntheticJavaPartsProvider {
   Companion Companion = SyntheticJavaPartsProvider.Companion.$$INSTANCE;

   void generateConstructors(ClassDescriptor var1, List<ClassConstructorDescriptor> var2);

   void generateMethods(ClassDescriptor var1, Name var2, Collection<SimpleFunctionDescriptor> var3);

   void generateStaticFunctions(ClassDescriptor var1, Name var2, Collection<SimpleFunctionDescriptor> var3);

   List<Name> getMethodNames(ClassDescriptor var1);

   List<Name> getStaticFunctionNames(ClassDescriptor var1);

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();
      private static final CompositeSyntheticJavaPartsProvider EMPTY = new CompositeSyntheticJavaPartsProvider(CollectionsKt.emptyList());

      private Companion() {
      }

      public final CompositeSyntheticJavaPartsProvider getEMPTY() {
         return EMPTY;
      }
   }
}
