package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;
import android.view.View;

class NoEndIconDelegate extends EndIconDelegate {
   NoEndIconDelegate(TextInputLayout var1) {
      super(var1);
   }

   void initialize() {
      this.textInputLayout.setEndIconOnClickListener((View.OnClickListener)null);
      this.textInputLayout.setEndIconDrawable((Drawable)null);
      this.textInputLayout.setEndIconContentDescription((CharSequence)null);
   }
}
