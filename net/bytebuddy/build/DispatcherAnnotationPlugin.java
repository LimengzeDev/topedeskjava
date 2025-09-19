package net.bytebuddy.build;

import net.bytebuddy.asm.MemberAttributeExtension;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class DispatcherAnnotationPlugin extends Plugin.ForElementMatcher implements MethodAttributeAppender.Factory, MethodAttributeAppender {
   public DispatcherAnnotationPlugin() {
      super(ElementMatchers.isAnnotatedWith(JavaDispatcher.Proxied.class));
   }

   public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3) {
      return var1.visit((new MemberAttributeExtension.ForMethod()).attribute(this).on(ElementMatchers.not(ElementMatchers.isAnnotatedWith(JavaDispatcher.Proxied.class)).and(ElementMatchers.isAbstract())));
   }

   public void apply(MethodVisitor var1, MethodDescription var2, AnnotationValueFilter var3) {
      AnnotationVisitor var4 = var1.visitAnnotation(Type.getDescriptor(JavaDispatcher.Proxied.class), true);
      if (var4 != null) {
         var4.visit("value", var2.getName());
         var4.visitEnd();
      }

   }

   public void close() {
   }

   public boolean equals(@MaybeNull Object var1) {
      if (!super.equals(var1)) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() == var1.getClass();
      }
   }

   public int hashCode() {
      return super.hashCode();
   }

   public MethodAttributeAppender make(TypeDescription var1) {
      return this;
   }
}
