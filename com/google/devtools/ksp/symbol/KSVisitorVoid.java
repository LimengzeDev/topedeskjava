package com.google.devtools.ksp.symbol;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\bJ\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\fJ\u001d\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\"J\u001d\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010&J\u001d\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010*J\u001d\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010.J\u001d\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u0002012\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u00102J\u001d\u00103\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u0002042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u00105J\u001d\u00106\u001a\u00020\u00022\u0006\u00107\u001a\u0002082\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u00109J\u001d\u0010:\u001a\u00020\u00022\u0006\u0010;\u001a\u00020<2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010=J\u001d\u0010>\u001a\u00020\u00022\u0006\u0010?\u001a\u00020@2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010AJ\u001d\u0010B\u001a\u00020\u00022\u0006\u0010C\u001a\u00020D2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010EJ\u001d\u0010F\u001a\u00020\u00022\u0006\u0010G\u001a\u00020H2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010IJ\u001d\u0010J\u001a\u00020\u00022\u0006\u0010K\u001a\u00020L2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010MJ\u001d\u0010N\u001a\u00020\u00022\u0006\u0010O\u001a\u00020P2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010QJ\u001d\u0010R\u001a\u00020\u00022\u0006\u0010S\u001a\u00020T2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010UJ\u001d\u0010V\u001a\u00020\u00022\u0006\u0010W\u001a\u00020X2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010YJ\u001d\u0010Z\u001a\u00020\u00022\u0006\u0010[\u001a\u00020\\2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010]J\u001d\u0010^\u001a\u00020\u00022\u0006\u0010_\u001a\u00020`2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010a¨\u0006b"},
   d2 = {"Lcom/google/devtools/ksp/symbol/KSVisitorVoid;", "Lcom/google/devtools/ksp/symbol/KSVisitor;", "", "()V", "visitAnnotated", "annotated", "Lcom/google/devtools/ksp/symbol/KSAnnotated;", "data", "(Lcom/google/devtools/ksp/symbol/KSAnnotated;Lkotlin/Unit;)V", "visitAnnotation", "annotation", "Lcom/google/devtools/ksp/symbol/KSAnnotation;", "(Lcom/google/devtools/ksp/symbol/KSAnnotation;Lkotlin/Unit;)V", "visitCallableReference", "reference", "Lcom/google/devtools/ksp/symbol/KSCallableReference;", "(Lcom/google/devtools/ksp/symbol/KSCallableReference;Lkotlin/Unit;)V", "visitClassDeclaration", "classDeclaration", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSClassDeclaration;Lkotlin/Unit;)V", "visitClassifierReference", "Lcom/google/devtools/ksp/symbol/KSClassifierReference;", "(Lcom/google/devtools/ksp/symbol/KSClassifierReference;Lkotlin/Unit;)V", "visitDeclaration", "declaration", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSDeclaration;Lkotlin/Unit;)V", "visitDeclarationContainer", "declarationContainer", "Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;", "(Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;Lkotlin/Unit;)V", "visitDynamicReference", "Lcom/google/devtools/ksp/symbol/KSDynamicReference;", "(Lcom/google/devtools/ksp/symbol/KSDynamicReference;Lkotlin/Unit;)V", "visitFile", "file", "Lcom/google/devtools/ksp/symbol/KSFile;", "(Lcom/google/devtools/ksp/symbol/KSFile;Lkotlin/Unit;)V", "visitFunctionDeclaration", "function", "Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;Lkotlin/Unit;)V", "visitModifierListOwner", "modifierListOwner", "Lcom/google/devtools/ksp/symbol/KSModifierListOwner;", "(Lcom/google/devtools/ksp/symbol/KSModifierListOwner;Lkotlin/Unit;)V", "visitNode", "node", "Lcom/google/devtools/ksp/symbol/KSNode;", "(Lcom/google/devtools/ksp/symbol/KSNode;Lkotlin/Unit;)V", "visitParenthesizedReference", "Lcom/google/devtools/ksp/symbol/KSParenthesizedReference;", "(Lcom/google/devtools/ksp/symbol/KSParenthesizedReference;Lkotlin/Unit;)V", "visitPropertyAccessor", "accessor", "Lcom/google/devtools/ksp/symbol/KSPropertyAccessor;", "(Lcom/google/devtools/ksp/symbol/KSPropertyAccessor;Lkotlin/Unit;)V", "visitPropertyDeclaration", "property", "Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;Lkotlin/Unit;)V", "visitPropertyGetter", "getter", "Lcom/google/devtools/ksp/symbol/KSPropertyGetter;", "(Lcom/google/devtools/ksp/symbol/KSPropertyGetter;Lkotlin/Unit;)V", "visitPropertySetter", "setter", "Lcom/google/devtools/ksp/symbol/KSPropertySetter;", "(Lcom/google/devtools/ksp/symbol/KSPropertySetter;Lkotlin/Unit;)V", "visitReferenceElement", "element", "Lcom/google/devtools/ksp/symbol/KSReferenceElement;", "(Lcom/google/devtools/ksp/symbol/KSReferenceElement;Lkotlin/Unit;)V", "visitTypeAlias", "typeAlias", "Lcom/google/devtools/ksp/symbol/KSTypeAlias;", "(Lcom/google/devtools/ksp/symbol/KSTypeAlias;Lkotlin/Unit;)V", "visitTypeArgument", "typeArgument", "Lcom/google/devtools/ksp/symbol/KSTypeArgument;", "(Lcom/google/devtools/ksp/symbol/KSTypeArgument;Lkotlin/Unit;)V", "visitTypeParameter", "typeParameter", "Lcom/google/devtools/ksp/symbol/KSTypeParameter;", "(Lcom/google/devtools/ksp/symbol/KSTypeParameter;Lkotlin/Unit;)V", "visitTypeReference", "typeReference", "Lcom/google/devtools/ksp/symbol/KSTypeReference;", "(Lcom/google/devtools/ksp/symbol/KSTypeReference;Lkotlin/Unit;)V", "visitValueArgument", "valueArgument", "Lcom/google/devtools/ksp/symbol/KSValueArgument;", "(Lcom/google/devtools/ksp/symbol/KSValueArgument;Lkotlin/Unit;)V", "visitValueParameter", "valueParameter", "Lcom/google/devtools/ksp/symbol/KSValueParameter;", "(Lcom/google/devtools/ksp/symbol/KSValueParameter;Lkotlin/Unit;)V", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class KSVisitorVoid implements KSVisitor<Unit, Unit> {
   public void visitAnnotated(KSAnnotated var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "annotated");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitAnnotation(KSAnnotation var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitCallableReference(KSCallableReference var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitClassDeclaration(KSClassDeclaration var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "classDeclaration");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitClassifierReference(KSClassifierReference var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitDeclaration(KSDeclaration var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "declaration");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitDeclarationContainer(KSDeclarationContainer var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "declarationContainer");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitDynamicReference(KSDynamicReference var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitFile(KSFile var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitFunctionDeclaration(KSFunctionDeclaration var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "function");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitModifierListOwner(KSModifierListOwner var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "modifierListOwner");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitNode(KSNode var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "node");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitParenthesizedReference(KSParenthesizedReference var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitPropertyAccessor(KSPropertyAccessor var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "accessor");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitPropertyDeclaration(KSPropertyDeclaration var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "property");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitPropertyGetter(KSPropertyGetter var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "getter");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitPropertySetter(KSPropertySetter var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "setter");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitReferenceElement(KSReferenceElement var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "element");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitTypeAlias(KSTypeAlias var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "typeAlias");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitTypeArgument(KSTypeArgument var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "typeArgument");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitTypeParameter(KSTypeParameter var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitTypeReference(KSTypeReference var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "typeReference");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitValueArgument(KSValueArgument var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "valueArgument");
      Intrinsics.checkNotNullParameter(var2, "data");
   }

   public void visitValueParameter(KSValueParameter var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "valueParameter");
      Intrinsics.checkNotNullParameter(var2, "data");
   }
}
