package net.bytebuddy.build;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Type;
import java.security.Permission;
import java.security.PrivilegedAction;
import java.security.PrivilegedExceptionAction;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.modifier.FieldManifestation;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Ownership;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class AccessControllerPlugin extends Plugin.ForElementMatcher implements Plugin.Factory {
   private static final String ACCESS_CONTROLLER = "java.security.AccessController";
   private static final Object[] EMPTY = new Object[0];
   private static final String NAME = "ACCESS_CONTROLLER";
   private static final Map<MethodDescription.SignatureToken, MethodDescription.SignatureToken> SIGNATURES;
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
   @MaybeNull
   private final String property;

   static {
      HashMap var0 = new HashMap();
      SIGNATURES = var0;
      var0.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class)}), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class)}));
      var0.put(new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class)}), new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class)}));
      var0.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class), TypeDescription.ForLoadedType.of(Object.class)}), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub()}));
      var0.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Permission[].class)}), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), TypeDescription.ForLoadedType.of(Permission[].class)}));
      var0.put(new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Permission[].class)}), new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), TypeDescription.ForLoadedType.of(Permission[].class)}));
      var0.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class)}), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class)}));
      var0.put(new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class)}), new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class)}));
      var0.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), TypeDescription.ForLoadedType.of(Object.class)}), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub()}));
      var0.put(new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Permission[].class)}), new MethodDescription.SignatureToken("doPrivileged", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), TypeDescription.ForLoadedType.of(Permission[].class)}));
      var0.put(new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), TypeDescription.ForLoadedType.of(Object.class), TypeDescription.ForLoadedType.of(Permission[].class)}), new MethodDescription.SignatureToken("doPrivilegedWithCombiner", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[]{TypeDescription.ForLoadedType.of(PrivilegedExceptionAction.class), JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), TypeDescription.ForLoadedType.of(Permission[].class)}));
      var0.put(new MethodDescription.SignatureToken("getContext", TypeDescription.ForLoadedType.of(Object.class), new TypeDescription[0]), new MethodDescription.SignatureToken("getContext", JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub(), new TypeDescription[0]));
      var0.put(new MethodDescription.SignatureToken("checkPermission", TypeDescription.ForLoadedType.of(Void.TYPE), new TypeDescription[]{TypeDescription.ForLoadedType.of(Permission.class)}), new MethodDescription.SignatureToken("checkPermission", TypeDescription.ForLoadedType.of(Void.TYPE), new TypeDescription[]{TypeDescription.ForLoadedType.of(Permission.class)}));
   }

   public AccessControllerPlugin() {
      this((String)null);
   }

   @Plugin.Factory.UsingReflection.Priority(Integer.MAX_VALUE)
   public AccessControllerPlugin(@MaybeNull String var1) {
      super(ElementMatchers.declaresMethod(ElementMatchers.isAnnotatedWith(Enhance.class)));
      this.property = var1;
   }

   public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3) {
      StringBuilder var4;
      String var7;
      for(var7 = "ACCESS_CONTROLLER"; !((FieldList)var2.getDeclaredFields().filter(ElementMatchers.named(var7))).isEmpty(); var7 = var4.toString()) {
         var4 = new StringBuilder();
         var4.append(var7);
         var4.append("$");
      }

      DynamicType.Builder var8 = var1.defineField(var7, (Type)Boolean.TYPE, (ModifierContributor.ForField[])(Visibility.PRIVATE, Ownership.STATIC, FieldManifestation.FINAL)).visit((new AsmVisitorWrapper.ForDeclaredMethods()).method(ElementMatchers.isAnnotatedWith(Enhance.class), (AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper[])(new AccessControlWrapper(var7))));
      String var5 = this.property;
      Object var6;
      if (var5 == null) {
         var6 = new Initializer.WithoutProperty(var2, var7);
      } else {
         var6 = new Initializer.WithProperty(var2, var7, var5);
      }

      return var8.initializer((ByteCodeAppender)var6);
   }

   public void close() {
   }

   public boolean equals(@MaybeNull Object var1) {
      if (!super.equals(var1)) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         String var2 = this.property;
         String var3 = ((AccessControllerPlugin)var1).property;
         if (var3 != null) {
            if (var2 == null) {
               return false;
            }

            if (!var2.equals(var3)) {
               return false;
            }
         } else if (var2 != null) {
            return false;
         }

         return true;
      }
   }

   public int hashCode() {
      int var2 = super.hashCode() * 31;
      String var3 = this.property;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2 + var3.hashCode();
      }

      return var1;
   }

   public Plugin make() {
      return this;
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class AccessControlWrapper implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper {
      private final String name;

      protected AccessControlWrapper(String var1) {
         this.name = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.name.equals(((AccessControlWrapper)var1).name);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.name.hashCode();
      }

      public MethodVisitor wrap(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, TypePool var5, int var6, int var7) {
         MethodDescription.SignatureToken var9 = (MethodDescription.SignatureToken)AccessControllerPlugin.SIGNATURES.get(((MethodDescription.InDefinedShape)var2.asDefined()).asSignatureToken());
         StringBuilder var8;
         if (var9 != null) {
            if (!var2.isPublic() && !var2.isProtected()) {
               return new PrefixingMethodVisitor(var3, var1, var9, this.name, var2.isStatic() ^ 1, var4.getFrameGeneration());
            } else {
               var8 = new StringBuilder();
               var8.append(var2);
               var8.append(" is either public or protected what is not permitted to avoid context leaks");
               throw new IllegalStateException(var8.toString());
            }
         } else {
            var8 = new StringBuilder();
            var8.append(var2);
            var8.append(" does not have a method with a matching signature in ");
            var8.append("java.security.AccessController");
            throw new IllegalStateException(var8.toString());
         }
      }

      protected static class PrefixingMethodVisitor extends MethodVisitor {
         private final Implementation.Context.FrameGeneration frameGeneration;
         private final TypeDescription instrumentedType;
         private final String name;
         private final int offset;
         private final MethodDescription.SignatureToken token;

         protected PrefixingMethodVisitor(MethodVisitor var1, TypeDescription var2, MethodDescription.SignatureToken var3, String var4, int var5, Implementation.Context.FrameGeneration var6) {
            super(OpenedClassReader.ASM_API, var1);
            this.instrumentedType = var2;
            this.token = var3;
            this.name = var4;
            this.offset = var5;
            this.frameGeneration = var6;
         }

         public void visitCode() {
            this.mv.visitCode();
            this.mv.visitFieldInsn(178, this.instrumentedType.getInternalName(), this.name, net.bytebuddy.jar.asm.Type.getDescriptor(Boolean.TYPE));
            Label var4 = new Label();
            this.mv.visitJumpInsn(153, var4);
            int var1 = this.offset;

            TypeDescription var3;
            for(Iterator var2 = this.token.getParameterTypes().iterator(); var2.hasNext(); var1 += var3.getStackSize().getSize()) {
               var3 = (TypeDescription)var2.next();
               this.mv.visitVarInsn(net.bytebuddy.jar.asm.Type.getType(var3.getDescriptor()).getOpcode(21), var1);
               if (var3.equals(JavaType.ACCESS_CONTROL_CONTEXT.getTypeStub())) {
                  this.mv.visitTypeInsn(192, var3.getInternalName());
               }
            }

            this.mv.visitMethodInsn(184, "java.security.AccessController".replace('.', '/'), this.token.getName(), this.token.getDescriptor(), false);
            this.mv.visitInsn(net.bytebuddy.jar.asm.Type.getType(this.token.getReturnType().getDescriptor()).getOpcode(172));
            this.mv.visitLabel(var4);
            this.frameGeneration.same(this.mv, this.token.getParameterTypes());
         }

         public void visitMaxs(int var1, int var2) {
            this.mv.visitMaxs(Math.max(Math.max(StackSize.of((Collection)this.token.getParameterTypes()), this.token.getReturnType().getStackSize().getSize()), var1), var2);
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.METHOD})
   public @interface Enhance {
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected abstract static class Initializer implements ByteCodeAppender {
      private final TypeDescription instrumentedType;
      private final String name;

      protected Initializer(TypeDescription var1, String var2) {
         this.instrumentedType = var1;
         this.name = var2;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Label var8 = new Label();
         Label var7 = new Label();
         Label var9 = new Label();
         Label var6 = new Label();
         Label var5 = new Label();
         var1.visitTryCatchBlock(var8, var7, var9, net.bytebuddy.jar.asm.Type.getInternalName(ClassNotFoundException.class));
         var1.visitTryCatchBlock(var8, var7, var6, net.bytebuddy.jar.asm.Type.getInternalName(SecurityException.class));
         var1.visitLabel(var8);
         var1.visitLdcInsn("java.security.AccessController");
         var1.visitInsn(3);
         var1.visitInsn(1);
         var1.visitMethodInsn(184, net.bytebuddy.jar.asm.Type.getInternalName(Class.class), "forName", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(Class.class), net.bytebuddy.jar.asm.Type.getType(String.class), net.bytebuddy.jar.asm.Type.getType(Boolean.TYPE), net.bytebuddy.jar.asm.Type.getType(ClassLoader.class)), false);
         var1.visitInsn(87);
         int var4 = this.onAccessController(var1);
         var1.visitFieldInsn(179, this.instrumentedType.getInternalName(), this.name, net.bytebuddy.jar.asm.Type.getDescriptor(Boolean.TYPE));
         var1.visitLabel(var7);
         var1.visitJumpInsn(167, var5);
         var1.visitLabel(var9);
         var2.getFrameGeneration().same1(var1, TypeDescription.ForLoadedType.of(ClassNotFoundException.class), Collections.emptyList());
         var1.visitInsn(87);
         var1.visitInsn(3);
         var1.visitFieldInsn(179, this.instrumentedType.getInternalName(), this.name, net.bytebuddy.jar.asm.Type.getDescriptor(Boolean.TYPE));
         var1.visitJumpInsn(167, var5);
         var1.visitLabel(var6);
         var2.getFrameGeneration().same1(var1, TypeDescription.ForLoadedType.of(SecurityException.class), Collections.emptyList());
         var1.visitInsn(87);
         var1.visitInsn(4);
         var1.visitFieldInsn(179, this.instrumentedType.getInternalName(), this.name, net.bytebuddy.jar.asm.Type.getDescriptor(Boolean.TYPE));
         var1.visitLabel(var5);
         var2.getFrameGeneration().same(var1, Collections.emptyList());
         return new ByteCodeAppender.Size(Math.max(3, var4), 0);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            String var2 = this.name;
            Initializer var3 = (Initializer)var1;
            if (!var2.equals(var3.name)) {
               return false;
            } else {
               return this.instrumentedType.equals(var3.instrumentedType);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.name.hashCode();
      }

      protected abstract int onAccessController(MethodVisitor var1);

      @HashCodeAndEqualsPlugin.Enhance
      protected static class WithProperty extends Initializer {
         private final String property;

         protected WithProperty(TypeDescription var1, String var2, String var3) {
            super(var1, var2);
            this.property = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (!super.equals(var1)) {
               return false;
            } else if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.property.equals(((WithProperty)var1).property);
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.property.hashCode();
         }

         protected int onAccessController(MethodVisitor var1) {
            var1.visitLdcInsn(this.property);
            var1.visitLdcInsn("true");
            var1.visitMethodInsn(184, net.bytebuddy.jar.asm.Type.getInternalName(System.class), "getProperty", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(String.class), net.bytebuddy.jar.asm.Type.getType(String.class), net.bytebuddy.jar.asm.Type.getType(String.class)), false);
            var1.visitMethodInsn(184, net.bytebuddy.jar.asm.Type.getInternalName(Boolean.class), "parseBoolean", net.bytebuddy.jar.asm.Type.getMethodDescriptor(net.bytebuddy.jar.asm.Type.getType(Boolean.TYPE), net.bytebuddy.jar.asm.Type.getType(String.class)), false);
            return 2;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class WithoutProperty extends Initializer {
         protected WithoutProperty(TypeDescription var1, String var2) {
            super(var1, var2);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (!super.equals(var1)) {
               return false;
            } else if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else {
               return this.getClass() == var1.getClass();
            }
         }

         public int hashCode() {
            return super.hashCode();
         }

         protected int onAccessController(MethodVisitor var1) {
            var1.visitInsn(4);
            return 1;
         }
      }
   }
}
