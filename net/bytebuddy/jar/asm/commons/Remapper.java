package net.bytebuddy.jar.asm.commons;

import net.bytebuddy.jar.asm.ConstantDynamic;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.jar.asm.signature.SignatureReader;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import net.bytebuddy.jar.asm.signature.SignatureWriter;

public abstract class Remapper {
   private Type mapType(Type var1) {
      switch (var1.getSort()) {
         case 9:
            StringBuilder var4 = new StringBuilder();

            for(int var2 = 0; var2 < var1.getDimensions(); ++var2) {
               var4.append('[');
            }

            var4.append(this.mapType(var1.getElementType()).getDescriptor());
            return Type.getType(var4.toString());
         case 10:
            String var3 = this.map(var1.getInternalName());
            if (var3 != null) {
               var1 = Type.getObjectType(var3);
            }

            return var1;
         case 11:
            return Type.getMethodType(this.mapMethodDesc(var1.getDescriptor()));
         default:
            return var1;
      }
   }

   @Deprecated
   protected SignatureVisitor createRemappingSignatureAdapter(SignatureVisitor var1) {
      return this.createSignatureRemapper(var1);
   }

   protected SignatureVisitor createSignatureRemapper(SignatureVisitor var1) {
      return new SignatureRemapper(var1, this);
   }

   public String map(String var1) {
      return var1;
   }

   public String mapAnnotationAttributeName(String var1, String var2) {
      return var2;
   }

   public String mapDesc(String var1) {
      return this.mapType(Type.getType(var1)).getDescriptor();
   }

   public String mapFieldName(String var1, String var2, String var3) {
      return var2;
   }

   public String mapInnerClassName(String var1, String var2, String var3) {
      var2 = this.mapType(var1);
      if (var2.equals(var1)) {
         return var3;
      } else {
         int var4 = var1.lastIndexOf(47);
         int var5 = var2.lastIndexOf(47);
         if (var4 != -1 && var5 != -1 && var1.substring(var4).equals(var2.substring(var5))) {
            return var3;
         } else if (!var2.contains("$")) {
            return var3;
         } else {
            var4 = var2.lastIndexOf(36);

            do {
               ++var4;
            } while(var4 < var2.length() && Character.isDigit(var2.charAt(var4)));

            return var2.substring(var4);
         }
      }
   }

   public String mapInvokeDynamicMethodName(String var1, String var2) {
      return var1;
   }

   public String mapMethodDesc(String var1) {
      if ("()V".equals(var1)) {
         return var1;
      } else {
         StringBuilder var4 = new StringBuilder("(");
         Type[] var5 = Type.getArgumentTypes(var1);
         int var3 = var5.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.append(this.mapType(var5[var2]).getDescriptor());
         }

         Type var6 = Type.getReturnType(var1);
         if (var6 == Type.VOID_TYPE) {
            var4.append(")V");
         } else {
            var4.append(')');
            var4.append(this.mapType(var6).getDescriptor());
         }

         return var4.toString();
      }
   }

   public String mapMethodName(String var1, String var2, String var3) {
      return var2;
   }

   public String mapModuleName(String var1) {
      return var1;
   }

   public String mapPackageName(String var1) {
      return var1;
   }

   public String mapRecordComponentName(String var1, String var2, String var3) {
      return var2;
   }

   public String mapSignature(String var1, boolean var2) {
      if (var1 == null) {
         return null;
      } else {
         SignatureReader var4 = new SignatureReader(var1);
         SignatureWriter var3 = new SignatureWriter();
         SignatureVisitor var5 = this.createSignatureRemapper(var3);
         if (var2) {
            var4.acceptType(var5);
         } else {
            var4.accept(var5);
         }

         return var3.toString();
      }
   }

   public String mapType(String var1) {
      return var1 == null ? null : this.mapType(Type.getObjectType(var1)).getInternalName();
   }

   public String[] mapTypes(String[] var1) {
      String[] var3 = null;

      String[] var4;
      for(int var2 = 0; var2 < var1.length; var3 = var4) {
         String var5 = this.mapType(var1[var2]);
         var4 = var3;
         if (var5 != null) {
            var4 = var3;
            if (var3 == null) {
               var4 = (String[])var1.clone();
            }

            var4[var2] = var5;
         }

         ++var2;
      }

      if (var3 != null) {
         var1 = var3;
      }

      return var1;
   }

   public Object mapValue(Object var1) {
      if (var1 instanceof Type) {
         return this.mapType((Type)var1);
      } else {
         boolean var4 = var1 instanceof Handle;
         int var2 = 0;
         boolean var3 = false;
         int var11;
         if (var4) {
            Handle var13 = (Handle)var1;
            boolean var10 = var3;
            if (var13.getTag() <= 4) {
               var10 = true;
            }

            var11 = var13.getTag();
            String var7 = this.mapType(var13.getOwner());
            String var9;
            if (var10) {
               var9 = this.mapFieldName(var13.getOwner(), var13.getName(), var13.getDesc());
            } else {
               var9 = this.mapMethodName(var13.getOwner(), var13.getName(), var13.getDesc());
            }

            String var12;
            if (var10) {
               var12 = this.mapDesc(var13.getDesc());
            } else {
               var12 = this.mapMethodDesc(var13.getDesc());
            }

            return new Handle(var11, var7, var9, var12, var13.isInterface());
         } else if (!(var1 instanceof ConstantDynamic)) {
            return var1;
         } else {
            ConstantDynamic var5 = (ConstantDynamic)var1;
            var11 = var5.getBootstrapMethodArgumentCount();

            Object[] var8;
            for(var8 = new Object[var11]; var2 < var11; ++var2) {
               var8[var2] = this.mapValue(var5.getBootstrapMethodArgument(var2));
            }

            String var6 = var5.getDescriptor();
            return new ConstantDynamic(this.mapInvokeDynamicMethodName(var5.getName(), var6), this.mapDesc(var6), (Handle)this.mapValue(var5.getBootstrapMethod()), var8);
         }
      }
   }
}
