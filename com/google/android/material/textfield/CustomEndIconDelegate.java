package com.google.android.material.textfield;

import android.view.View;

class CustomEndIconDelegate extends EndIconDelegate {
   CustomEndIconDelegate(TextInputLayout var1) {
      super(var1);
   }

   void initialize() {
      this.textInputLayout.setEndIconOnClickListener((View.OnClickListener)null);
      this.textInputLayout.setEndIconOnLongClickListener((View.OnLongClickListener)null);
   }
}
