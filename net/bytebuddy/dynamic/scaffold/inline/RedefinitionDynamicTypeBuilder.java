package net.bytebuddy.dynamic.scaffold.inline;

import java.util.Collections;
import java.util.List;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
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
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.pool.TypePool;

public class RedefinitionDynamicTypeBuilder<T> extends AbstractInliningDynamicTypeBuilder<T> {
   public RedefinitionDynamicTypeBuilder(InstrumentedType.WithFlexibleName var1, ClassFileVersion var2, AuxiliaryType.NamingStrategy var3, AnnotationValueFilter.Factory var4, AnnotationRetention var5, Implementation.Context.Factory var6, MethodGraph.Compiler var7, TypeValidation var8, VisibilityBridgeStrategy var9, ClassWriterStrategy var10, LatentMatcher<? super MethodDescription> var11, TypeDescription var12, ClassFileLocator var13) {
      FieldRegistry.Default var15 = new FieldRegistry.Default();
      MethodRegistry.Default var16 = new MethodRegistry.Default();
      RecordComponentRegistry.Default var17 = new RecordComponentRegistry.Default();
      Object var14;
      if (var5.isEnabled()) {
         var14 = new TypeAttributeAppender.ForInstrumentedType.Differentiating(var12);
      } else {
         var14 = TypeAttributeAppender.ForInstrumentedType.INSTANCE;
      }

      this(var1, var15, var16, var17, (TypeAttributeAppender)var14, AsmVisitorWrapper.NoOp.INSTANCE, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, Collections.emptyList(), var12, var13);
   }

   protected RedefinitionDynamicTypeBuilder(InstrumentedType.WithFlexibleName var1, FieldRegistry var2, MethodRegistry var3, RecordComponentRegistry var4, TypeAttributeAppender var5, AsmVisitorWrapper var6, ClassFileVersion var7, AuxiliaryType.NamingStrategy var8, AnnotationValueFilter.Factory var9, AnnotationRetention var10, Implementation.Context.Factory var11, MethodGraph.Compiler var12, TypeValidation var13, VisibilityBridgeStrategy var14, ClassWriterStrategy var15, LatentMatcher<? super MethodDescription> var16, List<? extends DynamicType> var17, TypeDescription var18, ClassFileLocator var19) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19);
   }

   protected DynamicType.Builder<T> materialize(InstrumentedType.WithFlexibleName var1, FieldRegistry var2, MethodRegistry var3, RecordComponentRegistry var4, TypeAttributeAppender var5, AsmVisitorWrapper var6, ClassFileVersion var7, AuxiliaryType.NamingStrategy var8, AnnotationValueFilter.Factory var9, AnnotationRetention var10, Implementation.Context.Factory var11, MethodGraph.Compiler var12, TypeValidation var13, VisibilityBridgeStrategy var14, ClassWriterStrategy var15, LatentMatcher<? super MethodDescription> var16, List<? extends DynamicType> var17) {
      return new RedefinitionDynamicTypeBuilder(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, this.originalType, this.classFileLocator);
   }

   protected TypeWriter<T> toTypeWriter(TypePool var1) {
      MethodRegistry.Prepared var2 = this.methodRegistry.prepare(this.instrumentedType, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, InliningImplementationMatcher.of(this.ignoredMethods, this.originalType));
      return TypeWriter.Default.forRedefinition(var2, this.auxiliaryTypes, this.fieldRegistry.compile(var2.getInstrumentedType()), this.recordComponentRegistry.compile(var2.getInstrumentedType()), this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.annotationValueFilterFactory, this.annotationRetention, this.auxiliaryTypeNamingStrategy, this.implementationContextFactory, this.typeValidation, this.classWriterStrategy, TypePool.Explicit.wrap(this.instrumentedType, this.auxiliaryTypes, var1), this.originalType, this.classFileLocator);
   }
}
