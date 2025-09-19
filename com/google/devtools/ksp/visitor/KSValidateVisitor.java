package com.google.devtools.ksp.visitor;

import com.google.devtools.ksp.symbol.KSAnnotated;
import com.google.devtools.ksp.symbol.KSAnnotation;
import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSDeclaration;
import com.google.devtools.ksp.symbol.KSDeclarationContainer;
import com.google.devtools.ksp.symbol.KSFunctionDeclaration;
import com.google.devtools.ksp.symbol.KSNode;
import com.google.devtools.ksp.symbol.KSPropertyDeclaration;
import com.google.devtools.ksp.symbol.KSType;
import com.google.devtools.ksp.symbol.KSTypeArgument;
import com.google.devtools.ksp.symbol.KSTypeParameter;
import com.google.devtools.ksp.symbol.KSTypeReference;
import com.google.devtools.ksp.symbol.KSValueArgument;
import com.google.devtools.ksp.symbol.KSValueParameter;
import com.google.devtools.ksp.symbol.KSVisitor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0002J\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010%J\u001f\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010)J\u001f\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010-J\u001f\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u0002002\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u00101J\u001f\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u0002042\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u00105J\u001f\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u0002082\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u00109R\"\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"},
   d2 = {"Lcom/google/devtools/ksp/visitor/KSValidateVisitor;", "Lcom/google/devtools/ksp/visitor/KSDefaultVisitor;", "Lcom/google/devtools/ksp/symbol/KSNode;", "", "predicate", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "defaultHandler", "node", "data", "(Lcom/google/devtools/ksp/symbol/KSNode;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "validateType", "type", "Lcom/google/devtools/ksp/symbol/KSType;", "visitAnnotated", "annotated", "Lcom/google/devtools/ksp/symbol/KSAnnotated;", "(Lcom/google/devtools/ksp/symbol/KSAnnotated;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitAnnotation", "annotation", "Lcom/google/devtools/ksp/symbol/KSAnnotation;", "(Lcom/google/devtools/ksp/symbol/KSAnnotation;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitClassDeclaration", "classDeclaration", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSClassDeclaration;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitDeclaration", "declaration", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSDeclaration;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitDeclarationContainer", "declarationContainer", "Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;", "(Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitFunctionDeclaration", "function", "Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitPropertyDeclaration", "property", "Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;", "(Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitTypeParameter", "typeParameter", "Lcom/google/devtools/ksp/symbol/KSTypeParameter;", "(Lcom/google/devtools/ksp/symbol/KSTypeParameter;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitTypeReference", "typeReference", "Lcom/google/devtools/ksp/symbol/KSTypeReference;", "(Lcom/google/devtools/ksp/symbol/KSTypeReference;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitValueArgument", "valueArgument", "Lcom/google/devtools/ksp/symbol/KSValueArgument;", "(Lcom/google/devtools/ksp/symbol/KSValueArgument;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "visitValueParameter", "valueParameter", "Lcom/google/devtools/ksp/symbol/KSValueParameter;", "(Lcom/google/devtools/ksp/symbol/KSValueParameter;Lcom/google/devtools/ksp/symbol/KSNode;)Ljava/lang/Boolean;", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class KSValidateVisitor extends KSDefaultVisitor<KSNode, Boolean> {
   private final Function2<KSNode, KSNode, Boolean> predicate;

   public KSValidateVisitor(Function2<? super KSNode, ? super KSNode, Boolean> var1) {
      Intrinsics.checkNotNullParameter(var1, "predicate");
      super();
      this.predicate = var1;
   }

   private final boolean validateType(KSType var1) {
      boolean var4 = var1.isError();
      boolean var3 = true;
      if (!var4) {
         boolean var2;
         label46: {
            Iterable var6 = (Iterable)var1.getArguments();
            if (!(var6 instanceof Collection) || !((Collection)var6).isEmpty()) {
               Iterator var7 = var6.iterator();

               while(var7.hasNext()) {
                  KSTypeReference var5 = ((KSTypeArgument)var7.next()).getType();
                  if (var5 != null && !(Boolean)var5.accept((KSVisitor)this, (Object)null)) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var2) {
                     var2 = true;
                     break label46;
                  }
               }
            }

            var2 = false;
         }

         if (!var2) {
            return var3;
         }
      }

      var3 = false;
      return var3;
   }

   private static final boolean visitValueArgument$visitValue(KSValidateVisitor var0, KSNode var1, Object var2) {
      boolean var3 = var2 instanceof KSType;
      boolean var4 = true;
      if (var3) {
         var3 = var0.validateType((KSType)var2);
      } else if (var2 instanceof KSAnnotation) {
         var3 = var0.visitAnnotation((KSAnnotation)var2, var1);
      } else {
         var3 = var4;
         if (var2 instanceof List) {
            Iterable var5 = (Iterable)var2;
            if (var5 instanceof Collection && ((Collection)var5).isEmpty()) {
               var3 = var4;
            } else {
               Iterator var6 = var5.iterator();

               while(true) {
                  var3 = var4;
                  if (!var6.hasNext()) {
                     break;
                  }

                  if (!visitValueArgument$visitValue(var0, var1, var6.next())) {
                     var3 = false;
                     break;
                  }
               }
            }
         }
      }

      return var3;
   }

   public Boolean defaultHandler(KSNode var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "node");
      return true;
   }

   public Boolean visitAnnotated(KSAnnotated var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "annotated");
      boolean var5 = (Boolean)this.predicate.invoke(var2, var1);
      boolean var4 = false;
      if (var5) {
         Iterator var6 = var1.getAnnotations().iterator();

         boolean var3;
         while(true) {
            if (!var6.hasNext()) {
               var3 = true;
               break;
            }

            if (!(Boolean)((KSAnnotation)var6.next()).accept((KSVisitor)this, var1)) {
               var3 = false;
               break;
            }
         }

         if (!var3) {
            return var4;
         }
      }

      var4 = true;
      return var4;
   }

   public Boolean visitAnnotation(KSAnnotation var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      boolean var4 = (Boolean)this.predicate.invoke(var2, var1);
      boolean var3 = true;
      Boolean var9 = true;
      if (!var4) {
         return var9;
      } else {
         KSTypeReference var6 = var1.getAnnotationType();
         KSVisitor var5 = (KSVisitor)this;
         if (!(Boolean)var6.accept(var5, var1)) {
            return false;
         } else {
            Iterable var7 = (Iterable)var1.getArguments();
            if (!(var7 instanceof Collection) || !((Collection)var7).isEmpty()) {
               Iterator var10 = var7.iterator();

               while(var10.hasNext()) {
                  KSValueArgument var8 = (KSValueArgument)var10.next();
                  if ((Boolean)var8.accept(var5, var8) ^ true) {
                     return var3 ? false : var9;
                  }
               }
            }

            var3 = false;
            return var3 ? false : var9;
         }
      }
   }

   public Boolean visitClassDeclaration(KSClassDeclaration var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "classDeclaration");
      boolean var4 = var1.asStarProjectedType().isError();
      boolean var3 = false;
      Boolean var6 = false;
      if (var4) {
         return var6;
      } else {
         Iterator var5 = var1.getSuperTypes().iterator();

         do {
            if (!var5.hasNext()) {
               var3 = true;
               break;
            }
         } while((Boolean)((KSTypeReference)var5.next()).accept((KSVisitor)this, var1));

         if (!var3) {
            return var6;
         } else if (!this.visitDeclaration((KSDeclaration)var1, var2)) {
            return var6;
         } else {
            return !this.visitDeclarationContainer((KSDeclarationContainer)var1, var2) ? var6 : true;
         }
      }
   }

   public Boolean visitDeclaration(KSDeclaration var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "declaration");
      boolean var4 = (Boolean)this.predicate.invoke(var2, var1);
      boolean var3 = true;
      if (!var4) {
         return true;
      } else {
         Iterable var5 = (Iterable)var1.getTypeParameters();
         if (!(var5 instanceof Collection) || !((Collection)var5).isEmpty()) {
            Iterator var6 = var5.iterator();

            while(var6.hasNext()) {
               if ((Boolean)((KSTypeParameter)var6.next()).accept((KSVisitor)this, var1) ^ true) {
                  return var3 ? false : this.visitAnnotated((KSAnnotated)var1, var2);
               }
            }
         }

         var3 = false;
         return var3 ? false : this.visitAnnotated((KSAnnotated)var1, var2);
      }
   }

   public Boolean visitDeclarationContainer(KSDeclarationContainer var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "declarationContainer");
      Iterator var7 = var1.getDeclarations().iterator();

      boolean var3;
      boolean var5;
      do {
         boolean var6 = var7.hasNext();
         var5 = false;
         boolean var4 = true;
         if (!var6) {
            var5 = true;
            break;
         }

         KSDeclaration var8 = (KSDeclaration)var7.next();
         var3 = var4;
         if ((Boolean)this.predicate.invoke(var1, var8)) {
            if ((Boolean)var8.accept((KSVisitor)this, var1)) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }
      } while(var3);

      return var5;
   }

   public Boolean visitFunctionDeclaration(KSFunctionDeclaration var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "function");
      KSTypeReference var5 = var1.getReturnType();
      boolean var3 = false;
      Boolean var4 = false;
      if (var5 != null) {
         Function2 var7 = this.predicate;
         KSTypeReference var6 = var1.getReturnType();
         Intrinsics.checkNotNull(var6);
         if ((Boolean)var7.invoke(var1, var6)) {
            var5 = var1.getReturnType();
            Intrinsics.checkNotNull(var5);
            if (!(Boolean)var5.accept((KSVisitor)this, var2)) {
               return var4;
            }
         }
      }

      label46: {
         Iterable var8 = (Iterable)var1.getParameters();
         if (!(var8 instanceof Collection) || !((Collection)var8).isEmpty()) {
            Iterator var9 = var8.iterator();

            while(var9.hasNext()) {
               if (!(Boolean)((KSValueParameter)var9.next()).accept((KSVisitor)this, var1)) {
                  break label46;
               }
            }
         }

         var3 = true;
      }

      if (!var3) {
         return var4;
      } else {
         return !this.visitDeclaration((KSDeclaration)var1, var2) ? var4 : true;
      }
   }

   public Boolean visitPropertyDeclaration(KSPropertyDeclaration var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "property");
      boolean var3 = (Boolean)this.predicate.invoke(var1, var1.getType());
      Boolean var4 = false;
      if (var3 && !(Boolean)var1.getType().accept((KSVisitor)this, var2)) {
         return var4;
      } else {
         return !this.visitDeclaration((KSDeclaration)var1, var2) ? var4 : true;
      }
   }

   public Boolean visitTypeParameter(KSTypeParameter var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      boolean var5 = (Boolean)this.predicate.invoke(var2, var1);
      boolean var4 = false;
      if (var5) {
         Iterator var6 = var1.getBounds().iterator();

         boolean var3;
         while(true) {
            if (!var6.hasNext()) {
               var3 = true;
               break;
            }

            if (!(Boolean)((KSTypeReference)var6.next()).accept((KSVisitor)this, var1)) {
               var3 = false;
               break;
            }
         }

         if (!var3) {
            return var4;
         }
      }

      var4 = true;
      return var4;
   }

   public Boolean visitTypeReference(KSTypeReference var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "typeReference");
      return this.validateType(var1.resolve());
   }

   public Boolean visitValueArgument(KSValueArgument var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "valueArgument");
      return visitValueArgument$visitValue(this, var2, var1.getValue());
   }

   public Boolean visitValueParameter(KSValueParameter var1, KSNode var2) {
      Intrinsics.checkNotNullParameter(var1, "valueParameter");
      return (Boolean)var1.getType().accept((KSVisitor)this, var1);
   }
}
