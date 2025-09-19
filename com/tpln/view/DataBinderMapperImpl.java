package com.tpln.view;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.databinding.CommonLoadingDialogBindingImpl;
import com.tpln.view.databinding.DialogCommonTipsLayoutBindingImpl;
import com.tpln.view.databinding.DialogDoubleScrollListRootBindingImpl;
import com.tpln.view.databinding.DialogEnCommonTipsRootBindingImpl;
import com.tpln.view.databinding.DialogLandscapeGameChildOneBindingImpl;
import com.tpln.view.databinding.DialogLandscapeGameChildOneBindingLandImpl;
import com.tpln.view.databinding.DialogLandscapeGameChildTwoBindingImpl;
import com.tpln.view.databinding.DialogLandscapeGameChildTwoBindingLandImpl;
import com.tpln.view.databinding.DialogLoadingLayoutBindingImpl;
import com.tpln.view.databinding.DialogMedTipsRootBindingImpl;
import com.tpln.view.databinding.DialogMedWebGameAbnormalExitBindingImpl;
import com.tpln.view.databinding.DialogMedWebGameDubAbnormalExitBindingImpl;
import com.tpln.view.databinding.DialogNormalLayoutBindingImpl;
import com.tpln.view.databinding.DialogTipsWithPictureBindingImpl;
import com.tpln.view.databinding.ItemDoubleScrollListLeftBindingImpl;
import com.tpln.view.databinding.ItemDoubleScrollListRightBindingImpl;
import com.tpln.view.databinding.MedSkipDialogBindingImpl;
import com.tpln.view.databinding.MedSkipDialogLandBindingImpl;
import com.tpln.view.databinding.PersonalDaythinkDetailItemDetailHeaderBindingImpl;
import com.tpln.view.databinding.PersonalLetterItemWriteRecordBindingImpl;
import com.tpln.view.databinding.UserLetterFragmentRecordingBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_COMMONLOADINGDIALOG = 1;
   private static final int LAYOUT_DIALOGCOMMONTIPSLAYOUT = 2;
   private static final int LAYOUT_DIALOGDOUBLESCROLLLISTROOT = 3;
   private static final int LAYOUT_DIALOGENCOMMONTIPSROOT = 4;
   private static final int LAYOUT_DIALOGLANDSCAPEGAMECHILDONE = 5;
   private static final int LAYOUT_DIALOGLANDSCAPEGAMECHILDTWO = 6;
   private static final int LAYOUT_DIALOGLOADINGLAYOUT = 7;
   private static final int LAYOUT_DIALOGMEDTIPSROOT = 8;
   private static final int LAYOUT_DIALOGMEDWEBGAMEABNORMALEXIT = 9;
   private static final int LAYOUT_DIALOGMEDWEBGAMEDUBABNORMALEXIT = 10;
   private static final int LAYOUT_DIALOGNORMALLAYOUT = 11;
   private static final int LAYOUT_DIALOGTIPSWITHPICTURE = 12;
   private static final int LAYOUT_ITEMDOUBLESCROLLLISTLEFT = 13;
   private static final int LAYOUT_ITEMDOUBLESCROLLLISTRIGHT = 14;
   private static final int LAYOUT_MEDSKIPDIALOG = 15;
   private static final int LAYOUT_MEDSKIPDIALOGLAND = 16;
   private static final int LAYOUT_PERSONALDAYTHINKDETAILITEMDETAILHEADER = 17;
   private static final int LAYOUT_PERSONALLETTERITEMWRITERECORD = 18;
   private static final int LAYOUT_USERLETTERFRAGMENTRECORDING = 19;

   static {
      SparseIntArray var0 = new SparseIntArray(19);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.common_loading_dialog, 1);
      var0.put(R.layout.dialog_common_tips_layout, 2);
      var0.put(R.layout.dialog_double_scroll_list_root, 3);
      var0.put(R.layout.dialog_en_common_tips_root, 4);
      var0.put(R.layout.dialog_landscape_game_child_one, 5);
      var0.put(R.layout.dialog_landscape_game_child_two, 6);
      var0.put(R.layout.dialog_loading_layout, 7);
      var0.put(R.layout.dialog_med_tips_root, 8);
      var0.put(R.layout.dialog_med_web_game_abnormal_exit, 9);
      var0.put(R.layout.dialog_med_web_game_dub_abnormal_exit, 10);
      var0.put(R.layout.dialog_normal_layout, 11);
      var0.put(R.layout.dialog_tips_with_picture, 12);
      var0.put(R.layout.item_double_scroll_list_left, 13);
      var0.put(R.layout.item_double_scroll_list_right, 14);
      var0.put(R.layout.med_skip_dialog, 15);
      var0.put(R.layout.med_skip_dialog_land, 16);
      var0.put(R.layout.personal_daythink_detail_item_detail_header, 17);
      var0.put(R.layout.personal_letter_item_write_record, 18);
      var0.put(R.layout.user_letter_fragment_recording, 19);
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(2);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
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
         switch (var3) {
            case 1:
               if ("layout/common_loading_dialog_0".equals(var4)) {
                  return new CommonLoadingDialogBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for common_loading_dialog is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 2:
               if ("layout/dialog_common_tips_layout_0".equals(var4)) {
                  return new DialogCommonTipsLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_common_tips_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 3:
               if ("layout/dialog_double_scroll_list_root_0".equals(var4)) {
                  return new DialogDoubleScrollListRootBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_double_scroll_list_root is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 4:
               if ("layout/dialog_en_common_tips_root_0".equals(var4)) {
                  return new DialogEnCommonTipsRootBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_en_common_tips_root is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 5:
               if ("layout-land/dialog_landscape_game_child_one_0".equals(var4)) {
                  return new DialogLandscapeGameChildOneBindingLandImpl(var1, var2);
               }

               if ("layout/dialog_landscape_game_child_one_0".equals(var4)) {
                  return new DialogLandscapeGameChildOneBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_landscape_game_child_one is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 6:
               if ("layout-land/dialog_landscape_game_child_two_0".equals(var4)) {
                  return new DialogLandscapeGameChildTwoBindingLandImpl(var1, var2);
               }

               if ("layout/dialog_landscape_game_child_two_0".equals(var4)) {
                  return new DialogLandscapeGameChildTwoBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_landscape_game_child_two is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 7:
               if ("layout/dialog_loading_layout_0".equals(var4)) {
                  return new DialogLoadingLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_loading_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 8:
               if ("layout/dialog_med_tips_root_0".equals(var4)) {
                  return new DialogMedTipsRootBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_med_tips_root is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 9:
               if ("layout/dialog_med_web_game_abnormal_exit_0".equals(var4)) {
                  return new DialogMedWebGameAbnormalExitBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_med_web_game_abnormal_exit is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 10:
               if ("layout/dialog_med_web_game_dub_abnormal_exit_0".equals(var4)) {
                  return new DialogMedWebGameDubAbnormalExitBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_med_web_game_dub_abnormal_exit is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 11:
               if ("layout/dialog_normal_layout_0".equals(var4)) {
                  return new DialogNormalLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_normal_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 12:
               if ("layout/dialog_tips_with_picture_0".equals(var4)) {
                  return new DialogTipsWithPictureBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_tips_with_picture is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 13:
               if ("layout/item_double_scroll_list_left_0".equals(var4)) {
                  return new ItemDoubleScrollListLeftBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for item_double_scroll_list_left is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 14:
               if ("layout/item_double_scroll_list_right_0".equals(var4)) {
                  return new ItemDoubleScrollListRightBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for item_double_scroll_list_right is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 15:
               if ("layout/med_skip_dialog_0".equals(var4)) {
                  return new MedSkipDialogBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for med_skip_dialog is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 16:
               if ("layout/med_skip_dialog_land_0".equals(var4)) {
                  return new MedSkipDialogLandBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for med_skip_dialog_land is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 17:
               if ("layout/personal_daythink_detail_item_detail_header_0".equals(var4)) {
                  return new PersonalDaythinkDetailItemDetailHeaderBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for personal_daythink_detail_item_detail_header is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 18:
               if ("layout/personal_letter_item_write_record_0".equals(var4)) {
                  return new PersonalLetterItemWriteRecordBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for personal_letter_item_write_record is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 19:
               if ("layout/user_letter_fragment_recording_0".equals(var4)) {
                  return new UserLetterFragmentRecordingBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for user_letter_fragment_recording is invalid. Received: ");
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
         HashMap var0 = new HashMap(21);
         sKeys = var0;
         var0.put("layout/common_loading_dialog_0", R.layout.common_loading_dialog);
         var0.put("layout/dialog_common_tips_layout_0", R.layout.dialog_common_tips_layout);
         var0.put("layout/dialog_double_scroll_list_root_0", R.layout.dialog_double_scroll_list_root);
         var0.put("layout/dialog_en_common_tips_root_0", R.layout.dialog_en_common_tips_root);
         var0.put("layout-land/dialog_landscape_game_child_one_0", R.layout.dialog_landscape_game_child_one);
         var0.put("layout/dialog_landscape_game_child_one_0", R.layout.dialog_landscape_game_child_one);
         var0.put("layout-land/dialog_landscape_game_child_two_0", R.layout.dialog_landscape_game_child_two);
         var0.put("layout/dialog_landscape_game_child_two_0", R.layout.dialog_landscape_game_child_two);
         var0.put("layout/dialog_loading_layout_0", R.layout.dialog_loading_layout);
         var0.put("layout/dialog_med_tips_root_0", R.layout.dialog_med_tips_root);
         var0.put("layout/dialog_med_web_game_abnormal_exit_0", R.layout.dialog_med_web_game_abnormal_exit);
         var0.put("layout/dialog_med_web_game_dub_abnormal_exit_0", R.layout.dialog_med_web_game_dub_abnormal_exit);
         var0.put("layout/dialog_normal_layout_0", R.layout.dialog_normal_layout);
         var0.put("layout/dialog_tips_with_picture_0", R.layout.dialog_tips_with_picture);
         var0.put("layout/item_double_scroll_list_left_0", R.layout.item_double_scroll_list_left);
         var0.put("layout/item_double_scroll_list_right_0", R.layout.item_double_scroll_list_right);
         var0.put("layout/med_skip_dialog_0", R.layout.med_skip_dialog);
         var0.put("layout/med_skip_dialog_land_0", R.layout.med_skip_dialog_land);
         var0.put("layout/personal_daythink_detail_item_detail_header_0", R.layout.personal_daythink_detail_item_detail_header);
         var0.put("layout/personal_letter_item_write_record_0", R.layout.personal_letter_item_write_record);
         var0.put("layout/user_letter_fragment_recording_0", R.layout.user_letter_fragment_recording);
      }
   }
}
