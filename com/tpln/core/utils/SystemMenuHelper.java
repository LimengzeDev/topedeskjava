package com.tpln.core.utils;

import android.os.Build.VERSION;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import androidx.core.view.MenuKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/core/utils/SystemMenuHelper;", "", "()V", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SystemMenuHelper {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int ID_COPY = 16908321;
   public static final int ID_CUT = 16908320;
   public static final int ID_PASTE = 16908322;
   public static final int ID_SHARE = 16908341;

   @Metadata(
      d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u00020\u000f\"\u00020\u0004J\u0010\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lcom/tpln/core/utils/SystemMenuHelper$Companion;", "", "()V", "ID_COPY", "", "ID_CUT", "ID_PASTE", "ID_SHARE", "disableSystemMenu", "", "editText", "Landroid/widget/EditText;", "displayAllSystemMenu", "", "ids", "", "disableSystemMenuCopy", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final void disableSystemMenu(EditText var1, boolean var2, int... var3) {
         Intrinsics.checkNotNullParameter(var3, "ids");
         if (var1 != null) {
            if (VERSION.SDK_INT >= 23) {
               var1.setCustomInsertionActionModeCallback((ActionMode.Callback)(new ActionMode.Callback(var2, var3) {
                  final boolean $displayAllSystemMenu;
                  final int[] $ids;

                  {
                     this.$displayAllSystemMenu = var1;
                     this.$ids = var2;
                  }

                  public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
                     Intrinsics.checkNotNullParameter(var1, "mode");
                     Intrinsics.checkNotNullParameter(var2, "item");
                     int[] var6 = this.$ids;
                     if (var6 != null) {
                        int var5 = var6.length;

                        for(int var3 = 0; var3 < var5; ++var3) {
                           if (var6[var3] == 16908322) {
                              boolean var4;
                              if (var2.getItemId() == 16908322) {
                                 var4 = true;
                              } else {
                                 var4 = false;
                              }

                              if (var4) {
                                 var1.finish();
                                 return true;
                              }
                           }
                        }
                     }

                     return false;
                  }

                  public boolean onCreateActionMode(ActionMode var1, Menu var2) {
                     Intrinsics.checkNotNullParameter(var1, "mode");
                     Intrinsics.checkNotNullParameter(var2, "menu");
                     return this.$displayAllSystemMenu ^ true;
                  }

                  public void onDestroyActionMode(ActionMode var1) {
                     Intrinsics.checkNotNullParameter(var1, "mode");
                     L.d("onDestroyActionMode");
                  }

                  public boolean onPrepareActionMode(ActionMode var1, Menu var2) {
                     Intrinsics.checkNotNullParameter(var1, "mode");
                     Intrinsics.checkNotNullParameter(var2, "menu");
                     int[] var9 = this.$ids;
                     Iterator var8 = MenuKt.iterator(var2);

                     while(true) {
                        boolean var7 = var8.hasNext();
                        int var3 = 0;
                        if (!var7) {
                           return false;
                        }

                        int var5 = ((MenuItem)var8.next()).getItemId();

                        for(int var4 = var9.length; var3 < var4; ++var3) {
                           int var6 = var9[var3];
                           if (var6 == var5) {
                              var2.removeItem(var6);
                           }
                        }
                     }
                  }
               }));
            }

            var1.setCustomSelectionActionModeCallback((ActionMode.Callback)(new ActionMode.Callback(var2, var3) {
               final boolean $displayAllSystemMenu;
               final int[] $ids;

               {
                  this.$displayAllSystemMenu = var1;
                  this.$ids = var2;
               }

               public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
                  Intrinsics.checkNotNullParameter(var1, "mode");
                  Intrinsics.checkNotNullParameter(var2, "item");
                  int[] var6 = this.$ids;
                  if (var6 != null) {
                     int var5 = var6.length;

                     for(int var3 = 0; var3 < var5; ++var3) {
                        if (var6[var3] == 16908322) {
                           boolean var4;
                           if (var2.getItemId() == 16908322) {
                              var4 = true;
                           } else {
                              var4 = false;
                           }

                           if (var4) {
                              var1.finish();
                              return true;
                           }
                        }
                     }
                  }

                  return false;
               }

               public boolean onCreateActionMode(ActionMode var1, Menu var2) {
                  Intrinsics.checkNotNullParameter(var1, "mode");
                  Intrinsics.checkNotNullParameter(var2, "menu");
                  return this.$displayAllSystemMenu ^ true;
               }

               public void onDestroyActionMode(ActionMode var1) {
                  Intrinsics.checkNotNullParameter(var1, "mode");
                  L.d("onDestroyActionMode");
               }

               public boolean onPrepareActionMode(ActionMode var1, Menu var2) {
                  Intrinsics.checkNotNullParameter(var1, "mode");
                  Intrinsics.checkNotNullParameter(var2, "menu");
                  int[] var9 = this.$ids;
                  Iterator var8 = MenuKt.iterator(var2);

                  while(true) {
                     boolean var7 = var8.hasNext();
                     int var3 = 0;
                     if (!var7) {
                        return false;
                     }

                     int var4 = ((MenuItem)var8.next()).getItemId();

                     for(int var5 = var9.length; var3 < var5; ++var3) {
                        int var6 = var9[var3];
                        if (var6 == var4) {
                           var2.removeItem(var6);
                        }
                     }
                  }
               }
            }));
         }

      }

      public final void disableSystemMenuCopy(EditText var1) {
         this.disableSystemMenu(var1, false, 16908322);
      }
   }
}
