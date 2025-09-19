package net.bytebuddy.asm;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.meta.When;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class MemberRemoval extends AsmVisitorWrapper.AbstractBase {
   private final ElementMatcher.Junction<FieldDescription.InDefinedShape> fieldMatcher;
   private final ElementMatcher.Junction<MethodDescription> methodMatcher;

   public MemberRemoval() {
      this(ElementMatchers.none(), ElementMatchers.none());
   }

   protected MemberRemoval(ElementMatcher.Junction<FieldDescription.InDefinedShape> var1, ElementMatcher.Junction<MethodDescription> var2) {
      this.fieldMatcher = var1;
      this.methodMatcher = var2;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         ElementMatcher.Junction var2 = this.fieldMatcher;
         MemberRemoval var3 = (MemberRemoval)var1;
         if (!var2.equals(var3.fieldMatcher)) {
            return false;
         } else {
            return this.methodMatcher.equals(var3.methodMatcher);
         }
      }
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.fieldMatcher.hashCode()) * 31 + this.methodMatcher.hashCode();
   }

   public MemberRemoval stripConstructors(ElementMatcher<? super MethodDescription> var1) {
      return this.stripInvokables(ElementMatchers.isConstructor().and(var1));
   }

   public MemberRemoval stripFields(ElementMatcher<? super FieldDescription.InDefinedShape> var1) {
      return new MemberRemoval(this.fieldMatcher.or(var1), this.methodMatcher);
   }

   public MemberRemoval stripInvokables(ElementMatcher<? super MethodDescription> var1) {
      return new MemberRemoval(this.fieldMatcher, this.methodMatcher.or(var1));
   }

   public MemberRemoval stripMethods(ElementMatcher<? super MethodDescription> var1) {
      return this.stripInvokables(ElementMatchers.isMethod().and(var1));
   }

   public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
      HashMap var11 = new HashMap();
      Iterator var9 = var5.iterator();

      while(var9.hasNext()) {
         FieldDescription.InDefinedShape var14 = (FieldDescription.InDefinedShape)var9.next();
         StringBuilder var12 = new StringBuilder();
         var12.append(var14.getInternalName());
         var12.append(var14.getDescriptor());
         var11.put(var12.toString(), var14);
      }

      HashMap var13 = new HashMap();
      Iterator var10 = CompoundList.of((List)var6, (Object)(new MethodDescription.Latent.TypeInitializer(var1))).iterator();

      while(var10.hasNext()) {
         MethodDescription var15 = (MethodDescription)var10.next();
         StringBuilder var16 = new StringBuilder();
         var16.append(var15.getInternalName());
         var16.append(var15.getDescriptor());
         var13.put(var16.toString(), var15);
      }

      return new MemberRemovingClassVisitor(var2, this.fieldMatcher, this.methodMatcher, var11, var13);
   }

   protected static class MemberRemovingClassVisitor extends ClassVisitor {
      @Nonnull(
         when = When.NEVER
      )
      private static final FieldVisitor REMOVE_FIELD;
      @AlwaysNull
      private static final MethodVisitor REMOVE_METHOD;
      private final ElementMatcher.Junction<FieldDescription.InDefinedShape> fieldMatcher;
      private final Map<String, FieldDescription.InDefinedShape> fields;
      private final ElementMatcher.Junction<MethodDescription> methodMatcher;
      private final Map<String, MethodDescription> methods;

      protected MemberRemovingClassVisitor(ClassVisitor var1, ElementMatcher.Junction<FieldDescription.InDefinedShape> var2, ElementMatcher.Junction<MethodDescription> var3, Map<String, FieldDescription.InDefinedShape> var4, Map<String, MethodDescription> var5) {
         super(OpenedClassReader.ASM_API, var1);
         this.fieldMatcher = var2;
         this.methodMatcher = var3;
         this.fields = var4;
         this.methods = var5;
      }

      @MaybeNull
      public FieldVisitor visitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
         Map var6 = this.fields;
         StringBuilder var7 = new StringBuilder();
         var7.append(var2);
         var7.append(var3);
         FieldDescription.InDefinedShape var8 = (FieldDescription.InDefinedShape)var6.get(var7.toString());
         FieldVisitor var9;
         if (var8 != null && this.fieldMatcher.matches(var8)) {
            var9 = REMOVE_FIELD;
         } else {
            var9 = super.visitField(var1, var2, var3, var4, var5);
         }

         return var9;
      }

      @MaybeNull
      public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
         Map var6 = this.methods;
         StringBuilder var7 = new StringBuilder();
         var7.append(var2);
         var7.append(var3);
         MethodDescription var8 = (MethodDescription)var6.get(var7.toString());
         MethodVisitor var9;
         if (var8 != null && this.methodMatcher.matches(var8)) {
            var9 = REMOVE_METHOD;
         } else {
            var9 = super.visitMethod(var1, var2, var3, var4, var5);
         }

         return var9;
      }
   }
}
