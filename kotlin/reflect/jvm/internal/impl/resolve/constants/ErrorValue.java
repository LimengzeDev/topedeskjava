package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public abstract class ErrorValue extends ConstantValue<Unit> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   public ErrorValue() {
      super(Unit.INSTANCE);
   }

   public Unit getValue() {
      throw new UnsupportedOperationException();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final ErrorValue create(String var1) {
         Intrinsics.checkNotNullParameter(var1, "message");
         return (ErrorValue)(new ErrorValueWithMessage(var1));
      }
   }

   public static final class ErrorValueWithMessage extends ErrorValue {
      private final String message;

      public ErrorValueWithMessage(String var1) {
         Intrinsics.checkNotNullParameter(var1, "message");
         super();
         this.message = var1;
      }

      public ErrorType getType(ModuleDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "module");
         return ErrorUtils.createErrorType(ErrorTypeKind.ERROR_CONSTANT_VALUE, this.message);
      }

      public String toString() {
         return this.message;
      }
   }
}
