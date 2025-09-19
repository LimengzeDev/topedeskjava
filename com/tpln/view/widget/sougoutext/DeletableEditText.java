package com.tpln.view.widget.sougoutext;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import com.readapp.aidl.SoGouInputService;
import com.tpln.core.utils.L;
import com.tpln.view.R;

public class DeletableEditText extends AppCompatEditText {
   private OnSelectionChangeListener mOnSelectionChangeListener;

   public DeletableEditText(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public DeletableEditText(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.editTextStyle);
   }

   public DeletableEditText(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.setCustomSelectionActionModeCallback(new ActionMode.Callback(this) {
         final DeletableEditText this$0;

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
         final DeletableEditText this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }
      });
      SoGouInputService.setEmojiAndAlternativeCloudSwitch(true);
      SoGouInputService.setClipboardEnable(false);
      SoGouInputService.setQuickTranslationEnable(false);
   }

   public InputConnection onCreateInputConnection(EditorInfo var1) {
      return new DeleteInputConnection(this, super.onCreateInputConnection(var1), true);
   }

   protected void onSelectionChanged(int var1, int var2) {
      super.onSelectionChanged(var1, var2);
      OnSelectionChangeListener var3 = this.mOnSelectionChangeListener;
      if (var3 != null) {
         var3.onEditSelectionChange(this);
      }

   }

   public void setOnSelectionChangeListener(OnSelectionChangeListener var1) {
      this.mOnSelectionChangeListener = var1;
   }

   private class DeleteInputConnection extends InputConnectionWrapper {
      final DeletableEditText this$0;

      public DeleteInputConnection(DeletableEditText var1, InputConnection var2, boolean var3) {
         super(var2, var3);
         this.this$0 = var1;
      }

      public boolean deleteSurroundingText(int var1, int var2) {
         boolean var3 = true;
         if (var1 == 1 && var2 == 0) {
            if (!this.sendKeyEvent(new KeyEvent(0, 67)) || !this.sendKeyEvent(new KeyEvent(1, 67))) {
               var3 = false;
            }

            return var3;
         } else {
            return super.deleteSurroundingText(var1, var2);
         }
      }

      public boolean sendKeyEvent(KeyEvent var1) {
         return super.sendKeyEvent(var1);
      }
   }

   public interface OnSelectionChangeListener {
      void onEditSelectionChange(EditText var1);
   }
}
