package net.bytebuddy.dynamic.scaffold.inline;

import java.util.List;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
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
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public abstract class AbstractInliningDynamicTypeBuilder<T> extends DynamicType.Builder.AbstractBase.Adapter<T> {
   protected final ClassFileLocator classFileLocator;
   protected final TypeDescription originalType;

   protected AbstractInliningDynamicTypeBuilder(InstrumentedType.WithFlexibleName var1, FieldRegistry var2, MethodRegistry var3, RecordComponentRegistry var4, TypeAttributeAppender var5, AsmVisitorWrapper var6, ClassFileVersion var7, AuxiliaryType.NamingStrategy var8, AnnotationValueFilter.Factory var9, AnnotationRetention var10, Implementation.Context.Factory var11, MethodGraph.Compiler var12, TypeValidation var13, VisibilityBridgeStrategy var14, ClassWriterStrategy var15, LatentMatcher<? super MethodDescription> var16, List<? extends DynamicType> var17, TypeDescription var18, ClassFileLocator var19) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      this.originalType = var18;
      this.classFileLocator = var19;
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
         TypeDescription var2 = this.originalType;
         AbstractInliningDynamicTypeBuilder var3 = (AbstractInliningDynamicTypeBuilder)var1;
         if (!var2.equals(var3.originalType)) {
            return false;
         } else {
            return this.classFileLocator.equals(var3.classFileLocator);
         }
      }
   }

   public int hashCode() {
      return (super.hashCode() * 31 + this.originalType.hashCode()) * 31 + this.classFileLocator.hashCode();
   }

   protected TypeWriter<T> toTypeWriter() {
      return this.toTypeWriter(TypePool.Default.of(this.classFileLocator));
   }
}
