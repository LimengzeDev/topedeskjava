package io.reactivex.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.OpenHashSet;
import java.util.ArrayList;
import java.util.Iterator;

public final class CompositeDisposable implements Disposable, DisposableContainer {
   volatile boolean disposed;
   OpenHashSet<Disposable> resources;

   public CompositeDisposable() {
   }

   public CompositeDisposable(Iterable<? extends Disposable> var1) {
      ObjectHelper.requireNonNull(var1, "disposables is null");
      this.resources = new OpenHashSet();
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         Disposable var3 = (Disposable)var2.next();
         ObjectHelper.requireNonNull(var3, "A Disposable item in the disposables sequence is null");
         this.resources.add(var3);
      }

   }

   public CompositeDisposable(Disposable... var1) {
      ObjectHelper.requireNonNull(var1, "disposables is null");
      this.resources = new OpenHashSet(var1.length + 1);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Disposable var4 = var1[var2];
         ObjectHelper.requireNonNull(var4, "A Disposable in the disposables array is null");
         this.resources.add(var4);
      }

   }

   public boolean add(Disposable var1) {
      Throwable var10000;
      boolean var10001;
      label306: {
         OpenHashSet var3;
         label309: {
            ObjectHelper.requireNonNull(var1, "disposable is null");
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

         OpenHashSet var2 = var3;
         if (var3 == null) {
            try {
               var2 = new OpenHashSet();
               this.resources = var2;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label306;
            }
         }

         label284:
         try {
            var2.add(var1);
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
         ObjectHelper.requireNonNull(var1, "disposables is null");
         boolean var4 = this.disposed;
         int var2 = 0;
         int var3;
         if (!var4) {
            label640: {
               synchronized(this){}

               OpenHashSet var6;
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

               OpenHashSet var5 = var6;
               if (var6 == null) {
                  try {
                     var5 = new OpenHashSet(var1.length + 1);
                     this.resources = var5;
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
                     ObjectHelper.requireNonNull(var64, "A Disposable in the disposables array is null");
                     var5.add(var64);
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

            OpenHashSet var14;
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
      ObjectHelper.requireNonNull(var1, "disposables is null");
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

            OpenHashSet var2;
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

            OpenHashSet var14;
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

   void dispose(OpenHashSet<Disposable> var1) {
      if (var1 != null) {
         ArrayList var4 = null;
         Object[] var5 = var1.keys();
         int var3 = var5.length;
         int var2 = 0;

         ArrayList var9;
         for(var9 = var4; var2 < var3; var9 = var4) {
            Object var6 = var5[var2];
            var4 = var9;
            if (var6 instanceof Disposable) {
               label86: {
                  try {
                     ((Disposable)var6).dispose();
                  } catch (Throwable var8) {
                     Exceptions.throwIfFatal(var8);
                     var4 = var9;
                     if (var9 == null) {
                        var4 = new ArrayList();
                     }

                     var4.add(var8);
                     break label86;
                  }

                  var4 = var9;
               }
            }

            ++var2;
         }

         if (var9 != null) {
            if (var9.size() == 1) {
               throw ExceptionHelper.wrapOrThrow((Throwable)var9.get(0));
            } else {
               throw new CompositeException(var9);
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

   public int size() {
      boolean var2 = this.disposed;
      int var1 = 0;
      if (var2) {
         return 0;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label290: {
            try {
               if (this.disposed) {
                  return 0;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label290;
            }

            OpenHashSet var3;
            try {
               var3 = this.resources;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label290;
            }

            if (var3 != null) {
               try {
                  var1 = var3.size();
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label290;
               }
            }

            label271:
            try {
               return var1;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label271;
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
   }
}
