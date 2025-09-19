package com.tpln.view.widget.sougoutext;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.AppCompatEditText;
import com.readapp.aidl.SoGouInputService;
import com.tpln.core.utils.L;
import com.tpln.view.R;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
      SoGouInputService.setSymbolJapaneseSwitch(false);
      if (VERSION.SDK_INT >= 23) {
         this.setCustomInsertionActionModeCallback(new ActionMode.Callback(this) {
            final NoShareEditText this$0;

            {
               this.this$0 = var1;
            }

            public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
               if (var2 != null && var2.getItemId() == 16908322 && this.this$0.getText() != null && !TextUtils.isEmpty(this.this$0.getText().toString()) && this.this$0.getFilters() != null && this.this$0.getFilters().length != 0) {
                  InputFilter[] var6 = this.this$0.getFilters();
                  int var4 = var6.length;
                  int var3 = 0;

                  while(true) {
                     if (var3 >= var4) {
                        var3 = -1;
                        break;
                     }

                     InputFilter var5 = var6[var3];
                     if (var5 instanceof InputFilter.LengthFilter && VERSION.SDK_INT >= 21) {
                        var3 = ((InputFilter.LengthFilter)var5).getMax();
                        break;
                     }

                     ++var3;
                  }

                  if (var3 == -1) {
                     return false;
                  }

                  if (this.this$0.getText().toString().length() >= var3) {
                     L.el(this.getClass().getSimpleName(), "click share");
                     var1.finish();
                     return true;
                  }
               }

               return false;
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
               L.el(this.getClass().getSimpleName(), "click share");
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
            var2.removeItem(16908341);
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
            Matcher var6 = this.this$0.emoji.matcher(var1);
            if (var6.find()) {
               try {
                  String var7 = var6.replaceAll("").trim();
                  this.this$0.setText(var7);
                  this.this$0.setSelection(var7.length());
               } catch (Exception var5) {
               }
            }

         }
      });
   }
}
