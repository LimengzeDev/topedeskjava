package io.netty.util;

public final class Signal extends Error implements Constant<Signal> {
   private static final ConstantPool<Signal> pool = new ConstantPool<Signal>() {
      protected Signal newConstant(int var1, String var2) {
         return new Signal(var1, var2);
      }
   };
   private static final long serialVersionUID = -221145131122459977L;
   private final SignalConstant constant;

   private Signal(int var1, String var2) {
      this.constant = new SignalConstant(var1, var2);
   }

   // $FF: synthetic method
   Signal(int var1, String var2, Object var3) {
      this(var1, var2);
   }

   public static Signal valueOf(Class<?> var0, String var1) {
      return (Signal)pool.valueOf(var0, var1);
   }

   public static Signal valueOf(String var0) {
      return (Signal)pool.valueOf(var0);
   }

   public int compareTo(Signal var1) {
      return this == var1 ? 0 : this.constant.compareTo(var1.constant);
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (this == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void expect(Signal var1) {
      if (this != var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("unexpected signal: ");
         var2.append(var1);
         throw new IllegalStateException(var2.toString());
      }
   }

   public Throwable fillInStackTrace() {
      return this;
   }

   public int hashCode() {
      return System.identityHashCode(this);
   }

   public int id() {
      return this.constant.id();
   }

   public Throwable initCause(Throwable var1) {
      return this;
   }

   public String name() {
      return this.constant.name();
   }

   public String toString() {
      return this.name();
   }

   private static final class SignalConstant extends AbstractConstant<SignalConstant> {
      SignalConstant(int var1, String var2) {
         super(var1, var2);
      }
   }
}
