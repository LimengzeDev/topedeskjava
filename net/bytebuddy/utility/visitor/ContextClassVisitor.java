package net.bytebuddy.utility.visitor;

import java.util.List;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.utility.OpenedClassReader;

public abstract class ContextClassVisitor extends ClassVisitor {
   private boolean active;

   protected ContextClassVisitor(ClassVisitor var1) {
      super(OpenedClassReader.ASM_API, var1);
   }

   public ContextClassVisitor active() {
      this.active = true;
      return this;
   }

   public abstract List<DynamicType> getAuxiliaryTypes();

   public abstract LoadedTypeInitializer getLoadedTypeInitializer();

   public void visitEnd() {
      super.visitEnd();
      if (!this.active && (!this.getAuxiliaryTypes().isEmpty() || this.getLoadedTypeInitializer().isAlive())) {
         StringBuilder var1 = new StringBuilder();
         var1.append(this);
         var1.append(" is not defined 'active' but defines auxiliary types or an alive type initializer");
         throw new IllegalStateException(var1.toString());
      }
   }
}
