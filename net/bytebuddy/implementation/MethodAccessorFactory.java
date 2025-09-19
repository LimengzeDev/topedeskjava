package net.bytebuddy.implementation;

import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.modifier.Visibility;

public interface MethodAccessorFactory {
   MethodDescription.InDefinedShape registerAccessorFor(Implementation.SpecialMethodInvocation var1, AccessType var2);

   MethodDescription.InDefinedShape registerGetterFor(FieldDescription var1, AccessType var2);

   MethodDescription.InDefinedShape registerSetterFor(FieldDescription var1, AccessType var2);

   public static enum AccessType {
      private static final AccessType[] $VALUES;
      DEFAULT,
      PUBLIC;

      private final Visibility visibility;

      static {
         AccessType var0 = new AccessType("PUBLIC", 0, Visibility.PUBLIC);
         PUBLIC = var0;
         AccessType var1 = new AccessType("DEFAULT", 1, Visibility.PACKAGE_PRIVATE);
         DEFAULT = var1;
         $VALUES = new AccessType[]{var0, var1};
      }

      private AccessType(Visibility var3) {
         this.visibility = var3;
      }

      public Visibility getVisibility() {
         return this.visibility;
      }
   }

   public static enum Illegal implements MethodAccessorFactory {
      private static final Illegal[] $VALUES;
      INSTANCE;

      static {
         Illegal var0 = new Illegal("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Illegal[]{var0};
      }

      public MethodDescription.InDefinedShape registerAccessorFor(Implementation.SpecialMethodInvocation var1, AccessType var2) {
         throw new IllegalStateException("It is illegal to register an accessor for this type");
      }

      public MethodDescription.InDefinedShape registerGetterFor(FieldDescription var1, AccessType var2) {
         throw new IllegalStateException("It is illegal to register a field getter for this type");
      }

      public MethodDescription.InDefinedShape registerSetterFor(FieldDescription var1, AccessType var2) {
         throw new IllegalStateException("It is illegal to register a field setter for this type");
      }
   }
}
