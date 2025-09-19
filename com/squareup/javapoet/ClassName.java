package com.squareup.javapoet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.NestingKind;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;

public final class ClassName extends TypeName implements Comparable<ClassName> {
   public static final ClassName OBJECT = get(Object.class);
   final String canonicalName;
   final List<String> names;

   private ClassName(List<String> var1) {
      this(var1, new ArrayList());
   }

   private ClassName(List<String> var1, List<AnnotationSpec> var2) {
      super(var2);

      for(int var3 = 1; var3 < var1.size(); ++var3) {
         Util.checkArgument(SourceVersion.isName((CharSequence)var1.get(var3)), "part '%s' is keyword", var1.get(var3));
      }

      this.names = Util.immutableList(var1);
      String var4;
      if (((String)var1.get(0)).isEmpty()) {
         var4 = Util.join(".", var1.subList(1, var1.size()));
      } else {
         var4 = Util.join(".", var1);
      }

      this.canonicalName = var4.replace(".$", "$");
   }

   public static ClassName bestGuess(String var0) {
      ArrayList var5 = new ArrayList();

      int var1;
      boolean var3;
      for(var1 = 0; var1 < var0.length() && Character.isLowerCase(var0.codePointAt(var1)); Util.checkArgument(var3, "couldn't make a guess for %s", var0)) {
         var1 = var0.indexOf(46, var1) + 1;
         if (var1 != 0) {
            var3 = true;
         } else {
            var3 = false;
         }
      }

      String var4;
      if (var1 != 0) {
         var4 = var0.substring(0, var1 - 1);
      } else {
         var4 = "";
      }

      var5.add(var4);
      String[] var6 = var0.substring(var1).split("\\.", -1);
      int var2 = var6.length;

      for(var1 = 0; var1 < var2; ++var1) {
         var4 = var6[var1];
         if (!var4.isEmpty() && Character.isUpperCase(var4.codePointAt(0))) {
            var3 = true;
         } else {
            var3 = false;
         }

         Util.checkArgument(var3, "couldn't make a guess for %s", var0);
         var5.add(var4);
      }

      if (var5.size() >= 2) {
         var3 = true;
      } else {
         var3 = false;
      }

      Util.checkArgument(var3, "couldn't make a guess for %s", var0);
      return new ClassName(var5);
   }

   public static ClassName get(Class<?> var0) {
      Util.checkNotNull(var0, "clazz == null");
      Util.checkArgument(var0.isPrimitive() ^ true, "primitive types cannot be represented as a ClassName");
      Util.checkArgument(Void.TYPE.equals(var0) ^ true, "'void' type cannot be represented as a ClassName");
      Util.checkArgument(var0.isArray() ^ true, "array types cannot be represented as a ClassName");
      ArrayList var3 = new ArrayList();

      while(true) {
         int var1;
         if (var0.isAnonymousClass()) {
            var1 = var0.getName().lastIndexOf(46);
            if (var1 != -1) {
               String var2 = var0.getName().substring(var1 + 1);
               var3.add(var2.substring(var2.lastIndexOf(36)));
            }
         } else {
            var3.add(var0.getSimpleName());
         }

         Class var4 = var0.getEnclosingClass();
         if (var4 == null) {
            var1 = var0.getName().lastIndexOf(46);
            if (var1 != -1) {
               var3.add(var0.getName().substring(0, var1));
            }

            Collections.reverse(var3);
            return new ClassName(var3);
         }

         var0 = var4;
      }
   }

   public static ClassName get(String var0, String var1, String... var2) {
      ArrayList var3 = new ArrayList();
      var3.add(var0);
      var3.add(var1);
      Collections.addAll(var3, var2);
      return new ClassName(var3);
   }

   public static ClassName get(TypeElement var0) {
      Util.checkNotNull(var0, "element == null");
      ArrayList var3 = new ArrayList();

      for(Object var2 = var0; isClassOrInterface((Element)var2); var2 = ((Element)var2).getEnclosingElement()) {
         boolean var1;
         if (var0.getNestingKind() != NestingKind.TOP_LEVEL && var0.getNestingKind() != NestingKind.MEMBER) {
            var1 = false;
         } else {
            var1 = true;
         }

         Util.checkArgument(var1, "unexpected type testing");
         var3.add(((Element)var2).getSimpleName().toString());
      }

      var3.add(getPackage(var0).getQualifiedName().toString());
      Collections.reverse(var3);
      return new ClassName(var3);
   }

   private static PackageElement getPackage(Element var0) {
      while(var0.getKind() != ElementKind.PACKAGE) {
         var0 = var0.getEnclosingElement();
      }

      return (PackageElement)var0;
   }

   private static boolean isClassOrInterface(Element var0) {
      boolean var1;
      if (!var0.getKind().isClass() && !var0.getKind().isInterface()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public ClassName annotated(List<AnnotationSpec> var1) {
      return new ClassName(this.names, this.concatAnnotations(var1));
   }

   public int compareTo(ClassName var1) {
      return this.canonicalName.compareTo(var1.canonicalName);
   }

   CodeWriter emit(CodeWriter var1) throws IOException {
      return var1.emitAndIndent(var1.lookupName(this));
   }

   public ClassName enclosingClassName() {
      if (this.names.size() == 2) {
         return null;
      } else {
         List var1 = this.names;
         return new ClassName(var1.subList(0, var1.size() - 1));
      }
   }

   public ClassName nestedClass(String var1) {
      Util.checkNotNull(var1, "name == null");
      ArrayList var2 = new ArrayList(this.names.size() + 1);
      var2.addAll(this.names);
      var2.add(var1);
      return new ClassName(var2);
   }

   public String packageName() {
      return (String)this.names.get(0);
   }

   public ClassName peerClass(String var1) {
      ArrayList var2 = new ArrayList(this.names);
      var2.set(var2.size() - 1, var1);
      return new ClassName(var2);
   }

   public String reflectionName() {
      if (this.names.size() == 2) {
         String var4 = this.packageName();
         if (var4.isEmpty()) {
            return (String)this.names.get(1);
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(var4);
            var5.append(".");
            var5.append((String)this.names.get(1));
            return var5.toString();
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.topLevelClassName());
         Iterator var1 = this.simpleNames().subList(1, this.simpleNames().size()).iterator();

         while(var1.hasNext()) {
            String var2 = (String)var1.next();
            var3.append('$');
            var3.append(var2);
         }

         return var3.toString();
      }
   }

   public String simpleName() {
      List var1 = this.names;
      return (String)var1.get(var1.size() - 1);
   }

   public List<String> simpleNames() {
      List var1 = this.names;
      return var1.subList(1, var1.size());
   }

   public ClassName topLevelClassName() {
      return new ClassName(this.names.subList(0, 2));
   }

   public TypeName withoutAnnotations() {
      return new ClassName(this.names);
   }
}
