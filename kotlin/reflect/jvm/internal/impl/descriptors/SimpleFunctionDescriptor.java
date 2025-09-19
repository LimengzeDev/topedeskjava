package kotlin.reflect.jvm.internal.impl.descriptors;

public interface SimpleFunctionDescriptor extends FunctionDescriptor {
   FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder();
}
