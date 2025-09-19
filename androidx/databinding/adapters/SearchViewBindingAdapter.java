package androidx.databinding.adapters;

import android.os.Build.VERSION;
import android.widget.SearchView;

public class SearchViewBindingAdapter {
   public static void setOnQueryTextListener(SearchView var0, OnQueryTextSubmit var1, OnQueryTextChange var2) {
      if (VERSION.SDK_INT >= 11) {
         if (var1 == null && var2 == null) {
            var0.setOnQueryTextListener((SearchView.OnQueryTextListener)null);
         } else {
            var0.setOnQueryTextListener(new SearchView.OnQueryTextListener(var1, var2) {
               final OnQueryTextChange val$change;
               final OnQueryTextSubmit val$submit;

               {
                  this.val$submit = var1;
                  this.val$change = var2;
               }

               public boolean onQueryTextChange(String var1) {
                  OnQueryTextChange var2 = this.val$change;
                  return var2 != null ? var2.onQueryTextChange(var1) : false;
               }

               public boolean onQueryTextSubmit(String var1) {
                  OnQueryTextSubmit var2 = this.val$submit;
                  return var2 != null ? var2.onQueryTextSubmit(var1) : false;
               }
            });
         }
      }

   }

   public static void setOnSuggestListener(SearchView var0, OnSuggestionSelect var1, OnSuggestionClick var2) {
      if (VERSION.SDK_INT >= 11) {
         if (var1 == null && var2 == null) {
            var0.setOnSuggestionListener((SearchView.OnSuggestionListener)null);
         } else {
            var0.setOnSuggestionListener(new SearchView.OnSuggestionListener(var1, var2) {
               final OnSuggestionClick val$change;
               final OnSuggestionSelect val$submit;

               {
                  this.val$submit = var1;
                  this.val$change = var2;
               }

               public boolean onSuggestionClick(int var1) {
                  OnSuggestionClick var2 = this.val$change;
                  return var2 != null ? var2.onSuggestionClick(var1) : false;
               }

               public boolean onSuggestionSelect(int var1) {
                  OnSuggestionSelect var2 = this.val$submit;
                  return var2 != null ? var2.onSuggestionSelect(var1) : false;
               }
            });
         }
      }

   }

   public interface OnQueryTextChange {
      boolean onQueryTextChange(String var1);
   }

   public interface OnQueryTextSubmit {
      boolean onQueryTextSubmit(String var1);
   }

   public interface OnSuggestionClick {
      boolean onSuggestionClick(int var1);
   }

   public interface OnSuggestionSelect {
      boolean onSuggestionSelect(int var1);
   }
}
