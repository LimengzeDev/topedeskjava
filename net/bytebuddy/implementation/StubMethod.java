package net.bytebuddy.implementation;

import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum StubMethod implements Implementation.Composable, ByteCodeAppender {
   private static final StubMethod[] $VALUES;
   INSTANCE;

   static {
      StubMethod var0 = new StubMethod("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new StubMethod[]{var0};
   }

   public Implementation.Composable andThen(Implementation.Composable var1) {
      return var1;
   }

   public Implementation andThen(Implementation var1) {
      return var1;
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      return this;
   }

   public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
      return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{DefaultValue.of(var3.getReturnType()), MethodReturn.of(var3.getReturnType())})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return var1;
   }
}
