package net.bytebuddy.dynamic;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public class Nexus extends WeakReference<ClassLoader> {
   @AlwaysNull
   private static final ReferenceQueue<ClassLoader> NO_QUEUE;
   public static final String PROPERTY = "net.bytebuddy.nexus.disabled";
   private static final ConcurrentMap<Nexus, Object> TYPE_INITIALIZERS = new ConcurrentHashMap();
   private final int classLoaderHashCode;
   private final int identification;
   private final String name;

   private Nexus(Class<?> var1, int var2) {
      this(nonAnonymous(var1.getName()), var1.getClassLoader(), NO_QUEUE, var2);
   }

   private Nexus(String var1, @MaybeNull ClassLoader var2, @MaybeNull ReferenceQueue<? super ClassLoader> var3, int var4) {
      if (var2 == null) {
         var3 = null;
      }

      super(var2, var3);
      this.name = var1;
      this.classLoaderHashCode = System.identityHashCode(var2);
      this.identification = var4;
   }

   public static void clean(Reference<? super ClassLoader> var0) {
      TYPE_INITIALIZERS.remove(var0);
   }

   public static void initialize(Class<?> var0, int var1) throws Exception {
      Object var2 = TYPE_INITIALIZERS.remove(new Nexus(var0, var1));
      if (var2 != null) {
         Class.forName("net.bytebuddy.implementation.LoadedTypeInitializer", true, var2.getClass().getClassLoader()).getMethod("onLoad", Class.class).invoke(var2, var0);
      }

   }

   private static String nonAnonymous(String var0) {
      int var1 = var0.indexOf(47);
      if (var1 != -1) {
         var0 = var0.substring(0, var1);
      }

      return var0;
   }

   public static void register(String var0, @MaybeNull ClassLoader var1, @MaybeNull ReferenceQueue<? super ClassLoader> var2, int var3, Object var4) {
      TYPE_INITIALIZERS.put(new Nexus(var0, var1, var2, var3), var4);
   }

   public boolean equals(@MaybeNull Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Nexus var3 = (Nexus)var1;
         if (this.classLoaderHashCode != var3.classLoaderHashCode || this.identification != var3.identification || !this.name.equals(var3.name) || this.get() != var3.get()) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return (this.name.hashCode() * 31 + this.classLoaderHashCode) * 31 + this.identification;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Nexus{name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", classLoaderHashCode=");
      var1.append(this.classLoaderHashCode);
      var1.append(", identification=");
      var1.append(this.identification);
      var1.append(", classLoader=");
      var1.append(this.get());
      var1.append('}');
      return var1.toString();
   }
}
