package com.tpln.view.widget.note;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.FileUtils;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.view.R;
import com.tpln.view.databinding.PersonalLetterItemWriteRecordBinding;
import com.tpln.view.widget.EditTextWithSouGouInput;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0003lmnB%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\"\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\rH\u0002J\u0010\u00109\u001a\u0002042\u0006\u0010:\u001a\u000207H\u0002J*\u0010;\u001a\u0002042\u0006\u00105\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\rH\u0002J\b\u0010A\u001a\u000204H\u0002J\u0010\u0010B\u001a\u0002042\u0006\u0010C\u001a\u00020DH\u0002J\u001a\u0010E\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010D2\u0006\u0010C\u001a\u00020DH\u0002J\u001a\u0010G\u001a\u0004\u0018\u00010\u000b2\u0006\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u00020=H\u0002J\b\u0010J\u001a\u000204H\u0002J\b\u0010K\u001a\u000204H\u0002J\"\u0010L\u001a\u00020M2\u0006\u00105\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010N\u001a\u000204H\u0002J\b\u0010O\u001a\u0004\u0018\u00010PJ \u0010Q\u001a\u0002042\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\rJ\u0006\u0010R\u001a\u00020\rJ\u001a\u0010S\u001a\u0002042\u0006\u0010T\u001a\u00020\u00132\b\u0010U\u001a\u0004\u0018\u00010=H\u0002J\u0006\u0010V\u001a\u000204J$\u0010W\u001a\u00020\r2\b\u0010X\u001a\u0004\u0018\u00010D2\u0006\u0010Y\u001a\u00020\b2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\u0006\u0010\\\u001a\u000204J\"\u0010]\u001a\u0002042\u0006\u0010C\u001a\u00020D2\u0006\u0010H\u001a\u00020\b2\b\u0010^\u001a\u0004\u0018\u00010=H\u0002J\u0006\u0010_\u001a\u000204J\u0018\u0010`\u001a\u0002042\u0006\u0010a\u001a\u00020\u00132\u0006\u0010b\u001a\u00020\rH\u0002J\b\u0010c\u001a\u000204H\u0002J\u000e\u0010d\u001a\u0002042\u0006\u0010e\u001a\u00020PJ\u000e\u0010f\u001a\u0002042\u0006\u0010g\u001a\u00020!J\u0010\u0010h\u001a\u0002042\b\u0010i\u001a\u0004\u0018\u00010#J\u0012\u0010j\u001a\u0002042\b\u0010a\u001a\u0004\u0018\u00010\u0013H\u0002J\u0006\u0010k\u001a\u000204R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006o"},
   d2 = {"Lcom/tpln/view/widget/note/RichTextEditorScrollView;", "Landroid/widget/ScrollView;", "Landroid/view/View$OnKeyListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "allLayout", "Landroid/widget/LinearLayout;", "canInsert", "", "getCanInsert", "()Z", "setCanInsert", "(Z)V", "etTitle", "Lcom/tpln/view/widget/note/DeletableEditText;", "getEtTitle", "()Lcom/tpln/view/widget/note/DeletableEditText;", "setEtTitle", "(Lcom/tpln/view/widget/note/DeletableEditText;)V", "inflater", "Landroid/view/LayoutInflater;", "isClear", "lastEditText", "listEtCache", "", "getListEtCache", "()Ljava/util/List;", "mListener", "Lcom/tpln/view/widget/note/RichTextEditorScrollView$OnFocusListener;", "mOnEditorChangeCallback", "Lcom/tpln/view/widget/note/RichTextEditorScrollView$OnEditorChangeCallback;", "mTextWatcher", "Lcom/tpln/view/widget/EditTextWithSouGouInput$OnTextChangeListener;", "recordNum", "rtImageBottom", "rtTextColor", "rtTextLineSpace", "rtTextSize", "tvTitleLength", "Landroid/widget/TextView;", "getTvTitleLength", "()Landroid/widget/TextView;", "setTvTitleLength", "(Landroid/widget/TextView;)V", "viewTagIndex", "wordNum", "addEditTextAtIndex", "", "index", "editStr", "", "lastViewIsEditText", "addLastEdit", "s", "addRecordViewAtIndex", "recordPath", "", "totalTime", "", "isAddLastEdit", "checkEditTextHideState", "clearOtherRecord", "view", "Landroid/view/View;", "containsByView", "itemView", "createEditText", "type", "text", "createFirstEdit", "createHeaderTitle", "createRecordLayout", "Landroid/widget/RelativeLayout;", "delLastNullEdit", "getDayThinkTalkContent", "Lcom/tpln/view/widget/note/NoteEditBean$NoteDayThinkingBean;", "insertRecord", "isCanInsertRecord", "loadEt", "et", "content", "onDestroy", "onKey", "v", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onPreviewClick", "path", "selectionContentLastEditTextView", "selectionEditText", "edit", "isHide", "selectionLastEditTextView", "setDatas", "dayThinkDetailBean", "setOnFocusListener", "listener", "setOnTextWatcher", "onEditorChangeCallback", "showSoft", "stopReleaseMp3", "Companion", "OnEditorChangeCallback", "OnFocusListener", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RichTextEditorScrollView extends ScrollView implements View.OnKeyListener {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final int MAX_LIMIT_RECORD_LEN = 10;
   private static int MAX_LIMIT_TEXT_LEN = 5000;
   private static int MAX_LIMIT_TITLE_LEN = 15;
   private static final int RECORD_TYPE_BEFORE = 10;
   private static final int RECORD_TYPE_ING = 11;
   private static final int RECORD_TYPE_PAUSE = 12;
   public Map<Integer, View> _$_findViewCache;
   private final LinearLayout allLayout;
   private boolean canInsert;
   private DeletableEditText etTitle;
   private final LayoutInflater inflater;
   private boolean isClear;
   private DeletableEditText lastEditText;
   private final List<DeletableEditText> listEtCache;
   private OnFocusListener mListener;
   private OnEditorChangeCallback mOnEditorChangeCallback;
   private final EditTextWithSouGouInput.OnTextChangeListener mTextWatcher;
   private int recordNum;
   private final int rtImageBottom;
   private final int rtTextColor;
   private final int rtTextLineSpace;
   private final int rtTextSize;
   private TextView tvTitleLength;
   private int viewTagIndex;
   private int wordNum;

   // $FF: synthetic method
   public static CharSequence $r8$lambda$78jSCJP04_pyAgyb_i_0gpgKXKo/* $FF was: $r8$lambda$78jSCJP04-pyAgyb_i-0gpgKXKo*/(RichTextEditorScrollView var0, CharSequence var1, int var2, int var3, Spanned var4, int var5, int var6) {
      return createEditText$lambda-10(var0, var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$IRbJHuIAaP4PGWy4nfMQyQzbMe0(View var0, MotionEvent var1) {
      return createRecordLayout$lambda-11(var0, var1);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$M9fG57qCA3DCo9MOCj_fsBIvgEM(RichTextEditorScrollView var0, View var1, MotionEvent var2) {
      return createHeaderTitle$lambda-8(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$W5brv_z2Y4Q5do_Zrd0EryM1v_c/* $FF was: $r8$lambda$W5brv-z2Y4Q5do_Zrd0EryM1v-c*/(int var0, PersonalLetterItemWriteRecordBinding var1, Chronometer var2) {
      createRecordLayout$lambda-12(var0, var1, var2);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$f021yx0efXcP_WXXFC0zPlwipNQ(RichTextEditorScrollView var0, View var1, MotionEvent var2) {
      return setDatas$lambda-1$lambda-0(var0, var1, var2);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$hYj3m7Owhzhnw6ApdXG3bPhndRY(RichTextEditorScrollView var0, View var1, MotionEvent var2) {
      return createEditText$lambda-9(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$sEgVjF6V6UhbAkSBNM5VS5uJdSE(DeletableEditText var0, RichTextEditorScrollView var1) {
      showSoft$lambda-6(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$sFwB6NbSYraS3SZRq7SCaL3p_JI(PersonalLetterItemWriteRecordBinding var0, RichTextEditorScrollView var1, View var2) {
      createRecordLayout$lambda-13(var0, var1, var2);
   }

   public RichTextEditorScrollView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public RichTextEditorScrollView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public RichTextEditorScrollView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.viewTagIndex = 1;
      this.listEtCache = (List)(new ArrayList());
      this.canInsert = true;
      this.mTextWatcher = (EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListener(this) {
         final RichTextEditorScrollView this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            int var4 = this.this$0.getListEtCache().size();
            boolean var2 = true;
            byte var3 = 0;
            if (var4 == 1) {
               if (((CharSequence)var1).length() != 0) {
                  var2 = false;
               }

               if (var2) {
                  ((DeletableEditText)this.this$0.getListEtCache().get(0)).setHint((CharSequence)ResourceUtils.getString(R.string.hint_day_think_write));
               }
            }

            if (this.this$0.mOnEditorChangeCallback != null) {
               Iterator var6 = this.this$0.getListEtCache().iterator();

               Editable var5;
               int var8;
               for(var8 = var3; var6.hasNext(); var8 += var5.length()) {
                  var5 = ((DeletableEditText)var6.next()).getText();
                  Intrinsics.checkNotNull(var5);
               }

               this.this$0.wordNum = var8;
               OnEditorChangeCallback var7 = this.this$0.mOnEditorChangeCallback;
               Intrinsics.checkNotNull(var7);
               var7.afterTextChanged(var8);
            }

         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
            Iterator var5 = this.this$0.getListEtCache().iterator();

            for(var2 = 0; var5.hasNext(); var2 += ((DeletableEditText)var5.next()).length()) {
            }

            if (var2 > RichTextEditorScrollView.MAX_LIMIT_TEXT_LEN) {
               DeletableEditText var6 = this.this$0.lastEditText;
               Object var7 = null;
               DeletableEditText var11 = var6;
               if (var6 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("lastEditText");
                  var11 = null;
               }

               RichTextEditorScrollView var9 = this.this$0;
               var2 = var1.length() - (var2 - RichTextEditorScrollView.MAX_LIMIT_TEXT_LEN);
               DeletableEditText var10;
               if (var2 == 0) {
                  var6 = var9.lastEditText;
                  var10 = var6;
                  if (var6 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("lastEditText");
                     var10 = null;
                  }

                  if (var10 != null) {
                     var10.setText((CharSequence)"");
                  }
               } else {
                  DeletableEditText var8 = var9.lastEditText;
                  var6 = var8;
                  if (var8 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("lastEditText");
                     var6 = null;
                  }

                  if (var6 != null) {
                     var6.setText(var1.subSequence(0, var2));
                  }
               }

               var6 = var9.lastEditText;
               var10 = var6;
               if (var6 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("lastEditText");
                  var10 = null;
               }

               Integer var12 = (Integer)var7;
               if (var10 != null) {
                  var12 = var10.length();
               }

               var11.setSelection(var12);
               UIExtsKt.globalToast(R.string.content_max_length, 16);
            }

         }
      });
      TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.RichTextEditorScrollView);
      Intrinsics.checkNotNullExpressionValue(var6, "context.obtainStyledAttr…RichTextEditorScrollView)");
      var3 = this.getResources().getDimensionPixelSize(R.dimen.sp_24);
      int var4 = this.getResources().getDimensionPixelSize(R.dimen.dp_27);
      this.rtImageBottom = var6.getDimensionPixelSize(R.styleable.RichTextEditorScrollView_rt_editor_image_bottom, var4);
      this.rtTextSize = var6.getDimensionPixelSize(R.styleable.RichTextEditorScrollView_rt_editor_text_size, var3);
      this.rtTextLineSpace = var6.getDimensionPixelSize(R.styleable.RichTextEditorScrollView_rt_editor_text_line_space, 8);
      this.rtTextColor = var6.getColor(R.styleable.RichTextEditorScrollView_rt_editor_text_color, Color.parseColor("#757575"));
      var6.recycle();
      LayoutInflater var7 = LayoutInflater.from(var1);
      Intrinsics.checkNotNullExpressionValue(var7, "from(context)");
      this.inflater = var7;
      LinearLayout var8 = new LinearLayout(var1);
      this.allLayout = var8;
      var8.setOrientation(1);
      FrameLayout.LayoutParams var5 = new FrameLayout.LayoutParams(-1, -2);
      this.addView((View)var8, (ViewGroup.LayoutParams)var5);
      this.createHeaderTitle();
      this.createFirstEdit();
      this.isClear = false;
   }

   // $FF: synthetic method
   public RichTextEditorScrollView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void addEditTextAtIndex(int var1, CharSequence var2, boolean var3) {
      int var4 = var1;
      if (var1 == -1) {
         var4 = this.allLayout.getChildCount();
      }

      Exception var10000;
      label49: {
         LinearLayout var5;
         boolean var10001;
         try {
            var5 = this.createEditText(var4, "");
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label49;
         }

         if (var5 != null) {
            DeletableEditText var6;
            try {
               var6 = (DeletableEditText)var5.findViewById(R.id.deletableEditText);
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label49;
            }

            if (var3) {
               try {
                  Intrinsics.checkNotNullExpressionValue(var6, "editText2");
                  this.lastEditText = var6;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label49;
               }
            }

            try {
               var6.setOnKeyListener((View.OnKeyListener)this);
               if (!TextUtils.isEmpty(var2)) {
                  var6.setText(var2);
               }
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label49;
            }
         }

         try {
            this.allLayout.setLayoutTransition((LayoutTransition)null);
            ViewGroup.MarginLayoutParams var13 = new ViewGroup.MarginLayoutParams(-1, -2);
            var13.setMargins(0, 18, 0, 0);
            this.allLayout.addView((View)var5, var4, (ViewGroup.LayoutParams)var13);
            return;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      Exception var12 = var10000;
      var12.printStackTrace();
   }

   private final void addLastEdit(CharSequence var1) {
      this.addEditTextAtIndex(this.allLayout.getChildCount(), var1, true);
      this.selectionLastEditTextView();
   }

   private final void addRecordViewAtIndex(int var1, String var2, long var3, boolean var5) {
      if (!TextUtils.isEmpty((CharSequence)var2)) {
         ++this.recordNum;

         Exception var10000;
         label34: {
            boolean var10001;
            try {
               RelativeLayout var9 = this.createRecordLayout(var1, var2, var3);
               ViewGroup.MarginLayoutParams var6 = new ViewGroup.MarginLayoutParams(-2, -2);
               var6.setMargins(0, 18, 0, 0);
               this.allLayout.addView((View)var9, var1, (ViewGroup.LayoutParams)var6);
               this.delLastNullEdit();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label34;
            }

            if (!var5) {
               return;
            }

            try {
               if (this.canInsert) {
                  this.addLastEdit((CharSequence)"");
               }

               return;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         Exception var10 = var10000;
         var10.printStackTrace();
      }
   }

   private final void checkEditTextHideState() {
      Iterator var2 = ((Iterable)this.listEtCache).iterator();

      for(int var1 = 0; var2.hasNext(); ++var1) {
         Object var3 = var2.next();
         if (var1 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         DeletableEditText var4 = (DeletableEditText)var3;
         if (var1 == 0 && this.listEtCache.size() == 1) {
            var4.setHint((CharSequence)ResourceUtils.getString(R.string.hint_day_think_write));
         } else {
            var4.setHint((CharSequence)"");
         }
      }

   }

   private final void clearOtherRecord(View var1) {
      int var3 = this.allLayout.getChildCount();

      for(int var2 = 0; var2 < var3; ++var2) {
         View var4 = this.allLayout.getChildAt(var2);
         if (!this.containsByView(var4, var1)) {
            Object var5 = var4.getTag(R.id.type);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Int");
            if ((Integer)var5 == 2) {
               PersonalLetterItemWriteRecordBinding var6 = (PersonalLetterItemWriteRecordBinding)DataBindingUtil.findBinding(var4);
               if (var6 != null) {
                  var6.tvStartTime.stop();
                  var6.llRecordControl.setTag(R.id.type, 10);
                  var6.llRecordControl.setSelected(false);
                  var6.ivRecordControl.setSelected(false);
                  var6.tvStartTime.setTag(0);
                  var6.seekBar.setProgress(0);
                  var6.tvStartTime.setBase(SystemClock.elapsedRealtime());
               }
            }
         }
      }

   }

   private final boolean containsByView(View var1, View var2) {
      if (var1 instanceof ViewGroup) {
         ViewGroup var8 = (ViewGroup)var1;
         int var5 = var8.getChildCount();

         for(int var3 = 0; var3 < var5; ++var3) {
            View var7 = var8.getChildAt(var3);
            if (Intrinsics.areEqual((Object)var2, (Object)var7)) {
               return true;
            }

            if (var7 instanceof ViewGroup) {
               ViewGroup var9 = (ViewGroup)var7;
               int var6 = var9.getChildCount();

               for(int var4 = 0; var4 < var6; ++var4) {
                  if (Intrinsics.areEqual((Object)var9.getChildAt(var4), (Object)var2)) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private final LinearLayout createEditText(int var1, String var2) {
      View var3 = this.inflater.inflate(R.layout.user_daythink_writer_rich_edittext, (ViewGroup)null);
      Objects.requireNonNull(var3, "null cannot be cast to non-null type android.widget.LinearLayout");
      LinearLayout var5 = (LinearLayout)var3;
      View var4 = var5.findViewById(R.id.deletableEditText);
      Intrinsics.checkNotNullExpressionValue(var4, "linearLayout.findViewById(R.id.deletableEditText)");
      DeletableEditText var6 = (DeletableEditText)var4;
      var1 = this.viewTagIndex++;
      var5.setTag(var1);
      var5.setTag(R.id.type, 0);
      this.loadEt(var6, var2);
      var6.setOnTextChangedListener(this.mTextWatcher);
      var6.setOnKeyListener((View.OnKeyListener)this);
      this.listEtCache.add(var6);
      var6.setOnTouchListener(new RichTextEditorScrollView$$ExternalSyntheticLambda4(this));
      var6.setFilters(new InputFilter[]{new RichTextEditorScrollView$$ExternalSyntheticLambda0(this)});
      return var5;
   }

   private static final CharSequence createEditText$lambda_10/* $FF was: createEditText$lambda-10*/(RichTextEditorScrollView var0, CharSequence var1, int var2, int var3, Spanned var4, int var5, int var6) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "source");
      Iterator var9 = var0.listEtCache.iterator();

      int var7;
      Editable var8;
      for(var7 = 0; var9.hasNext(); var7 += var8.length()) {
         var8 = ((DeletableEditText)var9.next()).getText();
         Intrinsics.checkNotNull(var8);
      }

      if (var5 == 0 && var6 == 0) {
         return null;
      } else {
         var5 = MAX_LIMIT_TEXT_LEN - (var7 - (var6 - var5));
         if (var5 <= 0) {
            UIExtsKt.globalToast(R.string.content_max_length, 16);
            return (CharSequence)"";
         } else if (var5 >= var3 - var2) {
            return null;
         } else {
            var5 += var2;
            var3 = var5;
            if (Character.isHighSurrogate(var1.charAt(var5 - 1))) {
               --var5;
               var3 = var5;
               if (var5 == var2) {
                  return (CharSequence)"";
               }
            }

            return var1.subSequence(var2, var3);
         }
      }
   }

   private static final boolean createEditText$lambda_9/* $FF was: createEditText$lambda-9*/(RichTextEditorScrollView var0, View var1, MotionEvent var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnFocusListener var3 = var0.mListener;
      if (var3 != null) {
         var3.onContentViewFocus();
      }

      return false;
   }

   private final void createFirstEdit() {
      LinearLayout.LayoutParams var1 = new LinearLayout.LayoutParams(-1, -1);
      LinearLayout var2 = this.createEditText(0, "");
      this.allLayout.addView((View)var2, (ViewGroup.LayoutParams)var1);
   }

   private final void createHeaderTitle() {
      View var1 = this.inflater.inflate(R.layout.user_daythink_write_item_header, (ViewGroup)null);
      Objects.requireNonNull(var1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
      ConstraintLayout var4 = (ConstraintLayout)var1;
      var4.setTag(R.id.type, 4);
      this.etTitle = (DeletableEditText)var4.findViewById(R.id.et_title);
      TextView var2 = (TextView)var4.findViewById(R.id.tvTitleLength);
      this.tvTitleLength = var2;
      if (var2 != null) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         String var6 = this.getContext().getString(R.string.formatStr_num_day_think);
         Intrinsics.checkNotNullExpressionValue(var6, "context.getString(R.stri….formatStr_num_day_think)");
         var6 = String.format(var6, Arrays.copyOf(new Object[]{0, MAX_LIMIT_TITLE_LEN}, 2));
         Intrinsics.checkNotNullExpressionValue(var6, "format(format, *args)");
         var2.setText((CharSequence)var6);
      }

      DeletableEditText var5 = this.etTitle;
      if (var5 != null) {
         var5.setFilters(new InputFilter[]{(InputFilter)(new InputFilter.LengthFilter(MAX_LIMIT_TITLE_LEN))});
      }

      var5 = this.etTitle;
      if (var5 != null) {
         var5.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListener(this) {
            final RichTextEditorScrollView this$0;

            {
               this.this$0 = var1;
            }

            public void afterTextChanged(Editable var1) {
               Intrinsics.checkNotNullParameter(var1, "editable");
               int var2 = var1.toString().length();
               TextView var4 = this.this$0.getTvTitleLength();
               if (var4 != null) {
                  StringCompanionObject var3 = StringCompanionObject.INSTANCE;
                  String var5 = this.this$0.getContext().getString(R.string.formatStr_num_day_think);
                  Intrinsics.checkNotNullExpressionValue(var5, "context.getString(R.stri….formatStr_num_day_think)");
                  var5 = String.format(var5, Arrays.copyOf(new Object[]{var2, RichTextEditorScrollView.MAX_LIMIT_TITLE_LEN}, 2));
                  Intrinsics.checkNotNullExpressionValue(var5, "format(format, *args)");
                  var4.setText((CharSequence)var5);
               }

               if (var2 >= RichTextEditorScrollView.MAX_LIMIT_TITLE_LEN) {
                  UIExtsKt.globalToast(R.string.title_max_length, 16);
               }

            }

            public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
               Intrinsics.checkNotNullParameter(var1, "c");
            }

            public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
               Intrinsics.checkNotNullParameter(var1, "c");
            }
         }));
      }

      var5 = this.etTitle;
      if (var5 != null) {
         var5.setOnTouchListener(new RichTextEditorScrollView$$ExternalSyntheticLambda2(this));
      }

      this.showSoft(this.etTitle);
      this.allLayout.addView((View)var4);
   }

   private static final boolean createHeaderTitle$lambda_8/* $FF was: createHeaderTitle$lambda-8*/(RichTextEditorScrollView var0, View var1, MotionEvent var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnFocusListener var3 = var0.mListener;
      if (var3 != null) {
         var3.onTitleViewFocus();
      }

      return false;
   }

   private final RelativeLayout createRecordLayout(int var1, String var2, long var3) {
      ViewDataBinding var5 = DataBindingUtil.inflate(this.inflater, R.layout.personal_letter_item_write_record, (ViewGroup)null, false);
      Intrinsics.checkNotNullExpressionValue(var5, "inflate(\n            inf…          false\n        )");
      PersonalLetterItemWriteRecordBinding var7 = (PersonalLetterItemWriteRecordBinding)var5;
      var7.tvEndTime.setBase(SystemClock.elapsedRealtime() - var3);
      var7.relRecordContent.setTag(R.id.type, 2);
      var7.relRecordContent.setTag(R.id.tv_end_time, var3);
      var7.relRecordContent.setTag(R.id.path, var2);
      RelativeLayout var6 = var7.relRecordContent;
      var1 = this.viewTagIndex++;
      var6.setTag(var1);
      var7.llRecordControl.setTag(R.id.type, 10);
      var1 = (int)var3;
      var7.seekBar.setMax(var1);
      var7.seekBar.setOnTouchListener(RichTextEditorScrollView$$ExternalSyntheticLambda5.INSTANCE);
      var7.tvStartTime.setOnChronometerTickListener(new RichTextEditorScrollView$$ExternalSyntheticLambda6(var1, var7));
      var7.setListener(new RichTextEditorScrollView$$ExternalSyntheticLambda1(var7, this));
      var6 = var7.relRecordContent;
      Intrinsics.checkNotNullExpressionValue(var6, "recordBinding.relRecordContent");
      return var6;
   }

   private static final boolean createRecordLayout$lambda_11/* $FF was: createRecordLayout$lambda-11*/(View var0, MotionEvent var1) {
      return true;
   }

   private static final void createRecordLayout$lambda_12/* $FF was: createRecordLayout$lambda-12*/(int var0, PersonalLetterItemWriteRecordBinding var1, Chronometer var2) {
      Intrinsics.checkNotNullParameter(var1, "$recordBinding");
      int var3 = (int)(SystemClock.elapsedRealtime() - var2.getBase());
      if (var0 - var3 < 1000) {
         var1.seekBar.setProgress(var0);
      } else {
         var1.seekBar.setProgress(var3);
      }

      if (var3 >= var0) {
         var2.stop();
         var1.llRecordControl.setTag(R.id.type, 10);
         var1.llRecordControl.setSelected(false);
         var1.ivRecordControl.setSelected(false);
         var1.seekBar.setProgress(0);
         var1.tvStartTime.setTag(0);
         var1.tvStartTime.setBase(SystemClock.elapsedRealtime());
      }

   }

   private static final void createRecordLayout$lambda_13/* $FF was: createRecordLayout$lambda-13*/(PersonalLetterItemWriteRecordBinding var0, RichTextEditorScrollView var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "$recordBinding");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      Object var10 = var0.relRecordContent.getTag(R.id.path);
      NullPointerException var11;
      if (var10 != null) {
         String var14 = (String)var10;
         if (Intrinsics.areEqual((Object)var2, (Object)var0.llRecordControl)) {
            Intrinsics.checkNotNullExpressionValue(var2, "v");
            var1.clearOtherRecord(var2);
            Object var12 = var2.getTag(R.id.type);
            if (var12 == null) {
               var11 = new NullPointerException("null cannot be cast to non-null type kotlin.Int");
               SensorsDataAutoTrackHelper.trackViewOnClick(var2);
               throw var11;
            }

            int var4 = (Integer)var12;
            byte var3 = 11;
            if (var4 != 10) {
               long var5;
               if (var4 != 11) {
                  var12 = var0.tvStartTime.getTag();
                  if (var12 == null) {
                     var11 = new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                     SensorsDataAutoTrackHelper.trackViewOnClick(var2);
                     throw var11;
                  }

                  var5 = (Long)var12;
                  var0.tvStartTime.setBase(SystemClock.elapsedRealtime() - var5);
                  var0.tvStartTime.start();
                  MediaPlayerHelper.INSTANCE.continueMediaPlayer();
               } else {
                  long var7 = SystemClock.elapsedRealtime();
                  var5 = var0.tvStartTime.getBase();
                  var0.tvStartTime.setTag(var7 - var5);
                  var0.tvStartTime.stop();
                  MediaPlayerHelper.INSTANCE.pauseMediaediaPlayer();
                  var3 = 12;
               }
            } else {
               var0.tvStartTime.setBase(SystemClock.elapsedRealtime());
               var0.tvStartTime.start();
               MediaPlayerHelper.INSTANCE.startMediaPlayer((String)var14, (Object)null);
            }

            var2.setTag(R.id.type, Integer.valueOf(var3));
            boolean var9 = var2.isSelected() ^ true;
            var0.ivRecordControl.setSelected(var9);
            var2.setSelected(var9);
         } else if (Intrinsics.areEqual((Object)var2, (Object)var0.llRecordDelete)) {
            MediaPlayerHelper.INSTANCE.release();
            RelativeLayout var13 = var0.relRecordContent;
            Intrinsics.checkNotNullExpressionValue(var13, "recordBinding.relRecordContent");
            var1.onPreviewClick((View)var13, 2, var14);
            var1.checkEditTextHideState();
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
      } else {
         var11 = new NullPointerException("null cannot be cast to non-null type kotlin.String");
         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
         throw var11;
      }
   }

   private final void delLastNullEdit() {
      int var1 = this.allLayout.getChildCount() - 2;
      boolean var6 = false;
      int var3 = var1;
      if (var1 < 0) {
         var3 = 0;
      }

      View var7 = this.allLayout.getChildAt(var3);
      Object var8 = var7.getTag(R.id.type);
      Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Int");
      if ((Integer)var8 == 0) {
         var7 = var7.findViewById(R.id.deletableEditText);
         Intrinsics.checkNotNullExpressionValue(var7, "itemView.findViewById(R.id.deletableEditText)");
         Editable var10 = ((DeletableEditText)var7).getText();
         if (var10 != null) {
            CharSequence var11 = (CharSequence)var10.toString();
            int var2 = var11.length() - 1;
            var1 = 0;
            boolean var4 = false;

            while(var1 <= var2) {
               int var5;
               if (!var4) {
                  var5 = var1;
               } else {
                  var5 = var2;
               }

               boolean var9;
               if (Intrinsics.compare(var11.charAt(var5), 32) <= 0) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               if (!var4) {
                  if (!var9) {
                     var4 = true;
                  } else {
                     ++var1;
                  }
               } else {
                  if (!var9) {
                     break;
                  }

                  --var2;
               }
            }

            var4 = var6;
            if (((CharSequence)var11.subSequence(var1, var2 + 1).toString()).length() == 0) {
               var4 = true;
            }

            if (var4) {
               List var12 = this.listEtCache;
               var12.remove(var12.size() - 1);
               this.allLayout.removeViewAt(var3);
            }
         }
      }

   }

   private final void loadEt(DeletableEditText var1, String var2) {
      this.lastEditText = var1;
      if (var2 != null) {
         CharSequence var8 = (CharSequence)var2;
         int var3 = var8.length();
         boolean var7 = true;
         int var4 = var3 - 1;
         var3 = 0;
         boolean var5 = false;

         while(var3 <= var4) {
            int var6;
            if (!var5) {
               var6 = var3;
            } else {
               var6 = var4;
            }

            boolean var11;
            if (Intrinsics.compare(var8.charAt(var6), 32) <= 0) {
               var11 = true;
            } else {
               var11 = false;
            }

            if (!var5) {
               if (!var11) {
                  var5 = true;
               } else {
                  ++var3;
               }
            } else {
               if (!var11) {
                  break;
               }

               --var4;
            }
         }

         boolean var10;
         if (((CharSequence)var8.subSequence(var3, var4 + 1).toString()).length() > 0) {
            var10 = var7;
         } else {
            var10 = false;
         }

         if (var10) {
            var1.setText(var8);
            if (var1.getText() != null) {
               Editable var9 = var1.getText();
               Intrinsics.checkNotNull(var9);
               var3 = var9.length();
               var1.setSelection(var3, var3);
            }
         }
      }

   }

   private final void onPreviewClick(View var1, int var2, String var3) {
      if (var2 == 0) {
         this.allLayout.removeView(var1);
      }

      if (var3 != null && !StringsKt.contains$default((CharSequence)var3, (CharSequence)"http", false, 2, (Object)null)) {
         try {
            File var4 = new File(var3);
            if (var4.exists()) {
               FileUtils.Companion.delFile(var4);
            }
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }

      if (var2 == 2) {
         try {
            --this.recordNum;
            this.allLayout.removeView(var1);
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

   }

   private final void selectionEditText(DeletableEditText var1, boolean var2) {
      if (var2) {
         var1.setHint((CharSequence)"");
      }

      var1.setFocusable(true);
      var1.setFocusableInTouchMode(true);
      var1.requestFocus();
      var1.setSelection(var1.length());
   }

   private final void selectionLastEditTextView() {
      DeletableEditText var2 = this.lastEditText;
      DeletableEditText var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("lastEditText");
         var1 = null;
      }

      this.selectionEditText(var1, true);
   }

   private static final boolean setDatas$lambda_1$lambda_0/* $FF was: setDatas$lambda-1$lambda-0*/(RichTextEditorScrollView var0, View var1, MotionEvent var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnFocusListener var3 = var0.mListener;
      if (var3 != null) {
         var3.onTitleViewFocus();
      }

      return false;
   }

   private final void showSoft(DeletableEditText var1) {
      if (var1 != null) {
         var1.postDelayed(new RichTextEditorScrollView$$ExternalSyntheticLambda7(var1, this), 300L);
      }

   }

   private static final void showSoft$lambda_6/* $FF was: showSoft$lambda-6*/(DeletableEditText var0, RichTextEditorScrollView var1) {
      Intrinsics.checkNotNullParameter(var1, "this$0");
      var0.requestFocus();
      Object var2 = var1.getContext().getSystemService("input_method");
      Objects.requireNonNull(var2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
      ((InputMethodManager)var2).showSoftInput((View)var0, 0);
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

   public final boolean getCanInsert() {
      return this.canInsert;
   }

   public final NoteEditBean.NoteDayThinkingBean getDayThinkTalkContent() {
      if (this.isClear) {
         return null;
      } else {
         NoteEditBean.NoteDayThinkingBean var15 = new NoteEditBean.NoteDayThinkingBean();
         List var16 = (List)(new ArrayList());
         int var11 = this.allLayout.getChildCount();
         int var7 = 0;
         int var6 = 0;
         int var5 = 0;
         int var4 = 0;

         int var3;
         int var9;
         for(var3 = 0; var7 < var11; var3 = var9) {
            View var18 = this.allLayout.getChildAt(var7);
            Object var17 = var18.getTag(R.id.type);
            Objects.requireNonNull(var17, "null cannot be cast to non-null type kotlin.Int");
            int var12 = (Integer)var17;
            int var1;
            int var2;
            int var8;
            String var22;
            NoteEditBean.NoteDayThinkingBean.ContentBean var26;
            if (var12 != 0) {
               if (var12 != 1) {
                  if (var12 != 2) {
                     if (var12 != 4) {
                        var1 = var6;
                        var2 = var5;
                        var8 = var4;
                        var9 = var3;
                     } else {
                        View var23 = var18.findViewById(R.id.et_title);
                        Intrinsics.checkNotNullExpressionValue(var23, "itemView.findViewById(R.id.et_title)");
                        DeletableEditText var24 = (DeletableEditText)var23;
                        var1 = var6;
                        var2 = var5;
                        var8 = var4;
                        var9 = var3;
                        if (var24.getText() != null) {
                           var22 = String.valueOf(var24.getText());
                           var1 = var6;
                           var2 = var5;
                           var8 = var4;
                           var9 = var3;
                           if (!TextUtils.isEmpty((CharSequence)var22)) {
                              var15.setTitle(var22);
                              var8 = var4 + 1;
                              var1 = var6;
                              var2 = var5;
                              var9 = var3;
                           }
                        }
                     }
                  } else {
                     var17 = var18.getTag(R.id.path);
                     Objects.requireNonNull(var17, "null cannot be cast to non-null type kotlin.String");
                     var22 = (String)var17;
                     Object var27 = var18.getTag(R.id.tv_end_time);
                     Objects.requireNonNull(var27, "null cannot be cast to non-null type kotlin.Long");
                     long var13 = (Long)var27;
                     var26 = new NoteEditBean.NoteDayThinkingBean.ContentBean();
                     var26.setIndex(var7);
                     var26.setType(var12);
                     var26.setContent(var22);
                     var26.setSecond(var13);
                     var2 = var5 + 1;
                     var16.add(var26);
                     var1 = var6;
                     var8 = var4;
                     var9 = var3;
                  }
               } else {
                  var17 = var18.getTag(R.id.path);
                  Objects.requireNonNull(var17, "null cannot be cast to non-null type kotlin.String");
                  String var28 = (String)var17;
                  NoteEditBean.NoteDayThinkingBean.ContentBean var29 = new NoteEditBean.NoteDayThinkingBean.ContentBean();
                  var29.setIndex(var7);
                  var29.setType(var12);
                  var29.setContent(var28);
                  var1 = var6 + 1;
                  var16.add(var29);
                  var2 = var5;
                  var8 = var4;
                  var9 = var3;
               }
            } else {
               Objects.requireNonNull(var18, "null cannot be cast to non-null type android.widget.LinearLayout");
               var22 = String.valueOf(((AppCompatEditText)((LinearLayout)var18).findViewById(R.id.deletableEditText)).getText());
               CharSequence var25 = (CharSequence)var22;
               var1 = var6;
               var2 = var5;
               var8 = var4;
               var9 = var3;
               if (!TextUtils.isEmpty(var25)) {
                  var1 = var25.length() - 1;
                  var2 = 0;
                  boolean var19 = false;

                  while(var2 <= var1) {
                     if (!var19) {
                        var9 = var2;
                     } else {
                        var9 = var1;
                     }

                     boolean var20;
                     if (Intrinsics.compare(var25.charAt(var9), 32) <= 0) {
                        var20 = true;
                     } else {
                        var20 = false;
                     }

                     if (!var19) {
                        if (!var20) {
                           var19 = true;
                        } else {
                           ++var2;
                        }
                     } else {
                        if (!var20) {
                           break;
                        }

                        --var1;
                     }
                  }

                  boolean var10;
                  if (((CharSequence)var25.subSequence(var2, var1 + 1).toString()).length() > 0) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  var1 = var6;
                  var2 = var5;
                  var8 = var4;
                  var9 = var3;
                  if (var10) {
                     var26 = new NoteEditBean.NoteDayThinkingBean.ContentBean();
                     var26.setIndex(var7);
                     var26.setType(var12);
                     var26.setContent(var22);
                     var16.add(var26);
                     var9 = var3 + 1;
                     var8 = var4;
                     var2 = var5;
                     var1 = var6;
                  }
               }
            }

            ++var7;
            var6 = var1;
            var5 = var2;
            var4 = var8;
         }

         var15.setContent(var16);
         if (var6 == 0 && var5 == 0 && var4 == 0 && var3 == 0) {
            var15 = null;
            NoteEditBean.NoteDayThinkingBean var21 = (NoteEditBean.NoteDayThinkingBean)null;
         }

         return var15;
      }
   }

   public final DeletableEditText getEtTitle() {
      return this.etTitle;
   }

   public final List<DeletableEditText> getListEtCache() {
      return this.listEtCache;
   }

   public final TextView getTvTitleLength() {
      return this.tvTitleLength;
   }

   public final void insertRecord(String var1, long var2, boolean var4) {
      if (!TextUtils.isEmpty((CharSequence)var1)) {
         if (this.recordNum < 10) {
            try {
               this.addRecordViewAtIndex(this.allLayout.getChildCount(), var1, var2, var4);
            } catch (Exception var5) {
               var5.printStackTrace();
            }

         }
      }
   }

   public final boolean isCanInsertRecord() {
      boolean var1;
      if (this.recordNum < 10) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final void onDestroy() {
      MediaPlayerHelper.INSTANCE.release();
      this.isClear = false;
      this.allLayout.removeAllViews();
      this.listEtCache.clear();
   }

   public boolean onKey(View var1, int var2, KeyEvent var3) {
      boolean var8 = true;
      boolean var4;
      if (var3 != null && var3.getAction() == 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4 && var2 == 67) {
         LinearLayout var9 = this.allLayout;
         int var6 = var9.indexOfChild(var9.getFocusedChild());
         this.checkEditTextHideState();
         if (this.listEtCache.size() == 1 && this.allLayout.getChildCount() == 2) {
            return false;
         }

         if (var6 == 1 && this.allLayout.getFocusedChild() instanceof LinearLayout) {
            return false;
         }

         RichTextEditorScrollView var10 = (RichTextEditorScrollView)this;
         ViewGroup var11 = (ViewGroup)this.allLayout;
         int var7 = var11.getChildCount();
         int var5 = 0;
         var2 = 0;

         int var14;
         while(true) {
            var14 = var2;
            if (var5 >= var7) {
               break;
            }

            View var13 = var11.getChildAt(var5);
            Intrinsics.checkExpressionValueIsNotNull(var13, "getChildAt(index)");
            var14 = var2;
            if (var13 instanceof LinearLayout) {
               ++var2;
               var14 = var2;
               if (this.allLayout.getFocusedChild().hashCode() == var13.hashCode()) {
                  var14 = var2;
                  break;
               }
            }

            ++var5;
            var2 = var14;
         }

         if (this.allLayout.getChildAt(var6) instanceof LinearLayout) {
            List var12 = this.listEtCache;
            var2 = var14 - 1;
            if (String.valueOf(((DeletableEditText)var12.get(var2)).getText()).length() > 0) {
               var8 = false;
            } else {
               var9 = this.allLayout;
               var5 = var6 - 1;
               if (var9.getChildAt(var5) instanceof LinearLayout) {
                  this.listEtCache.remove(var2);
                  this.allLayout.removeViewAt(var6);
                  this.selectionEditText((DeletableEditText)this.listEtCache.get(var14 - 2), false);
               } else {
                  this.allLayout.removeViewAt(var5);
                  this.selectionEditText((DeletableEditText)this.listEtCache.get(var2), false);
               }

               this.checkEditTextHideState();
            }

            return var8;
         }
      }

      return false;
   }

   public final void onPause() {
      int var2 = this.allLayout.getChildCount();

      for(int var1 = 0; var1 < var2; ++var1) {
         View var8 = this.allLayout.getChildAt(var1);
         Object var7 = var8.getTag(R.id.type);
         Objects.requireNonNull(var7, "null cannot be cast to non-null type kotlin.Int");
         if ((Integer)var7 == 2) {
            PersonalLetterItemWriteRecordBinding var9 = (PersonalLetterItemWriteRecordBinding)DataBindingUtil.findBinding(var8);
            if (var9 != null) {
               Object var10 = var9.llRecordControl.getTag(R.id.type);
               Objects.requireNonNull(var10, "null cannot be cast to non-null type kotlin.Int");
               if ((Integer)var10 == 11) {
                  long var5 = SystemClock.elapsedRealtime();
                  long var3 = var9.tvStartTime.getBase();
                  var9.tvStartTime.setTag(var5 - var3);
                  var9.tvStartTime.stop();
                  MediaPlayerHelper.INSTANCE.pauseMediaediaPlayer();
                  var9.ivRecordControl.setSelected(false);
                  var9.llRecordControl.setTag(R.id.type, 12);
               }
            }
         }
      }

   }

   public final void selectionContentLastEditTextView() {
      if (this.listEtCache.size() > 0) {
         List var1 = this.listEtCache;
         DeletableEditText var3 = (DeletableEditText)var1.get(var1.size() - 1);
         OnFocusListener var2 = this.mListener;
         if (var2 != null) {
            var2.onContentViewFocus();
         }

         var3.setFocusable(true);
         var3.setFocusableInTouchMode(true);
         var3.requestFocus();
         this.showSoft(var3);
         this.selectionEditText(var3, false);
      }

   }

   public final void setCanInsert(boolean var1) {
      this.canInsert = var1;
   }

   public final void setDatas(NoteEditBean.NoteDayThinkingBean var1) {
      Intrinsics.checkNotNullParameter(var1, "dayThinkDetailBean");
      String var7 = var1.getTitle();
      View var8;
      if (var7 != null) {
         var8 = this.allLayout.getChildAt(0);
         View var9 = var8.findViewById(R.id.et_title);
         Intrinsics.checkNotNullExpressionValue(var9, "titleView.findViewById(R.id.et_title)");
         DeletableEditText var18 = (DeletableEditText)var9;
         var18.setOnTouchListener(new RichTextEditorScrollView$$ExternalSyntheticLambda3(this));
         var18.setFocusableInTouchMode(true);
         var18.setFocusable(true);
         TextView var14 = (TextView)var8.findViewById(R.id.tvTitleLength);
         this.loadEt(var18, var7);
         StringCompanionObject var20 = StringCompanionObject.INSTANCE;
         String var21 = this.getContext().getString(R.string.formatStr_num_day_think);
         Intrinsics.checkNotNullExpressionValue(var21, "context.getString(R.stri….formatStr_num_day_think)");
         var7 = String.format(var21, Arrays.copyOf(new Object[]{var7.length(), MAX_LIMIT_TITLE_LEN}, 2));
         Intrinsics.checkNotNullExpressionValue(var7, "format(format, *args)");
         var14.setText((CharSequence)var7);
      }

      List var10 = var1.getContent();
      if (var10 != null) {
         int var5 = var10.size();
         if (var5 == 0) {
            return;
         }

         NoteEditBean.NoteDayThinkingBean.ContentBean var16 = (NoteEditBean.NoteDayThinkingBean.ContentBean)var10.get(0);
         var7 = var16.getContent();
         int var2;
         if (var16.getType() == 0) {
            var8 = this.allLayout.getChildAt(1);
            Objects.requireNonNull(var8, "null cannot be cast to non-null type android.widget.LinearLayout");
            DeletableEditText var19 = (DeletableEditText)((LinearLayout)var8).findViewById(R.id.deletableEditText);
            Intrinsics.checkNotNullExpressionValue(var19, "linearLayout?.findViewById(R.id.deletableEditText)");
            this.loadEt(var19, var7);
            var2 = 1;
         } else {
            var2 = 0;
         }

         boolean var4 = false;

         boolean var12;
         for(int var3 = var2; var3 < var5; var4 = var12) {
            NoteEditBean.NoteDayThinkingBean.ContentBean var13 = (NoteEditBean.NoteDayThinkingBean.ContentBean)var10.get(var3);
            var2 = var13.getType();
            if (var2 != 0) {
               if (var2 != 2) {
                  var12 = var4;
               } else {
                  this.insertRecord(var13.getContent(), var13.getSecond(), false);
                  var12 = true;
               }
            } else {
               CharSequence var15 = (CharSequence)var13.getContent();
               var2 = this.allLayout.getChildCount();
               boolean var6;
               if (var3 == var5 - 1) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               this.addEditTextAtIndex(var2, var15, var6);
               var12 = false;
            }

            ++var3;
         }

         if (var4) {
            this.addLastEdit((CharSequence)"");
         } else {
            DeletableEditText var17 = this.lastEditText;
            DeletableEditText var11 = var17;
            if (var17 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("lastEditText");
               var11 = null;
            }

            if (var11 != null) {
               this.selectionLastEditTextView();
            }
         }
      }

   }

   public final void setEtTitle(DeletableEditText var1) {
      this.etTitle = var1;
   }

   public final void setOnFocusListener(OnFocusListener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.mListener = var1;
   }

   public final void setOnTextWatcher(OnEditorChangeCallback var1) {
      this.mOnEditorChangeCallback = var1;
   }

   public final void setTvTitleLength(TextView var1) {
      this.tvTitleLength = var1;
   }

   public final void stopReleaseMp3() {
      MediaPlayerHelper.INSTANCE.release();
      int var2 = this.allLayout.getChildCount();

      for(int var1 = 0; var1 < var2; ++var1) {
         View var4 = this.allLayout.getChildAt(var1);
         Object var3 = var4.getTag(R.id.type);
         Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Int");
         if ((Integer)var3 == 2) {
            PersonalLetterItemWriteRecordBinding var5 = (PersonalLetterItemWriteRecordBinding)DataBindingUtil.findBinding(var4);
            if (var5 != null) {
               var5.tvStartTime.stop();
               var5.tvStartTime.setBase(SystemClock.elapsedRealtime());
               var5.llRecordControl.setTag(R.id.type, 10);
               var5.llRecordControl.setSelected(false);
               var5.ivRecordControl.setSelected(false);
               var5.tvStartTime.setTag(0);
               var5.seekBar.setProgress(0);
            }
         }
      }

   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"},
      d2 = {"Lcom/tpln/view/widget/note/RichTextEditorScrollView$Companion;", "", "()V", "MAX_LIMIT_RECORD_LEN", "", "MAX_LIMIT_TEXT_LEN", "MAX_LIMIT_TITLE_LEN", "RECORD_TYPE_BEFORE", "RECORD_TYPE_ING", "RECORD_TYPE_PAUSE", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"},
      d2 = {"Lcom/tpln/view/widget/note/RichTextEditorScrollView$OnEditorChangeCallback;", "", "afterTextChanged", "", "count", "", "onClickImgPreview", "index", "path", "", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnEditorChangeCallback {
      void afterTextChanged(int var1);

      void onClickImgPreview(int var1, String var2);
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"},
      d2 = {"Lcom/tpln/view/widget/note/RichTextEditorScrollView$OnFocusListener;", "", "onContentViewFocus", "", "onTitleViewFocus", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnFocusListener {
      void onContentViewFocus();

      void onTitleViewFocus();
   }
}
