package com.tpln.view.widget.sougoutext;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.AppCompatEditText;
import com.readapp.aidl.SoGouInputService;
import com.tpln.view.R;
import java.util.regex.Pattern;

public class UserNameEditText extends AppCompatEditText {
   public UserNameEditText(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public UserNameEditText(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.editTextStyle);
   }

   public UserNameEditText(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.setCustomSelectionActionModeCallback(new ActionMode.Callback(this) {
         final UserNameEditText this$0;

         {
            this.this$0 = var1;
         }

         public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
            if (var2 != null && var2.getItemId() == 16908341) {
               var1.finish();
               return true;
            } else {
               return false;
            }
         }

         public boolean onCreateActionMode(ActionMode var1, Menu var2) {
            return false;
         }

         public void onDestroyActionMode(ActionMode var1) {
         }

         public boolean onPrepareActionMode(ActionMode var1, Menu var2) {
            var2.removeItem(16908341);
            return false;
         }
      });
      this.addTextChangedListener(new TextWatcher(this) {
         final UserNameEditText this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            String var6 = var1.toString();
            String var5 = Pattern.compile("[^a-zA-Z0-9]").matcher(var6).replaceAll("").trim();
            if (!var6.equals(var5)) {
               this.this$0.setText(var5);
               this.this$0.setSelection(var5.length());
            }

         }
      });
      SoGouInputService.setEmojiAndAlternativeCloudSwitch(false);
   }
}
