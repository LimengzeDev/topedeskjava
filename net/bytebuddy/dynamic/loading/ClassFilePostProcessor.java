package net.bytebuddy.dynamic.loading;

import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.IllegalClassFormatException;
import java.security.AllPermission;
import java.security.CodeSource;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.ProtectionDomain;
import java.util.Collections;
import java.util.Enumeration;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ClassFilePostProcessor {
   byte[] transform(@MaybeNull ClassLoader var1, String var2, @MaybeNull ProtectionDomain var3, byte[] var4);

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForClassFileTransformer implements ClassFilePostProcessor {
      protected static final ProtectionDomain ALL_PRIVILEGES = new ProtectionDomain((CodeSource)null, new AllPermissionsCollection());
      @AlwaysNull
      private static final Class<?> UNLOADED_TYPE = null;
      private final ClassFileTransformer classFileTransformer;

      public ForClassFileTransformer(ClassFileTransformer var1) {
         this.classFileTransformer = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.classFileTransformer.equals(((ForClassFileTransformer)var1).classFileTransformer);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
      }

      public byte[] transform(@MaybeNull ClassLoader var1, String var2, @MaybeNull ProtectionDomain var3, byte[] var4) {
         byte[] var13;
         label31: {
            IllegalClassFormatException var10000;
            label34: {
               Class var6;
               ClassFileTransformer var7;
               String var8;
               boolean var10001;
               try {
                  var7 = this.classFileTransformer;
                  var8 = var2.replace('.', '/');
                  var6 = UNLOADED_TYPE;
               } catch (IllegalClassFormatException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label34;
               }

               ProtectionDomain var5 = var3;
               if (var3 == null) {
                  try {
                     var5 = ALL_PRIVILEGES;
                  } catch (IllegalClassFormatException var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label34;
                  }
               }

               try {
                  var13 = var7.transform(var1, var8, var6, var5, var4);
                  break label31;
               } catch (IllegalClassFormatException var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            }

            IllegalClassFormatException var14 = var10000;
            StringBuilder var12 = new StringBuilder();
            var12.append("Failed to transform ");
            var12.append(var2);
            throw new IllegalStateException(var12.toString(), var14);
         }

         if (var13 == null) {
            var13 = var4;
         }

         return var13;
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class AllPermissionsCollection extends PermissionCollection {
         private static final long serialVersionUID = 1L;

         public void add(Permission var1) {
            throw new UnsupportedOperationException("add");
         }

         public Enumeration<Permission> elements() {
            return Collections.enumeration(Collections.singleton(new AllPermission()));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else {
               return this.getClass() == var1.getClass();
            }
         }

         public int hashCode() {
            return this.getClass().hashCode();
         }

         public boolean implies(Permission var1) {
            return true;
         }
      }
   }

   public static enum NoOp implements ClassFilePostProcessor {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public byte[] transform(@MaybeNull ClassLoader var1, String var2, @MaybeNull ProtectionDomain var3, byte[] var4) {
         return var4;
      }
   }
}
