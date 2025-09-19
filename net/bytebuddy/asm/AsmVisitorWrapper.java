package net.bytebuddy.asm;

import java.util.ArrayList;
import java.util.Arrays;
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

public interface AsmVisitorWrapper {
   int NO_FLAGS = 0;

   int mergeReader(int var1);

   int mergeWriter(int var1);

   ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8);

   public abstract static class AbstractBase implements AsmVisitorWrapper {
      public int mergeReader(int var1) {
         return var1;
      }

      public int mergeWriter(int var1) {
         return var1;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements AsmVisitorWrapper {
      private final List<AsmVisitorWrapper> asmVisitorWrappers;

      public Compound(List<? extends AsmVisitorWrapper> var1) {
         this.asmVisitorWrappers = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            AsmVisitorWrapper var3 = (AsmVisitorWrapper)var2.next();
            if (var3 instanceof Compound) {
               this.asmVisitorWrappers.addAll(((Compound)var3).asmVisitorWrappers);
            } else if (!(var3 instanceof NoOp)) {
               this.asmVisitorWrappers.add(var3);
            }
         }

      }

      public Compound(AsmVisitorWrapper... var1) {
         this(Arrays.asList(var1));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.asmVisitorWrappers.equals(((Compound)var1).asmVisitorWrappers);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.asmVisitorWrappers.hashCode();
      }

      public int mergeReader(int var1) {
         for(Iterator var2 = this.asmVisitorWrappers.iterator(); var2.hasNext(); var1 = ((AsmVisitorWrapper)var2.next()).mergeReader(var1)) {
         }

         return var1;
      }

      public int mergeWriter(int var1) {
         for(Iterator var2 = this.asmVisitorWrappers.iterator(); var2.hasNext(); var1 = ((AsmVisitorWrapper)var2.next()).mergeWriter(var1)) {
         }

         return var1;
      }

      public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
         for(Iterator var9 = this.asmVisitorWrappers.iterator(); var9.hasNext(); var2 = ((AsmVisitorWrapper)var9.next()).wrap(var1, var2, var3, var4, var5, var6, var7, var8)) {
         }

         return var2;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForDeclaredFields extends AbstractBase {
      private final List<Entry> entries;

      public ForDeclaredFields() {
         this(Collections.emptyList());
      }

      protected ForDeclaredFields(List<Entry> var1) {
         this.entries = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.entries.equals(((ForDeclaredFields)var1).entries);
         }
      }

      public ForDeclaredFields field(ElementMatcher<? super FieldDescription.InDefinedShape> var1, List<? extends FieldVisitorWrapper> var2) {
         return new ForDeclaredFields(CompoundList.of((List)this.entries, (Object)(new Entry(var1, var2))));
      }

      public ForDeclaredFields field(ElementMatcher<? super FieldDescription.InDefinedShape> var1, FieldVisitorWrapper... var2) {
         return this.field(var1, Arrays.asList(var2));
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.entries.hashCode();
      }

      public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
         HashMap var9 = new HashMap();
         Iterator var12 = var5.iterator();

         while(var12.hasNext()) {
            FieldDescription.InDefinedShape var10 = (FieldDescription.InDefinedShape)var12.next();
            StringBuilder var11 = new StringBuilder();
            var11.append(var10.getInternalName());
            var11.append(var10.getDescriptor());
            var9.put(var11.toString(), var10);
         }

         return new DispatchingVisitor(this, var2, var1, var9);
      }

      protected class DispatchingVisitor extends ClassVisitor {
         private final Map<String, FieldDescription.InDefinedShape> fields;
         private final TypeDescription instrumentedType;
         final ForDeclaredFields this$0;

         protected DispatchingVisitor(ForDeclaredFields var1, ClassVisitor var2, TypeDescription var3, Map var4) {
            super(OpenedClassReader.ASM_API, var2);
            this.this$0 = var1;
            this.instrumentedType = var3;
            this.fields = var4;
         }

         @MaybeNull
         public FieldVisitor visitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
            FieldVisitor var9 = super.visitField(var1, var2, var3, var4, var5);
            Map var6 = this.fields;
            StringBuilder var11 = new StringBuilder();
            var11.append(var2);
            var11.append(var3);
            FieldDescription.InDefinedShape var12 = (FieldDescription.InDefinedShape)var6.get(var11.toString());
            FieldVisitor var8 = var9;
            if (var9 != null) {
               var8 = var9;
               if (var12 != null) {
                  Iterator var13 = this.this$0.entries.iterator();
                  FieldVisitor var7 = var9;

                  while(true) {
                     var8 = var7;
                     if (!var13.hasNext()) {
                        break;
                     }

                     Entry var10 = (Entry)var13.next();
                     if (var10.matches(var12)) {
                        var7 = var10.wrap(this.instrumentedType, var12, var7);
                     }
                  }
               }
            }

            return var8;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Entry implements ElementMatcher<FieldDescription.InDefinedShape>, FieldVisitorWrapper {
         private final List<? extends FieldVisitorWrapper> fieldVisitorWrappers;
         private final ElementMatcher<? super FieldDescription.InDefinedShape> matcher;

         protected Entry(ElementMatcher<? super FieldDescription.InDefinedShape> var1, List<? extends FieldVisitorWrapper> var2) {
            this.matcher = var1;
            this.fieldVisitorWrappers = var2;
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
               Entry var3 = (Entry)var1;
               if (!var2.equals(var3.matcher)) {
                  return false;
               } else {
                  return this.fieldVisitorWrappers.equals(var3.fieldVisitorWrappers);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.fieldVisitorWrappers.hashCode();
         }

         public boolean matches(@MaybeNull FieldDescription.InDefinedShape var1) {
            return this.matcher.matches(var1);
         }

         public FieldVisitor wrap(TypeDescription var1, FieldDescription.InDefinedShape var2, FieldVisitor var3) {
            for(Iterator var4 = this.fieldVisitorWrappers.iterator(); var4.hasNext(); var3 = ((FieldVisitorWrapper)var4.next()).wrap(var1, var2, var3)) {
            }

            return var3;
         }
      }

      public interface FieldVisitorWrapper {
         FieldVisitor wrap(TypeDescription var1, FieldDescription.InDefinedShape var2, FieldVisitor var3);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForDeclaredMethods implements AsmVisitorWrapper {
      private final List<Entry> entries;
      private final int readerFlags;
      private final int writerFlags;

      public ForDeclaredMethods() {
         this(Collections.emptyList(), 0, 0);
      }

      protected ForDeclaredMethods(List<Entry> var1, int var2, int var3) {
         this.entries = var1;
         this.writerFlags = var2;
         this.readerFlags = var3;
      }

      public ForDeclaredMethods constructor(ElementMatcher<? super MethodDescription> var1, List<? extends MethodVisitorWrapper> var2) {
         return this.invokable(ElementMatchers.isConstructor().and(var1), (List)var2);
      }

      public ForDeclaredMethods constructor(ElementMatcher<? super MethodDescription> var1, MethodVisitorWrapper... var2) {
         return this.constructor(var1, Arrays.asList(var2));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            int var2 = this.writerFlags;
            ForDeclaredMethods var3 = (ForDeclaredMethods)var1;
            if (var2 != var3.writerFlags) {
               return false;
            } else if (this.readerFlags != var3.readerFlags) {
               return false;
            } else {
               return this.entries.equals(var3.entries);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.entries.hashCode()) * 31 + this.writerFlags) * 31 + this.readerFlags;
      }

      public ForDeclaredMethods invokable(ElementMatcher<? super MethodDescription> var1, List<? extends MethodVisitorWrapper> var2) {
         return new ForDeclaredMethods(CompoundList.of((List)this.entries, (Object)(new Entry(var1, var2))), this.writerFlags, this.readerFlags);
      }

      public ForDeclaredMethods invokable(ElementMatcher<? super MethodDescription> var1, MethodVisitorWrapper... var2) {
         return this.invokable(var1, Arrays.asList(var2));
      }

      public int mergeReader(int var1) {
         return var1 | this.readerFlags;
      }

      public int mergeWriter(int var1) {
         return var1 | this.writerFlags;
      }

      public ForDeclaredMethods method(ElementMatcher<? super MethodDescription> var1, List<? extends MethodVisitorWrapper> var2) {
         return this.invokable(ElementMatchers.isMethod().and(var1), (List)var2);
      }

      public ForDeclaredMethods method(ElementMatcher<? super MethodDescription> var1, MethodVisitorWrapper... var2) {
         return this.method(var1, Arrays.asList(var2));
      }

      public ForDeclaredMethods readerFlags(int var1) {
         return new ForDeclaredMethods(this.entries, this.writerFlags, var1 | this.readerFlags);
      }

      public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
         HashMap var11 = new HashMap();
         Iterator var9 = CompoundList.of((List)var6, (Object)(new MethodDescription.Latent.TypeInitializer(var1))).iterator();

         while(var9.hasNext()) {
            MethodDescription var12 = (MethodDescription)var9.next();
            StringBuilder var10 = new StringBuilder();
            var10.append(var12.getInternalName());
            var10.append(var12.getDescriptor());
            var11.put(var10.toString(), var12);
         }

         return new DispatchingVisitor(this, var2, var1, var3, var4, var11, var7, var8);
      }

      public ForDeclaredMethods writerFlags(int var1) {
         return new ForDeclaredMethods(this.entries, var1 | this.writerFlags, this.readerFlags);
      }

      protected class DispatchingVisitor extends ClassVisitor {
         private final Implementation.Context implementationContext;
         private final TypeDescription instrumentedType;
         private final Map<String, MethodDescription> methods;
         private final int readerFlags;
         final ForDeclaredMethods this$0;
         private final TypePool typePool;
         private final int writerFlags;

         protected DispatchingVisitor(ForDeclaredMethods var1, ClassVisitor var2, TypeDescription var3, Implementation.Context var4, TypePool var5, Map var6, int var7, int var8) {
            super(OpenedClassReader.ASM_API, var2);
            this.this$0 = var1;
            this.instrumentedType = var3;
            this.implementationContext = var4;
            this.typePool = var5;
            this.methods = var6;
            this.writerFlags = var7;
            this.readerFlags = var8;
         }

         @MaybeNull
         public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
            MethodVisitor var9 = super.visitMethod(var1, var2, var3, var4, var5);
            Map var6 = this.methods;
            StringBuilder var11 = new StringBuilder();
            var11.append(var2);
            var11.append(var3);
            MethodDescription var8 = (MethodDescription)var6.get(var11.toString());
            MethodVisitor var7 = var9;
            if (var9 != null) {
               var7 = var9;
               if (var8 != null) {
                  Iterator var12 = this.this$0.entries.iterator();
                  var7 = var9;

                  while(var12.hasNext()) {
                     Entry var10 = (Entry)var12.next();
                     if (var10.matches(var8)) {
                        var7 = var10.wrap(this.instrumentedType, var8, var7, this.implementationContext, this.typePool, this.writerFlags, this.readerFlags);
                     }
                  }
               }
            }

            return var7;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Entry implements ElementMatcher<MethodDescription>, MethodVisitorWrapper {
         private final ElementMatcher<? super MethodDescription> matcher;
         private final List<? extends MethodVisitorWrapper> methodVisitorWrappers;

         protected Entry(ElementMatcher<? super MethodDescription> var1, List<? extends MethodVisitorWrapper> var2) {
            this.matcher = var1;
            this.methodVisitorWrappers = var2;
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
               Entry var3 = (Entry)var1;
               if (!var2.equals(var3.matcher)) {
                  return false;
               } else {
                  return this.methodVisitorWrappers.equals(var3.methodVisitorWrappers);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.methodVisitorWrappers.hashCode();
         }

         public boolean matches(@MaybeNull MethodDescription var1) {
            return this.matcher.matches(var1);
         }

         public MethodVisitor wrap(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, TypePool var5, int var6, int var7) {
            for(Iterator var8 = this.methodVisitorWrappers.iterator(); var8.hasNext(); var3 = ((MethodVisitorWrapper)var8.next()).wrap(var1, var2, var3, var4, var5, var6, var7)) {
            }

            return var3;
         }
      }

      public interface MethodVisitorWrapper {
         MethodVisitor wrap(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, TypePool var5, int var6, int var7);
      }
   }

   public static enum NoOp implements AsmVisitorWrapper {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public int mergeReader(int var1) {
         return var1;
      }

      public int mergeWriter(int var1) {
         return var1;
      }

      public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
         return var2;
      }
   }
}
