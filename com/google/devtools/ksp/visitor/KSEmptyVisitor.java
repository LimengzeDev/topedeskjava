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
import com.google.devtools.ksp.symbol.KSVisitor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001d\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u001d\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\u001d\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001d\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010 J\u001d\u0010!\u001a\u00028\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010$J\u001d\u0010%\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00020&2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010'J\u001d\u0010(\u001a\u00028\u00012\u0006\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010+J\u001d\u0010,\u001a\u00028\u00012\u0006\u0010-\u001a\u00020.2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010/J\u001d\u00100\u001a\u00028\u00012\u0006\u00101\u001a\u0002022\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00103J\u001d\u00104\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\tJ\u001d\u00105\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u0002062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00107J\u001d\u00108\u001a\u00028\u00012\u0006\u00109\u001a\u00020:2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010;J\u001d\u0010<\u001a\u00028\u00012\u0006\u0010=\u001a\u00020>2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010?J\u001d\u0010@\u001a\u00028\u00012\u0006\u0010A\u001a\u00020B2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010CJ\u001d\u0010D\u001a\u00028\u00012\u0006\u0010E\u001a\u00020F2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010GJ\u001d\u0010H\u001a\u00028\u00012\u0006\u0010I\u001a\u00020J2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010KJ\u001d\u0010L\u001a\u00028\u00012\u0006\u0010M\u001a\u00020N2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010OJ\u001d\u0010P\u001a\u00028\u00012\u0006\u0010Q\u001a\u00020R2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010SJ\u001d\u0010T\u001a\u00028\u00012\u0006\u0010U\u001a\u00020V2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010WJ\u001d\u0010X\u001a\u00028\u00012\u0006\u0010Y\u001a\u00020Z2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010[J\u001d\u0010\\\u001a\u00028\u00012\u0006\u0010]\u001a\u00020^2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010_J\u001d\u0010`\u001a\u00028\u00012\u0006\u0010a\u001a\u00020b2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010c¨\u0006d"},
   d2 = {"Lcom/google/devtools/ksp/visitor/KSEmptyVisitor;", "D", "R", "Lcom/google/devtools/ksp/symbol/KSVisitor;", "()V", "defaultHandler", "node", "Lcom/google/devtools/ksp/symbol/KSNode;", "data", "(Lcom/google/devtools/ksp/symbol/KSNode;Ljava/lang/Object;)Ljava/lang/Object;", "visitAnnotated", "annotated", "Lcom/google/devtools/ksp/symbol/KSAnnotated;", "(Lcom/google/devtools/ksp/symbol/KSAnnotated;Ljava/lang/Object;)Ljava/lang/Object;", "visitAnnotation", "annotation", "Lcom/google/devtools/ksp/symbol/KSAnnotation;", "(Lcom/google/devtools/ksp/symbol/KSAnnotation;Ljava/lang/Object;)Ljava/lang/Object;", "visitCallableReference", "reference", "Lcom/google/devtools/ksp/symbol/KSCallableReference;", "(Lcom/google/devtools/ksp/symbol/KSCallableReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitClassDeclaration", "classDeclaration", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSClassDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitClassifierReference", "Lcom/google/devtools/ksp/symbol/KSClassifierReference;", "(Lcom/google/devtools/ksp/symbol/KSClassifierReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitDeclaration", "declaration", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitDeclarationContainer", "declarationContainer", "Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;", "(Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;Ljava/lang/Object;)Ljava/lang/Object;", "visitDynamicReference", "Lcom/google/devtools/ksp/symbol/KSDynamicReference;", "(Lcom/google/devtools/ksp/symbol/KSDynamicReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitFile", "file", "Lcom/google/devtools/ksp/symbol/KSFile;", "(Lcom/google/devtools/ksp/symbol/KSFile;Ljava/lang/Object;)Ljava/lang/Object;", "visitFunctionDeclaration", "function", "Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitModifierListOwner", "modifierListOwner", "Lcom/google/devtools/ksp/symbol/KSModifierListOwner;", "(Lcom/google/devtools/ksp/symbol/KSModifierListOwner;Ljava/lang/Object;)Ljava/lang/Object;", "visitNode", "visitParenthesizedReference", "Lcom/google/devtools/ksp/symbol/KSParenthesizedReference;", "(Lcom/google/devtools/ksp/symbol/KSParenthesizedReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertyAccessor", "accessor", "Lcom/google/devtools/ksp/symbol/KSPropertyAccessor;", "(Lcom/google/devtools/ksp/symbol/KSPropertyAccessor;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertyDeclaration", "property", "Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertyGetter", "getter", "Lcom/google/devtools/ksp/symbol/KSPropertyGetter;", "(Lcom/google/devtools/ksp/symbol/KSPropertyGetter;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertySetter", "setter", "Lcom/google/devtools/ksp/symbol/KSPropertySetter;", "(Lcom/google/devtools/ksp/symbol/KSPropertySetter;Ljava/lang/Object;)Ljava/lang/Object;", "visitReferenceElement", "element", "Lcom/google/devtools/ksp/symbol/KSReferenceElement;", "(Lcom/google/devtools/ksp/symbol/KSReferenceElement;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeAlias", "typeAlias", "Lcom/google/devtools/ksp/symbol/KSTypeAlias;", "(Lcom/google/devtools/ksp/symbol/KSTypeAlias;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeArgument", "typeArgument", "Lcom/google/devtools/ksp/symbol/KSTypeArgument;", "(Lcom/google/devtools/ksp/symbol/KSTypeArgument;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeParameter", "typeParameter", "Lcom/google/devtools/ksp/symbol/KSTypeParameter;", "(Lcom/google/devtools/ksp/symbol/KSTypeParameter;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeReference", "typeReference", "Lcom/google/devtools/ksp/symbol/KSTypeReference;", "(Lcom/google/devtools/ksp/symbol/KSTypeReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitValueArgument", "valueArgument", "Lcom/google/devtools/ksp/symbol/KSValueArgument;", "(Lcom/google/devtools/ksp/symbol/KSValueArgument;Ljava/lang/Object;)Ljava/lang/Object;", "visitValueParameter", "valueParameter", "Lcom/google/devtools/ksp/symbol/KSValueParameter;", "(Lcom/google/devtools/ksp/symbol/KSValueParameter;Ljava/lang/Object;)Ljava/lang/Object;", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class KSEmptyVisitor<D, R> implements KSVisitor<D, R> {
   public abstract R defaultHandler(KSNode var1, D var2);

   public R visitAnnotated(KSAnnotated var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "annotated");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitAnnotation(KSAnnotation var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitCallableReference(KSCallableReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitClassDeclaration(KSClassDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "classDeclaration");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitClassifierReference(KSClassifierReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitDeclaration(KSDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "declaration");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitDeclarationContainer(KSDeclarationContainer var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "declarationContainer");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitDynamicReference(KSDynamicReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitFile(KSFile var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitFunctionDeclaration(KSFunctionDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "function");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitModifierListOwner(KSModifierListOwner var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "modifierListOwner");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitNode(KSNode var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "node");
      return this.defaultHandler(var1, var2);
   }

   public R visitParenthesizedReference(KSParenthesizedReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitPropertyAccessor(KSPropertyAccessor var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "accessor");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitPropertyDeclaration(KSPropertyDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "property");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitPropertyGetter(KSPropertyGetter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "getter");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitPropertySetter(KSPropertySetter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "setter");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitReferenceElement(KSReferenceElement var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "element");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitTypeAlias(KSTypeAlias var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeAlias");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitTypeArgument(KSTypeArgument var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeArgument");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitTypeParameter(KSTypeParameter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitTypeReference(KSTypeReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeReference");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitValueArgument(KSValueArgument var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "valueArgument");
      return this.defaultHandler((KSNode)var1, var2);
   }

   public R visitValueParameter(KSValueParameter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "valueParameter");
      return this.defaultHandler((KSNode)var1, var2);
   }
}
