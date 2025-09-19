package io.netty.channel.kqueue;

import io.netty.util.internal.ObjectUtil;

public final class AcceptFilter {
   static final AcceptFilter PLATFORM_UNSUPPORTED = new AcceptFilter("", "");
   private final String filterArgs;
   private final String filterName;

   public AcceptFilter(String var1, String var2) {
      this.filterName = (String)ObjectUtil.checkNotNull(var1, "filterName");
      this.filterArgs = (String)ObjectUtil.checkNotNull(var2, "filterArgs");
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof AcceptFilter)) {
         return false;
      } else {
         AcceptFilter var3 = (AcceptFilter)var1;
         if (!this.filterName.equals(var3.filterName) || !this.filterArgs.equals(var3.filterArgs)) {
            var2 = false;
         }

         return var2;
      }
   }

   public String filterArgs() {
      return this.filterArgs;
   }

   public String filterName() {
      return this.filterName;
   }

   public int hashCode() {
      return (this.filterName.hashCode() + 31) * 31 + this.filterArgs.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.filterName);
      var1.append(", ");
      var1.append(this.filterArgs);
      return var1.toString();
   }
}
