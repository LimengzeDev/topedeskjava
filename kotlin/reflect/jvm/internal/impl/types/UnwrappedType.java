package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class UnwrappedType extends KotlinType {
   private UnwrappedType() {
      super((DefaultConstructorMarker)null);
   }

   // $FF: synthetic method
   public UnwrappedType(DefaultConstructorMarker var1) {
      this();
   }

   public abstract UnwrappedType makeNullableAsSpecified(boolean var1);

   public abstract UnwrappedType refine(KotlinTypeRefiner var1);

   public abstract UnwrappedType replaceAttributes(TypeAttributes var1);

   public final UnwrappedType unwrap() {
      return this;
   }
}
