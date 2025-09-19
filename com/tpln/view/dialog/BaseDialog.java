package com.tpln.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Window;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.view.R;
import com.tpln.view.exts.DialogKt;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bB!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\fJ\b\u0010\u0012\u001a\u00020\tH&J\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014R\u001b\u0010\r\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"},
   d2 = {"Lcom/tpln/view/dialog/BaseDialog;", "T", "Landroidx/databinding/ViewDataBinding;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "pluginContext", "(Landroid/content/Context;Landroid/content/Context;)V", "style", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;ILandroid/content/Context;)V", "binding", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "binding$delegate", "Lkotlin/Lazy;", "getLayoutId", "initView", "", "(Landroidx/databinding/ViewDataBinding;)V", "initWidthHeight", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseDialog<T extends ViewDataBinding> extends Dialog {
   private final Lazy binding$delegate;

   public BaseDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Context var2 = (Context)(new WeakReference(var1)).get();
      if (var2 != null) {
         var1 = var2;
      }

      this(var1, R.style.MyDialog, (Context)null);
   }

   public BaseDialog(Context var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Context var3 = (Context)(new WeakReference(var1)).get();
      if (var3 != null) {
         var1 = var3;
      }

      this(var1, var2, (Context)null);
   }

   public BaseDialog(Context var1, int var2, Context var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Context var4 = (Context)(new WeakReference(var1)).get();
      if (var4 != null) {
         var1 = var4;
      }

      super(var1, var2);
      this.binding$delegate = DialogKt.bind(this, var3);
   }

   // $FF: synthetic method
   public BaseDialog(Context var1, int var2, Context var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   public BaseDialog(Context var1, Context var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Context var3 = (Context)(new WeakReference(var1)).get();
      if (var3 != null) {
         var1 = var3;
      }

      this(var1, R.style.MyDialog, var2);
   }

   // $FF: synthetic method
   public BaseDialog(Context var1, Context var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   public final T getBinding() {
      return (ViewDataBinding)this.binding$delegate.getValue();
   }

   public abstract int getLayoutId();

   public abstract void initView(T var1);

   public void initWidthHeight() {
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.initView(this.getBinding());
      this.initWidthHeight();
      if (Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)true)) {
         Window var2 = this.getWindow();
         if (var2 != null) {
            var2.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
         }
      }

   }
}
