package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface ClassDescriptorFactory {
   ClassDescriptor createClass(ClassId var1);

   Collection<ClassDescriptor> getAllContributedClassesIfPossible(FqName var1);

   boolean shouldCreateClass(FqName var1, Name var2);
}
