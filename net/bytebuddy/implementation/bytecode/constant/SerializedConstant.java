package net.bytebuddy.implementation.bytecode.constant;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class SerializedConstant extends StackManipulation.AbstractBase {
   private static final String CHARSET = "ISO-8859-1";
   private final String serialization;

   protected SerializedConstant(String var1) {
      this.serialization = var1;
   }

   public static StackManipulation of(@MaybeNull Serializable var0) {
      if (var0 == null) {
         return NullConstant.INSTANCE;
      } else {
         IOException var10000;
         label58: {
            ObjectOutputStream var1;
            boolean var10001;
            ByteArrayOutputStream var2;
            try {
               var2 = new ByteArrayOutputStream();
               var1 = new ObjectOutputStream(var2);
            } catch (IOException var9) {
               var10000 = var9;
               var10001 = false;
               break label58;
            }

            try {
               var1.writeObject(var0);
               return new SerializedConstant(var2.toString("ISO-8859-1"));
            } finally {
               label52:
               try {
                  var1.close();
               } catch (IOException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label52;
               }
            }
         }

         IOException var11 = var10000;
         StringBuilder var10 = new StringBuilder();
         var10.append("Cannot serialize ");
         var10.append(var0);
         throw new IllegalStateException(var10.toString(), var11);
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      try {
         StackManipulation var6 = TypeCreation.of(TypeDescription.ForLoadedType.of(ObjectInputStream.class));
         Duplication var3 = Duplication.SINGLE;
         StackManipulation var9 = TypeCreation.of(TypeDescription.ForLoadedType.of(ByteArrayInputStream.class));
         Duplication var7 = Duplication.SINGLE;
         TextConstant var8 = new TextConstant(this.serialization);
         TextConstant var4 = new TextConstant("ISO-8859-1");
         MethodDescription.ForLoadedMethod var10 = new MethodDescription.ForLoadedMethod(String.class.getMethod("getBytes", String.class));
         MethodInvocation.WithImplicitInvocationTargetType var15 = MethodInvocation.invoke((MethodDescription.InDefinedShape)var10);
         MethodDescription.ForLoadedConstructor var11 = new MethodDescription.ForLoadedConstructor(ByteArrayInputStream.class.getConstructor(byte[].class));
         MethodInvocation.WithImplicitInvocationTargetType var16 = MethodInvocation.invoke((MethodDescription.InDefinedShape)var11);
         MethodDescription.ForLoadedConstructor var12 = new MethodDescription.ForLoadedConstructor(ObjectInputStream.class.getConstructor(InputStream.class));
         MethodInvocation.WithImplicitInvocationTargetType var13 = MethodInvocation.invoke((MethodDescription.InDefinedShape)var12);
         MethodDescription.ForLoadedMethod var18 = new MethodDescription.ForLoadedMethod(ObjectInputStream.class.getMethod("readObject"));
         StackManipulation.Compound var5 = new StackManipulation.Compound(new StackManipulation[]{var6, var3, var9, var7, var8, var4, var15, var16, var13, MethodInvocation.invoke((MethodDescription.InDefinedShape)var18)});
         StackManipulation.Size var17 = var5.apply(var1, var2);
         return var17;
      } catch (NoSuchMethodException var14) {
         throw new IllegalStateException("Could not locate Java API method", var14);
      }
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.serialization.equals(((SerializedConstant)var1).serialization);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.serialization.hashCode();
   }
}
