package net.bytebuddy.dynamic.scaffold.subclass;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import net.bytebuddy.dynamic.scaffold.ClassWriterStrategy;
import net.bytebuddy.dynamic.scaffold.FieldRegistry;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.MethodRegistry;
import net.bytebuddy.dynamic.scaffold.RecordComponentRegistry;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.TypeWriter;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.attribute.AnnotationRetention;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class SubclassDynamicTypeBuilder<T> extends DynamicType.Builder.AbstractBase.Adapter<T> {
   private final ConstructorStrategy constructorStrategy;

   public SubclassDynamicTypeBuilder(InstrumentedType.WithFlexibleName var1, ClassFileVersion var2, AuxiliaryType.NamingStrategy var3, AnnotationValueFilter.Factory var4, AnnotationRetention var5, Implementation.Context.Factory var6, MethodGraph.Compiler var7, TypeValidation var8, VisibilityBridgeStrategy var9, ClassWriterStrategy var10, LatentMatcher<? super MethodDescription> var11, ConstructorStrategy var12) {
      this(var1, new FieldRegistry.Default(), new MethodRegistry.Default(), new RecordComponentRegistry.Default(), TypeAttributeAppender.ForInstrumentedType.INSTANCE, AsmVisitorWrapper.NoOp.INSTANCE, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, Collections.emptyList(), var12);
   }

   protected SubclassDynamicTypeBuilder(InstrumentedType.WithFlexibleName var1, FieldRegistry var2, MethodRegistry var3, RecordComponentRegistry var4, TypeAttributeAppender var5, AsmVisitorWrapper var6, ClassFileVersion var7, AuxiliaryType.NamingStrategy var8, AnnotationValueFilter.Factory var9, AnnotationRetention var10, Implementation.Context.Factory var11, MethodGraph.Compiler var12, TypeValidation var13, VisibilityBridgeStrategy var14, ClassWriterStrategy var15, LatentMatcher<? super MethodDescription> var16, List<? extends DynamicType> var17, ConstructorStrategy var18) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      this.constructorStrategy = var18;
   }

   private InstrumentedType applyConstructorStrategy(InstrumentedType var1) {
      InstrumentedType var2 = var1;
      if (!var1.isInterface()) {
         Iterator var3 = this.constructorStrategy.extractConstructors(var1).iterator();

         while(true) {
            var2 = var1;
            if (!var3.hasNext()) {
               break;
            }

            var1 = var1.withMethod((MethodDescription.Token)var3.next());
         }
      }

      return var2;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (!super.equals(var1)) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.constructorStrategy.equals(((SubclassDynamicTypeBuilder)var1).constructorStrategy);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.constructorStrategy.hashCode();
   }

   protected DynamicType.Builder<T> materialize(InstrumentedType.WithFlexibleName var1, FieldRegistry var2, MethodRegistry var3, RecordComponentRegistry var4, TypeAttributeAppender var5, AsmVisitorWrapper var6, ClassFileVersion var7, AuxiliaryType.NamingStrategy var8, AnnotationValueFilter.Factory var9, AnnotationRetention var10, Implementation.Context.Factory var11, MethodGraph.Compiler var12, TypeValidation var13, VisibilityBridgeStrategy var14, ClassWriterStrategy var15, LatentMatcher<? super MethodDescription> var16, List<? extends DynamicType> var17) {
      return new SubclassDynamicTypeBuilder(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, this.constructorStrategy);
   }

   protected TypeWriter<T> toTypeWriter() {
      return this.toTypeWriter(TypePool.ClassLoading.ofSystemLoader());
   }

   protected TypeWriter<T> toTypeWriter(TypePool var1) {
      MethodRegistry.Compiled var2 = this.constructorStrategy.inject(this.instrumentedType, this.methodRegistry).prepare(this.applyConstructorStrategy(this.instrumentedType), this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, new InstrumentableMatcher(this.ignoredMethods)).compile(SubclassImplementationTarget.Factory.SUPER_CLASS, this.classFileVersion);
      return TypeWriter.Default.forCreation(var2, this.auxiliaryTypes, this.fieldRegistry.compile(var2.getInstrumentedType()), this.recordComponentRegistry.compile(var2.getInstrumentedType()), this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.annotationValueFilterFactory, this.annotationRetention, this.auxiliaryTypeNamingStrategy, this.implementationContextFactory, this.typeValidation, this.classWriterStrategy, TypePool.Explicit.wrap(this.instrumentedType, this.auxiliaryTypes, var1));
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class InstrumentableMatcher implements LatentMatcher<MethodDescription> {
      private final LatentMatcher<? super MethodDescription> ignoredMethods;

      protected InstrumentableMatcher(LatentMatcher<? super MethodDescription> var1) {
         this.ignoredMethods = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.ignoredMethods.equals(((InstrumentableMatcher)var1).ignoredMethods);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.ignoredMethods.hashCode();
      }

      public ElementMatcher<? super MethodDescription> resolve(TypeDescription var1) {
         return ElementMatchers.isVirtual().and(ElementMatchers.not(ElementMatchers.isFinal())).and(ElementMatchers.isVisibleTo(var1)).and(ElementMatchers.not(this.ignoredMethods.resolve(var1))).or(ElementMatchers.isDeclaredBy(var1));
      }
   }
}
