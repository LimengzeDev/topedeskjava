package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import org.mp4parser.aspectj.internal.lang.annotation.ajcDeclareAnnotation;
import org.mp4parser.aspectj.internal.lang.annotation.ajcDeclareEoW;
import org.mp4parser.aspectj.internal.lang.annotation.ajcDeclareParents;
import org.mp4parser.aspectj.internal.lang.annotation.ajcDeclarePrecedence;
import org.mp4parser.aspectj.internal.lang.annotation.ajcDeclareSoft;
import org.mp4parser.aspectj.internal.lang.annotation.ajcITD;
import org.mp4parser.aspectj.internal.lang.annotation.ajcPrivileged;
import org.mp4parser.aspectj.lang.annotation.After;
import org.mp4parser.aspectj.lang.annotation.AfterReturning;
import org.mp4parser.aspectj.lang.annotation.AfterThrowing;
import org.mp4parser.aspectj.lang.annotation.Around;
import org.mp4parser.aspectj.lang.annotation.Aspect;
import org.mp4parser.aspectj.lang.annotation.Before;
import org.mp4parser.aspectj.lang.annotation.DeclareError;
import org.mp4parser.aspectj.lang.annotation.DeclareWarning;
import org.mp4parser.aspectj.lang.reflect.Advice;
import org.mp4parser.aspectj.lang.reflect.AdviceKind;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;
import org.mp4parser.aspectj.lang.reflect.DeclareAnnotation;
import org.mp4parser.aspectj.lang.reflect.DeclareErrorOrWarning;
import org.mp4parser.aspectj.lang.reflect.DeclareParents;
import org.mp4parser.aspectj.lang.reflect.DeclarePrecedence;
import org.mp4parser.aspectj.lang.reflect.DeclareSoft;
import org.mp4parser.aspectj.lang.reflect.InterTypeConstructorDeclaration;
import org.mp4parser.aspectj.lang.reflect.InterTypeFieldDeclaration;
import org.mp4parser.aspectj.lang.reflect.InterTypeMethodDeclaration;
import org.mp4parser.aspectj.lang.reflect.NoSuchAdviceException;
import org.mp4parser.aspectj.lang.reflect.NoSuchPointcutException;
import org.mp4parser.aspectj.lang.reflect.PerClause;
import org.mp4parser.aspectj.lang.reflect.PerClauseKind;
import org.mp4parser.aspectj.lang.reflect.Pointcut;

public class AjTypeImpl<T> implements AjType<T> {
   private static final String ajcMagic = "ajc$";
   private Advice[] advice = null;
   private Class<T> clazz;
   private Advice[] declaredAdvice = null;
   private InterTypeConstructorDeclaration[] declaredITDCons = null;
   private InterTypeFieldDeclaration[] declaredITDFields = null;
   private InterTypeMethodDeclaration[] declaredITDMethods = null;
   private Pointcut[] declaredPointcuts = null;
   private InterTypeConstructorDeclaration[] itdCons = null;
   private InterTypeFieldDeclaration[] itdFields = null;
   private InterTypeMethodDeclaration[] itdMethods = null;
   private Pointcut[] pointcuts = null;

   public AjTypeImpl(Class<T> var1) {
      this.clazz = var1;
   }

   private void addAnnotationStyleDeclareParents(List<DeclareParents> var1) {
      Field[] var5 = this.clazz.getDeclaredFields();
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Field var6 = var5[var2];
         if (var6.isAnnotationPresent(org.mp4parser.aspectj.lang.annotation.DeclareParents.class) && var6.getType().isInterface()) {
            org.mp4parser.aspectj.lang.annotation.DeclareParents var4 = (org.mp4parser.aspectj.lang.annotation.DeclareParents)var6.getAnnotation(org.mp4parser.aspectj.lang.annotation.DeclareParents.class);
            String var7 = var6.getType().getName();
            var1.add(new DeclareParentsImpl(var4.value(), var7, false, this));
         }
      }

   }

   private void addAnnotationStyleITDFields(List<InterTypeFieldDeclaration> var1, boolean var2) {
   }

   private void addAnnotationStyleITDMethods(List<InterTypeMethodDeclaration> var1, boolean var2) {
      if (this.isAspect()) {
         Field[] var7 = this.clazz.getDeclaredFields();
         int var5 = var7.length;

         for(int var3 = 0; var3 < var5; ++var3) {
            Field var8 = var7[var3];
            if (var8.getType().isInterface() && var8.isAnnotationPresent(org.mp4parser.aspectj.lang.annotation.DeclareParents.class)) {
               Class var9 = org.mp4parser.aspectj.lang.annotation.DeclareParents.class;
               if (((org.mp4parser.aspectj.lang.annotation.DeclareParents)var8.getAnnotation(var9)).defaultImpl() != var9) {
                  Method[] var11 = var8.getType().getDeclaredMethods();
                  int var6 = var11.length;

                  for(int var4 = 0; var4 < var6; ++var4) {
                     Method var10 = var11[var4];
                     if (Modifier.isPublic(var10.getModifiers()) || !var2) {
                        var1.add(new InterTypeMethodDeclarationImpl(this, AjTypeSystem.getAjType(var8.getType()), var10, 1));
                     }
                  }
               }
            }
         }
      }

   }

   private Advice asAdvice(Method var1) {
      int var2 = var1.getAnnotations().length;
      AdviceImpl var3 = null;
      if (var2 == 0) {
         return null;
      } else {
         Before var4 = (Before)var1.getAnnotation(Before.class);
         if (var4 != null) {
            return new AdviceImpl(var1, var4.value(), AdviceKind.BEFORE);
         } else {
            After var7 = (After)var1.getAnnotation(After.class);
            if (var7 != null) {
               return new AdviceImpl(var1, var7.value(), AdviceKind.AFTER);
            } else {
               AfterReturning var5 = (AfterReturning)var1.getAnnotation(AfterReturning.class);
               String var6;
               String var9;
               if (var5 != null) {
                  var9 = var5.pointcut();
                  var6 = var9;
                  if (var9.equals("")) {
                     var6 = var5.value();
                  }

                  return new AdviceImpl(var1, var6, AdviceKind.AFTER_RETURNING, var5.returning());
               } else {
                  AfterThrowing var10 = (AfterThrowing)var1.getAnnotation(AfterThrowing.class);
                  if (var10 != null) {
                     var9 = var10.pointcut();
                     var6 = var9;
                     if (var9 == null) {
                        var6 = var10.value();
                     }

                     return new AdviceImpl(var1, var6, AdviceKind.AFTER_THROWING, var10.throwing());
                  } else {
                     Around var8 = (Around)var1.getAnnotation(Around.class);
                     if (var8 != null) {
                        var3 = new AdviceImpl(var1, var8.value(), AdviceKind.AROUND);
                     }

                     return var3;
                  }
               }
            }
         }
      }
   }

   private Pointcut asPointcut(Method var1) {
      org.mp4parser.aspectj.lang.annotation.Pointcut var5 = (org.mp4parser.aspectj.lang.annotation.Pointcut)var1.getAnnotation(org.mp4parser.aspectj.lang.annotation.Pointcut.class);
      if (var5 != null) {
         String var4 = var1.getName();
         String var3 = var4;
         if (var4.startsWith("ajc$")) {
            var4 = var4.substring(var4.indexOf("$$") + 2, var4.length());
            int var2 = var4.indexOf("$");
            var3 = var4;
            if (var2 != -1) {
               var3 = var4.substring(0, var2);
            }
         }

         return new PointcutImpl(var3, var5.value(), var1, AjTypeSystem.getAjType(var1.getDeclaringClass()), var5.argNames());
      } else {
         return null;
      }
   }

   private Advice[] getAdvice(Set var1) {
      if (this.advice == null) {
         this.initAdvice();
      }

      ArrayList var4 = new ArrayList();
      Advice[] var6 = this.advice;
      int var3 = var6.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Advice var5 = var6[var2];
         if (var1.contains(var5.getKind())) {
            var4.add(var5);
         }
      }

      Advice[] var7 = new Advice[var4.size()];
      var4.toArray(var7);
      return var7;
   }

   private Advice[] getDeclaredAdvice(Set var1) {
      if (this.declaredAdvice == null) {
         this.initDeclaredAdvice();
      }

      ArrayList var4 = new ArrayList();
      Advice[] var6 = this.declaredAdvice;
      int var3 = var6.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Advice var5 = var6[var2];
         if (var1.contains(var5.getKind())) {
            var4.add(var5);
         }
      }

      Advice[] var7 = new Advice[var4.size()];
      var4.toArray(var7);
      return var7;
   }

   private void initAdvice() {
      Method[] var4 = this.clazz.getMethods();
      ArrayList var3 = new ArrayList();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Advice var5 = this.asAdvice(var4[var1]);
         if (var5 != null) {
            var3.add(var5);
         }
      }

      Advice[] var6 = new Advice[var3.size()];
      this.advice = var6;
      var3.toArray(var6);
   }

   private void initDeclaredAdvice() {
      Method[] var5 = this.clazz.getDeclaredMethods();
      ArrayList var3 = new ArrayList();
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Advice var4 = this.asAdvice(var5[var1]);
         if (var4 != null) {
            var3.add(var4);
         }
      }

      Advice[] var6 = new Advice[var3.size()];
      this.declaredAdvice = var6;
      var3.toArray(var6);
   }

   private boolean isReallyAMethod(Method var1) {
      if (var1.getName().startsWith("ajc$")) {
         return false;
      } else if (var1.getAnnotations().length == 0) {
         return true;
      } else if (var1.isAnnotationPresent(org.mp4parser.aspectj.lang.annotation.Pointcut.class)) {
         return false;
      } else if (var1.isAnnotationPresent(Before.class)) {
         return false;
      } else if (var1.isAnnotationPresent(After.class)) {
         return false;
      } else if (var1.isAnnotationPresent(AfterReturning.class)) {
         return false;
      } else if (var1.isAnnotationPresent(AfterThrowing.class)) {
         return false;
      } else {
         return !var1.isAnnotationPresent(Around.class);
      }
   }

   private AjType<?>[] toAjTypeArray(Class<?>[] var1) {
      int var3 = var1.length;
      AjType[] var4 = new AjType[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2] = AjTypeSystem.getAjType(var1[var2]);
      }

      return var4;
   }

   private Class<?>[] toClassArray(AjType<?>[] var1) {
      int var3 = var1.length;
      Class[] var4 = new Class[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2] = var1[var2].getJavaClass();
      }

      return var4;
   }

   public boolean equals(Object var1) {
      return !(var1 instanceof AjTypeImpl) ? false : ((AjTypeImpl)var1).clazz.equals(this.clazz);
   }

   public Advice getAdvice(String var1) throws NoSuchAdviceException {
      if (!var1.equals("")) {
         if (this.advice == null) {
            this.initAdvice();
         }

         Advice[] var4 = this.advice;
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Advice var5 = var4[var2];
            if (var5.getName().equals(var1)) {
               return var5;
            }
         }

         throw new NoSuchAdviceException(var1);
      } else {
         throw new IllegalArgumentException("use getAdvice(AdviceType...) instead for un-named advice");
      }
   }

   public Advice[] getAdvice(AdviceKind... var1) {
      EnumSet var3;
      if (var1.length == 0) {
         var3 = EnumSet.allOf(AdviceKind.class);
      } else {
         EnumSet var2 = EnumSet.noneOf(AdviceKind.class);
         var2.addAll(Arrays.asList(var1));
         var3 = var2;
      }

      return this.getAdvice((Set)var3);
   }

   public AjType<?>[] getAjTypes() {
      return this.toAjTypeArray(this.clazz.getClasses());
   }

   public <A extends Annotation> A getAnnotation(Class<A> var1) {
      return this.clazz.getAnnotation(var1);
   }

   public Annotation[] getAnnotations() {
      return this.clazz.getAnnotations();
   }

   public Constructor getConstructor(AjType<?>... var1) throws NoSuchMethodException {
      return this.clazz.getConstructor(this.toClassArray(var1));
   }

   public Constructor[] getConstructors() {
      return this.clazz.getConstructors();
   }

   public DeclareAnnotation[] getDeclareAnnotations() {
      ArrayList var6 = new ArrayList();
      Method[] var8 = this.clazz.getDeclaredMethods();
      int var3 = var8.length;

      for(int var1 = 0; var1 < var3; ++var1) {
         Method var5 = var8[var1];
         if (var5.isAnnotationPresent(ajcDeclareAnnotation.class)) {
            ajcDeclareAnnotation var7 = (ajcDeclareAnnotation)var5.getAnnotation(ajcDeclareAnnotation.class);
            Annotation[] var9 = var5.getAnnotations();
            int var4 = var9.length;
            int var2 = 0;

            Annotation var10;
            while(true) {
               if (var2 >= var4) {
                  var10 = null;
                  break;
               }

               var10 = var9[var2];
               if (var10.annotationType() != ajcDeclareAnnotation.class) {
                  break;
               }

               ++var2;
            }

            var6.add(new DeclareAnnotationImpl(this, var7.kind(), var7.pattern(), var10, var7.annotation()));
         }
      }

      if (this.getSupertype().isAspect()) {
         var6.addAll(Arrays.asList(this.getSupertype().getDeclareAnnotations()));
      }

      DeclareAnnotation[] var11 = new DeclareAnnotation[var6.size()];
      var6.toArray(var11);
      return var11;
   }

   public DeclareErrorOrWarning[] getDeclareErrorOrWarnings() {
      ArrayList var4 = new ArrayList();
      Field[] var5 = this.clazz.getDeclaredFields();
      int var3 = var5.length;
      byte var2 = 0;

      int var1;
      for(var1 = 0; var1 < var3; ++var1) {
         Field var7 = var5[var1];

         try {
            if (var7.isAnnotationPresent(DeclareWarning.class)) {
               DeclareWarning var6 = (DeclareWarning)var7.getAnnotation(DeclareWarning.class);
               if (Modifier.isPublic(var7.getModifiers()) && Modifier.isStatic(var7.getModifiers())) {
                  String var8 = (String)var7.get((Object)null);
                  DeclareErrorOrWarningImpl var15 = new DeclareErrorOrWarningImpl(var6.value(), var8, false, this);
                  var4.add(var15);
               }
            } else if (var7.isAnnotationPresent(DeclareError.class)) {
               DeclareError var12 = (DeclareError)var7.getAnnotation(DeclareError.class);
               if (Modifier.isPublic(var7.getModifiers()) && Modifier.isStatic(var7.getModifiers())) {
                  String var16 = (String)var7.get((Object)null);
                  DeclareErrorOrWarningImpl var17 = new DeclareErrorOrWarningImpl(var12.value(), var16, true, this);
                  var4.add(var17);
               }
            }
         } catch (IllegalAccessException | IllegalArgumentException var9) {
         }
      }

      Method[] var10 = this.clazz.getDeclaredMethods();
      var3 = var10.length;

      for(var1 = var2; var1 < var3; ++var1) {
         Method var13 = var10[var1];
         if (var13.isAnnotationPresent(ajcDeclareEoW.class)) {
            ajcDeclareEoW var14 = (ajcDeclareEoW)var13.getAnnotation(ajcDeclareEoW.class);
            var4.add(new DeclareErrorOrWarningImpl(var14.pointcut(), var14.message(), var14.isError(), this));
         }
      }

      DeclareErrorOrWarning[] var11 = new DeclareErrorOrWarning[var4.size()];
      var4.toArray(var11);
      return var11;
   }

   public DeclareParents[] getDeclareParents() {
      ArrayList var3 = new ArrayList();
      Method[] var4 = this.clazz.getDeclaredMethods();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Method var5 = var4[var1];
         if (var5.isAnnotationPresent(ajcDeclareParents.class)) {
            ajcDeclareParents var6 = (ajcDeclareParents)var5.getAnnotation(ajcDeclareParents.class);
            var3.add(new DeclareParentsImpl(var6.targetTypePattern(), var6.parentTypes(), var6.isExtends(), this));
         }
      }

      this.addAnnotationStyleDeclareParents(var3);
      if (this.getSupertype().isAspect()) {
         var3.addAll(Arrays.asList(this.getSupertype().getDeclareParents()));
      }

      DeclareParents[] var7 = new DeclareParents[var3.size()];
      var3.toArray(var7);
      return var7;
   }

   public DeclarePrecedence[] getDeclarePrecedence() {
      ArrayList var3 = new ArrayList();
      if (this.clazz.isAnnotationPresent(org.mp4parser.aspectj.lang.annotation.DeclarePrecedence.class)) {
         var3.add(new DeclarePrecedenceImpl(((org.mp4parser.aspectj.lang.annotation.DeclarePrecedence)this.clazz.getAnnotation(org.mp4parser.aspectj.lang.annotation.DeclarePrecedence.class)).value(), this));
      }

      Method[] var5 = this.clazz.getDeclaredMethods();
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Method var4 = var5[var1];
         if (var4.isAnnotationPresent(ajcDeclarePrecedence.class)) {
            var3.add(new DeclarePrecedenceImpl(((ajcDeclarePrecedence)var4.getAnnotation(ajcDeclarePrecedence.class)).value(), this));
         }
      }

      if (this.getSupertype().isAspect()) {
         var3.addAll(Arrays.asList(this.getSupertype().getDeclarePrecedence()));
      }

      DeclarePrecedence[] var6 = new DeclarePrecedence[var3.size()];
      var3.toArray(var6);
      return var6;
   }

   public DeclareSoft[] getDeclareSofts() {
      ArrayList var3 = new ArrayList();
      Method[] var4 = this.clazz.getDeclaredMethods();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Method var5 = var4[var1];
         if (var5.isAnnotationPresent(ajcDeclareSoft.class)) {
            ajcDeclareSoft var6 = (ajcDeclareSoft)var5.getAnnotation(ajcDeclareSoft.class);
            var3.add(new DeclareSoftImpl(this, var6.pointcut(), var6.exceptionType()));
         }
      }

      if (this.getSupertype().isAspect()) {
         var3.addAll(Arrays.asList(this.getSupertype().getDeclareSofts()));
      }

      DeclareSoft[] var7 = new DeclareSoft[var3.size()];
      var3.toArray(var7);
      return var7;
   }

   public Advice getDeclaredAdvice(String var1) throws NoSuchAdviceException {
      if (!var1.equals("")) {
         if (this.declaredAdvice == null) {
            this.initDeclaredAdvice();
         }

         Advice[] var5 = this.declaredAdvice;
         int var3 = var5.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Advice var4 = var5[var2];
            if (var4.getName().equals(var1)) {
               return var4;
            }
         }

         throw new NoSuchAdviceException(var1);
      } else {
         throw new IllegalArgumentException("use getAdvice(AdviceType...) instead for un-named advice");
      }
   }

   public Advice[] getDeclaredAdvice(AdviceKind... var1) {
      EnumSet var3;
      if (var1.length == 0) {
         var3 = EnumSet.allOf(AdviceKind.class);
      } else {
         EnumSet var2 = EnumSet.noneOf(AdviceKind.class);
         var2.addAll(Arrays.asList(var1));
         var3 = var2;
      }

      return this.getDeclaredAdvice((Set)var3);
   }

   public AjType<?>[] getDeclaredAjTypes() {
      return this.toAjTypeArray(this.clazz.getDeclaredClasses());
   }

   public Annotation[] getDeclaredAnnotations() {
      return this.clazz.getDeclaredAnnotations();
   }

   public Constructor getDeclaredConstructor(AjType<?>... var1) throws NoSuchMethodException {
      return this.clazz.getDeclaredConstructor(this.toClassArray(var1));
   }

   public Constructor[] getDeclaredConstructors() {
      return this.clazz.getDeclaredConstructors();
   }

   public Field getDeclaredField(String var1) throws NoSuchFieldException {
      Field var2 = this.clazz.getDeclaredField(var1);
      if (!var2.getName().startsWith("ajc$")) {
         return var2;
      } else {
         throw new NoSuchFieldException(var1);
      }
   }

   public Field[] getDeclaredFields() {
      Field[] var5 = this.clazz.getDeclaredFields();
      ArrayList var3 = new ArrayList();
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Field var4 = var5[var1];
         if (!var4.getName().startsWith("ajc$") && !var4.isAnnotationPresent(DeclareWarning.class) && !var4.isAnnotationPresent(DeclareError.class)) {
            var3.add(var4);
         }
      }

      Field[] var6 = new Field[var3.size()];
      var3.toArray(var6);
      return var6;
   }

   public InterTypeConstructorDeclaration getDeclaredITDConstructor(AjType<?> var1, AjType<?>... var2) throws NoSuchMethodException {
      InterTypeConstructorDeclaration[] var7 = this.getDeclaredITDConstructors();
      int var5 = var7.length;

      for(int var3 = 0; var3 < var5; ++var3) {
         InterTypeConstructorDeclaration var8 = var7[var3];

         boolean var10001;
         AjType[] var9;
         try {
            if (!var8.getTargetType().equals(var1)) {
               continue;
            }

            var9 = var8.getParameterTypes();
            if (var9.length != var2.length) {
               continue;
            }
         } catch (ClassNotFoundException var11) {
            var10001 = false;
            continue;
         }

         int var4 = 0;

         while(true) {
            boolean var6;
            try {
               if (var4 >= var9.length) {
                  return var8;
               }

               var6 = var9[var4].equals(var2[var4]);
            } catch (ClassNotFoundException var10) {
               var10001 = false;
               break;
            }

            if (!var6) {
               break;
            }

            ++var4;
         }
      }

      throw new NoSuchMethodException();
   }

   public InterTypeConstructorDeclaration[] getDeclaredITDConstructors() {
      if (this.declaredITDCons == null) {
         ArrayList var3 = new ArrayList();
         Method[] var4 = this.clazz.getDeclaredMethods();
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Method var5 = var4[var1];
            if (var5.getName().contains("ajc$postInterConstructor") && var5.isAnnotationPresent(ajcITD.class)) {
               ajcITD var6 = (ajcITD)var5.getAnnotation(ajcITD.class);
               var3.add(new InterTypeConstructorDeclarationImpl(this, var6.targetType(), var6.modifiers(), var5));
            }
         }

         InterTypeConstructorDeclaration[] var7 = new InterTypeConstructorDeclaration[var3.size()];
         this.declaredITDCons = var7;
         var3.toArray(var7);
      }

      return this.declaredITDCons;
   }

   public InterTypeFieldDeclaration getDeclaredITDField(String var1, AjType<?> var2) throws NoSuchFieldException {
      InterTypeFieldDeclaration[] var6 = this.getDeclaredITDFields();
      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         InterTypeFieldDeclaration var7 = var6[var3];
         if (var7.getName().equals(var1)) {
            boolean var5;
            try {
               var5 = var7.getTargetType().equals(var2);
            } catch (ClassNotFoundException var8) {
               continue;
            }

            if (var5) {
               return var7;
            }
         }
      }

      throw new NoSuchFieldException(var1);
   }

   public InterTypeFieldDeclaration[] getDeclaredITDFields() {
      ArrayList var4 = new ArrayList();
      if (this.declaredITDFields == null) {
         Method[] var6 = this.clazz.getDeclaredMethods();
         int var2 = var6.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Method var3 = var6[var1];
            if (var3.isAnnotationPresent(ajcITD.class) && var3.getName().contains("ajc$interFieldInit")) {
               ajcITD var5 = (ajcITD)var3.getAnnotation(ajcITD.class);
               String var7 = var3.getName().replace("FieldInit", "FieldGetDispatch");

               try {
                  Method var8 = this.clazz.getDeclaredMethod(var7, var3.getParameterTypes());
                  InterTypeFieldDeclarationImpl var12 = new InterTypeFieldDeclarationImpl(this, var5.targetType(), var5.modifiers(), var5.name(), AjTypeSystem.getAjType(var8.getReturnType()), var8.getGenericReturnType());
                  var4.add(var12);
               } catch (NoSuchMethodException var9) {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Can't find field get dispatch method for ");
                  var11.append(var3.getName());
                  throw new IllegalStateException(var11.toString());
               }
            }
         }

         this.addAnnotationStyleITDFields(var4, false);
         InterTypeFieldDeclaration[] var10 = new InterTypeFieldDeclaration[var4.size()];
         this.declaredITDFields = var10;
         var4.toArray(var10);
      }

      return this.declaredITDFields;
   }

   public InterTypeMethodDeclaration getDeclaredITDMethod(String var1, AjType<?> var2, AjType<?>... var3) throws NoSuchMethodException {
      InterTypeMethodDeclaration[] var8 = this.getDeclaredITDMethods();
      int var6 = var8.length;

      for(int var4 = 0; var4 < var6; ++var4) {
         InterTypeMethodDeclaration var10 = var8[var4];

         boolean var10001;
         try {
            if (!var10.getName().equals(var1)) {
               continue;
            }
         } catch (ClassNotFoundException var13) {
            var10001 = false;
            continue;
         }

         AjType[] var9;
         try {
            if (!var10.getTargetType().equals(var2)) {
               continue;
            }

            var9 = var10.getParameterTypes();
            if (var9.length != var3.length) {
               continue;
            }
         } catch (ClassNotFoundException var12) {
            var10001 = false;
            continue;
         }

         int var5 = 0;

         while(true) {
            boolean var7;
            try {
               if (var5 >= var9.length) {
                  return var10;
               }

               var7 = var9[var5].equals(var3[var5]);
            } catch (ClassNotFoundException var11) {
               var10001 = false;
               break;
            }

            if (!var7) {
               break;
            }

            ++var5;
         }
      }

      throw new NoSuchMethodException(var1);
   }

   public InterTypeMethodDeclaration[] getDeclaredITDMethods() {
      if (this.declaredITDMethods == null) {
         ArrayList var3 = new ArrayList();
         Method[] var4 = this.clazz.getDeclaredMethods();
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Method var5 = var4[var1];
            if (var5.getName().contains("ajc$interMethodDispatch1$") && var5.isAnnotationPresent(ajcITD.class)) {
               ajcITD var6 = (ajcITD)var5.getAnnotation(ajcITD.class);
               var3.add(new InterTypeMethodDeclarationImpl(this, var6.targetType(), var6.modifiers(), var6.name(), var5));
            }
         }

         this.addAnnotationStyleITDMethods(var3, false);
         InterTypeMethodDeclaration[] var7 = new InterTypeMethodDeclaration[var3.size()];
         this.declaredITDMethods = var7;
         var3.toArray(var7);
      }

      return this.declaredITDMethods;
   }

   public Method getDeclaredMethod(String var1, AjType<?>... var2) throws NoSuchMethodException {
      Method var3 = this.clazz.getDeclaredMethod(var1, this.toClassArray(var2));
      if (this.isReallyAMethod(var3)) {
         return var3;
      } else {
         throw new NoSuchMethodException(var1);
      }
   }

   public Method[] getDeclaredMethods() {
      Method[] var5 = this.clazz.getDeclaredMethods();
      ArrayList var3 = new ArrayList();
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Method var4 = var5[var1];
         if (this.isReallyAMethod(var4)) {
            var3.add(var4);
         }
      }

      Method[] var6 = new Method[var3.size()];
      var3.toArray(var6);
      return var6;
   }

   public Pointcut getDeclaredPointcut(String var1) throws NoSuchPointcutException {
      Pointcut[] var4 = this.getDeclaredPointcuts();
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Pointcut var5 = var4[var2];
         if (var5.getName().equals(var1)) {
            return var5;
         }
      }

      throw new NoSuchPointcutException(var1);
   }

   public Pointcut[] getDeclaredPointcuts() {
      Pointcut[] var3 = this.declaredPointcuts;
      if (var3 != null) {
         return var3;
      } else {
         ArrayList var6 = new ArrayList();
         Method[] var5 = this.clazz.getDeclaredMethods();
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Pointcut var4 = this.asPointcut(var5[var1]);
            if (var4 != null) {
               var6.add(var4);
            }
         }

         Pointcut[] var7 = new Pointcut[var6.size()];
         var6.toArray(var7);
         this.declaredPointcuts = var7;
         return var7;
      }
   }

   public AjType<?> getDeclaringType() {
      Class var1 = this.clazz.getDeclaringClass();
      AjTypeImpl var2;
      if (var1 != null) {
         var2 = new AjTypeImpl(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public Constructor getEnclosingConstructor() {
      return this.clazz.getEnclosingConstructor();
   }

   public Method getEnclosingMethod() {
      return this.clazz.getEnclosingMethod();
   }

   public AjType<?> getEnclosingType() {
      Class var1 = this.clazz.getEnclosingClass();
      AjTypeImpl var2;
      if (var1 != null) {
         var2 = new AjTypeImpl(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public T[] getEnumConstants() {
      return this.clazz.getEnumConstants();
   }

   public Field getField(String var1) throws NoSuchFieldException {
      Field var2 = this.clazz.getField(var1);
      if (!var2.getName().startsWith("ajc$")) {
         return var2;
      } else {
         throw new NoSuchFieldException(var1);
      }
   }

   public Field[] getFields() {
      Field[] var5 = this.clazz.getFields();
      ArrayList var3 = new ArrayList();
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Field var4 = var5[var1];
         if (!var4.getName().startsWith("ajc$") && !var4.isAnnotationPresent(DeclareWarning.class) && !var4.isAnnotationPresent(DeclareError.class)) {
            var3.add(var4);
         }
      }

      Field[] var6 = new Field[var3.size()];
      var3.toArray(var6);
      return var6;
   }

   public Type getGenericSupertype() {
      return this.clazz.getGenericSuperclass();
   }

   public InterTypeConstructorDeclaration getITDConstructor(AjType<?> var1, AjType<?>... var2) throws NoSuchMethodException {
      InterTypeConstructorDeclaration[] var7 = this.getITDConstructors();
      int var5 = var7.length;

      for(int var3 = 0; var3 < var5; ++var3) {
         InterTypeConstructorDeclaration var8 = var7[var3];

         boolean var10001;
         AjType[] var9;
         try {
            if (!var8.getTargetType().equals(var1)) {
               continue;
            }

            var9 = var8.getParameterTypes();
            if (var9.length != var2.length) {
               continue;
            }
         } catch (ClassNotFoundException var11) {
            var10001 = false;
            continue;
         }

         int var4 = 0;

         while(true) {
            boolean var6;
            try {
               if (var4 >= var9.length) {
                  return var8;
               }

               var6 = var9[var4].equals(var2[var4]);
            } catch (ClassNotFoundException var10) {
               var10001 = false;
               break;
            }

            if (!var6) {
               break;
            }

            ++var4;
         }
      }

      throw new NoSuchMethodException();
   }

   public InterTypeConstructorDeclaration[] getITDConstructors() {
      if (this.itdCons == null) {
         ArrayList var3 = new ArrayList();
         Method[] var4 = this.clazz.getMethods();
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Method var5 = var4[var1];
            if (var5.getName().contains("ajc$postInterConstructor") && var5.isAnnotationPresent(ajcITD.class)) {
               ajcITD var6 = (ajcITD)var5.getAnnotation(ajcITD.class);
               if (Modifier.isPublic(var6.modifiers())) {
                  var3.add(new InterTypeConstructorDeclarationImpl(this, var6.targetType(), var6.modifiers(), var5));
               }
            }
         }

         InterTypeConstructorDeclaration[] var7 = new InterTypeConstructorDeclaration[var3.size()];
         this.itdCons = var7;
         var3.toArray(var7);
      }

      return this.itdCons;
   }

   public InterTypeFieldDeclaration getITDField(String var1, AjType<?> var2) throws NoSuchFieldException {
      InterTypeFieldDeclaration[] var6 = this.getITDFields();
      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         InterTypeFieldDeclaration var7 = var6[var3];
         if (var7.getName().equals(var1)) {
            boolean var5;
            try {
               var5 = var7.getTargetType().equals(var2);
            } catch (ClassNotFoundException var8) {
               continue;
            }

            if (var5) {
               return var7;
            }
         }
      }

      throw new NoSuchFieldException(var1);
   }

   public InterTypeFieldDeclaration[] getITDFields() {
      ArrayList var4 = new ArrayList();
      if (this.itdFields == null) {
         Method[] var6 = this.clazz.getMethods();
         int var2 = var6.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Method var3 = var6[var1];
            if (var3.isAnnotationPresent(ajcITD.class)) {
               ajcITD var5 = (ajcITD)var3.getAnnotation(ajcITD.class);
               if (var3.getName().contains("ajc$interFieldInit") && Modifier.isPublic(var5.modifiers())) {
                  String var7 = var3.getName().replace("FieldInit", "FieldGetDispatch");

                  try {
                     Method var12 = var3.getDeclaringClass().getDeclaredMethod(var7, var3.getParameterTypes());
                     InterTypeFieldDeclarationImpl var8 = new InterTypeFieldDeclarationImpl(this, var5.targetType(), var5.modifiers(), var5.name(), AjTypeSystem.getAjType(var12.getReturnType()), var12.getGenericReturnType());
                     var4.add(var8);
                  } catch (NoSuchMethodException var9) {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("Can't find field get dispatch method for ");
                     var11.append(var3.getName());
                     throw new IllegalStateException(var11.toString());
                  }
               }
            }
         }

         this.addAnnotationStyleITDFields(var4, true);
         InterTypeFieldDeclaration[] var10 = new InterTypeFieldDeclaration[var4.size()];
         this.itdFields = var10;
         var4.toArray(var10);
      }

      return this.itdFields;
   }

   public InterTypeMethodDeclaration getITDMethod(String var1, AjType<?> var2, AjType<?>... var3) throws NoSuchMethodException {
      InterTypeMethodDeclaration[] var8 = this.getITDMethods();
      int var6 = var8.length;

      for(int var4 = 0; var4 < var6; ++var4) {
         InterTypeMethodDeclaration var9 = var8[var4];

         boolean var10001;
         try {
            if (!var9.getName().equals(var1)) {
               continue;
            }
         } catch (ClassNotFoundException var13) {
            var10001 = false;
            continue;
         }

         AjType[] var10;
         try {
            if (!var9.getTargetType().equals(var2)) {
               continue;
            }

            var10 = var9.getParameterTypes();
            if (var10.length != var3.length) {
               continue;
            }
         } catch (ClassNotFoundException var12) {
            var10001 = false;
            continue;
         }

         int var5 = 0;

         while(true) {
            boolean var7;
            try {
               if (var5 >= var10.length) {
                  return var9;
               }

               var7 = var10[var5].equals(var3[var5]);
            } catch (ClassNotFoundException var11) {
               var10001 = false;
               break;
            }

            if (!var7) {
               break;
            }

            ++var5;
         }
      }

      throw new NoSuchMethodException(var1);
   }

   public InterTypeMethodDeclaration[] getITDMethods() {
      if (this.itdMethods == null) {
         ArrayList var3 = new ArrayList();
         Method[] var6 = this.clazz.getDeclaredMethods();
         int var2 = var6.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Method var4 = var6[var1];
            if (var4.getName().contains("ajc$interMethod$") && var4.isAnnotationPresent(ajcITD.class)) {
               ajcITD var5 = (ajcITD)var4.getAnnotation(ajcITD.class);
               if (Modifier.isPublic(var5.modifiers())) {
                  var3.add(new InterTypeMethodDeclarationImpl(this, var5.targetType(), var5.modifiers(), var5.name(), var4));
               }
            }
         }

         this.addAnnotationStyleITDMethods(var3, true);
         InterTypeMethodDeclaration[] var7 = new InterTypeMethodDeclaration[var3.size()];
         this.itdMethods = var7;
         var3.toArray(var7);
      }

      return this.itdMethods;
   }

   public AjType<?>[] getInterfaces() {
      return this.toAjTypeArray(this.clazz.getInterfaces());
   }

   public Class<T> getJavaClass() {
      return this.clazz;
   }

   public Method getMethod(String var1, AjType<?>... var2) throws NoSuchMethodException {
      Method var3 = this.clazz.getMethod(var1, this.toClassArray(var2));
      if (this.isReallyAMethod(var3)) {
         return var3;
      } else {
         throw new NoSuchMethodException(var1);
      }
   }

   public Method[] getMethods() {
      Method[] var5 = this.clazz.getMethods();
      ArrayList var3 = new ArrayList();
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Method var4 = var5[var1];
         if (this.isReallyAMethod(var4)) {
            var3.add(var4);
         }
      }

      Method[] var6 = new Method[var3.size()];
      var3.toArray(var6);
      return var6;
   }

   public int getModifiers() {
      return this.clazz.getModifiers();
   }

   public String getName() {
      return this.clazz.getName();
   }

   public Package getPackage() {
      return this.clazz.getPackage();
   }

   public PerClause getPerClause() {
      if (this.isAspect()) {
         String var2 = ((Aspect)this.clazz.getAnnotation(Aspect.class)).value();
         if (var2.equals("")) {
            return (PerClause)(this.getSupertype().isAspect() ? this.getSupertype().getPerClause() : new PerClauseImpl(PerClauseKind.SINGLETON));
         } else if (var2.startsWith("perthis(")) {
            return new PointcutBasedPerClauseImpl(PerClauseKind.PERTHIS, var2.substring(8, var2.length() - 1));
         } else if (var2.startsWith("pertarget(")) {
            return new PointcutBasedPerClauseImpl(PerClauseKind.PERTARGET, var2.substring(10, var2.length() - 1));
         } else if (var2.startsWith("percflow(")) {
            return new PointcutBasedPerClauseImpl(PerClauseKind.PERCFLOW, var2.substring(9, var2.length() - 1));
         } else if (var2.startsWith("percflowbelow(")) {
            return new PointcutBasedPerClauseImpl(PerClauseKind.PERCFLOWBELOW, var2.substring(14, var2.length() - 1));
         } else if (var2.startsWith("pertypewithin")) {
            return new TypePatternBasedPerClauseImpl(PerClauseKind.PERTYPEWITHIN, var2.substring(14, var2.length() - 1));
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Per-clause not recognized: ");
            var1.append(var2);
            throw new IllegalStateException(var1.toString());
         }
      } else {
         return null;
      }
   }

   public Pointcut getPointcut(String var1) throws NoSuchPointcutException {
      Pointcut[] var5 = this.getPointcuts();
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Pointcut var4 = var5[var2];
         if (var4.getName().equals(var1)) {
            return var4;
         }
      }

      throw new NoSuchPointcutException(var1);
   }

   public Pointcut[] getPointcuts() {
      Pointcut[] var3 = this.pointcuts;
      if (var3 != null) {
         return var3;
      } else {
         ArrayList var6 = new ArrayList();
         Method[] var4 = this.clazz.getMethods();
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Pointcut var5 = this.asPointcut(var4[var1]);
            if (var5 != null) {
               var6.add(var5);
            }
         }

         Pointcut[] var7 = new Pointcut[var6.size()];
         var6.toArray(var7);
         this.pointcuts = var7;
         return var7;
      }
   }

   public AjType<? super T> getSupertype() {
      Class var1 = this.clazz.getSuperclass();
      AjTypeImpl var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = new AjTypeImpl(var1);
      }

      return var2;
   }

   public TypeVariable<Class<T>>[] getTypeParameters() {
      return this.clazz.getTypeParameters();
   }

   public int hashCode() {
      return this.clazz.hashCode();
   }

   public boolean isAnnotationPresent(Class<? extends Annotation> var1) {
      return this.clazz.isAnnotationPresent(var1);
   }

   public boolean isArray() {
      return this.clazz.isArray();
   }

   public boolean isAspect() {
      boolean var1;
      if (this.clazz.getAnnotation(Aspect.class) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isEnum() {
      return this.clazz.isEnum();
   }

   public boolean isInstance(Object var1) {
      return this.clazz.isInstance(var1);
   }

   public boolean isInterface() {
      return this.clazz.isInterface();
   }

   public boolean isLocalClass() {
      boolean var1;
      if (this.clazz.isLocalClass() && !this.isAspect()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isMemberAspect() {
      boolean var1;
      if (this.clazz.isMemberClass() && this.isAspect()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isMemberClass() {
      boolean var1;
      if (this.clazz.isMemberClass() && !this.isAspect()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isPrimitive() {
      return this.clazz.isPrimitive();
   }

   public boolean isPrivileged() {
      boolean var1;
      if (this.isAspect() && this.clazz.isAnnotationPresent(ajcPrivileged.class)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      return this.getName();
   }
}
