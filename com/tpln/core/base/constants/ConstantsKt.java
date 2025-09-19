package com.tpln.core.base.constants;

import android.app.Application;
import android.os.Environment;
import android.os.Build.VERSION;
import com.tpln.core.utils.AppManagerKt;
import java.io.File;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b@\n\u0002\u0010\t\n\u0002\bT\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010(\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010)\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010*\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010+\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010,\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010-\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0011\u00103\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b4\u00105\"\u0011\u00106\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b7\u00105\"\u0011\u00108\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b9\u00105\"\u0011\u0010:\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b;\u00105\"\u0011\u0010<\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b=\u00105\"\u0011\u0010>\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b?\u00105\"\u000e\u0010@\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010A\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010B\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010C\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010D\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010E\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010F\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010G\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010H\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010I\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010J\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010K\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010L\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010M\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010N\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010O\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010P\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010Q\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010R\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010S\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010T\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010U\u001a\u00020\u001aX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010V\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010W\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010X\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010Y\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010Z\u001a\u00020[X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\\\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010]\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010^\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010_\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010`\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0011\u0010a\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bb\u00105\"\u000e\u0010c\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010d\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010g\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010h\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010i\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010j\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010k\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010l\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010m\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010o\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010p\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010q\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010s\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0011\u0010u\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bv\u00105\"\u0011\u0010w\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bx\u00105\"\u0011\u0010y\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bz\u00105\"\u0011\u0010{\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b|\u00105\"\u0011\u0010}\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b~\u00105\"\u0012\u0010\u007f\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u00105\"\u0013\u0010\u0081\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u00105\"\u0013\u0010\u0083\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u00105\"\u0013\u0010\u0085\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u00105\"\u0013\u0010\u0087\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u00105\"\u0013\u0010\u0089\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u00105\"\u0013\u0010\u008b\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u00105\"\u0013\u0010\u008d\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u00105\"\u000f\u0010\u008f\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0090\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0091\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0092\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0093\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0094\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0095\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0096\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0097\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0098\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u0099\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009a\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009b\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009c\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009d\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009e\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010\u009f\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010 \u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0013\u0010¡\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b¢\u0001\u00105\"\u0013\u0010£\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b¤\u0001\u00105\" \u0010¥\u0001\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b¦\u0001\u00105\"\u0006\b§\u0001\u0010¨\u0001\"\u000f\u0010©\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000f\u0010ª\u0001\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0013\u0010«\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b¬\u0001\u00105\"\u0013\u0010\u00ad\u0001\u001a\u00020\u0001¢\u0006\t\n\u0000\u001a\u0005\b®\u0001\u00105¨\u0006¯\u0001"},
   d2 = {"API001", "", "API002", "API003", "CLI001", "CLI002", "CLI003", "CLI004", "CLI005", "DESKTOP_PACKAGE_NAME", "DTE001", "DTE002", "DTE003", "ENTER_PATH_AUDIOVISUAL", "ENTER_PATH_COCOS_AAR", "ENTER_PATH_DEEPREAD", "ENTER_PATH_DEEPREAD_HOME", "ENTER_PATH_DUB", "ENTER_PATH_ENSPRINT", "ENTER_PATH_ETP", "ENTER_PATH_GRINDINGEARS", "ENTER_PATH_GROWTHPARADISE", "ENTER_PATH_GROWTHSPACE", "EYE_PROTECT_BROADCAST_START", "FILE_PATH_DIR_NAME_COMMON", "HANDLER_WHAT_TIME_SCREEN_ON", "", "NET001", "NET002", "NET003", "PACKAGE_AUDIOVISUAL", "PACKAGE_DEEPREAD", "PACKAGE_DUB", "PACKAGE_ENSPRINT", "PACKAGE_ETP", "PACKAGE_ETP_LISTIN", "PACKAGE_GRINDINGEARS", "PACKAGE_GROWTHPARADISE", "PACKAGE_GROWTHPARADISE_SEA", "PACKAGE_GROWTHSPACE", "PACKAGE_NAME_EYE_PROTECTION", "PACKAGE_NAME_I_CHINESE", "PACKAGE_NAME_I_ENGLISH", "PACKAGE_NAME_I_ENGLISH_TEST", "PACKAGE_NAME_I_FRENCH", "PACKAGE_NAME_I_TEXTWINS", "PACKAGE_SZXB", "PACKAGE_skdr", "PAGE_SIZE", "PAGE_SIZE1", "PATH_ITS", "PATH_ITS_MP3", "getPATH_ITS_MP3", "()Ljava/lang/String;", "PATH_ITS_PCM", "getPATH_ITS_PCM", "PATH_ITS_RESOURCES", "getPATH_ITS_RESOURCES", "PATH_ITS_RESOURCES_COMMON", "getPATH_ITS_RESOURCES_COMMON", "PATH_ITS_ZIP", "getPATH_ITS_ZIP", "PATH_ITS_ZIP_TEMP", "getPATH_ITS_ZIP_TEMP", "PLUGIN", "RECOMMEND_BOOK", "RECOMMEND_BOOK_FD", "RECOMMEND_ETP", "RECOMMEND_ETP_LISTEN", "RECOMMEND_EXAM_LISTEN", "RECOMMEND_EXAM_WORDS", "RECOMMEND_FLASH", "RECOMMEND_HIGH_GRAMMAR", "RECOMMEND_ITS", "RECOMMEND_I_SPRINT", "RECOMMEND_I_SPRINT_4", "RECOMMEND_I_SPRINT_6", "RECOMMEND_I_SPRINT_INNOVATIVE_CLASSROOM", "RECOMMEND_I_SPRINT_MBA", "RECOMMEND_I_SPRINT_POSTGRADUATE", "RECOMMEND_MED", "RECOMMEND_NEW_BOOK", "RECOMMEND_SPEEDY_ENGLISH", "RECOMMEND_ST", "RECOMMEND_ST_SON", "RECOMMEND_VIDEO", "SEC001", "SEC002", "SYS001", "SYS002", "TIME_SCREEN_ON", "", "TPLINK_PARAMS", "TPLINK_TAG", "UNK001", "UNK002", "UNK003", "apkDirPath", "getApkDirPath", "appear_america_read", "appear_audio_visual", "appear_book", "appear_china_read", "appear_etp2", "appear_listen_and_write", "appear_listen_model", "appear_sprint_listen", "appear_sync_textbook", "appear_syntopical_read", "appear_video", "check_audio_visual2", "check_etp2", "check_flash_card", "check_flash_card_imp", "check_init_evaluation", "check_sprint_test_word", "check_test_word", "desktopPathDeletable", "getDesktopPathDeletable", "desktopPathUnDeletable", "getDesktopPathUnDeletable", "englishPathDeletable", "getEnglishPathDeletable", "englishPathUnDeletable", "getEnglishPathUnDeletable", "envGamePath", "getEnvGamePath", "envIMix", "getEnvIMix", "envMMKVPath", "getEnvMMKVPath", "envPath", "getEnvPath", "envSpokenPeiYin", "getEnvSpokenPeiYin", "envStudyMp3", "getEnvStudyMp3", "envXsResult", "getEnvXsResult", "frenchPathDeletable", "getFrenchPathDeletable", "frenchPathUnDeletable", "getFrenchPathUnDeletable", "home_message", "home_message_message", "home_person", "home_person_person", "home_study", "home_study_book", "home_study_child_to_recommend", "home_study_eti", "home_study_etp", "home_study_flashcard", "home_study_highgrammar", "home_study_initiation", "home_study_isprint", "home_study_listen", "home_study_med", "home_study_recommend", "home_study_video", "home_study_word", "readwinPathDeletable", "getReadwinPathDeletable", "readwinPathUnDeletable", "getReadwinPathUnDeletable", "rootPath", "getRootPath", "setRootPath", "(Ljava/lang/String;)V", "separator", "sp_isPlugin", "textwinPathDeletable", "getTextwinPathDeletable", "textwinPathUnDeletable", "getTextwinPathUnDeletable", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ConstantsKt {
   public static final String API001 = "API001";
   public static final String API002 = "API002";
   public static final String API003 = "API003";
   public static final String CLI001 = "CLI001";
   public static final String CLI002 = "CLI002";
   public static final String CLI003 = "CLI003";
   public static final String CLI004 = "CLI004";
   public static final String CLI005 = "CLI005";
   public static final String DESKTOP_PACKAGE_NAME = "com.tpln.clauncher";
   public static final String DTE001 = "DTE001";
   public static final String DTE002 = "DTE002";
   public static final String DTE003 = "DTE003";
   public static final String ENTER_PATH_AUDIOVISUAL = "com.tpln.tpaudiovisual.example.AudiovisualActivity";
   public static final String ENTER_PATH_COCOS_AAR = "com.tpln.buildPlugin.TurnActivity";
   public static final String ENTER_PATH_DEEPREAD = "com.tpln.tpdeepread.example.DeepreadActivity";
   public static final String ENTER_PATH_DEEPREAD_HOME = "com.tpln.deepread.activity.DrOptionEntranceActivity";
   public static final String ENTER_PATH_DUB = "com.tpln.dub.example.DubMainActivity";
   public static final String ENTER_PATH_ENSPRINT = "com.tpln.ensprint.example.AudiovisualActivity";
   public static final String ENTER_PATH_ETP = "com.tpln.tpetp.example.EtpActivity";
   public static final String ENTER_PATH_GRINDINGEARS = "com.tpln.tpgrindingears.example.GrindingearsActivity";
   public static final String ENTER_PATH_GROWTHPARADISE = "com.tope.cocosengine.GameStartActivity";
   public static final String ENTER_PATH_GROWTHSPACE = "com.tope.engine.GameMainActivity";
   public static final String EYE_PROTECT_BROADCAST_START = "com.tpln.protection.lib.start";
   public static final String FILE_PATH_DIR_NAME_COMMON = "common";
   public static final int HANDLER_WHAT_TIME_SCREEN_ON = -1234;
   public static final String NET001 = "NET001";
   public static final String NET002 = "NET002";
   public static final String NET003 = "NET003";
   public static final String PACKAGE_AUDIOVISUAL = "com.tpln.plugin.en_audiovisual";
   public static final String PACKAGE_DEEPREAD = "com.tpln.plugin.deepread";
   public static final String PACKAGE_DUB = "com.tpln.plugin.dub";
   public static final String PACKAGE_ENSPRINT = "com.tpln.plugin.ensprint";
   public static final String PACKAGE_ETP = "com.tpln.plugin.etp";
   public static final String PACKAGE_ETP_LISTIN = "com.tpln.plugin.etplistening";
   public static final String PACKAGE_GRINDINGEARS = "com.tpln.plugin.grindingears";
   public static final String PACKAGE_GROWTHPARADISE = "com.tpln.plugin.growth";
   public static final String PACKAGE_GROWTHPARADISE_SEA = "com.tpln.plugin.growthSea";
   public static final String PACKAGE_GROWTHSPACE = "com.tpln.plugin.growthSpace";
   public static final String PACKAGE_NAME_EYE_PROTECTION = "com.tpln.protection";
   public static final String PACKAGE_NAME_I_CHINESE = "com.tpln.ichinese";
   public static final String PACKAGE_NAME_I_ENGLISH = "com.ReadApp.client";
   public static final String PACKAGE_NAME_I_ENGLISH_TEST = "com.ReadAppTest.client";
   public static final String PACKAGE_NAME_I_FRENCH = "com.tpln.french";
   public static final String PACKAGE_NAME_I_TEXTWINS = "com.tpln.textwins";
   public static final String PACKAGE_SZXB = "com.tpln.plugin.szxb";
   public static final String PACKAGE_skdr = "com.tpln.plugin.skdr";
   public static final String PAGE_SIZE = "pageSize";
   public static final String PAGE_SIZE1 = "cursor";
   private static final String PATH_ITS;
   private static final String PATH_ITS_MP3;
   private static final String PATH_ITS_PCM;
   private static final String PATH_ITS_RESOURCES;
   private static final String PATH_ITS_RESOURCES_COMMON;
   private static final String PATH_ITS_ZIP;
   private static final String PATH_ITS_ZIP_TEMP;
   public static final String PLUGIN = "plugin";
   public static final int RECOMMEND_BOOK = 3;
   public static final int RECOMMEND_BOOK_FD = 4;
   public static final int RECOMMEND_ETP = 2;
   public static final int RECOMMEND_ETP_LISTEN = 20;
   public static final int RECOMMEND_EXAM_LISTEN = 7;
   public static final int RECOMMEND_EXAM_WORDS = 6;
   public static final int RECOMMEND_FLASH = 9;
   public static final int RECOMMEND_HIGH_GRAMMAR = 8;
   public static final int RECOMMEND_ITS = 19;
   public static final int RECOMMEND_I_SPRINT = 10;
   public static final int RECOMMEND_I_SPRINT_4 = 12;
   public static final int RECOMMEND_I_SPRINT_6 = 13;
   public static final int RECOMMEND_I_SPRINT_INNOVATIVE_CLASSROOM = 16;
   public static final int RECOMMEND_I_SPRINT_MBA = 15;
   public static final int RECOMMEND_I_SPRINT_POSTGRADUATE = 14;
   public static final int RECOMMEND_MED = 18;
   public static final int RECOMMEND_NEW_BOOK = 11;
   public static final int RECOMMEND_SPEEDY_ENGLISH = 21;
   public static final int RECOMMEND_ST = 1;
   public static final int RECOMMEND_ST_SON = 5;
   public static final int RECOMMEND_VIDEO = 17;
   public static final String SEC001 = "SEC001";
   public static final String SEC002 = "SEC002";
   public static final String SYS001 = "SYS001";
   public static final String SYS002 = "SYS002";
   public static final long TIME_SCREEN_ON = 90000L;
   public static final String TPLINK_PARAMS = "tplink_params";
   public static final String TPLINK_TAG = "tplink";
   public static final String UNK001 = "UNK001";
   public static final String UNK002 = "UNK002";
   public static final String UNK003 = "UNK003";
   private static final String apkDirPath;
   public static final String appear_america_read = "appear_america_read";
   public static final String appear_audio_visual = "appear_audio_visual";
   public static final String appear_book = "appear_book";
   public static final String appear_china_read = "appear_china_read";
   public static final String appear_etp2 = "appear_etp2";
   public static final String appear_listen_and_write = "appear_listen_and_write";
   public static final String appear_listen_model = "appear_listen_model";
   public static final String appear_sprint_listen = "appear_sprint_listen";
   public static final String appear_sync_textbook = "appear_sync_textbook";
   public static final String appear_syntopical_read = "appear_syntopical_read";
   public static final String appear_video = "appear_video";
   public static final String check_audio_visual2 = "check_audio_visual2";
   public static final String check_etp2 = "check_etp2";
   public static final String check_flash_card = "check_flash_card";
   public static final String check_flash_card_imp = "check_flash_card_imp";
   public static final String check_init_evaluation = "check_init_evaluation";
   public static final String check_sprint_test_word = "check_sprint_test_word";
   public static final String check_test_word = "check_test_word";
   private static final String desktopPathDeletable;
   private static final String desktopPathUnDeletable;
   private static final String englishPathDeletable;
   private static final String englishPathUnDeletable;
   private static final String envGamePath;
   private static final String envIMix;
   private static final String envMMKVPath;
   private static final String envPath;
   private static final String envSpokenPeiYin;
   private static final String envStudyMp3;
   private static final String envXsResult;
   private static final String frenchPathDeletable;
   private static final String frenchPathUnDeletable;
   public static final String home_message = "message";
   public static final String home_message_message = "message_message";
   public static final String home_person = "person";
   public static final String home_person_person = "person_person";
   public static final String home_study = "study";
   public static final String home_study_book = "study_book";
   public static final String home_study_child_to_recommend = "study_child_to_recommend";
   public static final String home_study_eti = "study_eti";
   public static final String home_study_etp = "study_etp";
   public static final String home_study_flashcard = "study_flashcard";
   public static final String home_study_highgrammar = "study_highgrammar";
   public static final String home_study_initiation = "study_initiation";
   public static final String home_study_isprint = "study_isprint";
   public static final String home_study_listen = "study_listen";
   public static final String home_study_med = "study_med";
   public static final String home_study_recommend = "study_recommend";
   public static final String home_study_video = "study_video";
   public static final String home_study_word = "study_word";
   private static final String readwinPathDeletable;
   private static final String readwinPathUnDeletable;
   private static String rootPath;
   public static final String separator = "/";
   public static final String sp_isPlugin = "sp_isPlugin";
   private static final String textwinPathDeletable;
   private static final String textwinPathUnDeletable;

   static {
      Application var0;
      String var1;
      File var3;
      String var4;
      if (VERSION.SDK_INT >= 29) {
         label43: {
            var0 = AppManagerKt.getApplication();
            if (var0 != null) {
               var3 = var0.getObbDir();
               if (var3 != null) {
                  var1 = var3.getAbsolutePath();
                  var4 = var1;
                  if (var1 != null) {
                     break label43;
                  }
               }
            }

            var4 = Environment.getExternalStorageDirectory().getAbsolutePath();
         }
      } else {
         var1 = Environment.getExternalStorageDirectory().getAbsolutePath();
         var4 = var1;
         if (var1 == null) {
            label37: {
               var0 = AppManagerKt.getApplication();
               if (var0 != null) {
                  var3 = var0.getObbDir();
                  if (var3 != null) {
                     var4 = var3.getAbsolutePath();
                     break label37;
                  }
               }

               var4 = null;
            }
         }
      }

      rootPath = var4;
      StringBuilder var6 = new StringBuilder();
      var6.append(rootPath);
      var6.append("/tpln/");
      var1 = var6.toString();
      envPath = var1;
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readapp/deletable/");
      englishPathDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readapp/undeletable");
      englishPathUnDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/french/deletable/");
      frenchPathDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/french/undeletable");
      frenchPathUnDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readwin/deletable/");
      readwinPathDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readwin/undeletable");
      readwinPathUnDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/textwins/deletable/");
      textwinPathDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/textwins/undeletable");
      textwinPathUnDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/desktop/deletable/");
      desktopPathDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/desktop/undeletable");
      desktopPathUnDeletable = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/appBridge/mmkv/");
      envMMKVPath = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("apk_dir");
      apkDirPath = var6.toString();
      if (!AppManagerKt.isIEnglish() && !AppManagerKt.isInternationChannel()) {
         if (AppManagerKt.isIChinese()) {
            var6 = new StringBuilder();
            var6.append(var1);
            var6.append("/readwin/game/");
            var4 = var6.toString();
         } else if (AppManagerKt.isITextWins()) {
            var6 = new StringBuilder();
            var6.append(var1);
            var6.append("/textwins/game/");
            var4 = var6.toString();
         } else if (AppManagerKt.isFrenchChannel()) {
            var6 = new StringBuilder();
            var6.append(var1);
            var6.append("/french/game/");
            var4 = var6.toString();
         } else {
            var6 = new StringBuilder();
            var6.append(var1);
            var6.append("/readapp/game/");
            var4 = var6.toString();
         }
      } else {
         var6 = new StringBuilder();
         var6.append(var1);
         var6.append("/readapp/game/");
         var4 = var6.toString();
      }

      envGamePath = var4;
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readapp/studymp3/");
      envStudyMp3 = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readapp/i_mix/");
      envIMix = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readapp/spokenpeiyin/");
      envSpokenPeiYin = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readapp/xsResult/");
      envXsResult = var6.toString();
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append("/readapp/its");
      var4 = var6.toString();
      PATH_ITS = var4;
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("/readapp/its/resources/");
      PATH_ITS_RESOURCES = var2.toString();
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("/readapp/its/resources/common/");
      PATH_ITS_RESOURCES_COMMON = var2.toString();
      StringBuilder var5 = new StringBuilder();
      var5.append(var4);
      var5.append("/zip/");
      PATH_ITS_ZIP = var5.toString();
      var5 = new StringBuilder();
      var5.append(var4);
      var5.append("/zip/temp/");
      PATH_ITS_ZIP_TEMP = var5.toString();
      var5 = new StringBuilder();
      var5.append(var4);
      var5.append("/record/pcm/");
      PATH_ITS_PCM = var5.toString();
      var5 = new StringBuilder();
      var5.append(var4);
      var5.append("/record/mp3/");
      PATH_ITS_MP3 = var5.toString();
   }

   public static final String getApkDirPath() {
      return apkDirPath;
   }

   public static final String getDesktopPathDeletable() {
      return desktopPathDeletable;
   }

   public static final String getDesktopPathUnDeletable() {
      return desktopPathUnDeletable;
   }

   public static final String getEnglishPathDeletable() {
      return englishPathDeletable;
   }

   public static final String getEnglishPathUnDeletable() {
      return englishPathUnDeletable;
   }

   public static final String getEnvGamePath() {
      return envGamePath;
   }

   public static final String getEnvIMix() {
      return envIMix;
   }

   public static final String getEnvMMKVPath() {
      return envMMKVPath;
   }

   public static final String getEnvPath() {
      return envPath;
   }

   public static final String getEnvSpokenPeiYin() {
      return envSpokenPeiYin;
   }

   public static final String getEnvStudyMp3() {
      return envStudyMp3;
   }

   public static final String getEnvXsResult() {
      return envXsResult;
   }

   public static final String getFrenchPathDeletable() {
      return frenchPathDeletable;
   }

   public static final String getFrenchPathUnDeletable() {
      return frenchPathUnDeletable;
   }

   public static final String getPATH_ITS_MP3() {
      return PATH_ITS_MP3;
   }

   public static final String getPATH_ITS_PCM() {
      return PATH_ITS_PCM;
   }

   public static final String getPATH_ITS_RESOURCES() {
      return PATH_ITS_RESOURCES;
   }

   public static final String getPATH_ITS_RESOURCES_COMMON() {
      return PATH_ITS_RESOURCES_COMMON;
   }

   public static final String getPATH_ITS_ZIP() {
      return PATH_ITS_ZIP;
   }

   public static final String getPATH_ITS_ZIP_TEMP() {
      return PATH_ITS_ZIP_TEMP;
   }

   public static final String getReadwinPathDeletable() {
      return readwinPathDeletable;
   }

   public static final String getReadwinPathUnDeletable() {
      return readwinPathUnDeletable;
   }

   public static final String getRootPath() {
      return rootPath;
   }

   public static final String getTextwinPathDeletable() {
      return textwinPathDeletable;
   }

   public static final String getTextwinPathUnDeletable() {
      return textwinPathUnDeletable;
   }

   public static final void setRootPath(String var0) {
      rootPath = var0;
   }
}
