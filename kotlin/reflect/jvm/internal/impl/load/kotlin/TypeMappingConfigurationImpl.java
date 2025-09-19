package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class TypeMappingConfigurationImpl implements TypeMappingConfiguration<JvmType> {
   public static final TypeMappingConfigurationImpl INSTANCE = new TypeMappingConfigurationImpl();

   private TypeMappingConfigurationImpl() {
   }

   public KotlinType commonSupertype(Collection<? extends KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var1, "types");
      StringBuilder var2 = new StringBuilder();
      var2.append("There should be no intersection type in existing descriptors, but found: ");
      var2.append(CollectionsKt.joinToString$default((Iterable)var1, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
      throw new AssertionError(var2.toString());
   }

   public String getPredefinedFullInternalNameForClass(ClassDescriptor var1) {
      return TypeMappingConfiguration.DefaultImpls.getPredefinedFullInternalNameForClass(this, var1);
   }

   public String getPredefinedInternalNameForClass(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      return null;
   }

   public JvmType getPredefinedTypeForClass(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      return null;
   }

   public KotlinType preprocessType(KotlinType var1) {
      return TypeMappingConfiguration.DefaultImpls.preprocessType(this, var1);
   }

   public void processErrorType(KotlinType var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "kotlinType");
      Intrinsics.checkNotNullParameter(var2, "descriptor");
   }
}
