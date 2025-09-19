package net.bytebuddy.implementation.auxiliary;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.utility.RandomString;

public enum TrivialType implements AuxiliaryType {
   private static final TrivialType[] $VALUES;
   PLAIN,
   SIGNATURE_RELEVANT;

   private final boolean eager;

   static {
      TrivialType var0 = new TrivialType("SIGNATURE_RELEVANT", 0, true);
      SIGNATURE_RELEVANT = var0;
      TrivialType var1 = new TrivialType("PLAIN", 1, false);
      PLAIN = var1;
      $VALUES = new TrivialType[]{var0, var1};
   }

   private TrivialType(boolean var3) {
      this.eager = var3;
   }

   public String getSuffix() {
      return RandomString.hashOf(this.name().hashCode());
   }

   public DynamicType make(String var1, ClassFileVersion var2, MethodAccessorFactory var3) {
      DynamicType.Builder var5 = (new ByteBuddy(var2)).with(TypeValidation.DISABLED).with(MethodGraph.Empty.INSTANCE).subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS);
      List var4;
      if (this.eager) {
         var4 = Collections.singletonList(AnnotationDescription.Builder.ofType(AuxiliaryType.SignatureRelevant.class).build(false));
      } else {
         var4 = Collections.emptyList();
      }

      return var5.annotateType((Collection)var4).name(var1).modifiers(DEFAULT_TYPE_MODIFIER).make();
   }
}
