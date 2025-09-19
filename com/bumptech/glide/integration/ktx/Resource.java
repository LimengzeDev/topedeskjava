package com.bumptech.glide.integration.ktx;

import com.bumptech.glide.load.DataSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0015\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J<\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"},
   d2 = {"Lcom/bumptech/glide/integration/ktx/Resource;", "ResourceT", "Lcom/bumptech/glide/integration/ktx/GlideFlowInstant;", "status", "Lcom/bumptech/glide/integration/ktx/Status;", "resource", "isFirstResource", "", "dataSource", "Lcom/bumptech/glide/load/DataSource;", "(Lcom/bumptech/glide/integration/ktx/Status;Ljava/lang/Object;ZLcom/bumptech/glide/load/DataSource;)V", "getDataSource", "()Lcom/bumptech/glide/load/DataSource;", "()Z", "getResource", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getStatus", "()Lcom/bumptech/glide/integration/ktx/Status;", "asFailure", "component1", "component2", "component3", "component4", "copy", "(Lcom/bumptech/glide/integration/ktx/Status;Ljava/lang/Object;ZLcom/bumptech/glide/load/DataSource;)Lcom/bumptech/glide/integration/ktx/Resource;", "equals", "other", "", "hashCode", "", "toString", "", "glide_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Resource<ResourceT> extends GlideFlowInstant<ResourceT> {
   private final DataSource dataSource;
   private final boolean isFirstResource;
   private final ResourceT resource;
   private final Status status;

   public Resource(Status var1, ResourceT var2, boolean var3, DataSource var4) {
      Intrinsics.checkNotNullParameter(var1, "status");
      Intrinsics.checkNotNullParameter(var4, "dataSource");
      super((DefaultConstructorMarker)null);
      this.status = var1;
      this.resource = var2;
      this.isFirstResource = var3;
      this.dataSource = var4;
      var1 = this.getStatus();
      int var7 = Resource.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
      boolean var6 = true;
      boolean var5 = var6;
      if (var7 != 1) {
         var5 = var6;
         if (var7 != 2) {
            var5 = var6;
            if (var7 != 3) {
               if (var7 != 4) {
                  throw new NoWhenBranchMatchedException();
               }

               var5 = false;
            }
         }
      }

      if (!var5) {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   // $FF: synthetic method
   public static Resource copy$default(Resource var0, Status var1, Object var2, boolean var3, DataSource var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.getStatus();
      }

      if ((var5 & 2) != 0) {
         var2 = var0.resource;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.isFirstResource;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.dataSource;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final Resource<ResourceT> asFailure() {
      return new Resource(Status.FAILED, this.resource, this.isFirstResource, this.dataSource);
   }

   public final Status component1() {
      return this.getStatus();
   }

   public final ResourceT component2() {
      return this.resource;
   }

   public final boolean component3() {
      return this.isFirstResource;
   }

   public final DataSource component4() {
      return this.dataSource;
   }

   public final Resource<ResourceT> copy(Status var1, ResourceT var2, boolean var3, DataSource var4) {
      Intrinsics.checkNotNullParameter(var1, "status");
      Intrinsics.checkNotNullParameter(var4, "dataSource");
      return new Resource(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Resource)) {
         return false;
      } else {
         Resource var2 = (Resource)var1;
         if (this.getStatus() != var2.getStatus()) {
            return false;
         } else if (!Intrinsics.areEqual(this.resource, var2.resource)) {
            return false;
         } else if (this.isFirstResource != var2.isFirstResource) {
            return false;
         } else {
            return this.dataSource == var2.dataSource;
         }
      }
   }

   public final DataSource getDataSource() {
      return this.dataSource;
   }

   public final ResourceT getResource() {
      return this.resource;
   }

   public Status getStatus() {
      return this.status;
   }

   public int hashCode() {
      int var4 = this.getStatus().hashCode();
      Object var5 = this.resource;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      byte var3 = this.isFirstResource;
      byte var2 = var3;
      if (var3 != 0) {
         var2 = 1;
      }

      return ((var4 * 31 + var1) * 31 + var2) * 31 + this.dataSource.hashCode();
   }

   public final boolean isFirstResource() {
      return this.isFirstResource;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Resource(status=");
      var1.append(this.getStatus());
      var1.append(", resource=");
      var1.append(this.resource);
      var1.append(", isFirstResource=");
      var1.append(this.isFirstResource);
      var1.append(", dataSource=");
      var1.append(this.dataSource);
      var1.append(')');
      return var1.toString();
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Status.values().length];
         var0[Status.SUCCEEDED.ordinal()] = 1;
         var0[Status.RUNNING.ordinal()] = 2;
         var0[Status.FAILED.ordinal()] = 3;
         var0[Status.CLEARED.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
