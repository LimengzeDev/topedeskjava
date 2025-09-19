package com.tpln.desktop_login;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.databinding.ActivityAgreementWebBindingImpl;
import com.tpln.desktop_login.databinding.ActivityChangePwdBindingImpl;
import com.tpln.desktop_login.databinding.ActivityDeskLanguageSetBindingImpl;
import com.tpln.desktop_login.databinding.ActivityDesktopLoginBindingImpl;
import com.tpln.desktop_login.databinding.ActivityForgetPassWordBindingImpl;
import com.tpln.desktop_login.databinding.ActivityInfoSetBindingImpl;
import com.tpln.desktop_login.databinding.ActivityInteriorEntranceBindingImpl;
import com.tpln.desktop_login.databinding.ActivityNetCheckBindingImpl;
import com.tpln.desktop_login.databinding.ActivityRegisterBindingImpl;
import com.tpln.desktop_login.databinding.ActivitySecuritySetBindingImpl;
import com.tpln.desktop_login.databinding.ActivitySetPrimaryPwdBindingImpl;
import com.tpln.desktop_login.databinding.ActivitySystemLangSetBindingImpl;
import com.tpln.desktop_login.databinding.ActivityUnbindingMacBindingImpl;
import com.tpln.desktop_login.databinding.ActivityUninstallBindingImpl;
import com.tpln.desktop_login.databinding.ActivityVersionSetBindingImpl;
import com.tpln.desktop_login.databinding.DialogDesktopCommonBindingImpl;
import com.tpln.desktop_login.databinding.DialogEnPrimaryPayNewwalLayoutBindingImpl;
import com.tpln.desktop_login.databinding.DialogPayRenewalDialogBindingImpl;
import com.tpln.desktop_login.databinding.DialogRemoteLoginLayoutBindingImpl;
import com.tpln.desktop_login.databinding.DialogSecurityCheckLayoutBindingImpl;
import com.tpln.desktop_login.databinding.DialogSecurityEmailCheckLayoutBindingImpl;
import com.tpln.desktop_login.databinding.DialogSecurityPhoneCheckLayoutBindingImpl;
import com.tpln.desktop_login.databinding.DialogSecurityQuestionCheckLayoutBindingImpl;
import com.tpln.desktop_login.databinding.FragmentAreaSetBindingImpl;
import com.tpln.desktop_login.databinding.FragmentBirthdaySetBindingImpl;
import com.tpln.desktop_login.databinding.FragmentCheckEmailBindingImpl;
import com.tpln.desktop_login.databinding.FragmentCheckNameBindingImpl;
import com.tpln.desktop_login.databinding.FragmentCheckPhoneBindingImpl;
import com.tpln.desktop_login.databinding.FragmentGradeSetBindingImpl;
import com.tpln.desktop_login.databinding.FragmentSetPasswordBindingImpl;
import com.tpln.desktop_login.databinding.FragmentSetPasswordSuccessBindingImpl;
import com.tpln.desktop_login.databinding.FragmentSexSetBindingImpl;
import com.tpln.desktop_login.databinding.HeaderLoginBindingImpl;
import com.tpln.desktop_login.databinding.ItemInteriorEntranceBindingImpl;
import com.tpln.desktop_login.databinding.ItemLoginNameBindingImpl;
import com.tpln.desktop_login.databinding.ItemUninstallPackageBindingImpl;
import com.tpln.desktop_login.databinding.LoginItemGradeSetBindingImpl;
import com.tpln.desktop_login.databinding.SecurityItemPopLetterPwdQBindingImpl;
import com.tpln.desktop_login.databinding.SecurityPopLetterPwdQuestionBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_ACTIVITYAGREEMENTWEB = 1;
   private static final int LAYOUT_ACTIVITYCHANGEPWD = 2;
   private static final int LAYOUT_ACTIVITYDESKLANGUAGESET = 3;
   private static final int LAYOUT_ACTIVITYDESKTOPLOGIN = 4;
   private static final int LAYOUT_ACTIVITYFORGETPASSWORD = 5;
   private static final int LAYOUT_ACTIVITYINFOSET = 6;
   private static final int LAYOUT_ACTIVITYINTERIORENTRANCE = 7;
   private static final int LAYOUT_ACTIVITYNETCHECK = 8;
   private static final int LAYOUT_ACTIVITYREGISTER = 9;
   private static final int LAYOUT_ACTIVITYSECURITYSET = 10;
   private static final int LAYOUT_ACTIVITYSETPRIMARYPWD = 11;
   private static final int LAYOUT_ACTIVITYSYSTEMLANGSET = 12;
   private static final int LAYOUT_ACTIVITYUNBINDINGMAC = 13;
   private static final int LAYOUT_ACTIVITYUNINSTALL = 14;
   private static final int LAYOUT_ACTIVITYVERSIONSET = 15;
   private static final int LAYOUT_DIALOGDESKTOPCOMMON = 16;
   private static final int LAYOUT_DIALOGENPRIMARYPAYNEWWALLAYOUT = 17;
   private static final int LAYOUT_DIALOGPAYRENEWALDIALOG = 18;
   private static final int LAYOUT_DIALOGREMOTELOGINLAYOUT = 19;
   private static final int LAYOUT_DIALOGSECURITYCHECKLAYOUT = 20;
   private static final int LAYOUT_DIALOGSECURITYEMAILCHECKLAYOUT = 21;
   private static final int LAYOUT_DIALOGSECURITYPHONECHECKLAYOUT = 22;
   private static final int LAYOUT_DIALOGSECURITYQUESTIONCHECKLAYOUT = 23;
   private static final int LAYOUT_FRAGMENTAREASET = 24;
   private static final int LAYOUT_FRAGMENTBIRTHDAYSET = 25;
   private static final int LAYOUT_FRAGMENTCHECKEMAIL = 26;
   private static final int LAYOUT_FRAGMENTCHECKNAME = 27;
   private static final int LAYOUT_FRAGMENTCHECKPHONE = 28;
   private static final int LAYOUT_FRAGMENTGRADESET = 29;
   private static final int LAYOUT_FRAGMENTSETPASSWORD = 30;
   private static final int LAYOUT_FRAGMENTSETPASSWORDSUCCESS = 31;
   private static final int LAYOUT_FRAGMENTSEXSET = 32;
   private static final int LAYOUT_HEADERLOGIN = 33;
   private static final int LAYOUT_ITEMINTERIORENTRANCE = 34;
   private static final int LAYOUT_ITEMLOGINNAME = 35;
   private static final int LAYOUT_ITEMUNINSTALLPACKAGE = 36;
   private static final int LAYOUT_LOGINITEMGRADESET = 37;
   private static final int LAYOUT_SECURITYITEMPOPLETTERPWDQ = 38;
   private static final int LAYOUT_SECURITYPOPLETTERPWDQUESTION = 39;

   static {
      SparseIntArray var0 = new SparseIntArray(39);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.activity_agreement_web, 1);
      var0.put(R.layout.activity_change_pwd, 2);
      var0.put(R.layout.activity_desk_language_set, 3);
      var0.put(R.layout.activity_desktop_login, 4);
      var0.put(R.layout.activity_forget_pass_word, 5);
      var0.put(R.layout.activity_info_set, 6);
      var0.put(R.layout.activity_interior_entrance, 7);
      var0.put(R.layout.activity_net_check, 8);
      var0.put(R.layout.activity_register, 9);
      var0.put(R.layout.activity_security_set, 10);
      var0.put(R.layout.activity_set_primary_pwd, 11);
      var0.put(R.layout.activity_system_lang_set, 12);
      var0.put(R.layout.activity_unbinding_mac, 13);
      var0.put(R.layout.activity_uninstall, 14);
      var0.put(R.layout.activity_version_set, 15);
      var0.put(R.layout.dialog_desktop_common, 16);
      var0.put(R.layout.dialog_en_primary_pay_newwal_layout, 17);
      var0.put(R.layout.dialog_pay_renewal_dialog, 18);
      var0.put(R.layout.dialog_remote_login_layout, 19);
      var0.put(R.layout.dialog_security_check_layout, 20);
      var0.put(R.layout.dialog_security_email_check_layout, 21);
      var0.put(R.layout.dialog_security_phone_check_layout, 22);
      var0.put(R.layout.dialog_security_question_check_layout, 23);
      var0.put(R.layout.fragment_area_set, 24);
      var0.put(R.layout.fragment_birthday_set, 25);
      var0.put(R.layout.fragment_check_email, 26);
      var0.put(R.layout.fragment_check_name, 27);
      var0.put(R.layout.fragment_check_phone, 28);
      var0.put(R.layout.fragment_grade_set, 29);
      var0.put(R.layout.fragment_set_password, 30);
      var0.put(R.layout.fragment_set_password_success, 31);
      var0.put(R.layout.fragment_sex_set, 32);
      var0.put(R.layout.header_login, 33);
      var0.put(R.layout.item_interior_entrance, 34);
      var0.put(R.layout.item_login_name, 35);
      var0.put(R.layout.item_uninstall_package, 36);
      var0.put(R.layout.login_item_grade_set, 37);
      var0.put(R.layout.security_item_pop_letter_pwd_q, 38);
      var0.put(R.layout.security_pop_letter_pwd_question, 39);
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(6);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
      var1.add(new com.tpln.mvvm.DataBinderMapperImpl());
      var1.add(new com.tpln.verification.DataBinderMapperImpl());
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
         Object var4 = var2.getTag();
         if (var4 == null) {
            throw new RuntimeException("view must have a tag");
         }

         StringBuilder var5;
         switch (var3) {
            case 1:
               if ("layout/activity_agreement_web_0".equals(var4)) {
                  return new ActivityAgreementWebBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_agreement_web is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 2:
               if ("layout/activity_change_pwd_0".equals(var4)) {
                  return new ActivityChangePwdBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_change_pwd is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 3:
               if ("layout/activity_desk_language_set_0".equals(var4)) {
                  return new ActivityDeskLanguageSetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_desk_language_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 4:
               if ("layout/activity_desktop_login_0".equals(var4)) {
                  return new ActivityDesktopLoginBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_desktop_login is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 5:
               if ("layout/activity_forget_pass_word_0".equals(var4)) {
                  return new ActivityForgetPassWordBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_forget_pass_word is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 6:
               if ("layout/activity_info_set_0".equals(var4)) {
                  return new ActivityInfoSetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_info_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 7:
               if ("layout/activity_interior_entrance_0".equals(var4)) {
                  return new ActivityInteriorEntranceBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_interior_entrance is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 8:
               if ("layout/activity_net_check_0".equals(var4)) {
                  return new ActivityNetCheckBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_net_check is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 9:
               if ("layout/activity_register_0".equals(var4)) {
                  return new ActivityRegisterBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_register is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 10:
               if ("layout/activity_security_set_0".equals(var4)) {
                  return new ActivitySecuritySetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_security_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 11:
               if ("layout/activity_set_primary_pwd_0".equals(var4)) {
                  return new ActivitySetPrimaryPwdBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_set_primary_pwd is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 12:
               if ("layout/activity_system_lang_set_0".equals(var4)) {
                  return new ActivitySystemLangSetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_system_lang_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 13:
               if ("layout/activity_unbinding_mac_0".equals(var4)) {
                  return new ActivityUnbindingMacBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_unbinding_mac is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 14:
               if ("layout/activity_uninstall_0".equals(var4)) {
                  return new ActivityUninstallBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_uninstall is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 15:
               if ("layout/activity_version_set_0".equals(var4)) {
                  return new ActivityVersionSetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for activity_version_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 16:
               if ("layout/dialog_desktop_common_0".equals(var4)) {
                  return new DialogDesktopCommonBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_desktop_common is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 17:
               if ("layout/dialog_en_primary_pay_newwal_layout_0".equals(var4)) {
                  return new DialogEnPrimaryPayNewwalLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_en_primary_pay_newwal_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 18:
               if ("layout/dialog_pay_renewal_dialog_0".equals(var4)) {
                  return new DialogPayRenewalDialogBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_pay_renewal_dialog is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 19:
               if ("layout/dialog_remote_login_layout_0".equals(var4)) {
                  return new DialogRemoteLoginLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_remote_login_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 20:
               if ("layout/dialog_security_check_layout_0".equals(var4)) {
                  return new DialogSecurityCheckLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_security_check_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 21:
               if ("layout/dialog_security_email_check_layout_0".equals(var4)) {
                  return new DialogSecurityEmailCheckLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_security_email_check_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 22:
               if ("layout/dialog_security_phone_check_layout_0".equals(var4)) {
                  return new DialogSecurityPhoneCheckLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_security_phone_check_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 23:
               if ("layout/dialog_security_question_check_layout_0".equals(var4)) {
                  return new DialogSecurityQuestionCheckLayoutBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for dialog_security_question_check_layout is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 24:
               if ("layout/fragment_area_set_0".equals(var4)) {
                  return new FragmentAreaSetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_area_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 25:
               if ("layout/fragment_birthday_set_0".equals(var4)) {
                  return new FragmentBirthdaySetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_birthday_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 26:
               if ("layout/fragment_check_email_0".equals(var4)) {
                  return new FragmentCheckEmailBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_check_email is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 27:
               if ("layout/fragment_check_name_0".equals(var4)) {
                  return new FragmentCheckNameBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_check_name is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 28:
               if ("layout/fragment_check_phone_0".equals(var4)) {
                  return new FragmentCheckPhoneBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_check_phone is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 29:
               if ("layout/fragment_grade_set_0".equals(var4)) {
                  return new FragmentGradeSetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_grade_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 30:
               if ("layout/fragment_set_password_0".equals(var4)) {
                  return new FragmentSetPasswordBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_set_password is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 31:
               if ("layout/fragment_set_password_success_0".equals(var4)) {
                  return new FragmentSetPasswordSuccessBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_set_password_success is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 32:
               if ("layout/fragment_sex_set_0".equals(var4)) {
                  return new FragmentSexSetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for fragment_sex_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 33:
               if ("layout/header_login_0".equals(var4)) {
                  return new HeaderLoginBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for header_login is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 34:
               if ("layout/item_interior_entrance_0".equals(var4)) {
                  return new ItemInteriorEntranceBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for item_interior_entrance is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 35:
               if ("layout/item_login_name_0".equals(var4)) {
                  return new ItemLoginNameBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for item_login_name is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 36:
               if ("layout/item_uninstall_package_0".equals(var4)) {
                  return new ItemUninstallPackageBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for item_uninstall_package is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 37:
               if ("layout/login_item_grade_set_0".equals(var4)) {
                  return new LoginItemGradeSetBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for login_item_grade_set is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 38:
               if ("layout/security_item_pop_letter_pwd_q_0".equals(var4)) {
                  return new SecurityItemPopLetterPwdQBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for security_item_pop_letter_pwd_q is invalid. Received: ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            case 39:
               if ("layout/security_pop_letter_pwd_question_0".equals(var4)) {
                  return new SecurityPopLetterPwdQuestionBindingImpl(var1, var2);
               }

               var5 = new StringBuilder();
               var5.append("The tag for security_pop_letter_pwd_question is invalid. Received: ");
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
         SparseArray var0 = new SparseArray(6);
         sKeys = var0;
         var0.put(0, "_all");
         var0.put(1, "infoSetViewModel");
         var0.put(2, "itemDoubleScrollListLeft");
         var0.put(3, "listener");
         var0.put(4, "loginViewModel");
         var0.put(5, "vm");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(39);
         sKeys = var0;
         var0.put("layout/activity_agreement_web_0", R.layout.activity_agreement_web);
         var0.put("layout/activity_change_pwd_0", R.layout.activity_change_pwd);
         var0.put("layout/activity_desk_language_set_0", R.layout.activity_desk_language_set);
         var0.put("layout/activity_desktop_login_0", R.layout.activity_desktop_login);
         var0.put("layout/activity_forget_pass_word_0", R.layout.activity_forget_pass_word);
         var0.put("layout/activity_info_set_0", R.layout.activity_info_set);
         var0.put("layout/activity_interior_entrance_0", R.layout.activity_interior_entrance);
         var0.put("layout/activity_net_check_0", R.layout.activity_net_check);
         var0.put("layout/activity_register_0", R.layout.activity_register);
         var0.put("layout/activity_security_set_0", R.layout.activity_security_set);
         var0.put("layout/activity_set_primary_pwd_0", R.layout.activity_set_primary_pwd);
         var0.put("layout/activity_system_lang_set_0", R.layout.activity_system_lang_set);
         var0.put("layout/activity_unbinding_mac_0", R.layout.activity_unbinding_mac);
         var0.put("layout/activity_uninstall_0", R.layout.activity_uninstall);
         var0.put("layout/activity_version_set_0", R.layout.activity_version_set);
         var0.put("layout/dialog_desktop_common_0", R.layout.dialog_desktop_common);
         var0.put("layout/dialog_en_primary_pay_newwal_layout_0", R.layout.dialog_en_primary_pay_newwal_layout);
         var0.put("layout/dialog_pay_renewal_dialog_0", R.layout.dialog_pay_renewal_dialog);
         var0.put("layout/dialog_remote_login_layout_0", R.layout.dialog_remote_login_layout);
         var0.put("layout/dialog_security_check_layout_0", R.layout.dialog_security_check_layout);
         var0.put("layout/dialog_security_email_check_layout_0", R.layout.dialog_security_email_check_layout);
         var0.put("layout/dialog_security_phone_check_layout_0", R.layout.dialog_security_phone_check_layout);
         var0.put("layout/dialog_security_question_check_layout_0", R.layout.dialog_security_question_check_layout);
         var0.put("layout/fragment_area_set_0", R.layout.fragment_area_set);
         var0.put("layout/fragment_birthday_set_0", R.layout.fragment_birthday_set);
         var0.put("layout/fragment_check_email_0", R.layout.fragment_check_email);
         var0.put("layout/fragment_check_name_0", R.layout.fragment_check_name);
         var0.put("layout/fragment_check_phone_0", R.layout.fragment_check_phone);
         var0.put("layout/fragment_grade_set_0", R.layout.fragment_grade_set);
         var0.put("layout/fragment_set_password_0", R.layout.fragment_set_password);
         var0.put("layout/fragment_set_password_success_0", R.layout.fragment_set_password_success);
         var0.put("layout/fragment_sex_set_0", R.layout.fragment_sex_set);
         var0.put("layout/header_login_0", R.layout.header_login);
         var0.put("layout/item_interior_entrance_0", R.layout.item_interior_entrance);
         var0.put("layout/item_login_name_0", R.layout.item_login_name);
         var0.put("layout/item_uninstall_package_0", R.layout.item_uninstall_package);
         var0.put("layout/login_item_grade_set_0", R.layout.login_item_grade_set);
         var0.put("layout/security_item_pop_letter_pwd_q_0", R.layout.security_item_pop_letter_pwd_q);
         var0.put("layout/security_pop_letter_pwd_question_0", R.layout.security_pop_letter_pwd_question);
      }
   }
}
