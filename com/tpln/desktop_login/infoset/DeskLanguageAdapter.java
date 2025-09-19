package com.tpln.desktop_login.infoset;

import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.DeskLangBean;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0014¨\u0006\u000b"},
   d2 = {"Lcom/tpln/desktop_login/infoset/DeskLanguageAdapter;", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "Lcom/tpln/desktop_login/bean/DeskLangBean;", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "position", "", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DeskLanguageAdapter extends BaseQuickAdapter<DeskLangBean, BaseViewHolder> {
   public DeskLanguageAdapter() {
      super(R.layout.item_desk_set_language, (List)null, 2, (DefaultConstructorMarker)null);
   }

   protected void convert(BaseViewHolder var1, DeskLangBean var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var2, "item");
      var1.setText(R.id.tv_lang_name, (CharSequence)var2.getName());
      if (var2.isSelected()) {
         var1.setImageResource(R.id.iv_check, R.mipmap.login_ic_check_lang_selected);
      } else {
         var1.setImageResource(R.id.iv_check, R.mipmap.login_ic_check_lang_un_select);
      }

   }
}
