package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;

public interface JvmTypeFactory<T> {
   T boxType(T var1);

   T createFromString(String var1);

   T createObjectType(String var1);

   T createPrimitiveType(PrimitiveType var1);

   T getJavaLangClassType();

   String toString(T var1);
}
