package com.tpln.clauncher;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.databinding.ActivityAboutInfoBindingImpl;
import com.tpln.clauncher.databinding.ActivityAccountInfoBindingImpl;
import com.tpln.clauncher.databinding.ActivityAddDailyPlanBindingImpl;
import com.tpln.clauncher.databinding.ActivityAddEnReadWeekPlanBindingImpl;
import com.tpln.clauncher.databinding.ActivityAddReadingWeekPlanBindingImpl;
import com.tpln.clauncher.databinding.ActivityAddWeekPlanBindingImpl;
import com.tpln.clauncher.databinding.ActivityAgreementBindingImpl;
import com.tpln.clauncher.databinding.ActivityChangePortraitBindingImpl;
import com.tpln.clauncher.databinding.ActivityClearCacheBindingImpl;
import com.tpln.clauncher.databinding.ActivityContactAiBindingImpl;
import com.tpln.clauncher.databinding.ActivityContactInfoBindingImpl;
import com.tpln.clauncher.databinding.ActivityDailyPlanHomeBindingImpl;
import com.tpln.clauncher.databinding.ActivityMainBindingImpl;
import com.tpln.clauncher.databinding.ActivityPersonCenterBindingImpl;
import com.tpln.clauncher.databinding.ActivityPlanHomeBindingImpl;
import com.tpln.clauncher.databinding.ActivityPswSetBindingImpl;
import com.tpln.clauncher.databinding.DialogAlarmMusicBindingImpl;
import com.tpln.clauncher.databinding.DialogAlarmTimeBindingImpl;
import com.tpln.clauncher.databinding.DialogAllWeekPlanBindingImpl;
import com.tpln.clauncher.databinding.DialogClockInCancelBindingImpl;
import com.tpln.clauncher.databinding.DialogClockInCancelWithNoteBindingImpl;
import com.tpln.clauncher.databinding.DialogClockInEditBindingImpl;
import com.tpln.clauncher.databinding.DialogClockInResultBindingImpl;
import com.tpln.clauncher.databinding.DialogConfirmBindingImpl;
import com.tpln.clauncher.databinding.DialogDailyPlanDeleteBindingImpl;
import com.tpln.clauncher.databinding.DialogDeprecatedBindingImpl;
import com.tpln.clauncher.databinding.DialogIconRepositoryBindingImpl;
import com.tpln.clauncher.databinding.DialogItemClockinResultBindingImpl;
import com.tpln.clauncher.databinding.DialogNotificationBindingImpl;
import com.tpln.clauncher.databinding.DialogPlanRepositoryBindingImpl;
import com.tpln.clauncher.databinding.DialogPlantContentAdjustBindingImpl;
import com.tpln.clauncher.databinding.DialogPswEditBindingImpl;
import com.tpln.clauncher.databinding.DialogRepeatPlanEditBindingImpl;
import com.tpln.clauncher.databinding.DialogSelectRepeatBindingImpl;
import com.tpln.clauncher.databinding.DialogTimeSelectBindingImpl;
import com.tpln.clauncher.databinding.DialogTimeSelectionBindingImpl;
import com.tpln.clauncher.databinding.FooterWeekBookVisualDetailBindingImpl;
import com.tpln.clauncher.databinding.FooterWeekPlanBookEditBindingImpl;
import com.tpln.clauncher.databinding.FooterWeekPlanDetailBindingImpl;
import com.tpln.clauncher.databinding.FooterWeekPlanEditBindingImpl;
import com.tpln.clauncher.databinding.FragmentApplicationBindingImpl;
import com.tpln.clauncher.databinding.FragmentDailyPlanListBindingImpl;
import com.tpln.clauncher.databinding.FragmentHistoryPlanBindingImpl;
import com.tpln.clauncher.databinding.FragmentPlanContentSelectBindingImpl;
import com.tpln.clauncher.databinding.FragmentPlanWarehouseBindingImpl;
import com.tpln.clauncher.databinding.FragmentPlanWeekBindingImpl;
import com.tpln.clauncher.databinding.FragmentTimeCalendarBindingImpl;
import com.tpln.clauncher.databinding.ItemAccountListInfoBindingImpl;
import com.tpln.clauncher.databinding.ItemAccountModuleInfoBindingImpl;
import com.tpln.clauncher.databinding.ItemAlarmMusicBindingImpl;
import com.tpln.clauncher.databinding.ItemAppBindingImpl;
import com.tpln.clauncher.databinding.ItemCalendarBindingImpl;
import com.tpln.clauncher.databinding.ItemConcretePlanBindingImpl;
import com.tpln.clauncher.databinding.ItemDayInWeekBindingImpl;
import com.tpln.clauncher.databinding.ItemNotificationLayoutBindingImpl;
import com.tpln.clauncher.databinding.ItemPlanContentSelectBindingImpl;
import com.tpln.clauncher.databinding.ItemPlanContentSourceSelectBindingImpl;
import com.tpln.clauncher.databinding.ItemPlanTitleBindingImpl;
import com.tpln.clauncher.databinding.ItemPlanWeekSourceCnBindingImpl;
import com.tpln.clauncher.databinding.ItemPlantContentAdjustBindingImpl;
import com.tpln.clauncher.databinding.ItemPortraitBindingImpl;
import com.tpln.clauncher.databinding.ItemProductListBindingImpl;
import com.tpln.clauncher.databinding.ItemWeekPlanCnBindingImpl;
import com.tpln.clauncher.databinding.ItemWeekPlanEditBindingImpl;
import com.tpln.clauncher.databinding.LauncherCommentViewPopBindingImpl;
import com.tpln.clauncher.databinding.LauncherDialogCommentMessageBindingImpl;
import com.tpln.clauncher.databinding.LauncherDialogConfirmBindingImpl;
import com.tpln.clauncher.databinding.LauncherDialogTimeSelectorBindingImpl;
import com.tpln.clauncher.databinding.LauncherDialogWeekPlantConfirmBindingImpl;
import com.tpln.clauncher.databinding.LauncherItemTimeDayBindingImpl;
import com.tpln.clauncher.databinding.LauncherItemTimeMonthBindingImpl;
import com.tpln.clauncher.databinding.LauncherItemWeekPlantCommentBindingImpl;
import com.tpln.clauncher.databinding.LauncherRemindViewPopBindingImpl;
import com.tpln.clauncher.databinding.LauncherToastWeekCalendarBindingImpl;
import com.tpln.clauncher.databinding.LayoutAddWeekPlanEngBindingImpl;
import com.tpln.clauncher.databinding.LayoutAddWeekPlanTextwinBindingImpl;
import com.tpln.clauncher.databinding.LayoutAppItemAllBindingImpl;
import com.tpln.clauncher.databinding.LayoutDialogTitleBindingImpl;
import com.tpln.clauncher.databinding.MainItemDailyPlanBindingImpl;
import com.tpln.clauncher.databinding.MainItemDoneDailyPlanBindingImpl;
import com.tpln.clauncher.databinding.ViewPopBindingImpl;
import com.tpln.clauncher.databinding.ViewTimeLineBindingImpl;
import com.tpln.clauncher.databinding.ViewTimePointBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_ACTIVITYABOUTINFO = 1;
   private static final int LAYOUT_ACTIVITYACCOUNTINFO = 2;
   private static final int LAYOUT_ACTIVITYADDDAILYPLAN = 3;
   private static final int LAYOUT_ACTIVITYADDENREADWEEKPLAN = 4;
   private static final int LAYOUT_ACTIVITYADDREADINGWEEKPLAN = 5;
   private static final int LAYOUT_ACTIVITYADDWEEKPLAN = 6;
   private static final int LAYOUT_ACTIVITYAGREEMENT = 7;
   private static final int LAYOUT_ACTIVITYCHANGEPORTRAIT = 8;
   private static final int LAYOUT_ACTIVITYCLEARCACHE = 9;
   private static final int LAYOUT_ACTIVITYCONTACTAI = 10;
   private static final int LAYOUT_ACTIVITYCONTACTINFO = 11;
   private static final int LAYOUT_ACTIVITYDAILYPLANHOME = 12;
   private static final int LAYOUT_ACTIVITYMAIN = 13;
   private static final int LAYOUT_ACTIVITYPERSONCENTER = 14;
   private static final int LAYOUT_ACTIVITYPLANHOME = 15;
   private static final int LAYOUT_ACTIVITYPSWSET = 16;
   private static final int LAYOUT_DIALOGALARMMUSIC = 17;
   private static final int LAYOUT_DIALOGALARMTIME = 18;
   private static final int LAYOUT_DIALOGALLWEEKPLAN = 19;
   private static final int LAYOUT_DIALOGCLOCKINCANCEL = 20;
   private static final int LAYOUT_DIALOGCLOCKINCANCELWITHNOTE = 21;
   private static final int LAYOUT_DIALOGCLOCKINEDIT = 22;
   private static final int LAYOUT_DIALOGCLOCKINRESULT = 23;
   private static final int LAYOUT_DIALOGCONFIRM = 24;
   private static final int LAYOUT_DIALOGDAILYPLANDELETE = 25;
   private static final int LAYOUT_DIALOGDEPRECATED = 26;
   private static final int LAYOUT_DIALOGICONREPOSITORY = 27;
   private static final int LAYOUT_DIALOGITEMCLOCKINRESULT = 28;
   private static final int LAYOUT_DIALOGNOTIFICATION = 29;
   private static final int LAYOUT_DIALOGPLANREPOSITORY = 30;
   private static final int LAYOUT_DIALOGPLANTCONTENTADJUST = 31;
   private static final int LAYOUT_DIALOGPSWEDIT = 32;
   private static final int LAYOUT_DIALOGREPEATPLANEDIT = 33;
   private static final int LAYOUT_DIALOGSELECTREPEAT = 34;
   private static final int LAYOUT_DIALOGTIMESELECT = 35;
   private static final int LAYOUT_DIALOGTIMESELECTION = 36;
   private static final int LAYOUT_FOOTERWEEKBOOKVISUALDETAIL = 37;
   private static final int LAYOUT_FOOTERWEEKPLANBOOKEDIT = 38;
   private static final int LAYOUT_FOOTERWEEKPLANDETAIL = 39;
   private static final int LAYOUT_FOOTERWEEKPLANEDIT = 40;
   private static final int LAYOUT_FRAGMENTAPPLICATION = 41;
   private static final int LAYOUT_FRAGMENTDAILYPLANLIST = 42;
   private static final int LAYOUT_FRAGMENTHISTORYPLAN = 43;
   private static final int LAYOUT_FRAGMENTPLANCONTENTSELECT = 44;
   private static final int LAYOUT_FRAGMENTPLANWAREHOUSE = 45;
   private static final int LAYOUT_FRAGMENTPLANWEEK = 46;
   private static final int LAYOUT_FRAGMENTTIMECALENDAR = 47;
   private static final int LAYOUT_ITEMACCOUNTLISTINFO = 48;
   private static final int LAYOUT_ITEMACCOUNTMODULEINFO = 49;
   private static final int LAYOUT_ITEMALARMMUSIC = 50;
   private static final int LAYOUT_ITEMAPP = 51;
   private static final int LAYOUT_ITEMCALENDAR = 52;
   private static final int LAYOUT_ITEMCONCRETEPLAN = 53;
   private static final int LAYOUT_ITEMDAYINWEEK = 54;
   private static final int LAYOUT_ITEMNOTIFICATIONLAYOUT = 55;
   private static final int LAYOUT_ITEMPLANCONTENTSELECT = 56;
   private static final int LAYOUT_ITEMPLANCONTENTSOURCESELECT = 57;
   private static final int LAYOUT_ITEMPLANTCONTENTADJUST = 60;
   private static final int LAYOUT_ITEMPLANTITLE = 58;
   private static final int LAYOUT_ITEMPLANWEEKSOURCECN = 59;
   private static final int LAYOUT_ITEMPORTRAIT = 61;
   private static final int LAYOUT_ITEMPRODUCTLIST = 62;
   private static final int LAYOUT_ITEMWEEKPLANCN = 63;
   private static final int LAYOUT_ITEMWEEKPLANEDIT = 64;
   private static final int LAYOUT_LAUNCHERCOMMENTVIEWPOP = 65;
   private static final int LAYOUT_LAUNCHERDIALOGCOMMENTMESSAGE = 66;
   private static final int LAYOUT_LAUNCHERDIALOGCONFIRM = 67;
   private static final int LAYOUT_LAUNCHERDIALOGTIMESELECTOR = 68;
   private static final int LAYOUT_LAUNCHERDIALOGWEEKPLANTCONFIRM = 69;
   private static final int LAYOUT_LAUNCHERITEMTIMEDAY = 70;
   private static final int LAYOUT_LAUNCHERITEMTIMEMONTH = 71;
   private static final int LAYOUT_LAUNCHERITEMWEEKPLANTCOMMENT = 72;
   private static final int LAYOUT_LAUNCHERREMINDVIEWPOP = 73;
   private static final int LAYOUT_LAUNCHERTOASTWEEKCALENDAR = 74;
   private static final int LAYOUT_LAYOUTADDWEEKPLANENG = 75;
   private static final int LAYOUT_LAYOUTADDWEEKPLANTEXTWIN = 76;
   private static final int LAYOUT_LAYOUTAPPITEMALL = 77;
   private static final int LAYOUT_LAYOUTDIALOGTITLE = 78;
   private static final int LAYOUT_MAINITEMDAILYPLAN = 79;
   private static final int LAYOUT_MAINITEMDONEDAILYPLAN = 80;
   private static final int LAYOUT_VIEWPOP = 81;
   private static final int LAYOUT_VIEWTIMELINE = 82;
   private static final int LAYOUT_VIEWTIMEPOINT = 83;

   static {
      SparseIntArray var0 = new SparseIntArray(83);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(2131492893, 1);
      var0.put(2131492894, 2);
      var0.put(2131492895, 3);
      var0.put(2131492896, 4);
      var0.put(2131492897, 5);
      var0.put(2131492898, 6);
      var0.put(2131492899, 7);
      var0.put(2131492901, 8);
      var0.put(2131492903, 9);
      var0.put(2131492904, 10);
      var0.put(2131492905, 11);
      var0.put(2131492907, 12);
      var0.put(2131492915, 13);
      var0.put(2131492917, 14);
      var0.put(2131492918, 15);
      var0.put(2131492919, 16);
      var0.put(2131492954, 17);
      var0.put(2131492955, 18);
      var0.put(2131492957, 19);
      var0.put(2131492959, 20);
      var0.put(2131492960, 21);
      var0.put(2131492961, 22);
      var0.put(2131492962, 23);
      var0.put(2131492964, 24);
      var0.put(2131492965, 25);
      var0.put(2131492966, 26);
      var0.put(2131492982, 27);
      var0.put(2131492983, 28);
      var0.put(2131492991, 29);
      var0.put(2131492993, 30);
      var0.put(2131492994, 31);
      var0.put(2131492995, 32);
      var0.put(2131492997, 33);
      var0.put(2131493002, 34);
      var0.put(2131493003, 35);
      var0.put(2131493004, 36);
      var0.put(2131493015, 37);
      var0.put(2131493016, 38);
      var0.put(2131493017, 39);
      var0.put(2131493018, 40);
      var0.put(2131493019, 41);
      var0.put(2131493025, 42);
      var0.put(2131493027, 43);
      var0.put(2131493028, 44);
      var0.put(2131493029, 45);
      var0.put(2131493030, 46);
      var0.put(2131493036, 47);
      var0.put(2131493039, 48);
      var0.put(2131493040, 49);
      var0.put(2131493041, 50);
      var0.put(2131493042, 51);
      var0.put(2131493043, 52);
      var0.put(2131493044, 53);
      var0.put(2131493047, 54);
      var0.put(2131493059, 55);
      var0.put(2131493060, 56);
      var0.put(2131493061, 57);
      var0.put(2131493062, 58);
      var0.put(2131493063, 59);
      var0.put(2131493064, 60);
      var0.put(2131493065, 61);
      var0.put(2131493066, 62);
      var0.put(2131493068, 63);
      var0.put(2131493069, 64);
      var0.put(2131493070, 65);
      var0.put(2131493071, 66);
      var0.put(2131493072, 67);
      var0.put(2131493073, 68);
      var0.put(2131493074, 69);
      var0.put(2131493075, 70);
      var0.put(2131493076, 71);
      var0.put(2131493077, 72);
      var0.put(2131493078, 73);
      var0.put(2131493079, 74);
      var0.put(2131493080, 75);
      var0.put(2131493081, 76);
      var0.put(2131493082, 77);
      var0.put(2131493085, 78);
      var0.put(2131493091, 79);
      var0.put(2131493092, 80);
      var0.put(2131493202, 81);
      var0.put(2131493205, 82);
      var0.put(2131493206, 83);
   }

   private final ViewDataBinding internalGetViewDataBinding0(DataBindingComponent var1, View var2, int var3, Object var4) {
      StringBuilder var5;
      switch (var3) {
         case 1:
            if ("layout/activity_about_info_0".equals(var4)) {
               return new ActivityAboutInfoBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_about_info is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 2:
            if ("layout/activity_account_info_0".equals(var4)) {
               return new ActivityAccountInfoBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_account_info is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 3:
            if ("layout/activity_add_daily_plan_0".equals(var4)) {
               return new ActivityAddDailyPlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_add_daily_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 4:
            if ("layout/activity_add_en_read_week_plan_0".equals(var4)) {
               return new ActivityAddEnReadWeekPlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_add_en_read_week_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 5:
            if ("layout/activity_add_reading_week_plan_0".equals(var4)) {
               return new ActivityAddReadingWeekPlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_add_reading_week_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 6:
            if ("layout/activity_add_week_plan_0".equals(var4)) {
               return new ActivityAddWeekPlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_add_week_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 7:
            if ("layout/activity_agreement_0".equals(var4)) {
               return new ActivityAgreementBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_agreement is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 8:
            if ("layout/activity_change_portrait_0".equals(var4)) {
               return new ActivityChangePortraitBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_change_portrait is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 9:
            if ("layout/activity_clear_cache_0".equals(var4)) {
               return new ActivityClearCacheBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_clear_cache is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 10:
            if ("layout/activity_contact_ai_0".equals(var4)) {
               return new ActivityContactAiBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_contact_ai is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 11:
            if ("layout/activity_contact_info_0".equals(var4)) {
               return new ActivityContactInfoBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_contact_info is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 12:
            if ("layout/activity_daily_plan_home_0".equals(var4)) {
               return new ActivityDailyPlanHomeBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_daily_plan_home is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 13:
            if ("layout/activity_main_0".equals(var4)) {
               return new ActivityMainBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_main is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 14:
            if ("layout/activity_person_center_0".equals(var4)) {
               return new ActivityPersonCenterBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_person_center is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 15:
            if ("layout/activity_plan_home_0".equals(var4)) {
               return new ActivityPlanHomeBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_plan_home is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 16:
            if ("layout/activity_psw_set_0".equals(var4)) {
               return new ActivityPswSetBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for activity_psw_set is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 17:
            if ("layout/dialog_alarm_music_0".equals(var4)) {
               return new DialogAlarmMusicBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_alarm_music is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 18:
            if ("layout/dialog_alarm_time_0".equals(var4)) {
               return new DialogAlarmTimeBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_alarm_time is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 19:
            if ("layout/dialog_all_week_plan_0".equals(var4)) {
               return new DialogAllWeekPlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_all_week_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 20:
            if ("layout/dialog_clock_in_cancel_0".equals(var4)) {
               return new DialogClockInCancelBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_clock_in_cancel is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 21:
            if ("layout/dialog_clock_in_cancel_with_note_0".equals(var4)) {
               return new DialogClockInCancelWithNoteBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_clock_in_cancel_with_note is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 22:
            if ("layout/dialog_clock_in_edit_0".equals(var4)) {
               return new DialogClockInEditBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_clock_in_edit is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 23:
            if ("layout/dialog_clock_in_result_0".equals(var4)) {
               return new DialogClockInResultBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_clock_in_result is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 24:
            if ("layout/dialog_confirm_0".equals(var4)) {
               return new DialogConfirmBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_confirm is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 25:
            if ("layout/dialog_daily_plan_delete_0".equals(var4)) {
               return new DialogDailyPlanDeleteBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_daily_plan_delete is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 26:
            if ("layout/dialog_deprecated_0".equals(var4)) {
               return new DialogDeprecatedBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_deprecated is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 27:
            if ("layout/dialog_icon_repository_0".equals(var4)) {
               return new DialogIconRepositoryBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_icon_repository is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 28:
            if ("layout/dialog_item_clockin_result_0".equals(var4)) {
               return new DialogItemClockinResultBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_item_clockin_result is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 29:
            if ("layout/dialog_notification_0".equals(var4)) {
               return new DialogNotificationBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_notification is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 30:
            if ("layout/dialog_plan_repository_0".equals(var4)) {
               return new DialogPlanRepositoryBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_plan_repository is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 31:
            if ("layout/dialog_plant_content_adjust_0".equals(var4)) {
               return new DialogPlantContentAdjustBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_plant_content_adjust is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 32:
            if ("layout/dialog_psw_edit_0".equals(var4)) {
               return new DialogPswEditBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_psw_edit is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 33:
            if ("layout/dialog_repeat_plan_edit_0".equals(var4)) {
               return new DialogRepeatPlanEditBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_repeat_plan_edit is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 34:
            if ("layout/dialog_select_repeat_0".equals(var4)) {
               return new DialogSelectRepeatBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_select_repeat is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 35:
            if ("layout/dialog_time_select_0".equals(var4)) {
               return new DialogTimeSelectBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_time_select is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 36:
            if ("layout/dialog_time_selection_0".equals(var4)) {
               return new DialogTimeSelectionBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for dialog_time_selection is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 37:
            if ("layout/footer_week_book_visual_detail_0".equals(var4)) {
               return new FooterWeekBookVisualDetailBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for footer_week_book_visual_detail is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 38:
            if ("layout/footer_week_plan_book_edit_0".equals(var4)) {
               return new FooterWeekPlanBookEditBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for footer_week_plan_book_edit is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 39:
            if ("layout/footer_week_plan_detail_0".equals(var4)) {
               return new FooterWeekPlanDetailBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for footer_week_plan_detail is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 40:
            if ("layout/footer_week_plan_edit_0".equals(var4)) {
               return new FooterWeekPlanEditBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for footer_week_plan_edit is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 41:
            if ("layout/fragment_application_0".equals(var4)) {
               return new FragmentApplicationBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for fragment_application is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 42:
            if ("layout/fragment_daily_plan_list_0".equals(var4)) {
               return new FragmentDailyPlanListBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for fragment_daily_plan_list is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 43:
            if ("layout/fragment_history_plan_0".equals(var4)) {
               return new FragmentHistoryPlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for fragment_history_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 44:
            if ("layout/fragment_plan_content_select_0".equals(var4)) {
               return new FragmentPlanContentSelectBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for fragment_plan_content_select is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 45:
            if ("layout/fragment_plan_warehouse_0".equals(var4)) {
               return new FragmentPlanWarehouseBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for fragment_plan_warehouse is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 46:
            if ("layout/fragment_plan_week_0".equals(var4)) {
               return new FragmentPlanWeekBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for fragment_plan_week is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 47:
            if ("layout/fragment_time_calendar_0".equals(var4)) {
               return new FragmentTimeCalendarBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for fragment_time_calendar is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 48:
            if ("layout/item_account_list_info_0".equals(var4)) {
               return new ItemAccountListInfoBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_account_list_info is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 49:
            if ("layout/item_account_module_info_0".equals(var4)) {
               return new ItemAccountModuleInfoBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_account_module_info is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 50:
            if ("layout/item_alarm_music_0".equals(var4)) {
               return new ItemAlarmMusicBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_alarm_music is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         default:
            return null;
      }
   }

   private final ViewDataBinding internalGetViewDataBinding1(DataBindingComponent var1, View var2, int var3, Object var4) {
      StringBuilder var5;
      switch (var3) {
         case 51:
            if ("layout/item_app_0".equals(var4)) {
               return new ItemAppBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_app is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 52:
            if ("layout/item_calendar_0".equals(var4)) {
               return new ItemCalendarBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_calendar is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 53:
            if ("layout/item_concrete_plan_0".equals(var4)) {
               return new ItemConcretePlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_concrete_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 54:
            if ("layout/item_day_in_week_0".equals(var4)) {
               return new ItemDayInWeekBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_day_in_week is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 55:
            if ("layout/item_notification_layout_0".equals(var4)) {
               return new ItemNotificationLayoutBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_notification_layout is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 56:
            if ("layout/item_plan_content_select_0".equals(var4)) {
               return new ItemPlanContentSelectBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_plan_content_select is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 57:
            if ("layout/item_plan_content_source_select_0".equals(var4)) {
               return new ItemPlanContentSourceSelectBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_plan_content_source_select is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 58:
            if ("layout/item_plan_title_0".equals(var4)) {
               return new ItemPlanTitleBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_plan_title is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 59:
            if ("layout/item_plan_week_source_cn_0".equals(var4)) {
               return new ItemPlanWeekSourceCnBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_plan_week_source_cn is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 60:
            if ("layout/item_plant_content_adjust_0".equals(var4)) {
               return new ItemPlantContentAdjustBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_plant_content_adjust is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 61:
            if ("layout/item_portrait_0".equals(var4)) {
               return new ItemPortraitBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_portrait is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 62:
            if ("layout/item_product_list_0".equals(var4)) {
               return new ItemProductListBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_product_list is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 63:
            if ("layout/item_week_plan_cn_0".equals(var4)) {
               return new ItemWeekPlanCnBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_week_plan_cn is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 64:
            if ("layout/item_week_plan_edit_0".equals(var4)) {
               return new ItemWeekPlanEditBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for item_week_plan_edit is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 65:
            if ("layout/launcher_comment_view_pop_0".equals(var4)) {
               return new LauncherCommentViewPopBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_comment_view_pop is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 66:
            if ("layout/launcher_dialog_comment_message_0".equals(var4)) {
               return new LauncherDialogCommentMessageBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_dialog_comment_message is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 67:
            if ("layout/launcher_dialog_confirm_0".equals(var4)) {
               return new LauncherDialogConfirmBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_dialog_confirm is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 68:
            if ("layout/launcher_dialog_time_selector_0".equals(var4)) {
               return new LauncherDialogTimeSelectorBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_dialog_time_selector is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 69:
            if ("layout/launcher_dialog_week_plant_confirm_0".equals(var4)) {
               return new LauncherDialogWeekPlantConfirmBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_dialog_week_plant_confirm is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 70:
            if ("layout/launcher_item_time_day_0".equals(var4)) {
               return new LauncherItemTimeDayBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_item_time_day is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 71:
            if ("layout/launcher_item_time_month_0".equals(var4)) {
               return new LauncherItemTimeMonthBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_item_time_month is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 72:
            if ("layout/launcher_item_week_plant_comment_0".equals(var4)) {
               return new LauncherItemWeekPlantCommentBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_item_week_plant_comment is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 73:
            if ("layout/launcher_remind_view_pop_0".equals(var4)) {
               return new LauncherRemindViewPopBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_remind_view_pop is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 74:
            if ("layout/launcher_toast_week_calendar_0".equals(var4)) {
               return new LauncherToastWeekCalendarBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for launcher_toast_week_calendar is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 75:
            if ("layout/layout_add_week_plan_eng_0".equals(var4)) {
               return new LayoutAddWeekPlanEngBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for layout_add_week_plan_eng is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 76:
            if ("layout/layout_add_week_plan_textwin_0".equals(var4)) {
               return new LayoutAddWeekPlanTextwinBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for layout_add_week_plan_textwin is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 77:
            if ("layout/layout_app_item_all_0".equals(var4)) {
               return new LayoutAppItemAllBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for layout_app_item_all is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 78:
            if ("layout/layout_dialog_title_0".equals(var4)) {
               return new LayoutDialogTitleBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for layout_dialog_title is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 79:
            if ("layout/main_item_daily_plan_0".equals(var4)) {
               return new MainItemDailyPlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for main_item_daily_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 80:
            if ("layout/main_item_done_daily_plan_0".equals(var4)) {
               return new MainItemDoneDailyPlanBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for main_item_done_daily_plan is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 81:
            if ("layout/view_pop_0".equals(var4)) {
               return new ViewPopBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for view_pop is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 82:
            if ("layout/view_time_line_0".equals(var4)) {
               return new ViewTimeLineBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for view_time_line is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         case 83:
            if ("layout/view_time_point_0".equals(var4)) {
               return new ViewTimePointBindingImpl(var1, var2);
            }

            var5 = new StringBuilder();
            var5.append("The tag for view_time_point is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         default:
            return null;
      }
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(8);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
      var1.add(new com.tpln.desktop_login.DataBinderMapperImpl());
      var1.add(new com.tpln.msgpush.DataBinderMapperImpl());
      var1.add(new com.tpln.mvvm.DataBinderMapperImpl());
      var1.add(new com.tpln.netty.DataBinderMapperImpl());
      var1.add(new com.tpln.view.DataBinderMapperImpl());
      var1.add(new com.tpln.webview.DataBinderMapperImpl());
      return var1;
   }

   public String convertBrIdToString(int var1) {
      return (String)DataBinderMapperImpl.InnerBrLookup.sKeys.get(var1);
   }

   public ViewDataBinding getDataBinder(DataBindingComponent var1, View var2, int var3) {
      var3 = INTERNAL_LAYOUT_ID_LOOKUP.get(var3);
      if (var3 > 0) {
         Object var5 = var2.getTag();
         if (var5 == null) {
            throw new RuntimeException("view must have a tag");
         }

         int var4 = (var3 - 1) / 50;
         if (var4 == 0) {
            return this.internalGetViewDataBinding0(var1, var2, var3, var5);
         }

         if (var4 == 1) {
            return this.internalGetViewDataBinding1(var1, var2, var3, var5);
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
         SparseArray var0 = new SparseArray(18);
         sKeys = var0;
         var0.put(0, "_all");
         var0.put(1, "alarmBean");
         var0.put(2, "bean");
         var0.put(3, "day");
         var0.put(4, "from");
         var0.put(5, "historyBean");
         var0.put(6, "iconBean");
         var0.put(7, "infoSetViewModel");
         var0.put(8, "itemDoubleScrollListLeft");
         var0.put(9, "listener");
         var0.put(10, "loginViewModel");
         var0.put(11, "noonStr");
         var0.put(12, "positive");
         var0.put(13, "repeat");
         var0.put(14, "ringtoneBean");
         var0.put(15, "timeStr");
         var0.put(16, "viewModel");
         var0.put(17, "vm");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(83);
         sKeys = var0;
         var0.put("layout/activity_about_info_0", 2131492893);
         var0.put("layout/activity_account_info_0", 2131492894);
         var0.put("layout/activity_add_daily_plan_0", 2131492895);
         var0.put("layout/activity_add_en_read_week_plan_0", 2131492896);
         var0.put("layout/activity_add_reading_week_plan_0", 2131492897);
         var0.put("layout/activity_add_week_plan_0", 2131492898);
         var0.put("layout/activity_agreement_0", 2131492899);
         var0.put("layout/activity_change_portrait_0", 2131492901);
         var0.put("layout/activity_clear_cache_0", 2131492903);
         var0.put("layout/activity_contact_ai_0", 2131492904);
         var0.put("layout/activity_contact_info_0", 2131492905);
         var0.put("layout/activity_daily_plan_home_0", 2131492907);
         var0.put("layout/activity_main_0", 2131492915);
         var0.put("layout/activity_person_center_0", 2131492917);
         var0.put("layout/activity_plan_home_0", 2131492918);
         var0.put("layout/activity_psw_set_0", 2131492919);
         var0.put("layout/dialog_alarm_music_0", 2131492954);
         var0.put("layout/dialog_alarm_time_0", 2131492955);
         var0.put("layout/dialog_all_week_plan_0", 2131492957);
         var0.put("layout/dialog_clock_in_cancel_0", 2131492959);
         var0.put("layout/dialog_clock_in_cancel_with_note_0", 2131492960);
         var0.put("layout/dialog_clock_in_edit_0", 2131492961);
         var0.put("layout/dialog_clock_in_result_0", 2131492962);
         var0.put("layout/dialog_confirm_0", 2131492964);
         var0.put("layout/dialog_daily_plan_delete_0", 2131492965);
         var0.put("layout/dialog_deprecated_0", 2131492966);
         var0.put("layout/dialog_icon_repository_0", 2131492982);
         var0.put("layout/dialog_item_clockin_result_0", 2131492983);
         var0.put("layout/dialog_notification_0", 2131492991);
         var0.put("layout/dialog_plan_repository_0", 2131492993);
         var0.put("layout/dialog_plant_content_adjust_0", 2131492994);
         var0.put("layout/dialog_psw_edit_0", 2131492995);
         var0.put("layout/dialog_repeat_plan_edit_0", 2131492997);
         var0.put("layout/dialog_select_repeat_0", 2131493002);
         var0.put("layout/dialog_time_select_0", 2131493003);
         var0.put("layout/dialog_time_selection_0", 2131493004);
         var0.put("layout/footer_week_book_visual_detail_0", 2131493015);
         var0.put("layout/footer_week_plan_book_edit_0", 2131493016);
         var0.put("layout/footer_week_plan_detail_0", 2131493017);
         var0.put("layout/footer_week_plan_edit_0", 2131493018);
         var0.put("layout/fragment_application_0", 2131493019);
         var0.put("layout/fragment_daily_plan_list_0", 2131493025);
         var0.put("layout/fragment_history_plan_0", 2131493027);
         var0.put("layout/fragment_plan_content_select_0", 2131493028);
         var0.put("layout/fragment_plan_warehouse_0", 2131493029);
         var0.put("layout/fragment_plan_week_0", 2131493030);
         var0.put("layout/fragment_time_calendar_0", 2131493036);
         var0.put("layout/item_account_list_info_0", 2131493039);
         var0.put("layout/item_account_module_info_0", 2131493040);
         var0.put("layout/item_alarm_music_0", 2131493041);
         var0.put("layout/item_app_0", 2131493042);
         var0.put("layout/item_calendar_0", 2131493043);
         var0.put("layout/item_concrete_plan_0", 2131493044);
         var0.put("layout/item_day_in_week_0", 2131493047);
         var0.put("layout/item_notification_layout_0", 2131493059);
         var0.put("layout/item_plan_content_select_0", 2131493060);
         var0.put("layout/item_plan_content_source_select_0", 2131493061);
         var0.put("layout/item_plan_title_0", 2131493062);
         var0.put("layout/item_plan_week_source_cn_0", 2131493063);
         var0.put("layout/item_plant_content_adjust_0", 2131493064);
         var0.put("layout/item_portrait_0", 2131493065);
         var0.put("layout/item_product_list_0", 2131493066);
         var0.put("layout/item_week_plan_cn_0", 2131493068);
         var0.put("layout/item_week_plan_edit_0", 2131493069);
         var0.put("layout/launcher_comment_view_pop_0", 2131493070);
         var0.put("layout/launcher_dialog_comment_message_0", 2131493071);
         var0.put("layout/launcher_dialog_confirm_0", 2131493072);
         var0.put("layout/launcher_dialog_time_selector_0", 2131493073);
         var0.put("layout/launcher_dialog_week_plant_confirm_0", 2131493074);
         var0.put("layout/launcher_item_time_day_0", 2131493075);
         var0.put("layout/launcher_item_time_month_0", 2131493076);
         var0.put("layout/launcher_item_week_plant_comment_0", 2131493077);
         var0.put("layout/launcher_remind_view_pop_0", 2131493078);
         var0.put("layout/launcher_toast_week_calendar_0", 2131493079);
         var0.put("layout/layout_add_week_plan_eng_0", 2131493080);
         var0.put("layout/layout_add_week_plan_textwin_0", 2131493081);
         var0.put("layout/layout_app_item_all_0", 2131493082);
         var0.put("layout/layout_dialog_title_0", 2131493085);
         var0.put("layout/main_item_daily_plan_0", 2131493091);
         var0.put("layout/main_item_done_daily_plan_0", 2131493092);
         var0.put("layout/view_pop_0", 2131493202);
         var0.put("layout/view_time_line_0", 2131493205);
         var0.put("layout/view_time_point_0", 2131493206);
      }
   }
}
