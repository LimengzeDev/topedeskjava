package net.bytebuddy.dynamic.loading;

import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.nullability.UnknownNull;

public class MultipleParentClassLoader extends InjectionClassLoader {
   private final List<? extends ClassLoader> parents;

   static {
      doRegisterAsParallelCapable();
   }

   public MultipleParentClassLoader(@MaybeNull ClassLoader var1, List<? extends ClassLoader> var2) {
      this(var1, var2, true);
   }

   public MultipleParentClassLoader(@MaybeNull ClassLoader var1, List<? extends ClassLoader> var2, boolean var3) {
      super(var1, var3);
      this.parents = var2;
   }

   public MultipleParentClassLoader(List<? extends ClassLoader> var1) {
      this(ClassLoadingStrategy.BOOTSTRAP_LOADER, var1);
   }

   private static void doRegisterAsParallelCapable() {
      try {
         Method var0 = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable");
         var0.setAccessible(true);
         var0.invoke((Object)null);
      } finally {
         return;
      }

   }

   protected Map<String, Class<?>> doDefineClasses(Map<String, byte[]> var1) {
      HashMap var2 = new HashMap();
      Iterator var3 = var1.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         var2.put(var4.getKey(), this.defineClass((String)var4.getKey(), (byte[])var4.getValue(), 0, ((byte[])var4.getValue()).length));
      }

      return var2;
   }

   public URL getResource(String var1) {
      Iterator var3 = this.parents.iterator();

      URL var2;
      do {
         if (!var3.hasNext()) {
            return super.getResource(var1);
         }

         var2 = ((ClassLoader)var3.next()).getResource(var1);
      } while(var2 == null);

      return var2;
   }

   public Enumeration<URL> getResources(String var1) throws IOException {
      ArrayList var2 = new ArrayList(this.parents.size() + 1);
      Iterator var3 = this.parents.iterator();

      while(var3.hasNext()) {
         var2.add(((ClassLoader)var3.next()).getResources(var1));
      }

      var2.add(super.getResources(var1));
      return new CompoundEnumeration(var2);
   }

   protected Class<?> loadClass(String var1, boolean var2) throws ClassNotFoundException {
      Iterator var3 = this.parents.iterator();

      while(true) {
         if (var3.hasNext()) {
            ClassLoader var4 = (ClassLoader)var3.next();

            boolean var10001;
            Class var7;
            try {
               var7 = var4.loadClass(var1);
            } catch (ClassNotFoundException var6) {
               var10001 = false;
               continue;
            }

            if (var2) {
               try {
                  this.resolveClass(var7);
               } catch (ClassNotFoundException var5) {
                  var10001 = false;
                  continue;
               }
            }

            return var7;
         }

         return super.loadClass(var1, var2);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Builder {
      private final List<? extends ClassLoader> classLoaders;
      private final boolean sealed;

      public Builder() {
         this(true);
      }

      private Builder(List<? extends ClassLoader> var1, boolean var2) {
         this.classLoaders = var1;
         this.sealed = var2;
      }

      public Builder(boolean var1) {
         this(Collections.emptyList(), var1);
      }

      private ClassLoader doBuild(@MaybeNull ClassLoader var1) {
         return new MultipleParentClassLoader(var1, this.classLoaders, this.sealed);
      }

      public Builder append(Collection<? extends Class<?>> var1) {
         ArrayList var2 = new ArrayList(var1.size());
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            var2.add(((Class)var3.next()).getClassLoader());
         }

         return this.append((List)var2);
      }

      public Builder append(List<? extends ClassLoader> var1) {
         ArrayList var2 = new ArrayList(this.classLoaders.size() + var1.size());
         var2.addAll(this.classLoaders);
         HashSet var3 = new HashSet(this.classLoaders);
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            ClassLoader var5 = (ClassLoader)var4.next();
            if (var5 != null && var3.add(var5)) {
               var2.add(var5);
            }
         }

         return new Builder(var2, this.sealed);
      }

      public Builder append(Class<?>... var1) {
         return this.append((Collection)Arrays.asList(var1));
      }

      public Builder append(ClassLoader... var1) {
         return this.append(Arrays.asList(var1));
      }

      public Builder appendMostSpecific(Collection<? extends Class<?>> var1) {
         ArrayList var2 = new ArrayList(var1.size());
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            var2.add(((Class)var3.next()).getClassLoader());
         }

         return this.appendMostSpecific((List)var2);
      }

      public Builder appendMostSpecific(List<? extends ClassLoader> var1) {
         ArrayList var4 = new ArrayList(this.classLoaders.size() + var1.size());
         var4.addAll(this.classLoaders);
         Iterator var5 = var1.iterator();

         while(true) {
            label52:
            while(true) {
               ClassLoader var2;
               do {
                  if (!var5.hasNext()) {
                     return new Builder(var4, this.sealed);
                  }

                  var2 = (ClassLoader)var5.next();
               } while(var2 == null);

               ClassLoader var7 = var2;

               ClassLoader var8;
               do {
                  Iterator var3 = var4.iterator();

                  while(var3.hasNext()) {
                     if (((ClassLoader)var3.next()).equals(var7)) {
                        var3.remove();
                     }
                  }

                  var8 = var7.getParent();
                  var7 = var8;
               } while(var8 != null);

               Iterator var6 = var4.iterator();

               while(var6.hasNext()) {
                  var7 = (ClassLoader)var6.next();

                  while(true) {
                     if (var7.equals(var2)) {
                        continue label52;
                     }

                     var8 = var7.getParent();
                     var7 = var8;
                     if (var8 == null) {
                        break;
                     }
                  }
               }

               var4.add(var2);
            }
         }
      }

      public Builder appendMostSpecific(Class<?>... var1) {
         return this.appendMostSpecific((Collection)Arrays.asList(var1));
      }

      public Builder appendMostSpecific(ClassLoader... var1) {
         return this.appendMostSpecific(Arrays.asList(var1));
      }

      public ClassLoader build() {
         ClassLoader var1;
         if (this.classLoaders.size() == 1) {
            var1 = (ClassLoader)this.classLoaders.get(0);
         } else {
            var1 = this.doBuild(ClassLoadingStrategy.BOOTSTRAP_LOADER);
         }

         return var1;
      }

      public ClassLoader build(ClassLoader var1) {
         ClassLoader var2 = var1;
         if (!this.classLoaders.isEmpty()) {
            if (this.classLoaders.size() == 1 && this.classLoaders.contains(var1)) {
               var2 = var1;
            } else {
               var2 = this.filter(ElementMatchers.not(ElementMatchers.is((Object)var1))).doBuild(var1);
            }
         }

         return var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            boolean var2 = this.sealed;
            Builder var3 = (Builder)var1;
            if (var2 != var3.sealed) {
               return false;
            } else {
               return this.classLoaders.equals(var3.classLoaders);
            }
         }
      }

      public Builder filter(ElementMatcher<? super ClassLoader> var1) {
         ArrayList var2 = new ArrayList(this.classLoaders.size());
         Iterator var3 = this.classLoaders.iterator();

         while(var3.hasNext()) {
            ClassLoader var4 = (ClassLoader)var3.next();
            if (var1.matches(var4)) {
               var2.add(var4);
            }
         }

         return new Builder(var2, this.sealed);
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.sealed) * 31 + this.classLoaders.hashCode();
      }
   }

   protected static class CompoundEnumeration implements Enumeration<URL> {
      private static final int FIRST = 0;
      @UnknownNull
      private Enumeration<URL> current;
      private final List<Enumeration<URL>> enumerations;

      protected CompoundEnumeration(List<Enumeration<URL>> var1) {
         this.enumerations = var1;
      }

      public boolean hasMoreElements() {
         Enumeration var1 = this.current;
         if (var1 != null && var1.hasMoreElements()) {
            return true;
         } else if (!this.enumerations.isEmpty()) {
            this.current = (Enumeration)this.enumerations.remove(0);
            return this.hasMoreElements();
         } else {
            return false;
         }
      }

      public URL nextElement() {
         if (this.hasMoreElements()) {
            return (URL)this.current.nextElement();
         } else {
            throw new NoSuchElementException();
         }
      }
   }
}
