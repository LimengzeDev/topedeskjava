package net.bytebuddy.asm;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.modifier.ModifierContributor;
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
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ModifierAdjustment extends AsmVisitorWrapper.AbstractBase {
   private final List<Adjustment<FieldDescription.InDefinedShape>> fieldAdjustments;
   private final List<Adjustment<MethodDescription>> methodAdjustments;
   private final List<Adjustment<TypeDescription>> typeAdjustments;

   public ModifierAdjustment() {
      this(Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
   }

   protected ModifierAdjustment(List<Adjustment<TypeDescription>> var1, List<Adjustment<FieldDescription.InDefinedShape>> var2, List<Adjustment<MethodDescription>> var3) {
      this.typeAdjustments = var1;
      this.fieldAdjustments = var2;
      this.methodAdjustments = var3;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         List var2 = this.typeAdjustments;
         ModifierAdjustment var3 = (ModifierAdjustment)var1;
         if (!var2.equals(var3.typeAdjustments)) {
            return false;
         } else if (!this.fieldAdjustments.equals(var3.fieldAdjustments)) {
            return false;
         } else {
            return this.methodAdjustments.equals(var3.methodAdjustments);
         }
      }
   }

   public int hashCode() {
      return ((this.getClass().hashCode() * 31 + this.typeAdjustments.hashCode()) * 31 + this.fieldAdjustments.hashCode()) * 31 + this.methodAdjustments.hashCode();
   }

   public ModifierAdjustment withConstructorModifiers(List<? extends ModifierContributor.ForMethod> var1) {
      return this.withConstructorModifiers(ElementMatchers.any(), (List)var1);
   }

   public ModifierAdjustment withConstructorModifiers(ElementMatcher<? super MethodDescription> var1, List<? extends ModifierContributor.ForMethod> var2) {
      return this.withInvokableModifiers(ElementMatchers.isConstructor().and(var1), (List)var2);
   }

   public ModifierAdjustment withConstructorModifiers(ElementMatcher<? super MethodDescription> var1, ModifierContributor.ForMethod... var2) {
      return this.withConstructorModifiers(var1, Arrays.asList(var2));
   }

   public ModifierAdjustment withConstructorModifiers(ModifierContributor.ForMethod... var1) {
      return this.withConstructorModifiers(Arrays.asList(var1));
   }

   public ModifierAdjustment withFieldModifiers(List<? extends ModifierContributor.ForField> var1) {
      return this.withFieldModifiers(ElementMatchers.any(), (List)var1);
   }

   public ModifierAdjustment withFieldModifiers(ElementMatcher<? super FieldDescription.InDefinedShape> var1, List<? extends ModifierContributor.ForField> var2) {
      return new ModifierAdjustment(this.typeAdjustments, CompoundList.of((Object)(new Adjustment(var1, ModifierContributor.Resolver.of((Collection)var2))), (List)this.fieldAdjustments), this.methodAdjustments);
   }

   public ModifierAdjustment withFieldModifiers(ElementMatcher<? super FieldDescription.InDefinedShape> var1, ModifierContributor.ForField... var2) {
      return this.withFieldModifiers(var1, Arrays.asList(var2));
   }

   public ModifierAdjustment withFieldModifiers(ModifierContributor.ForField... var1) {
      return this.withFieldModifiers(Arrays.asList(var1));
   }

   public ModifierAdjustment withInvokableModifiers(List<? extends ModifierContributor.ForMethod> var1) {
      return this.withInvokableModifiers(ElementMatchers.any(), (List)var1);
   }

   public ModifierAdjustment withInvokableModifiers(ElementMatcher<? super MethodDescription> var1, List<? extends ModifierContributor.ForMethod> var2) {
      return new ModifierAdjustment(this.typeAdjustments, this.fieldAdjustments, CompoundList.of((Object)(new Adjustment(var1, ModifierContributor.Resolver.of((Collection)var2))), (List)this.methodAdjustments));
   }

   public ModifierAdjustment withInvokableModifiers(ElementMatcher<? super MethodDescription> var1, ModifierContributor.ForMethod... var2) {
      return this.withInvokableModifiers(var1, Arrays.asList(var2));
   }

   public ModifierAdjustment withInvokableModifiers(ModifierContributor.ForMethod... var1) {
      return this.withInvokableModifiers(Arrays.asList(var1));
   }

   public ModifierAdjustment withMethodModifiers(List<? extends ModifierContributor.ForMethod> var1) {
      return this.withMethodModifiers(ElementMatchers.any(), (List)var1);
   }

   public ModifierAdjustment withMethodModifiers(ElementMatcher<? super MethodDescription> var1, List<? extends ModifierContributor.ForMethod> var2) {
      return this.withInvokableModifiers(ElementMatchers.isMethod().and(var1), (List)var2);
   }

   public ModifierAdjustment withMethodModifiers(ElementMatcher<? super MethodDescription> var1, ModifierContributor.ForMethod... var2) {
      return this.withMethodModifiers(var1, Arrays.asList(var2));
   }

   public ModifierAdjustment withMethodModifiers(ModifierContributor.ForMethod... var1) {
      return this.withMethodModifiers(Arrays.asList(var1));
   }

   public ModifierAdjustment withTypeModifiers(List<? extends ModifierContributor.ForType> var1) {
      return this.withTypeModifiers(ElementMatchers.any(), (List)var1);
   }

   public ModifierAdjustment withTypeModifiers(ElementMatcher<? super TypeDescription> var1, List<? extends ModifierContributor.ForType> var2) {
      return new ModifierAdjustment(CompoundList.of((Object)(new Adjustment(var1, ModifierContributor.Resolver.of((Collection)var2))), (List)this.typeAdjustments), this.fieldAdjustments, this.methodAdjustments);
   }

   public ModifierAdjustment withTypeModifiers(ElementMatcher<? super TypeDescription> var1, ModifierContributor.ForType... var2) {
      return this.withTypeModifiers(var1, Arrays.asList(var2));
   }

   public ModifierAdjustment withTypeModifiers(ModifierContributor.ForType... var1) {
      return this.withTypeModifiers(Arrays.asList(var1));
   }

   public ModifierAdjustingClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
      HashMap var10 = new HashMap();
      Iterator var13 = var5.iterator();

      while(var13.hasNext()) {
         FieldDescription.InDefinedShape var9 = (FieldDescription.InDefinedShape)var13.next();
         StringBuilder var11 = new StringBuilder();
         var11.append(var9.getInternalName());
         var11.append(var9.getDescriptor());
         var10.put(var11.toString(), var9);
      }

      HashMap var12 = new HashMap();
      Iterator var16 = CompoundList.of((List)var6, (Object)(new MethodDescription.Latent.TypeInitializer(var1))).iterator();

      while(var16.hasNext()) {
         MethodDescription var14 = (MethodDescription)var16.next();
         StringBuilder var15 = new StringBuilder();
         var15.append(var14.getInternalName());
         var15.append(var14.getDescriptor());
         var12.put(var15.toString(), var14);
      }

      return new ModifierAdjustingClassVisitor(var2, this.typeAdjustments, this.fieldAdjustments, this.methodAdjustments, var1, var10, var12);
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Adjustment<T> implements ElementMatcher<T> {
      private final ElementMatcher<? super T> matcher;
      private final ModifierContributor.Resolver<?> resolver;

      protected Adjustment(ElementMatcher<? super T> var1, ModifierContributor.Resolver<?> var2) {
         this.matcher = var1;
         this.resolver = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            ElementMatcher var2 = this.matcher;
            Adjustment var3 = (Adjustment)var1;
            if (!var2.equals(var3.matcher)) {
               return false;
            } else {
               return this.resolver.equals(var3.resolver);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.resolver.hashCode();
      }

      public boolean matches(@MaybeNull T var1) {
         return this.matcher.matches(var1);
      }

      protected int resolve(int var1) {
         return this.resolver.resolve(var1);
      }
   }

   protected static class ModifierAdjustingClassVisitor extends ClassVisitor {
      private final List<Adjustment<FieldDescription.InDefinedShape>> fieldAdjustments;
      private final Map<String, FieldDescription.InDefinedShape> fields;
      private final TypeDescription instrumentedType;
      private final List<Adjustment<MethodDescription>> methodAdjustments;
      private final Map<String, MethodDescription> methods;
      private final List<Adjustment<TypeDescription>> typeAdjustments;

      protected ModifierAdjustingClassVisitor(ClassVisitor var1, List<Adjustment<TypeDescription>> var2, List<Adjustment<FieldDescription.InDefinedShape>> var3, List<Adjustment<MethodDescription>> var4, TypeDescription var5, Map<String, FieldDescription.InDefinedShape> var6, Map<String, MethodDescription> var7) {
         super(OpenedClassReader.ASM_API, var1);
         this.typeAdjustments = var2;
         this.fieldAdjustments = var3;
         this.methodAdjustments = var4;
         this.instrumentedType = var5;
         this.fields = var6;
         this.methods = var7;
      }

      public void visit(int var1, int var2, String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String[] var6) {
         Iterator var8 = this.typeAdjustments.iterator();

         int var7;
         while(true) {
            var7 = var2;
            if (!var8.hasNext()) {
               break;
            }

            Adjustment var9 = (Adjustment)var8.next();
            if (var9.matches(this.instrumentedType)) {
               var7 = var9.resolve(var2);
               break;
            }
         }

         super.visit(var1, var7, var3, var4, var5, var6);
      }

      @MaybeNull
      public FieldVisitor visitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
         Map var7 = this.fields;
         StringBuilder var8 = new StringBuilder();
         var8.append(var2);
         var8.append(var3);
         FieldDescription.InDefinedShape var9 = (FieldDescription.InDefinedShape)var7.get(var8.toString());
         int var6 = var1;
         if (var9 != null) {
            Iterator var11 = this.fieldAdjustments.iterator();

            while(true) {
               var6 = var1;
               if (!var11.hasNext()) {
                  break;
               }

               Adjustment var10 = (Adjustment)var11.next();
               if (var10.matches(var9)) {
                  var6 = var10.resolve(var1);
                  break;
               }
            }
         }

         return super.visitField(var6, var2, var3, var4, var5);
      }

      public void visitInnerClass(String var1, @MaybeNull String var2, @MaybeNull String var3, int var4) {
         int var5 = var4;
         if (this.instrumentedType.getInternalName().equals(var1)) {
            Iterator var7 = this.typeAdjustments.iterator();

            while(true) {
               var5 = var4;
               if (!var7.hasNext()) {
                  break;
               }

               Adjustment var6 = (Adjustment)var7.next();
               if (var6.matches(this.instrumentedType)) {
                  var5 = var6.resolve(var4);
                  break;
               }
            }
         }

         super.visitInnerClass(var1, var2, var3, var5);
      }

      @MaybeNull
      public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
         Map var7 = this.methods;
         StringBuilder var8 = new StringBuilder();
         var8.append(var2);
         var8.append(var3);
         MethodDescription var9 = (MethodDescription)var7.get(var8.toString());
         int var6 = var1;
         if (var9 != null) {
            Iterator var11 = this.methodAdjustments.iterator();

            while(true) {
               var6 = var1;
               if (!var11.hasNext()) {
                  break;
               }

               Adjustment var10 = (Adjustment)var11.next();
               if (var10.matches(var9)) {
                  var6 = var10.resolve(var1);
                  break;
               }
            }
         }

         return super.visitMethod(var6, var2, var3, var4, var5);
      }
   }
}
