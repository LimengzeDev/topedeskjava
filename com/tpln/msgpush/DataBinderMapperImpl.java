package com.tpln.msgpush;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.msgpush.databinding.MsgPushDialogAddWeekBindingImpl;
import com.tpln.msgpush.databinding.MsgPushDialogDeleteBindingImpl;
import com.tpln.msgpush.databinding.MsgPushDialogDisturbAddEditBindingImpl;
import com.tpln.msgpush.databinding.MsgPushDialogDisturbSetBindingImpl;
import com.tpln.msgpush.databinding.MsgPushDialogTimePickerBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_MSGPUSHDIALOGADDWEEK = 1;
   private static final int LAYOUT_MSGPUSHDIALOGDELETE = 2;
   private static final int LAYOUT_MSGPUSHDIALOGDISTURBADDEDIT = 3;
   private static final int LAYOUT_MSGPUSHDIALOGDISTURBSET = 4;
   private static final int LAYOUT_MSGPUSHDIALOGTIMEPICKER = 5;

   static {
      SparseIntArray var0 = new SparseIntArray(5);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.msg_push_dialog_add_week, 1);
      var0.put(R.layout.msg_push_dialog_delete, 2);
      var0.put(R.layout.msg_push_dialog_disturb_add_edit, 3);
      var0.put(R.layout.msg_push_dialog_disturb_set, 4);
      var0.put(R.layout.msg_push_dialog_time_picker, 5);
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(4);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
      var1.add(new com.tpln.netty.DataBinderMapperImpl());
      var1.add(new com.tpln.view.DataBinderMapperImpl());
      return var1;
   }

   public String convertBrIdToString(int var1) {
      return (String)DataBinderMapperImpl.InnerBrLookup.sKeys.get(var1);
   }

   public ViewDataBinding getDataBinder(DataBindingComponent var1, View var2, int var3) {
      var3 = INTERNAL_LAYOUT_ID_LOOKUP.get(var3);
      if (var3 > 0) {
         Object var4 = var2.getTag();
         if (var4 == null) {
            throw new RuntimeException("view must have a tag");
         }

         StringBuilder var5;
         if (var3 == 1) {
            if ("layout/msg_push_dialog_add_week_0".equals(var4)) {
               return new MsgPushDialogAddWeekBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for msg_push_dialog_add_week is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         }

         if (var3 == 2) {
            if ("layout/msg_push_dialog_delete_0".equals(var4)) {
               return new MsgPushDialogDeleteBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for msg_push_dialog_delete is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         }

         if (var3 == 3) {
            if ("layout/msg_push_dialog_disturb_add_edit_0".equals(var4)) {
               return new MsgPushDialogDisturbAddEditBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for msg_push_dialog_disturb_add_edit is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         }

         if (var3 == 4) {
            if ("layout/msg_push_dialog_disturb_set_0".equals(var4)) {
               return new MsgPushDialogDisturbSetBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for msg_push_dialog_disturb_set is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         }

         if (var3 == 5) {
            if ("layout/msg_push_dialog_time_picker_0".equals(var4)) {
               return new MsgPushDialogTimePickerBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for msg_push_dialog_time_picker is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         }
      }

      return null;
   }

   public ViewDataBinding getDataBinder(DataBindingComponent var1, View[] var2, int var3) {
      if (var2 != null && var2.length != 0 && INTERNAL_LAYOUT_ID_LOOKUP.get(var3) > 0 && var2[0].getTag() == null) {
         throw new RuntimeException("view must have a tag");
      } else {
         return null;
      }
   }

   public int getLayoutId(String var1) {
      int var2 = 0;
      if (var1 == null) {
         return 0;
      } else {
         Integer var3 = (Integer)DataBinderMapperImpl.InnerLayoutIdLookup.sKeys.get(var1);
         if (var3 != null) {
            var2 = var3;
         }

         return var2;
      }
   }

   private static class InnerBrLookup {
      static final SparseArray<String> sKeys;

      static {
         SparseArray var0 = new SparseArray(3);
         sKeys = var0;
         var0.put(0, "_all");
         var0.put(1, "itemDoubleScrollListLeft");
         var0.put(2, "listener");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(5);
         sKeys = var0;
         var0.put("layout/msg_push_dialog_add_week_0", R.layout.msg_push_dialog_add_week);
         var0.put("layout/msg_push_dialog_delete_0", R.layout.msg_push_dialog_delete);
         var0.put("layout/msg_push_dialog_disturb_add_edit_0", R.layout.msg_push_dialog_disturb_add_edit);
         var0.put("layout/msg_push_dialog_disturb_set_0", R.layout.msg_push_dialog_disturb_set);
         var0.put("layout/msg_push_dialog_time_picker_0", R.layout.msg_push_dialog_time_picker);
      }
   }
}
