package net.bytebuddy.agent.builder;

import java.lang.instrument.ClassFileTransformer;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class LambdaFactory {
   public static final Map<ClassFileTransformer, LambdaFactory> CLASS_FILE_TRANSFORMERS = new ConcurrentHashMap();
   private static final String FIELD_NAME = "CLASS_FILE_TRANSFORMERS";
   private final Method dispatcher;
   private final Object target;

   public LambdaFactory(Object var1, Method var2) {
      this.target = var1;
      this.dispatcher = var2;
   }

   private byte[] invoke(Object var1, String var2, Object var3, Object var4, Object var5, Object var6, boolean var7, List<Class<?>> var8, List<?> var9, Collection<ClassFileTransformer> var10) {
      try {
         byte[] var13 = (byte[])this.dispatcher.invoke(this.target, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
         return var13;
      } catch (RuntimeException var11) {
         throw var11;
      } catch (Exception var12) {
         throw new IllegalStateException("Cannot create class for lambda expression", var12);
      }
   }

   public static byte[] make(Object var0, String var1, Object var2, Object var3, Object var4, Object var5, boolean var6, List<Class<?>> var7, List<?> var8) {
      Map var9 = CLASS_FILE_TRANSFORMERS;
      return ((LambdaFactory)var9.values().iterator().next()).invoke(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9.keySet());
   }

   public static boolean register(ClassFileTransformer param0, Object param1) {
      // $FF: Couldn't be decompiled
   }

   public static boolean release(ClassFileTransformer param0) {
      // $FF: Couldn't be decompiled
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         Object var2 = this.target;
         LambdaFactory var3 = (LambdaFactory)var1;
         if (!var2.equals(var3.target)) {
            return false;
         } else {
            return this.dispatcher.equals(var3.dispatcher);
         }
      }
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.dispatcher.hashCode();
   }
}
