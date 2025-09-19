package com.tpln.view.personpage;

import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.storage.TPSKV;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tpln/view/personpage/PersonMainPageUtils;", "", "()V", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class PersonMainPageUtils {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String extra_student_id = "extra_student_id";

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"},
      d2 = {"Lcom/tpln/view/personpage/PersonMainPageUtils$Companion;", "", "()V", "extra_student_id", "", "clickToPersonPage", "", "studentId", "view_release"},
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

      public final void clickToPersonPage(String var1) {
         if (TPSKV.INSTANCE.getIsInsure()) {
            ARouter.getInstance().build("/tpcontact/main_page_is_insure").navigation();
         } else if (Intrinsics.areEqual((Object)TPSKV.INSTANCE.getStudentId(), (Object)var1)) {
            ARouter.getInstance().build("/tpcontact/main_page").navigation();
         } else if (var1 != null) {
            ARouter.getInstance().build("/tpcontact/main_page/other").withString("extra_student_id", var1).navigation();
         }

      }
   }
}
