package net.bytebuddy.utility;

import java.lang.reflect.Field;
import java.util.Comparator;

public enum FieldComparator implements Comparator<Field> {
   private static final FieldComparator[] $VALUES;
   INSTANCE;

   static {
      FieldComparator var0 = new FieldComparator("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new FieldComparator[]{var0};
   }

   public int compare(Field var1, Field var2) {
      if (var1 == var2) {
         return 0;
      } else {
         int var3 = var1.getName().compareTo(var2.getName());
         return var3 == 0 ? var1.getType().getName().compareTo(var2.getType().getName()) : var3;
      }
   }
}
