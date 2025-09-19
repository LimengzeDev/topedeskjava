package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public final class ListCompositeDisposable implements Disposable, DisposableContainer {
   volatile boolean disposed;
   List<Disposable> resources;

   public ListCompositeDisposable() {
   }

   public ListCompositeDisposable(Iterable<? extends Disposable> var1) {
      ObjectHelper.requireNonNull(var1, "resources is null");
      this.resources = new LinkedList();
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         Disposable var2 = (Disposable)var3.next();
         ObjectHelper.requireNonNull(var2, "Disposable item is null");
         this.resources.add(var2);
      }

   }

   public ListCompositeDisposable(Disposable... var1) {
      ObjectHelper.requireNonNull(var1, "resources is null");
      this.resources = new LinkedList();
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Disposable var4 = var1[var2];
         ObjectHelper.requireNonNull(var4, "Disposable item is null");
         this.resources.add(var4);
      }

   }

   public boolean add(Disposable var1) {
      Throwable var10000;
      boolean var10001;
      label306: {
         List var3;
         label309: {
            ObjectHelper.requireNonNull(var1, "d is null");
            if (!this.disposed) {
               synchronized(this){}

               try {
                  if (!this.disposed) {
                     var3 = this.resources;
                     break label309;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label306;
               }

               try {
                  ;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label306;
               }
            }

            var1.dispose();
            return false;
         }

         Object var2 = var3;
         if (var3 == null) {
            try {
               var2 = new LinkedList();
               this.resources = (List)var2;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label306;
            }
         }

         label284:
         try {
            ((List)var2).add(var1);
            return true;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            break label284;
         }
      }

      while(true) {
         Throwable var34 = var10000;

         try {
            throw var34;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean addAll(Disposable... var1) {
      Throwable var10000;
      boolean var10001;
      label641: {
         ObjectHelper.requireNonNull(var1, "ds is null");
         boolean var4 = this.disposed;
         int var2 = 0;
         int var3;
         if (!var4) {
            label640: {
               synchronized(this){}

               List var6;
               label630: {
                  try {
                     if (!this.disposed) {
                        var6 = this.resources;
                        break label630;
                     }
                  } catch (Throwable var62) {
                     var10000 = var62;
                     var10001 = false;
                     break label641;
                  }

                  try {
                     break label640;
                  } catch (Throwable var61) {
                     var10000 = var61;
                     var10001 = false;
                     break label641;
                  }
               }

               Object var5 = var6;
               if (var6 == null) {
                  try {
                     var5 = new LinkedList();
                     this.resources = (List)var5;
                  } catch (Throwable var60) {
                     var10000 = var60;
                     var10001 = false;
                     break label641;
                  }
               }

               try {
                  var3 = var1.length;
               } catch (Throwable var59) {
                  var10000 = var59;
                  var10001 = false;
                  break label641;
               }

               for(; var2 < var3; ++var2) {
                  Disposable var64 = var1[var2];

                  try {
                     ObjectHelper.requireNonNull(var64, "d is null");
                     ((List)var5).add(var64);
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break label641;
                  }
               }

               try {
                  return true;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label641;
               }
            }
         }

         var3 = var1.length;

         for(var2 = 0; var2 < var3; ++var2) {
            var1[var2].dispose();
         }

         return false;
      }

      while(true) {
         Throwable var63 = var10000;

         try {
            throw var63;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            continue;
         }
      }
   }

   public void clear() {
      if (!this.disposed) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label153: {
            try {
               if (this.disposed) {
                  return;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label153;
            }

            List var14;
            try {
               var14 = this.resources;
               this.resources = null;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label153;
            }

            this.dispose(var14);
            return;
         }

         while(true) {
            Throwable var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public boolean delete(Disposable var1) {
      ObjectHelper.requireNonNull(var1, "Disposable item is null");
      if (this.disposed) {
         return false;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label402: {
            try {
               if (this.disposed) {
                  return false;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label402;
            }

            List var2;
            try {
               var2 = this.resources;
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label402;
            }

            label386: {
               if (var2 != null) {
                  try {
                     if (var2.remove(var1)) {
                        break label386;
                     }
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label402;
                  }
               }

               try {
                  return false;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label402;
               }
            }

            label377:
            try {
               return true;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               break label377;
            }
         }

         while(true) {
            Throwable var45 = var10000;

            try {
               throw var45;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void dispose() {
      if (!this.disposed) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label153: {
            try {
               if (this.disposed) {
                  return;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label153;
            }

            List var14;
            try {
               this.disposed = true;
               var14 = this.resources;
               this.resources = null;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label153;
            }

            this.dispose(var14);
            return;
         }

         while(true) {
            Throwable var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   void dispose(List<Disposable> var1) {
      if (var1 != null) {
         Disposable var2 = null;
         Iterator var3 = var1.iterator();
         ArrayList var7 = var2;

         while(var3.hasNext()) {
            var2 = (Disposable)var3.next();

            try {
               var2.dispose();
            } catch (Throwable var6) {
               Exceptions.throwIfFatal(var6);
               ArrayList var8 = var7;
               if (var7 == null) {
                  var8 = new ArrayList();
               }

               var8.add(var6);
               var7 = var8;
               continue;
            }
         }

         if (var7 != null) {
            if (var7.size() == 1) {
               throw ExceptionHelper.wrapOrThrow((Throwable)var7.get(0));
            } else {
               throw new CompositeException(var7);
            }
         }
      }
   }

   public boolean isDisposed() {
      return this.disposed;
   }

   public boolean remove(Disposable var1) {
      if (this.delete(var1)) {
         var1.dispose();
         return true;
      } else {
         return false;
      }
   }
}
