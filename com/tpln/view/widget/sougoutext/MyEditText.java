package com.tpln.view.widget.sougoutext;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.tpln.core.utils.DateUtil;

public class MyEditText extends AppCompatEditText {
   private long lastTime = 0L;

   public MyEditText(Context var1) {
      super(var1);
      this.init();
   }

   public MyEditText(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init();
   }

   public MyEditText(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   private void init() {
      this.setCustomSelectionActionModeCallback(new ActionMode.Callback(this) {
         final MyEditText this$0;

         {
            this.this$0 = var1;
         }

         public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
            return var2 != null && var2.getItemId() == 16908341;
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

   protected void onSelectionChanged(int var1, int var2) {
      super.onSelectionChanged(var1, var2);
      if (this.getText() != null) {
         this.setSelection(this.getText().length());
      }

   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (var1.getAction() == 0) {
         long var2 = DateUtil.getCurrentTime();
         if (var2 - this.lastTime < 500L) {
            this.lastTime = var2;
            return true;
         }

         this.lastTime = var2;
      }

      return super.onTouchEvent(var1);
   }
}
