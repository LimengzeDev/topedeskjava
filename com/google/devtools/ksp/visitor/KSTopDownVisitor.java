package com.google.devtools.ksp.visitor;

import com.google.devtools.ksp.symbol.KSAnnotated;
import com.google.devtools.ksp.symbol.KSAnnotation;
import com.google.devtools.ksp.symbol.KSCallableReference;
import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSClassifierReference;
import com.google.devtools.ksp.symbol.KSDeclaration;
import com.google.devtools.ksp.symbol.KSDeclarationContainer;
import com.google.devtools.ksp.symbol.KSFunctionDeclaration;
import com.google.devtools.ksp.symbol.KSNode;
import com.google.devtools.ksp.symbol.KSParenthesizedReference;
import com.google.devtools.ksp.symbol.KSPropertyDeclaration;
import com.google.devtools.ksp.symbol.KSPropertyGetter;
import com.google.devtools.ksp.symbol.KSPropertySetter;
import com.google.devtools.ksp.symbol.KSReferenceElement;
import com.google.devtools.ksp.symbol.KSTypeAlias;
import com.google.devtools.ksp.symbol.KSTypeArgument;
import com.google.devtools.ksp.symbol.KSTypeParameter;
import com.google.devtools.ksp.symbol.KSTypeReference;
import com.google.devtools.ksp.symbol.KSValueParameter;
import com.google.devtools.ksp.symbol.KSVisitor;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

@Metadata(
   d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001d\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u001d\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00172\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018J\u001d\u0010\u0019\u001a\u00028\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001d\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010 J\u001d\u0010!\u001a\u00028\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010$J\u001d\u0010%\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020&2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010'J\u001d\u0010(\u001a\u00028\u00012\u0006\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010+J\u001d\u0010,\u001a\u00028\u00012\u0006\u0010-\u001a\u00020.2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010/J\u001d\u00100\u001a\u00028\u00012\u0006\u00101\u001a\u0002022\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00103J\u001d\u00104\u001a\u00028\u00012\u0006\u00105\u001a\u0002062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00107J\u001d\u00108\u001a\u00028\u00012\u0006\u00109\u001a\u00020:2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010;J\u001d\u0010<\u001a\u00028\u00012\u0006\u0010=\u001a\u00020>2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010?J\u001d\u0010@\u001a\u00028\u00012\u0006\u0010A\u001a\u00020B2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010CJ\u001d\u0010D\u001a\u00028\u00012\u0006\u0010E\u001a\u00020F2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010GJ\u001d\u0010H\u001a\u00028\u00012\u0006\u0010I\u001a\u00020J2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010KJ\u0019\u0010L\u001a\u00028\u0001*\u00020M2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010NJ\u001f\u0010L\u001a\u00020O*\b\u0012\u0004\u0012\u00020M0P2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010QJ\u001f\u0010L\u001a\u00020O*\b\u0012\u0004\u0012\u00020M0R2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010S¨\u0006T"},
   d2 = {"Lcom/google/devtools/ksp/visitor/KSTopDownVisitor;", "D", "R", "Lcom/google/devtools/ksp/visitor/KSDefaultVisitor;", "()V", "visitAnnotated", "annotated", "Lcom/google/devtools/ksp/symbol/KSAnnotated;", "data", "(Lcom/google/devtools/ksp/symbol/KSAnnotated;Ljava/lang/Object;)Ljava/lang/Object;", "visitAnnotation", "annotation", "Lcom/google/devtools/ksp/symbol/KSAnnotation;", "(Lcom/google/devtools/ksp/symbol/KSAnnotation;Ljava/lang/Object;)Ljava/lang/Object;", "visitCallableReference", "reference", "Lcom/google/devtools/ksp/symbol/KSCallableReference;", "(Lcom/google/devtools/ksp/symbol/KSCallableReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitClassDeclaration", "classDeclaration", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSClassDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitClassifierReference", "Lcom/google/devtools/ksp/symbol/KSClassifierReference;", "(Lcom/google/devtools/ksp/symbol/KSClassifierReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitDeclaration", "declaration", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitDeclarationContainer", "declarationContainer", "Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;", "(Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;Ljava/lang/Object;)Ljava/lang/Object;", "visitFunctionDeclaration", "function", "Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitParenthesizedReference", "Lcom/google/devtools/ksp/symbol/KSParenthesizedReference;", "(Lcom/google/devtools/ksp/symbol/KSParenthesizedReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertyDeclaration", "property", "Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertyGetter", "getter", "Lcom/google/devtools/ksp/symbol/KSPropertyGetter;", "(Lcom/google/devtools/ksp/symbol/KSPropertyGetter;Ljava/lang/Object;)Ljava/lang/Object;", "visitPropertySetter", "setter", "Lcom/google/devtools/ksp/symbol/KSPropertySetter;", "(Lcom/google/devtools/ksp/symbol/KSPropertySetter;Ljava/lang/Object;)Ljava/lang/Object;", "visitReferenceElement", "element", "Lcom/google/devtools/ksp/symbol/KSReferenceElement;", "(Lcom/google/devtools/ksp/symbol/KSReferenceElement;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeAlias", "typeAlias", "Lcom/google/devtools/ksp/symbol/KSTypeAlias;", "(Lcom/google/devtools/ksp/symbol/KSTypeAlias;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeArgument", "typeArgument", "Lcom/google/devtools/ksp/symbol/KSTypeArgument;", "(Lcom/google/devtools/ksp/symbol/KSTypeArgument;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeParameter", "typeParameter", "Lcom/google/devtools/ksp/symbol/KSTypeParameter;", "(Lcom/google/devtools/ksp/symbol/KSTypeParameter;Ljava/lang/Object;)Ljava/lang/Object;", "visitTypeReference", "typeReference", "Lcom/google/devtools/ksp/symbol/KSTypeReference;", "(Lcom/google/devtools/ksp/symbol/KSTypeReference;Ljava/lang/Object;)Ljava/lang/Object;", "visitValueParameter", "valueParameter", "Lcom/google/devtools/ksp/symbol/KSValueParameter;", "(Lcom/google/devtools/ksp/symbol/KSValueParameter;Ljava/lang/Object;)Ljava/lang/Object;", "accept", "Lcom/google/devtools/ksp/symbol/KSNode;", "(Lcom/google/devtools/ksp/symbol/KSNode;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "(Ljava/util/List;Ljava/lang/Object;)V", "Lkotlin/sequences/Sequence;", "(Lkotlin/sequences/Sequence;Ljava/lang/Object;)V", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class KSTopDownVisitor<D, R> extends KSDefaultVisitor<D, R> {
   private final R accept(KSNode var1, D var2) {
      return var1.accept((KSVisitor)this, var2);
   }

   private final void accept(List<? extends KSNode> var1, D var2) {
      Iterator var3 = ((Iterable)var1).iterator();

      while(var3.hasNext()) {
         ((KSNode)var3.next()).accept((KSVisitor)this, var2);
      }

   }

   private final void accept(Sequence<? extends KSNode> var1, D var2) {
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         ((KSNode)var3.next()).accept((KSVisitor)this, var2);
      }

   }

   public R visitAnnotated(KSAnnotated var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "annotated");
      this.accept(var1.getAnnotations(), var2);
      return super.visitAnnotated(var1, var2);
   }

   public R visitAnnotation(KSAnnotation var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      this.accept((KSNode)var1.getAnnotationType(), var2);
      this.accept(var1.getArguments(), var2);
      return super.visitAnnotation(var1, var2);
   }

   public R visitCallableReference(KSCallableReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      this.accept(var1.getFunctionParameters(), var2);
      KSTypeReference var3 = var1.getReceiverType();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      this.accept((KSNode)var1.getReturnType(), var2);
      return super.visitCallableReference(var1, var2);
   }

   public R visitClassDeclaration(KSClassDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "classDeclaration");
      this.accept(var1.getSuperTypes(), var2);
      return super.visitClassDeclaration(var1, var2);
   }

   public R visitClassifierReference(KSClassifierReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      KSClassifierReference var3 = var1.getQualifier();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      return super.visitClassifierReference(var1, var2);
   }

   public R visitDeclaration(KSDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "declaration");
      this.accept(var1.getTypeParameters(), var2);
      return super.visitDeclaration(var1, var2);
   }

   public R visitDeclarationContainer(KSDeclarationContainer var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "declarationContainer");
      this.accept(var1.getDeclarations(), var2);
      return super.visitDeclarationContainer(var1, var2);
   }

   public R visitFunctionDeclaration(KSFunctionDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "function");
      KSTypeReference var3 = var1.getExtensionReceiver();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      this.accept(var1.getParameters(), var2);
      var3 = var1.getReturnType();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      return super.visitFunctionDeclaration(var1, var2);
   }

   public R visitParenthesizedReference(KSParenthesizedReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "reference");
      this.accept((KSNode)var1.getElement(), var2);
      return super.visitParenthesizedReference(var1, var2);
   }

   public R visitPropertyDeclaration(KSPropertyDeclaration var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "property");
      this.accept((KSNode)var1.getType(), var2);
      KSTypeReference var3 = var1.getExtensionReceiver();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      KSPropertyGetter var4 = var1.getGetter();
      if (var4 != null) {
         this.accept((KSNode)var4, var2);
      }

      KSPropertySetter var5 = var1.getSetter();
      if (var5 != null) {
         this.accept((KSNode)var5, var2);
      }

      return super.visitPropertyDeclaration(var1, var2);
   }

   public R visitPropertyGetter(KSPropertyGetter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "getter");
      KSTypeReference var3 = var1.getReturnType();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      return super.visitPropertyGetter(var1, var2);
   }

   public R visitPropertySetter(KSPropertySetter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "setter");
      this.accept((KSNode)var1.getParameter(), var2);
      return super.visitPropertySetter(var1, var2);
   }

   public R visitReferenceElement(KSReferenceElement var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "element");
      this.accept(var1.getTypeArguments(), var2);
      return super.visitReferenceElement(var1, var2);
   }

   public R visitTypeAlias(KSTypeAlias var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeAlias");
      this.accept((KSNode)var1.getType(), var2);
      return super.visitTypeAlias(var1, var2);
   }

   public R visitTypeArgument(KSTypeArgument var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeArgument");
      KSTypeReference var3 = var1.getType();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      return super.visitTypeArgument(var1, var2);
   }

   public R visitTypeParameter(KSTypeParameter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      this.accept(var1.getBounds(), var2);
      return super.visitTypeParameter(var1, var2);
   }

   public R visitTypeReference(KSTypeReference var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "typeReference");
      KSReferenceElement var3 = var1.getElement();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      return super.visitTypeReference(var1, var2);
   }

   public R visitValueParameter(KSValueParameter var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "valueParameter");
      KSTypeReference var3 = var1.getType();
      if (var3 != null) {
         this.accept((KSNode)var3, var2);
      }

      return super.visitValueParameter(var1, var2);
   }
}
