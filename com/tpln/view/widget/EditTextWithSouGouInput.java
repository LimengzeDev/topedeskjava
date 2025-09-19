package com.tpln.view.widget;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.TypedArray;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.Lifecycle.Event;
import com.sogou.toplearning.ISwitchForTopLearning;
import com.sogou.toplearning.ISwitchForTopLearning.Stub;
import com.tpln.core.utils.L;
import com.tpln.core.utils.SystemMenuHelper;
import com.tpln.view.R;
import com.tpln.view.utils.SoftKeyBoardListener;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0003OPQB'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u000204H\u0002J\b\u0010:\u001a\u000204H\u0002J\b\u0010;\u001a\u000204H\u0002J\u0006\u0010<\u001a\u000204J\b\u0010=\u001a\u000204H\u0002J\u0012\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020\u0003H\u0002J\b\u0010A\u001a\u000204H\u0002J\b\u0010B\u001a\u000204H\u0002J\b\u0010C\u001a\u00020\u001dH\u0002J\u0010\u0010D\u001a\u0002042\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010E\u001a\u000204H\u0002J\b\u0010F\u001a\u000204H\u0014J\b\u0010G\u001a\u000204H\u0002J\u0010\u0010H\u001a\u0002042\u0006\u0010I\u001a\u00020!H\u0016J\u000e\u0010J\u001a\u0002042\u0006\u0010K\u001a\u00020&J\u001a\u0010L\u001a\u00020\u00002\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u0002040NR\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010+\u001a\u00060,R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b/\u00100¨\u0006R"},
   d2 = {"Lcom/tpln/view/widget/EditTextWithSouGouInput;", "Landroidx/appcompat/widget/AppCompatEditText;", "xContext", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "CONTENT_TYPE_0", "CONTENT_TYPE_1", "CONTENT_TYPE_100", "CONTENT_TYPE_2", "CONTENT_TYPE_3", "INPUT_BIG_NINE_ID", "INPUT_BIHUA_ID", "INPUT_ENGLISH_26", "INPUT_HW_ID", "INPUT_PINYIN_26_ID", "INPUT_PINYIN_9_ID", "INPUT_WUBI_ID", "INPUT_ZHUYIN", "MENU_ALL", "MENU_COPY", "MENU_PASTE", "MENU_PASTE_AND_SHARE", "MENU_SHARE", "NONE", "closeTrim", "", "contentType", "deleteMenu", "focusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "isBind", "isKeyBoardShow", "isOnFocus", "listener", "Lcom/tpln/view/widget/EditTextWithSouGouInput$OnTextChangeListener;", "mContext", "Ljava/lang/ref/SoftReference;", "mISwitchForTopLearning", "Lcom/sogou/toplearning/ISwitchForTopLearning;", "mServiceConnectionImpl", "Lcom/tpln/view/widget/EditTextWithSouGouInput$ServiceConnectionImpl;", "souGouOemConfig", "Lcom/tpln/view/widget/SouGouOemConfig;", "getSouGouOemConfig", "()Lcom/tpln/view/widget/SouGouOemConfig;", "souGouOemConfig$delegate", "Lkotlin/Lazy;", "checkContent", "", "s", "", "regEx", "", "disableAllSystemMenu", "disableSystemMenuWithCopy", "disableSystemMenuWithPaste", "disableSystemMenuWithRichEditText", "disableSystemMenuWithShare", "getActivityByContext", "Landroidx/appcompat/app/AppCompatActivity;", "cxt", "initListener", "initSoGouAidl", "isAlive", "loadAttrs", "notifySouGouOemConfigChanged", "onDetachedFromWindow", "restoreDefaultSettings", "setOnFocusChangeListener", "l", "setOnTextChangedListener", "mOnTextChangeListener", "setSouGouOemConfig", "block", "Lkotlin/Function1;", "OnTextChangeListener", "OnTextChangeListenerImpl", "ServiceConnectionImpl", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class EditTextWithSouGouInput extends AppCompatEditText {
   private final int CONTENT_TYPE_0;
   private final int CONTENT_TYPE_1;
   private final int CONTENT_TYPE_100;
   private final int CONTENT_TYPE_2;
   private final int CONTENT_TYPE_3;
   private final int INPUT_BIG_NINE_ID;
   private final int INPUT_BIHUA_ID;
   private final int INPUT_ENGLISH_26;
   private final int INPUT_HW_ID;
   private final int INPUT_PINYIN_26_ID;
   private final int INPUT_PINYIN_9_ID;
   private final int INPUT_WUBI_ID;
   private final int INPUT_ZHUYIN;
   private final int MENU_ALL;
   private final int MENU_COPY;
   private final int MENU_PASTE;
   private final int MENU_PASTE_AND_SHARE;
   private final int MENU_SHARE;
   private final int NONE;
   public Map<Integer, View> _$_findViewCache;
   private boolean closeTrim;
   private int contentType;
   private int deleteMenu;
   private View.OnFocusChangeListener focusChangeListener;
   private boolean isBind;
   private boolean isKeyBoardShow;
   private boolean isOnFocus;
   private OnTextChangeListener listener;
   private final SoftReference<Context> mContext;
   private ISwitchForTopLearning mISwitchForTopLearning;
   private ServiceConnectionImpl mServiceConnectionImpl;
   private final Lazy souGouOemConfig$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$X32dY1qX92Akc53DN5GvrczBVm4(EditTextWithSouGouInput var0, View var1, boolean var2) {
      initListener$lambda-2(var0, var1, var2);
   }

   public EditTextWithSouGouInput(Context var1) {
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public EditTextWithSouGouInput(Context var1, AttributeSet var2) {
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public EditTextWithSouGouInput(Context var1, AttributeSet var2, int var3) {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      Intrinsics.checkNotNull(var1);
      super(var1, var2, var3);
      this.mContext = new SoftReference(var1);
      this.MENU_PASTE = 1;
      this.MENU_SHARE = 2;
      this.MENU_PASTE_AND_SHARE = 3;
      this.MENU_ALL = 99;
      this.NONE = 100;
      this.deleteMenu = 100;
      this.CONTENT_TYPE_1 = 1;
      this.CONTENT_TYPE_2 = 2;
      this.CONTENT_TYPE_3 = 3;
      this.CONTENT_TYPE_100 = 100;
      this.contentType = 100;
      this.INPUT_PINYIN_9_ID = 1;
      this.INPUT_PINYIN_26_ID = 2;
      this.INPUT_HW_ID = 3;
      this.INPUT_BIHUA_ID = 4;
      this.INPUT_WUBI_ID = 5;
      this.INPUT_BIG_NINE_ID = 7;
      this.INPUT_ENGLISH_26 = 9;
      this.INPUT_ZHUYIN = 102;
      this.souGouOemConfig$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      if (var2 != null) {
         this.loadAttrs(var2);
      }

      this.initSoGouAidl();
      this.initListener();
   }

   // $FF: synthetic method
   public EditTextWithSouGouInput(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = R.attr.editTextStyle;
      }

      this(var1, var2, var3);
   }

   private final void checkContent(CharSequence var1, String var2) {
      String var4 = var1.toString();
      Matcher var5 = Pattern.compile(var2).matcher((CharSequence)var4);
      Intrinsics.checkNotNullExpressionValue(var5, "p.matcher(editable)");
      String var6;
      if (this.closeTrim) {
         var6 = var5.replaceAll("");
         Intrinsics.checkNotNullExpressionValue(var6, "{ //  删掉不是字母或数字的字符\n     ….replaceAll(\"\")\n        }");
      } else {
         var6 = var5.replaceAll("");
         Intrinsics.checkNotNullExpressionValue(var6, "m.replaceAll(\"\")");
         var6 = StringsKt.trim((CharSequence)var6).toString();
      }

      if (!Intrinsics.areEqual((Object)var4, (Object)var6)) {
         this.setText((CharSequence)var6);
         Editable var7 = this.getText();
         int var3;
         if (var7 != null) {
            var3 = var7.length();
         } else {
            var3 = 0;
         }

         this.setSelection(var3);
      }

   }

   private final void disableAllSystemMenu() {
      SystemMenuHelper.Companion.disableSystemMenu((EditText)this, true, new int[0]);
   }

   private final void disableSystemMenuWithCopy() {
      SystemMenuHelper.Companion.disableSystemMenu((EditText)this, false, new int[]{16908320, 16908321, 16908341});
   }

   private final void disableSystemMenuWithPaste() {
      SystemMenuHelper.Companion.disableSystemMenu((EditText)this, false, new int[]{16908322, 16908341});
   }

   private final void disableSystemMenuWithShare() {
      SystemMenuHelper.Companion.disableSystemMenu((EditText)this, false, new int[]{16908341});
   }

   private final AppCompatActivity getActivityByContext(Context var1) {
      while(var1 instanceof ContextWrapper) {
         if (var1 instanceof AppCompatActivity) {
            return (AppCompatActivity)var1;
         }

         var1 = ((ContextWrapper)var1).getBaseContext();
         Intrinsics.checkNotNullExpressionValue(var1, "context.baseContext");
      }

      return null;
   }

   private final SouGouOemConfig getSouGouOemConfig() {
      return (SouGouOemConfig)this.souGouOemConfig$delegate.getValue();
   }

   private final void initListener() {
      int var1 = this.deleteMenu;
      if (var1 == this.MENU_COPY) {
         this.disableSystemMenuWithCopy();
      } else if (var1 == this.MENU_PASTE) {
         this.disableSystemMenuWithPaste();
      } else if (var1 == this.MENU_SHARE) {
         this.disableSystemMenuWithShare();
      } else if (var1 == this.MENU_ALL) {
         this.disableAllSystemMenu();
      } else if (var1 == this.MENU_PASTE_AND_SHARE) {
         this.disableSystemMenuWithRichEditText();
      }

      this.disableSystemMenuWithShare();
      this.addTextChangedListener((TextWatcher)(new TextWatcher(this) {
         final EditTextWithSouGouInput this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "editable");
            OnTextChangeListener var2 = this.this$0.listener;
            if (var2 != null) {
               var2.afterTextChanged(var1);
            }

         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
            OnTextChangeListener var5 = this.this$0.listener;
            if (var5 != null) {
               var5.beforeTextChanged(var1, var2, var3, var4);
            }

         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
            int var5 = this.this$0.contentType;
            if (var5 == this.this$0.CONTENT_TYPE_0) {
               this.this$0.checkContent(var1, "[^a-zA-Z0-9]");
            } else if (var5 == this.this$0.CONTENT_TYPE_1) {
               this.this$0.checkContent(var1, "[^a-zA-Z0-9\\u4E00-\\u9FA5]+");
            } else if (var5 == this.this$0.CONTENT_TYPE_2) {
               this.this$0.checkContent(var1, "[\ud83c\udc00-\ud83c\udfff]|[\ud83d\udc00-\ud83d\udfff]|[☀-⟿]+");
            } else if (var5 == this.this$0.CONTENT_TYPE_3) {
               this.this$0.checkContent(var1, "[\\u4E00-\\u9FA5]|[\ud83c\udc00-\ud83c\udfff]|[\ud83d\udc00-\ud83d\udfff]|[☀-⟿]+");
            }

            OnTextChangeListener var6 = this.this$0.listener;
            if (var6 != null) {
               var6.onTextChanged(var1, var2, var3, var4);
            }

         }
      }));
      super.setOnFocusChangeListener(new EditTextWithSouGouInput$$ExternalSyntheticLambda0(this));
      Context var2 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var2, "context");
      AppCompatActivity var3 = this.getActivityByContext(var2);
      if (var3 != null) {
         var3.getLifecycle().addObserver((LifecycleObserver)(new LifecycleObserver(this) {
            final EditTextWithSouGouInput this$0;

            {
               this.this$0 = var1;
            }

            @OnLifecycleEvent(Event.ON_PAUSE)
            private final void onPause() {
               this.this$0.restoreDefaultSettings();
            }
         }));
         SoftKeyBoardListener.setListener((Activity)var3, (SoftKeyBoardListener.OnSoftKeyBoardChangeListener)(new SoftKeyBoardListener.OnSoftKeyBoardChangeListener(this) {
            final EditTextWithSouGouInput this$0;

            {
               this.this$0 = var1;
            }

            public void keyBoardHide(int var1) {
               this.this$0.isKeyBoardShow = false;
               this.this$0.restoreDefaultSettings();
            }

            public void keyBoardShow(int var1) {
               this.this$0.isKeyBoardShow = true;
               this.this$0.notifySouGouOemConfigChanged();
            }
         }));
      }

   }

   private static final void initListener$lambda_2/* $FF was: initListener$lambda-2*/(EditTextWithSouGouInput var0, View var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      View.OnFocusChangeListener var3 = var0.focusChangeListener;
      if (var3 != null) {
         var3.onFocusChange(var1, var2);
      }

      var0.isOnFocus = var2;
      if (var2) {
         var0.notifySouGouOemConfigChanged();
      } else {
         var0.restoreDefaultSettings();
      }

   }

   private final void initSoGouAidl() {
      Context var1 = (Context)this.mContext.get();
      if (var1 != null) {
         Intent var2 = new Intent("com.sogou.toplearning.service");
         var2.setPackage("com.sohu.inputmethod.sogouoem");
         ServiceConnectionImpl var3 = new ServiceConnectionImpl(this);
         this.mServiceConnectionImpl = var3;
         this.isBind = var1.bindService(var2, (ServiceConnection)var3, 1);
      }

   }

   private final boolean isAlive() {
      ISwitchForTopLearning var3 = this.mISwitchForTopLearning;
      boolean var2 = true;
      if (var3 != null) {
         boolean var1;
         label20: {
            if (var3 != null) {
               IBinder var4 = var3.asBinder();
               if (var4 != null && var4.isBinderAlive()) {
                  var1 = true;
                  break label20;
               }
            }

            var1 = false;
         }

         if (var1) {
            return var2;
         }
      }

      var2 = false;
      return var2;
   }

   private final void loadAttrs(AttributeSet var1) {
      TypedArray var2 = this.getContext().getTheme().obtainStyledAttributes(var1, R.styleable.EditTextWithSouGou, 0, 0);
      Intrinsics.checkNotNullExpressionValue(var2, "context.theme.obtainStyl…EditTextWithSouGou, 0, 0)");
      this.contentType = var2.getInt(R.styleable.EditTextWithSouGou_contentType, this.CONTENT_TYPE_100);
      this.deleteMenu = var2.getInt(R.styleable.EditTextWithSouGou_deleteMenu, this.NONE);
      this.closeTrim = var2.getBoolean(R.styleable.EditTextWithSouGou_closeTrim, false);
      var2.recycle();
   }

   private final void notifySouGouOemConfigChanged() {
      if (this.isOnFocus && this.isKeyBoardShow && this.isBind && this.isAlive()) {
         Exception var10000;
         label33: {
            ISwitchForTopLearning var1;
            boolean var10001;
            try {
               var1 = this.mISwitchForTopLearning;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label33;
            }

            if (var1 == null) {
               return;
            }

            try {
               var1.setSymbolJapaneseSwitch(this.getSouGouOemConfig().getSymbolJapaneseSwitch());
               var1.setEmojiShowInCandidateSwitch(this.getSouGouOemConfig().getEmojiShowInCandidateSwitch());
               var1.setShowAlternativeCloudSwitch(this.getSouGouOemConfig().getShowAlternativeCloudSwitch());
               var1.setCombineWordEnable(this.getSouGouOemConfig().getCombineWordEnable());
               var1.setAssociationEnable(this.getSouGouOemConfig().getAssociationEnable());
               var1.setErrorCorrectionEnable(this.getSouGouOemConfig().getErrorCorrectionEnable());
               var1.setCloudInputEnable(this.getSouGouOemConfig().getCloudInputEnable());
               var1.setSymbolKeyboardEnable(this.getSouGouOemConfig().getSymbolKeyboardEnable());
               var1.setCnEnKeyboardSwitchEnable(this.getSouGouOemConfig().getCnEnKeyboardSwitchEnable());
               var1.setKeyboardSwitchEnable(this.getSouGouOemConfig().getKeyboardSwitchEnable());
               var1.setClipboardEnable(this.getSouGouOemConfig().getClipboardEnable());
               var1.setQuickTranslationEnable(this.getSouGouOemConfig().getQuickTranslationEnable());
               var1.setTraditionalInputEnable(this.getSouGouOemConfig().getTraditionalInputEnable());
               var1.setMoreLanguageEnable(this.getSouGouOemConfig().getMoreLanguageEnable());
               var1.setKeyboardWritingEnable(this.getSouGouOemConfig().getKeyboardWritingEnable());
               var1.setVoiceLanguageSwitchEnable(this.getSouGouOemConfig().getVoiceLanguageSwitchEnable());
               var1.setKeyboardCalculatorEnable(this.getSouGouOemConfig().getKeyboardCalculatorEnable());
               var1.setVoiceInputEnable(this.getSouGouOemConfig().getVoiceInputEnable());
               var1.setNumberKeyboardEnable(this.getSouGouOemConfig().getNumberKeyboardEnable());
               var1.setToolBoxEnable(this.getSouGouOemConfig().getToolBoxEnable());
               var1.setSpecificKeyboardEnableByType(this.getSouGouOemConfig().getInputPinyin9(), this.INPUT_PINYIN_9_ID);
               var1.setSpecificKeyboardEnableByType(this.getSouGouOemConfig().getInputPinyin26(), this.INPUT_PINYIN_26_ID);
               var1.setSpecificKeyboardEnableByType(this.getSouGouOemConfig().getInputHw(), this.INPUT_HW_ID);
               var1.setSpecificKeyboardEnableByType(this.getSouGouOemConfig().getInputBiHua(), this.INPUT_BIHUA_ID);
               var1.setSpecificKeyboardEnableByType(this.getSouGouOemConfig().getInputWuBi(), this.INPUT_WUBI_ID);
               var1.setSpecificKeyboardEnableByType(this.getSouGouOemConfig().getBigNine(), this.INPUT_BIG_NINE_ID);
               var1.setSpecificKeyboardEnableByType(this.getSouGouOemConfig().getEnglish26(), this.INPUT_ENGLISH_26);
               var1.setSpecificKeyboardEnableByType(this.getSouGouOemConfig().getZhuYin(), this.INPUT_ZHUYIN);
               return;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var4 = var10000;
         var4.printStackTrace();
      }

   }

   private final void restoreDefaultSettings() {
      if (this.isBind && this.isAlive()) {
         Exception var10000;
         label29: {
            ISwitchForTopLearning var1;
            boolean var10001;
            try {
               var1 = this.mISwitchForTopLearning;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label29;
            }

            if (var1 == null) {
               return;
            }

            try {
               var1.restoreDefaultSettings();
               return;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var4 = var10000;
         var4.printStackTrace();
      }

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

   public final void disableSystemMenuWithRichEditText() {
      SystemMenuHelper.Companion.disableSystemMenu((EditText)this, false, new int[]{16908322, 16908341});
   }

   protected void onDetachedFromWindow() {
      // $FF: Couldn't be decompiled
   }

   public void setOnFocusChangeListener(View.OnFocusChangeListener var1) {
      Intrinsics.checkNotNullParameter(var1, "l");
      this.focusChangeListener = var1;
   }

   public final void setOnTextChangedListener(OnTextChangeListener var1) {
      Intrinsics.checkNotNullParameter(var1, "mOnTextChangeListener");
      this.listener = var1;
   }

   public final EditTextWithSouGouInput setSouGouOemConfig(Function1<? super SouGouOemConfig, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "block");
      var1.invoke(this.getSouGouOemConfig());
      this.notifySouGouOemConfigChanged();
      return this;
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&J(\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&¨\u0006\u000f"},
      d2 = {"Lcom/tpln/view/widget/EditTextWithSouGouInput$OnTextChangeListener;", "", "afterTextChanged", "", "editable", "Landroid/text/Editable;", "beforeTextChanged", "s", "", "start", "", "count", "after", "onTextChanged", "before", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnTextChangeListener {
      void afterTextChanged(Editable var1);

      void beforeTextChanged(CharSequence var1, int var2, int var3, int var4);

      void onTextChanged(CharSequence var1, int var2, int var3, int var4);
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J(\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u0010"},
      d2 = {"Lcom/tpln/view/widget/EditTextWithSouGouInput$OnTextChangeListenerImpl;", "Lcom/tpln/view/widget/EditTextWithSouGouInput$OnTextChangeListener;", "()V", "afterTextChanged", "", "editable", "Landroid/text/Editable;", "beforeTextChanged", "s", "", "start", "", "count", "after", "onTextChanged", "before", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static class OnTextChangeListenerImpl implements OnTextChangeListener {
      public void afterTextChanged(Editable var1) {
         Intrinsics.checkNotNullParameter(var1, "editable");
         L.d("afterTextChanged: ");
      }

      public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         Intrinsics.checkNotNullParameter(var1, "s");
         StringBuilder var5 = new StringBuilder();
         var5.append("beforeTextChanged: ");
         var5.append(var1);
         var5.append(' ');
         var5.append(var2);
         var5.append(' ');
         var5.append(var3);
         var5.append(' ');
         var5.append(var4);
         L.d(var5.toString());
      }

      public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
         Intrinsics.checkNotNullParameter(var1, "s");
         StringBuilder var5 = new StringBuilder();
         var5.append("onTextChanged: ");
         var5.append(var1);
         var5.append(' ');
         var5.append(var2);
         var5.append(' ');
         var5.append(var4);
         var5.append(' ');
         var5.append(var3);
         L.d(var5.toString());
      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"},
      d2 = {"Lcom/tpln/view/widget/EditTextWithSouGouInput$ServiceConnectionImpl;", "Landroid/content/ServiceConnection;", "(Lcom/tpln/view/widget/EditTextWithSouGouInput;)V", "onServiceConnected", "", "name", "Landroid/content/ComponentName;", "service", "Landroid/os/IBinder;", "onServiceDisconnected", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class ServiceConnectionImpl implements ServiceConnection {
      final EditTextWithSouGouInput this$0;

      public ServiceConnectionImpl(EditTextWithSouGouInput var1) {
         this.this$0 = var1;
      }

      public void onServiceConnected(ComponentName var1, IBinder var2) {
         this.this$0.mISwitchForTopLearning = Stub.asInterface(var2);
         int var3 = this.this$0.contentType;
         int var5 = this.this$0.CONTENT_TYPE_0;
         boolean var4 = false;
         boolean var6;
         if (var3 != var5 && this.this$0.contentType != this.this$0.CONTENT_TYPE_1) {
            var6 = false;
         } else {
            var6 = true;
         }

         if (var6 || this.this$0.contentType == this.this$0.CONTENT_TYPE_2 || this.this$0.contentType == this.this$0.CONTENT_TYPE_3) {
            var4 = true;
         }

         this.this$0.getSouGouOemConfig().setShowAlternativeCloudSwitch(var6 ^ true);
         this.this$0.getSouGouOemConfig().setEmojiShowInCandidateSwitch(var4 ^ true);
      }

      public void onServiceDisconnected(ComponentName var1) {
      }
   }
}
