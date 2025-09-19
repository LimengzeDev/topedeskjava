package com.bumptech.glide.request;

public final class ErrorRequestCoordinator implements RequestCoordinator, Request {
   private volatile Request error;
   private RequestCoordinator.RequestState errorState;
   private final RequestCoordinator parent;
   private volatile Request primary;
   private RequestCoordinator.RequestState primaryState;
   private final Object requestLock;

   public ErrorRequestCoordinator(Object var1, RequestCoordinator var2) {
      this.primaryState = RequestCoordinator.RequestState.CLEARED;
      this.errorState = RequestCoordinator.RequestState.CLEARED;
      this.requestLock = var1;
      this.parent = var2;
   }

   private boolean isValidRequestForStatusChanged(Request var1) {
      if (this.primaryState != RequestCoordinator.RequestState.FAILED) {
         return var1.equals(this.primary);
      } else {
         boolean var2;
         if (!var1.equals(this.error) || this.errorState != RequestCoordinator.RequestState.SUCCESS && this.errorState != RequestCoordinator.RequestState.FAILED) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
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
      label122: {
         try {
            if (this.primaryState != RequestCoordinator.RequestState.RUNNING) {
               this.primaryState = RequestCoordinator.RequestState.RUNNING;
               this.primary.begin();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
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
      label150: {
         boolean var2;
         label149: {
            label148: {
               try {
                  if (this.parentCanNotifyCleared() && var1.equals(this.primary)) {
                     break label148;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label150;
               }

               var2 = false;
               break label149;
            }

            var2 = true;
         }

         label139:
         try {
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label139;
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
      label150: {
         boolean var2;
         label149: {
            label148: {
               try {
                  if (this.parentCanNotifyStatusChanged() && this.isValidRequestForStatusChanged(var1)) {
                     break label148;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label150;
               }

               var2 = false;
               break label149;
            }

            var2 = true;
         }

         label139:
         try {
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label139;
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

   public boolean canSetImage(Request param1) {
      // $FF: Couldn't be decompiled
   }

   public void clear() {
      Object var1 = this.requestLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            this.primaryState = RequestCoordinator.RequestState.CLEARED;
            this.primary.clear();
            if (this.errorState != RequestCoordinator.RequestState.CLEARED) {
               this.errorState = RequestCoordinator.RequestState.CLEARED;
               this.error.clear();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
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
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label151: {
         boolean var1;
         label150: {
            label149: {
               try {
                  if (!this.primary.isAnyResourceSet() && !this.error.isAnyResourceSet()) {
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

   public boolean isCleared() {
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label150: {
         boolean var1;
         label149: {
            label148: {
               try {
                  if (this.primaryState == RequestCoordinator.RequestState.CLEARED && this.errorState == RequestCoordinator.RequestState.CLEARED) {
                     break label148;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label150;
               }

               var1 = false;
               break label149;
            }

            var1 = true;
         }

         label139:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label139;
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
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label151: {
         boolean var1;
         label150: {
            label149: {
               try {
                  if (this.primaryState != RequestCoordinator.RequestState.SUCCESS && this.errorState != RequestCoordinator.RequestState.SUCCESS) {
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

   public boolean isEquivalentTo(Request var1) {
      boolean var4 = var1 instanceof ErrorRequestCoordinator;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         ErrorRequestCoordinator var5 = (ErrorRequestCoordinator)var1;
         var2 = var3;
         if (this.primary.isEquivalentTo(var5.primary)) {
            var2 = var3;
            if (this.error.isEquivalentTo(var5.error)) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public boolean isRunning() {
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label151: {
         boolean var1;
         label150: {
            label149: {
               try {
                  if (this.primaryState != RequestCoordinator.RequestState.RUNNING && this.errorState != RequestCoordinator.RequestState.RUNNING) {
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
      label381: {
         label376: {
            try {
               if (var1.equals(this.error)) {
                  break label376;
               }

               this.primaryState = RequestCoordinator.RequestState.FAILED;
               if (this.errorState != RequestCoordinator.RequestState.RUNNING) {
                  this.errorState = RequestCoordinator.RequestState.RUNNING;
                  this.error.begin();
               }
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label381;
            }

            try {
               return;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               break label381;
            }
         }

         RequestCoordinator var45;
         try {
            this.errorState = RequestCoordinator.RequestState.FAILED;
            var45 = this.parent;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label381;
         }

         if (var45 != null) {
            try {
               var45.onRequestFailed(this);
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label381;
            }
         }

         label363:
         try {
            return;
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            break label363;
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

   public void onRequestSuccess(Request var1) {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label378: {
         label371: {
            try {
               if (var1.equals(this.primary)) {
                  this.primaryState = RequestCoordinator.RequestState.SUCCESS;
                  break label371;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label378;
            }

            try {
               if (var1.equals(this.error)) {
                  this.errorState = RequestCoordinator.RequestState.SUCCESS;
               }
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label378;
            }
         }

         RequestCoordinator var45;
         try {
            var45 = this.parent;
         } catch (Throwable var42) {
            var10000 = var42;
            var10001 = false;
            break label378;
         }

         if (var45 != null) {
            try {
               var45.onRequestSuccess(this);
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label378;
            }
         }

         label355:
         try {
            return;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            break label355;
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
            if (this.primaryState == RequestCoordinator.RequestState.RUNNING) {
               this.primaryState = RequestCoordinator.RequestState.PAUSED;
               this.primary.pause();
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label196;
         }

         try {
            if (this.errorState == RequestCoordinator.RequestState.RUNNING) {
               this.errorState = RequestCoordinator.RequestState.PAUSED;
               this.error.pause();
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
      this.primary = var1;
      this.error = var2;
   }
}
