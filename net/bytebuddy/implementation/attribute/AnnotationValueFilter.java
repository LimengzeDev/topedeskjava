package net.bytebuddy.implementation.attribute;

import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.TypeDescription;

public interface AnnotationValueFilter {
   boolean isRelevant(AnnotationDescription var1, MethodDescription.InDefinedShape var2);

   public static enum Default implements AnnotationValueFilter, Factory {
      private static final Default[] $VALUES;
      APPEND_DEFAULTS,
      SKIP_DEFAULTS;

      static {
         Default var1 = new Default("SKIP_DEFAULTS", 0) {
            public boolean isRelevant(AnnotationDescription var1, MethodDescription.InDefinedShape var2) {
               AnnotationValue var4 = var2.getDefaultValue();
               boolean var3;
               if (var4 != null && var4.equals(var1.getValue(var2))) {
                  var3 = false;
               } else {
                  var3 = true;
               }

               return var3;
            }
         };
         SKIP_DEFAULTS = var1;
         Default var0 = new Default("APPEND_DEFAULTS", 1) {
            public boolean isRelevant(AnnotationDescription var1, MethodDescription.InDefinedShape var2) {
               return true;
            }
         };
         APPEND_DEFAULTS = var0;
         $VALUES = new Default[]{var1, var0};
      }

      private Default() {
      }

      // $FF: synthetic method
      Default(Object var3) {
         this();
      }

      public AnnotationValueFilter on(FieldDescription var1) {
         return this;
      }

      public AnnotationValueFilter on(MethodDescription var1) {
         return this;
      }

      public AnnotationValueFilter on(RecordComponentDescription var1) {
         return this;
      }

      public AnnotationValueFilter on(TypeDescription var1) {
         return this;
      }
   }

   public interface Factory {
      AnnotationValueFilter on(FieldDescription var1);

      AnnotationValueFilter on(MethodDescription var1);

      AnnotationValueFilter on(RecordComponentDescription var1);

      AnnotationValueFilter on(TypeDescription var1);
   }
}
