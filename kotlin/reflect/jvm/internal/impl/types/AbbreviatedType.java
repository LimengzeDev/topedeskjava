package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class AbbreviatedType extends DelegatingSimpleType {
   private final SimpleType abbreviation;
   private final SimpleType delegate;

   public AbbreviatedType(SimpleType var1, SimpleType var2) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var2, "abbreviation");
      super();
      this.delegate = var1;
      this.abbreviation = var2;
   }

   public final SimpleType getAbbreviation() {
      return this.abbreviation;
   }

   protected SimpleType getDelegate() {
      return this.delegate;
   }

   public final SimpleType getExpandedType() {
      return this.getDelegate();
   }

   public AbbreviatedType makeNullableAsSpecified(boolean var1) {
      return new AbbreviatedType(this.getDelegate().makeNullableAsSpecified(var1), this.abbreviation.makeNullableAsSpecified(var1));
   }

   public AbbreviatedType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      KotlinType var2 = var1.refineType((KotlinTypeMarker)this.getDelegate());
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      SimpleType var4 = (SimpleType)var2;
      KotlinType var3 = var1.refineType((KotlinTypeMarker)this.abbreviation);
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      return new AbbreviatedType(var4, (SimpleType)var3);
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return (SimpleType)(new AbbreviatedType(this.getDelegate().replaceAttributes(var1), this.abbreviation));
   }

   public AbbreviatedType replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new AbbreviatedType(var1, this.abbreviation);
   }
}
