package com.google.devtools.ksp.visitor;

import com.google.devtools.ksp.symbol.KSAnnotated;
import com.google.devtools.ksp.symbol.KSAnnotation;
import com.google.devtools.ksp.symbol.KSCallableReference;
import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSClassifierReference;
import com.google.devtools.ksp.symbol.KSDeclaration;
import com.google.devtools.ksp.symbol.KSDeclarationContainer;
import com.google.devtools.ksp.symbol.KSDynamicReference;
import com.google.devtools.ksp.symbol.KSFile;
import com.google.devtools.ksp.symbol.KSFunctionDeclaration;
import com.google.devtools.ksp.symbol.KSModifierListOwner;
import com.google.devtools.ksp.symbol.KSNode;
import com.google.devtools.ksp.symbol.KSParenthesizedReference;
import com.google.devtools.ksp.symbol.KSPropertyAccessor;
import com.google.devtools.ksp.symbol.KSPropertyDeclaration;
import com.google.devtools.ksp.symbol.KSPropertyGetter;
import com.google.devtools.ksp.symbol.KSPropertySetter;
import com.google.devtools.ksp.symbol.KSReferenceElement;
import com.google.devtools.ksp.symbol.KSTypeAlias;
import com.google.devtools.ksp.symbol.KSTypeArgument;
import com.google.devtools.ksp.symbol.KSTypeParameter;
import com.google.devtools.ksp.symbol.KSTypeReference;
import com.google.devtools.ksp.symbol.KSValueArgument;
import com.google.devtools.ksp.symbol.KSValueParameter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001d\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u001d\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00172\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018J\u001d\u0010\u0019\u001a\u00028\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001d\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010 J\u001d\u0010!\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\"2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010#J\u001d\u0010$\u001a\u00028\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010'J\u001d\u0010(\u001a\u00028\u00012\u0006\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010+J\u001d\u0010,\u001a\u00028\u00012\u0006\u0010-\u001a\u00020.2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010/J\u001d\u00100\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u0002012\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00102J\u001d\u00103\u001a\u00028\u00012\u0006\u00104\u001a\u0002052\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00106J\u001d\u00107\u001a\u00028\u00012\u0006\u00108\u001a\u0002092\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010:J\u001d\u0010;\u001a\u00028\u00012\u0006\u0010<\u001a\u00020=2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010>J\u001d\u0010?\u001a\u00028\u00012\u0006\u0010@\u001a\u00020A2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010BJ\u001d\u0010C\u001a\u00028\u00012\u0006\u0010D\u001a\u00020E2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010FJ\u001d\u0010G\u001a\u00028\u00012\u0006\u0010H\u001a\u00020I2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010JJ\u001d\u0010K\u001a\u00028\u00012\u0006\u0010L\u001a\u00020M2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010NJ\u001d\u0010O\u001a\u00028\u00012\u0006\u0010P\u001a\u00020Q2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010RJ\u001d\u0010S\u001a\u00028\u00012\u0006\u0010T\u001a\u00020U2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010VJ\u001d\u0010W\u001a\u00028\u00012\u0006\u0010X\u001a\u00020Y2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010ZJ\u001d\u0010[\u001a\u00028\u00012\u0006\u0010\\\u001a\u00020]2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010^¨\u0006_"},
   d2 = {"Lcom/google/devtools/ksp/visitor/KSDefaultVisitor;", "D", "R", "Lcom/google/devtools/ksp/visitor/KSEmptyVisitor;", "()V", "visitAnnotated", "annotated", "Lcom/google/devtools/ksp/symbol/KSAnnotated;", "data", "(Lcom/google/devtools/ksp/symbol/KSAnnotated;Ljava/lang/Object;)Ljava/lang/Object;", "visitAnnotation", "annotation", "Lcom/google/devtools/ksp/symbol/KSAnnotation;", "(Lcom/google/devtools/ksp/symbol/KSAnnotation;Ljava/lang/Object;)Ljava/lang/Object;", "visitCallableReference", "reference", "Lcom/google/devtools/ksp/symbol/KSCallableReference;", "(Lcom/google/devtools/ksp/symbol/KSCallableReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitClassDeclaration", "classDeclaration", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSClassDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitClassifierReference", "Lcom/google/devtools/ksp/symbol/KSClassifierReference;", "(Lcom/google/devtools/ksp/symbol/KSClassifierReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitDeclaration", "declaration", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitDeclarationContainer", "declarationContainer", "Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;", "(Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;Ljava/lang/Object;)Ljava/lang/Object;", "visitDynamicReference", "Lcom/google/devtools/ksp/symbol/KSDynamicReference;", "(Lcom/google/devtools/ksp/symbol/KSDynamicReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitFile", "file", "Lcom/google/devtools/ksp/symbol/KSFile;", "(Lcom/google/devtools/ksp/symbol/KSFile;Ljava/lang/Object;)Ljava/lang/Object;", "visitFunctionDeclaration", "function", "Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitModifierListOwner", "modifierListOwner", "Lcom/google/devtools/ksp/symbol/KSModifierListOwner;", "(Lcom/google/devtools/ksp/symbol/KSModifierListOwner;Ljava/lang/Object;)Ljava/lang/Object;", "visitParenthesizedReference", "Lcom/google/devtools/ksp/symbol/KSParenthesizedReference;", "(Lcom/google/devtools/ksp/symbol/KSParenthesizedReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertyAccessor", "accessor", "Lcom/google/devtools/ksp/symbol/KSPropertyAccessor;", "(Lcom/google/devtools/ksp/symbol/KSPropertyAccessor;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertyDeclaration", "property", "Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertyGetter", "getter", "Lcom/google/devtools/ksp/symbol/KSPropertyGetter;", "(Lcom/google/devtools/ksp/symbol/KSPropertyGetter;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertySetter", "setter", "Lcom/google/devtools/ksp/symbol/KSPropertySetter;", "(Lcom/google/devtools/ksp/symbol/KSPropertySetter;Ljava/lang/Object;)Ljava/lang/Object;", "visitReferenceElement", "element", "Lcom/google/devtools/ksp/symbol/KSReferenceElement;", "(Lcom/google/devtools/ksp/symbol/KSReferenceElement;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeAlias", "typeAlias", "Lcom/google/devtools/ksp/symbol/KSTypeAlias;", "(Lcom/google/devtools/ksp/symbol/KSTypeAlias;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeArgument", "typeArgument", "Lcom/google/devtools/ksp/symbol/KSTypeArgument;", "(Lcom/google/devtools/ksp/symbol/KSTypeArgument;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeParameter", "typeParameter", "Lcom/google/devtools/ksp/symbol/KSTypeParameter;", "(Lcom/google/devtools/ksp/symbol/KSTypeParameter;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeReference", "typeReference", "Lcom/google/devtools/ksp/symbol/KSTypeReference;", "(Lcom/google/devtools/ksp/symbol/KSTypeReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitValueArgument", "valueArgument", "Lcom/google/devtools/ksp/symbol/KSValueArgument;", "(Lcom/google/devtools/ksp/symbol/KSValueArgument;Ljava/lang/Object;)Ljava/lang/Object;", "visitValueParameter", "valueParameter", "Lcom/google/devtools/ksp/symbol/KSValueParameter;", "(Lcom/google/devtools/ksp/symbol/KSValueParameter;Ljava/lang/Object;)Ljava/lang/Object;", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class KSDefaultVisitor<D, R> extends KSEmptyVisitor<D, R> {
   public R visitAnnotated(KSAnnotated var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "annotated");
      this.visitNode((KSNode)var1, var2);
      return super.visitAnnotated(var1, var2);
   }

   public R visitAnnotation(KSAnnotation var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      this.visitNode((KSNode)var1, var2);
      return super.visitAnnotation(var1, var2);
   }

   public R visitCallableReference(KSCallableReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      this.visitReferenceElement((KSReferenceElement)var1, var2);
      return super.visitCallableReference(var1, var2);
   }

   public R visitClassDeclaration(KSClassDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "classDeclaration");
      this.visitDeclaration((KSDeclaration)var1, var2);
      this.visitDeclarationContainer((KSDeclarationContainer)var1, var2);
      return super.visitClassDeclaration(var1, var2);
   }

   public R visitClassifierReference(KSClassifierReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      this.visitReferenceElement((KSReferenceElement)var1, var2);
      return super.visitClassifierReference(var1, var2);
   }

   public R visitDeclaration(KSDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "declaration");
      this.visitAnnotated((KSAnnotated)var1, var2);
      this.visitModifierListOwner((KSModifierListOwner)var1, var2);
      return super.visitDeclaration(var1, var2);
   }

   public R visitDeclarationContainer(KSDeclarationContainer var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "declarationContainer");
      this.visitNode((KSNode)var1, var2);
      return super.visitDeclarationContainer(var1, var2);
   }

   public R visitDynamicReference(KSDynamicReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      this.visitReferenceElement((KSReferenceElement)var1, var2);
      return super.visitDynamicReference(var1, var2);
   }

   public R visitFile(KSFile var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      this.visitAnnotated((KSAnnotated)var1, var2);
      this.visitDeclarationContainer((KSDeclarationContainer)var1, var2);
      return super.visitFile(var1, var2);
   }

   public R visitFunctionDeclaration(KSFunctionDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "function");
      this.visitDeclaration((KSDeclaration)var1, var2);
      this.visitDeclarationContainer((KSDeclarationContainer)var1, var2);
      return super.visitFunctionDeclaration(var1, var2);
   }

   public R visitModifierListOwner(KSModifierListOwner var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "modifierListOwner");
      this.visitNode((KSNode)var1, var2);
      return super.visitModifierListOwner(var1, var2);
   }

   public R visitParenthesizedReference(KSParenthesizedReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      this.visitReferenceElement((KSReferenceElement)var1, var2);
      return super.visitParenthesizedReference(var1, var2);
   }

   public R visitPropertyAccessor(KSPropertyAccessor var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "accessor");
      this.visitModifierListOwner((KSModifierListOwner)var1, var2);
      this.visitAnnotated((KSAnnotated)var1, var2);
      return super.visitPropertyAccessor(var1, var2);
   }

   public R visitPropertyDeclaration(KSPropertyDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "property");
      this.visitDeclaration((KSDeclaration)var1, var2);
      return super.visitPropertyDeclaration(var1, var2);
   }

   public R visitPropertyGetter(KSPropertyGetter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "getter");
      this.visitPropertyAccessor((KSPropertyAccessor)var1, var2);
      return super.visitPropertyGetter(var1, var2);
   }

   public R visitPropertySetter(KSPropertySetter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "setter");
      this.visitPropertyAccessor((KSPropertyAccessor)var1, var2);
      return super.visitPropertySetter(var1, var2);
   }

   public R visitReferenceElement(KSReferenceElement var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "element");
      this.visitNode((KSNode)var1, var2);
      return super.visitReferenceElement(var1, var2);
   }

   public R visitTypeAlias(KSTypeAlias var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeAlias");
      this.visitDeclaration((KSDeclaration)var1, var2);
      return super.visitTypeAlias(var1, var2);
   }

   public R visitTypeArgument(KSTypeArgument var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeArgument");
      this.visitAnnotated((KSAnnotated)var1, var2);
      return super.visitTypeArgument(var1, var2);
   }

   public R visitTypeParameter(KSTypeParameter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      this.visitDeclaration((KSDeclaration)var1, var2);
      return super.visitTypeParameter(var1, var2);
   }

   public R visitTypeReference(KSTypeReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeReference");
      this.visitAnnotated((KSAnnotated)var1, var2);
      this.visitModifierListOwner((KSModifierListOwner)var1, var2);
      return super.visitTypeReference(var1, var2);
   }

   public R visitValueArgument(KSValueArgument var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "valueArgument");
      this.visitAnnotated((KSAnnotated)var1, var2);
      return super.visitValueArgument(var1, var2);
   }

   public R visitValueParameter(KSValueParameter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "valueParameter");
      this.visitAnnotated((KSAnnotated)var1, var2);
      return super.visitValueParameter(var1, var2);
   }
}
