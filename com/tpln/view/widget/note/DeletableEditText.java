package com.tpln.view.widget.note;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.tpln.view.widget.EditTextWithSouGouInput;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0013B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0014¨\u0006\u0014"},
   d2 = {"Lcom/tpln/view/widget/note/DeletableEditText;", "Lcom/tpln/view/widget/EditTextWithSouGouInput;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "onCreateInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "onSelectionChanged", "", "selStart", "selEnd", "DeleteInputConnection", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DeletableEditText extends EditTextWithSouGouInput {
   public Map<Integer, View> _$_findViewCache;

   public DeletableEditText(Context var1) {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
      this.disableSystemMenuWithRichEditText();
   }

   public DeletableEditText(Context var1, AttributeSet var2) {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, 0, 4, (DefaultConstructorMarker)null);
      this.disableSystemMenuWithRichEditText();
   }

   public DeletableEditText(Context var1, AttributeSet var2, int var3) {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.disableSystemMenuWithRichEditText();
   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public InputConnection onCreateInputConnection(EditorInfo var1) {
      Intrinsics.checkNotNullParameter(var1, "outAttrs");
      return (InputConnection)(new DeleteInputConnection(super.onCreateInputConnection(var1), true));
   }

   protected void onSelectionChanged(int var1, int var2) {
      super.onSelectionChanged(var1, var2);
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"},
      d2 = {"Lcom/tpln/view/widget/note/DeletableEditText$DeleteInputConnection;", "Landroid/view/inputmethod/InputConnectionWrapper;", "target", "Landroid/view/inputmethod/InputConnection;", "mutable", "", "(Landroid/view/inputmethod/InputConnection;Z)V", "deleteSurroundingText", "beforeLength", "", "afterLength", "sendKeyEvent", "event", "Landroid/view/KeyEvent;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class DeleteInputConnection extends InputConnectionWrapper {
      public DeleteInputConnection(InputConnection var1, boolean var2) {
         super(var1, var2);
      }

      public boolean deleteSurroundingText(int var1, int var2) {
         boolean var4 = false;
         boolean var3;
         if (var1 == 1 && var2 == 0) {
            var3 = var4;
            if (this.sendKeyEvent(new KeyEvent(0, 67))) {
               var3 = var4;
               if (this.sendKeyEvent(new KeyEvent(1, 67))) {
                  var3 = true;
               }
            }
         } else {
            var3 = super.deleteSurroundingText(var1, var2);
         }

         return var3;
      }

      public boolean sendKeyEvent(KeyEvent var1) {
         Intrinsics.checkNotNullParameter(var1, "event");
         return super.sendKeyEvent(var1);
      }
   }
}
