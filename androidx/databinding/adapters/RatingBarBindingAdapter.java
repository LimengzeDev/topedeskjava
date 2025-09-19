package androidx.databinding.adapters;

import android.widget.RatingBar;
import androidx.databinding.InverseBindingListener;

public class RatingBarBindingAdapter {
   public static void setListeners(RatingBar var0, RatingBar.OnRatingBarChangeListener var1, InverseBindingListener var2) {
      if (var2 == null) {
         var0.setOnRatingBarChangeListener(var1);
      } else {
         var0.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener(var1, var2) {
            final RatingBar.OnRatingBarChangeListener val$listener;
            final InverseBindingListener val$ratingChange;

            {
               this.val$listener = var1;
               this.val$ratingChange = var2;
            }

            public void onRatingChanged(RatingBar var1, float var2, boolean var3) {
               RatingBar.OnRatingBarChangeListener var4 = this.val$listener;
               if (var4 != null) {
                  var4.onRatingChanged(var1, var2, var3);
               }

               this.val$ratingChange.onChange();
            }
         });
      }

   }

   public static void setRating(RatingBar var0, float var1) {
      if (var0.getRating() != var1) {
         var0.setRating(var1);
      }

   }
}
