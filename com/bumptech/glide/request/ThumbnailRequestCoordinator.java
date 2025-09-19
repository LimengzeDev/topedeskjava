package com.bumptech.glide.request;

public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {
   private volatile Request full;
   private RequestCoordinator.RequestState fullState;
   private boolean isRunningDuringBegin;
   private final RequestCoordinator parent;
   private final Object requestLock;
   private volatile Request thumb;
   private RequestCoordinator.RequestState thumbState;

   public ThumbnailRequestCoordinator(Object var1, RequestCoordinator var2) {
      this.fullState = RequestCoordinator.RequestState.CLEARED;
      this.thumbState = RequestCoordinator.RequestState.CLEARED;
      this.requestLock = var1;
      this.parent = var2;
   }

   private boolean parentCanNotifyCleared() {
      RequestCoordinator var2 = this.parent;
      boolean var1;
      if (var2 != null && !var2.canNotifyCleared(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean parentCanNotifyStatusChanged() {
      RequestCoordinator var2 = this.parent;
      boolean var1;
      if (var2 != null && !var2.canNotifyStatusChanged(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean parentCanSetImage() {
      RequestCoordinator var2 = this.parent;
      boolean var1;
      if (var2 != null && !var2.canSetImage(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void begin() {
      Object var1 = this.requestLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      Throwable var2;
      label406: {
         try {
            this.isRunningDuringBegin = true;
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label406;
         }

         label407: {
            label397: {
               try {
                  if (this.fullState != RequestCoordinator.RequestState.SUCCESS && this.thumbState != RequestCoordinator.RequestState.RUNNING) {
                     this.thumbState = RequestCoordinator.RequestState.RUNNING;
                     this.thumb.begin();
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label397;
               }

               label394:
               try {
                  if (this.isRunningDuringBegin && this.fullState != RequestCoordinator.RequestState.RUNNING) {
                     this.fullState = RequestCoordinator.RequestState.RUNNING;
                     this.full.begin();
                  }
                  break label407;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label394;
               }
            }

            var2 = var10000;

            try {
               this.isRunningDuringBegin = false;
               throw var2;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               break label406;
            }
         }

         label390:
         try {
            this.isRunningDuringBegin = false;
            return;
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            break label390;
         }
      }

      while(true) {
         var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var39) {
            var10000 = var39;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean canNotifyCleared(Request var1) {
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label158: {
         boolean var2;
         label157: {
            label156: {
               try {
                  if (this.parentCanNotifyCleared() && var1.equals(this.full) && this.fullState != RequestCoordinator.RequestState.PAUSED) {
                     break label156;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label158;
               }

               var2 = false;
               break label157;
            }

            var2 = true;
         }

         label146:
         try {
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label146;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean canNotifyStatusChanged(Request var1) {
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label158: {
         boolean var2;
         label157: {
            label156: {
               try {
                  if (this.parentCanNotifyStatusChanged() && var1.equals(this.full) && !this.isAnyResourceSet()) {
                     break label156;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label158;
               }

               var2 = false;
               break label157;
            }

            var2 = true;
         }

         label146:
         try {
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label146;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean canSetImage(Request var1) {
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label165: {
         boolean var2;
         label164: {
            label163: {
               try {
                  if (this.parentCanSetImage() && (var1.equals(this.full) || this.fullState != RequestCoordinator.RequestState.SUCCESS)) {
                     break label163;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label165;
               }

               var2 = false;
               break label164;
            }

            var2 = true;
         }

         label152:
         try {
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label152;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public void clear() {
      // $FF: Couldn't be decompiled
   }

   public RequestCoordinator getRoot() {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label191: {
         RequestCoordinator var1;
         try {
            var1 = this.parent;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label191;
         }

         Object var23;
         if (var1 != null) {
            try {
               var23 = var1.getRoot();
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label191;
            }
         } else {
            var23 = this;
         }

         label179:
         try {
            return (RequestCoordinator)var23;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label179;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isAnyResourceSet() {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label151: {
         boolean var1;
         label150: {
            label149: {
               try {
                  if (!this.thumb.isAnyResourceSet() && !this.full.isAnyResourceSet()) {
                     break label149;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label151;
               }

               var1 = true;
               break label150;
            }

            var1 = false;
         }

         label140:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label140;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isCleared() {
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.fullState == RequestCoordinator.RequestState.CLEARED) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isComplete() {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.fullState == RequestCoordinator.RequestState.SUCCESS) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isEquivalentTo(Request var1) {
      boolean var4 = var1 instanceof ThumbnailRequestCoordinator;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         ThumbnailRequestCoordinator var5 = (ThumbnailRequestCoordinator)var1;
         if (this.full == null) {
            var2 = var3;
            if (var5.full != null) {
               return var2;
            }
         } else {
            var2 = var3;
            if (!this.full.isEquivalentTo(var5.full)) {
               return var2;
            }
         }

         if (this.thumb == null) {
            var2 = var3;
            if (var5.thumb != null) {
               return var2;
            }
         } else {
            var2 = var3;
            if (!this.thumb.isEquivalentTo(var5.thumb)) {
               return var2;
            }
         }

         var2 = true;
      }

      return var2;
   }

   public boolean isRunning() {
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.fullState == RequestCoordinator.RequestState.RUNNING) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public void onRequestFailed(Request var1) {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label266: {
         try {
            if (!var1.equals(this.full)) {
               this.thumbState = RequestCoordinator.RequestState.FAILED;
               return;
            }
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label266;
         }

         RequestCoordinator var33;
         try {
            this.fullState = RequestCoordinator.RequestState.FAILED;
            var33 = this.parent;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label266;
         }

         if (var33 != null) {
            try {
               var33.onRequestFailed(this);
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label266;
            }
         }

         label249:
         try {
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label249;
         }
      }

      while(true) {
         Throwable var34 = var10000;

         try {
            throw var34;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            continue;
         }
      }
   }

   public void onRequestSuccess(Request var1) {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label373: {
         try {
            if (var1.equals(this.thumb)) {
               this.thumbState = RequestCoordinator.RequestState.SUCCESS;
               return;
            }
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label373;
         }

         RequestCoordinator var45;
         try {
            this.fullState = RequestCoordinator.RequestState.SUCCESS;
            var45 = this.parent;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label373;
         }

         if (var45 != null) {
            try {
               var45.onRequestSuccess(this);
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label373;
            }
         }

         try {
            if (!this.thumbState.isComplete()) {
               this.thumb.clear();
            }
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            break label373;
         }

         label353:
         try {
            return;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            break label353;
         }
      }

      while(true) {
         Throwable var46 = var10000;

         try {
            throw var46;
         } catch (Throwable var39) {
            var10000 = var39;
            var10001 = false;
            continue;
         }
      }
   }

   public void pause() {
      Object var1 = this.requestLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label196: {
         try {
            if (!this.thumbState.isComplete()) {
               this.thumbState = RequestCoordinator.RequestState.PAUSED;
               this.thumb.pause();
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label196;
         }

         try {
            if (!this.fullState.isComplete()) {
               this.fullState = RequestCoordinator.RequestState.PAUSED;
               this.full.pause();
            }
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label196;
         }

         label186:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label186;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   public void setRequests(Request var1, Request var2) {
      this.full = var1;
      this.thumb = var2;
   }
}
