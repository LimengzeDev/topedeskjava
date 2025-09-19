package net.bytebuddy.jar.asm;

public final class Handle {
   private final String descriptor;
   private final boolean isInterface;
   private final String name;
   private final String owner;
   private final int tag;

   @Deprecated
   public Handle(int var1, String var2, String var3, String var4) {
      boolean var5;
      if (var1 == 9) {
         var5 = true;
      } else {
         var5 = false;
      }

      this(var1, var2, var3, var4, var5);
   }

   public Handle(int var1, String var2, String var3, String var4, boolean var5) {
      this.tag = var1;
      this.owner = var2;
      this.name = var3;
      this.descriptor = var4;
      this.isInterface = var5;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Handle)) {
         return false;
      } else {
         Handle var3 = (Handle)var1;
         if (this.tag != var3.tag || this.isInterface != var3.isInterface || !this.owner.equals(var3.owner) || !this.name.equals(var3.name) || !this.descriptor.equals(var3.descriptor)) {
            var2 = false;
         }

         return var2;
      }
   }

   public String getDesc() {
      return this.descriptor;
   }

   public String getName() {
      return this.name;
   }

   public String getOwner() {
      return this.owner;
   }

   public int getTag() {
      return this.tag;
   }

   public int hashCode() {
      int var2 = this.tag;
      byte var1;
      if (this.isInterface) {
         var1 = 64;
      } else {
         var1 = 0;
      }

      return var2 + var1 + this.owner.hashCode() * this.name.hashCode() * this.descriptor.hashCode();
   }

   public boolean isInterface() {
      return this.isInterface;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.owner);
      var2.append('.');
      var2.append(this.name);
      var2.append(this.descriptor);
      var2.append(" (");
      var2.append(this.tag);
      String var1;
      if (this.isInterface) {
         var1 = " itf";
      } else {
         var1 = "";
      }

      var2.append(var1);
      var2.append(')');
      return var2.toString();
   }
}
