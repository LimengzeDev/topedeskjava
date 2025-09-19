package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;

public enum AnnotationUseSiteTarget {
   private static final AnnotationUseSiteTarget[] $VALUES = $values();
   CONSTRUCTOR_PARAMETER("param"),
   FIELD((String)null, 1, (DefaultConstructorMarker)null),
   FILE((String)null, 1, (DefaultConstructorMarker)null),
   PROPERTY((String)null, 1, (DefaultConstructorMarker)null),
   PROPERTY_DELEGATE_FIELD("delegate"),
   PROPERTY_GETTER("get"),
   PROPERTY_SETTER("set"),
   RECEIVER((String)null, 1, (DefaultConstructorMarker)null),
   SETTER_PARAMETER("setparam");

   private final String renderName;

   // $FF: synthetic method
   private static final AnnotationUseSiteTarget[] $values() {
      return new AnnotationUseSiteTarget[]{FIELD, FILE, PROPERTY, PROPERTY_GETTER, PROPERTY_SETTER, RECEIVER, CONSTRUCTOR_PARAMETER, SETTER_PARAMETER, PROPERTY_DELEGATE_FIELD};
   }

   private AnnotationUseSiteTarget(String var3) {
      var1 = var3;
      if (var3 == null) {
         var1 = CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(this.name());
      }

      this.renderName = var1;
   }

   // $FF: synthetic method
   AnnotationUseSiteTarget(String var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var3 = null;
      }

      this(var3);
   }

   public final String getRenderName() {
      return this.renderName;
   }
}
