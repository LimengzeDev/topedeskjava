package com.tpln.view;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.AppCompatEditText;
import java.util.regex.Pattern;

@Deprecated
public class NoShareEditText extends AppCompatEditText {
   Pattern emoji;

   public NoShareEditText(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public NoShareEditText(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.editTextStyle);
   }

   public NoShareEditText(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.emoji = Pattern.compile("[\ud83c\udc00-\ud83c\udfff]|[\ud83d\udc00-\ud83d\udfff]|[☀-⟿]", 66);
      if (VERSION.SDK_INT >= 23) {
         this.setCustomInsertionActionModeCallback(new ActionMode.Callback(this) {
            final NoShareEditText this$0;

            {
               this.this$0 = var1;
            }

            public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
               if (var2 != null && var2.getItemId() == 16908322) {
                  var1.finish();
                  return true;
               } else {
                  return false;
               }
            }

            public boolean onCreateActionMode(ActionMode var1, Menu var2) {
               return true;
            }

            public void onDestroyActionMode(ActionMode var1) {
            }

            public boolean onPrepareActionMode(ActionMode var1, Menu var2) {
               return false;
            }
         });
      }

      this.setCustomSelectionActionModeCallback(new ActionMode.Callback(this) {
         final NoShareEditText this$0;

         {
            this.this$0 = var1;
         }

         public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
            if (var2 != null && var2.getItemId() == 16908341) {
               var1.finish();
               return true;
            } else if (var2 != null && var2.getItemId() == 16908322) {
               var1.finish();
               return true;
            } else {
               return false;
            }
         }

         public boolean onCreateActionMode(ActionMode var1, Menu var2) {
            return true;
         }

         public void onDestroyActionMode(ActionMode var1) {
         }

         public boolean onPrepareActionMode(ActionMode var1, Menu var2) {
            return false;
         }
      });
      this.addTextChangedListener(new TextWatcher(this) {
         final NoShareEditText this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            if (this.this$0.emoji.matcher(var1).find()) {
               try {
                  String var6 = var1.toString().substring(0, var1.length() - 2);
                  this.this$0.setText(var6);
                  this.this$0.setSelection(var6.length());
               } catch (Exception var5) {
               }
            }

         }
      });
   }
}
