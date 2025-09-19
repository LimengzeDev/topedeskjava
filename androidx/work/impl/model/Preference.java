package androidx.work.impl.model;

public class Preference {
   public String mKey;
   public Long mValue;

   public Preference(String var1, long var2) {
      this.mKey = var1;
      this.mValue = var2;
   }

   public Preference(String var1, boolean var2) {
      long var3;
      if (var2) {
         var3 = 1L;
      } else {
         var3 = 0L;
      }

      this(var1, var3);
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Preference)) {
         return false;
      } else {
         Preference var3 = (Preference)var1;
         if (!this.mKey.equals(var3.mKey)) {
            return false;
         } else {
            Long var4 = this.mValue;
            Long var5 = var3.mValue;
            if (var4 != null) {
               var2 = var4.equals(var5);
            } else if (var5 != null) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   public int hashCode() {
      int var2 = this.mKey.hashCode();
      Long var3 = this.mValue;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      return var2 * 31 + var1;
   }
}
