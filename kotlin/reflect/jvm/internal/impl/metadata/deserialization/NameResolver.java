package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

public interface NameResolver {
   String getQualifiedClassName(int var1);

   String getString(int var1);

   boolean isLocalClassName(int var1);
}
