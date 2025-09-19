package com.tpln.core.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001{BÓ\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\b\u0012\u00060\u001fR\u00020\u0000\u0018\u00010\u001e¢\u0006\u0002\u0010 J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0015\u00104\u001a\u000e\u0012\b\u0012\u00060\u001fR\u00020\u0000\u0018\u00010\u001eHÂ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÂ\u0003J×\u0002\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\b\u0012\u00060\u001fR\u00020\u0000\u0018\u00010\u001eHÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010@\u001a\u0004\u0018\u00010\u0003J\b\u0010A\u001a\u0004\u0018\u00010\u0003J\b\u0010B\u001a\u0004\u0018\u00010\u0003J\b\u0010C\u001a\u0004\u0018\u00010\u0003J\b\u0010D\u001a\u0004\u0018\u00010\u0003J\b\u0010E\u001a\u0004\u0018\u00010\u0003J\b\u0010F\u001a\u0004\u0018\u00010\u0003J\b\u0010G\u001a\u0004\u0018\u00010\u0003J\b\u0010H\u001a\u0004\u0018\u00010\u0003J\b\u0010I\u001a\u0004\u0018\u00010\u0003J\b\u0010J\u001a\u0004\u0018\u00010\u0003J\b\u0010K\u001a\u0004\u0018\u00010\u0003J\b\u0010L\u001a\u0004\u0018\u00010\u0003J\b\u0010M\u001a\u0004\u0018\u00010\u0003J\b\u0010N\u001a\u0004\u0018\u00010\u0003J\b\u0010O\u001a\u0004\u0018\u00010\u0003J\b\u0010P\u001a\u0004\u0018\u00010\u0003J\b\u0010Q\u001a\u0004\u0018\u00010\u0003J\b\u0010R\u001a\u0004\u0018\u00010\u0003J\b\u0010S\u001a\u0004\u0018\u00010\u0003J\b\u0010T\u001a\u0004\u0018\u00010\u0003J\b\u0010U\u001a\u0004\u0018\u00010\u0003J\b\u0010V\u001a\u0004\u0018\u00010\u0003J\u0012\u0010W\u001a\u000e\u0012\b\u0012\u00060\u001fR\u00020\u0000\u0018\u00010\u001eJ\b\u0010X\u001a\u0004\u0018\u00010\u0003J\b\u0010Y\u001a\u0004\u0018\u00010\u0003J\b\u0010Z\u001a\u0004\u0018\u00010\u0003J\t\u0010[\u001a\u00020\\HÖ\u0001J\u0010\u0010]\u001a\u00020^2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003J\u0010\u0010_\u001a\u00020^2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003J\u0010\u0010`\u001a\u00020^2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003J\u0010\u0010a\u001a\u00020^2\b\u0010\t\u001a\u0004\u0018\u00010\u0003J\u0010\u0010b\u001a\u00020^2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003J\u0010\u0010c\u001a\u00020^2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003J\u0010\u0010d\u001a\u00020^2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J\u0010\u0010e\u001a\u00020^2\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\u0010\u0010f\u001a\u00020^2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003J\u0010\u0010g\u001a\u00020^2\b\u0010\f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010h\u001a\u00020^2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u0010\u0010i\u001a\u00020^2\b\u0010\r\u001a\u0004\u0018\u00010\u0003J\u0010\u0010j\u001a\u00020^2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010k\u001a\u00020^2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003J\u0010\u0010l\u001a\u00020^2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003J\u0010\u0010m\u001a\u00020^2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003J\u0010\u0010n\u001a\u00020^2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003J\u0010\u0010o\u001a\u00020^2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003J\u0010\u0010p\u001a\u00020^2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J\u0010\u0010q\u001a\u00020^2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0010\u0010r\u001a\u00020^2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003J\u0010\u0010s\u001a\u00020^2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003J\u0010\u0010t\u001a\u00020^2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003J\u001a\u0010u\u001a\u00020^2\u0012\u0010v\u001a\u000e\u0012\b\u0012\u00060\u001fR\u00020\u0000\u0018\u00010\u001eJ\u0010\u0010w\u001a\u00020^2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003J\u0010\u0010x\u001a\u00020^2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003J\u0010\u0010y\u001a\u00020^2\b\u0010\b\u001a\u0004\u0018\u00010\u0003J\t\u0010z\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\b\u0012\u00060\u001fR\u00020\u0000\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006|"},
   d2 = {"Lcom/tpln/core/bean/DesktopPowerEntity;", "", "primary", "", "power", "newChineseStudentId", "chineseInvalidTime", "versionCode", "versionName", "channel", "downloadLink", "mathInvalidTime", "examinationInvalidTime", "isForced", "isAvailable", "isSpecial", "isTesting", "testType", "createTime", "updateTime", "isValid", "englishInvalidTime", "appName", "appIconLink", "versionInfo", "packageName", "appSize", "checkCode", "midExaminationInvalidTime", "userAppInvalidDateList", "", "Lcom/tpln/core/bean/DesktopPowerEntity$DateList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getAppIconLink", "getAppName", "getAppSize", "getChannel", "getCheckCode", "getChineseInvalidTime", "getCreateTime", "getDownloadLink", "getEnglishInvalidTime", "getExaminationInvalidTime", "getIsAvailable", "getIsForced", "getIsSpecial", "getIsTesting", "getIsValid", "getMathInvalidTime", "getMidExaminationInvalidTime", "getNewChineseStudentId", "getPackageName", "getPower", "getPrimary", "getTestType", "getUpdateTime", "getUserAppInvalidDateList", "getVersionCode", "getVersionInfo", "getVersionName", "hashCode", "", "setAppIconLink", "", "setAppName", "setAppSize", "setChannel", "setCheckCode", "setChineseInvalidTime", "setCreateTime", "setDownloadLink", "setEnglishInvalidTime", "setExaminationInvalidTime", "setIsAvailable", "setIsForced", "setIsSpecial", "setIsTesting", "setIsValid", "setMathInvalidTime", "setMidExaminationInvalidTime", "setNewChineseStudentId", "setPackageName", "setPower", "setPrimary", "setTestType", "setUpdateTime", "setUserAppInvalidDateList", "list", "setVersionCode", "setVersionInfo", "setVersionName", "toString", "DateList", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DesktopPowerEntity {
   private String appIconLink;
   private String appName;
   private String appSize;
   private String channel;
   private String checkCode;
   private String chineseInvalidTime;
   private String createTime;
   private String downloadLink;
   private String englishInvalidTime;
   private String examinationInvalidTime;
   private String isAvailable;
   private String isForced;
   private String isSpecial;
   private String isTesting;
   private String isValid;
   private String mathInvalidTime;
   private String midExaminationInvalidTime;
   private String newChineseStudentId;
   private String packageName;
   private String power;
   private String primary;
   private String testType;
   private String updateTime;
   private List<DateList> userAppInvalidDateList;
   private String versionCode;
   private String versionInfo;
   private String versionName;

   public DesktopPowerEntity() {
      this((String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (List)null, 134217727, (DefaultConstructorMarker)null);
   }

   public DesktopPowerEntity(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, String var14, String var15, String var16, String var17, String var18, String var19, String var20, String var21, String var22, String var23, String var24, String var25, String var26, List<DateList> var27) {
      this.primary = var1;
      this.power = var2;
      this.newChineseStudentId = var3;
      this.chineseInvalidTime = var4;
      this.versionCode = var5;
      this.versionName = var6;
      this.channel = var7;
      this.downloadLink = var8;
      this.mathInvalidTime = var9;
      this.examinationInvalidTime = var10;
      this.isForced = var11;
      this.isAvailable = var12;
      this.isSpecial = var13;
      this.isTesting = var14;
      this.testType = var15;
      this.createTime = var16;
      this.updateTime = var17;
      this.isValid = var18;
      this.englishInvalidTime = var19;
      this.appName = var20;
      this.appIconLink = var21;
      this.versionInfo = var22;
      this.packageName = var23;
      this.appSize = var24;
      this.checkCode = var25;
      this.midExaminationInvalidTime = var26;
      this.userAppInvalidDateList = var27;
   }

   // $FF: synthetic method
   public DesktopPowerEntity(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, String var14, String var15, String var16, String var17, String var18, String var19, String var20, String var21, String var22, String var23, String var24, String var25, String var26, List var27, int var28, DefaultConstructorMarker var29) {
      if ((var28 & 1) != 0) {
         var1 = null;
      }

      if ((var28 & 2) != 0) {
         var2 = null;
      }

      if ((var28 & 4) != 0) {
         var3 = null;
      }

      if ((var28 & 8) != 0) {
         var4 = null;
      }

      if ((var28 & 16) != 0) {
         var5 = null;
      }

      if ((var28 & 32) != 0) {
         var6 = null;
      }

      if ((var28 & 64) != 0) {
         var7 = null;
      }

      if ((var28 & 128) != 0) {
         var8 = null;
      }

      if ((var28 & 256) != 0) {
         var9 = null;
      }

      if ((var28 & 512) != 0) {
         var10 = null;
      }

      if ((var28 & 1024) != 0) {
         var11 = null;
      }

      if ((var28 & 2048) != 0) {
         var12 = null;
      }

      if ((var28 & 4096) != 0) {
         var13 = null;
      }

      if ((var28 & 8192) != 0) {
         var14 = null;
      }

      if ((var28 & 16384) != 0) {
         var15 = null;
      }

      if ((var28 & '耀') != 0) {
         var16 = null;
      }

      if ((var28 & 65536) != 0) {
         var17 = null;
      }

      if ((var28 & 131072) != 0) {
         var18 = null;
      }

      if ((var28 & 262144) != 0) {
         var19 = null;
      }

      if ((var28 & 524288) != 0) {
         var20 = null;
      }

      if ((var28 & 1048576) != 0) {
         var21 = null;
      }

      if ((var28 & 2097152) != 0) {
         var22 = null;
      }

      if ((var28 & 4194304) != 0) {
         var23 = null;
      }

      if ((var28 & 8388608) != 0) {
         var24 = null;
      }

      if ((var28 & 16777216) != 0) {
         var25 = null;
      }

      if ((var28 & 33554432) != 0) {
         var26 = null;
      }

      if ((var28 & 67108864) != 0) {
         var27 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27);
   }

   private final String component1() {
      return this.primary;
   }

   private final String component10() {
      return this.examinationInvalidTime;
   }

   private final String component11() {
      return this.isForced;
   }

   private final String component12() {
      return this.isAvailable;
   }

   private final String component13() {
      return this.isSpecial;
   }

   private final String component14() {
      return this.isTesting;
   }

   private final String component15() {
      return this.testType;
   }

   private final String component16() {
      return this.createTime;
   }

   private final String component17() {
      return this.updateTime;
   }

   private final String component18() {
      return this.isValid;
   }

   private final String component19() {
      return this.englishInvalidTime;
   }

   private final String component2() {
      return this.power;
   }

   private final String component20() {
      return this.appName;
   }

   private final String component21() {
      return this.appIconLink;
   }

   private final String component22() {
      return this.versionInfo;
   }

   private final String component23() {
      return this.packageName;
   }

   private final String component24() {
      return this.appSize;
   }

   private final String component25() {
      return this.checkCode;
   }

   private final String component26() {
      return this.midExaminationInvalidTime;
   }

   private final List<DateList> component27() {
      return this.userAppInvalidDateList;
   }

   private final String component3() {
      return this.newChineseStudentId;
   }

   private final String component4() {
      return this.chineseInvalidTime;
   }

   private final String component5() {
      return this.versionCode;
   }

   private final String component6() {
      return this.versionName;
   }

   private final String component7() {
      return this.channel;
   }

   private final String component8() {
      return this.downloadLink;
   }

   private final String component9() {
      return this.mathInvalidTime;
   }

   // $FF: synthetic method
   public static DesktopPowerEntity copy$default(DesktopPowerEntity var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, String var14, String var15, String var16, String var17, String var18, String var19, String var20, String var21, String var22, String var23, String var24, String var25, String var26, List var27, int var28, Object var29) {
      if ((var28 & 1) != 0) {
         var1 = var0.primary;
      }

      if ((var28 & 2) != 0) {
         var2 = var0.power;
      }

      if ((var28 & 4) != 0) {
         var3 = var0.newChineseStudentId;
      }

      if ((var28 & 8) != 0) {
         var4 = var0.chineseInvalidTime;
      }

      if ((var28 & 16) != 0) {
         var5 = var0.versionCode;
      }

      if ((var28 & 32) != 0) {
         var6 = var0.versionName;
      }

      if ((var28 & 64) != 0) {
         var7 = var0.channel;
      }

      if ((var28 & 128) != 0) {
         var8 = var0.downloadLink;
      }

      if ((var28 & 256) != 0) {
         var9 = var0.mathInvalidTime;
      }

      if ((var28 & 512) != 0) {
         var10 = var0.examinationInvalidTime;
      }

      if ((var28 & 1024) != 0) {
         var11 = var0.isForced;
      }

      if ((var28 & 2048) != 0) {
         var12 = var0.isAvailable;
      }

      if ((var28 & 4096) != 0) {
         var13 = var0.isSpecial;
      }

      if ((var28 & 8192) != 0) {
         var14 = var0.isTesting;
      }

      if ((var28 & 16384) != 0) {
         var15 = var0.testType;
      }

      if ((var28 & '耀') != 0) {
         var16 = var0.createTime;
      }

      if ((var28 & 65536) != 0) {
         var17 = var0.updateTime;
      }

      if ((var28 & 131072) != 0) {
         var18 = var0.isValid;
      }

      if ((var28 & 262144) != 0) {
         var19 = var0.englishInvalidTime;
      }

      if ((var28 & 524288) != 0) {
         var20 = var0.appName;
      }

      if ((var28 & 1048576) != 0) {
         var21 = var0.appIconLink;
      }

      if ((var28 & 2097152) != 0) {
         var22 = var0.versionInfo;
      }

      if ((var28 & 4194304) != 0) {
         var23 = var0.packageName;
      }

      if ((var28 & 8388608) != 0) {
         var24 = var0.appSize;
      }

      if ((var28 & 16777216) != 0) {
         var25 = var0.checkCode;
      }

      if ((var28 & 33554432) != 0) {
         var26 = var0.midExaminationInvalidTime;
      }

      if ((var28 & 67108864) != 0) {
         var27 = var0.userAppInvalidDateList;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27);
   }

   public final DesktopPowerEntity copy(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, String var13, String var14, String var15, String var16, String var17, String var18, String var19, String var20, String var21, String var22, String var23, String var24, String var25, String var26, List<DateList> var27) {
      return new DesktopPowerEntity(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DesktopPowerEntity)) {
         return false;
      } else {
         DesktopPowerEntity var2 = (DesktopPowerEntity)var1;
         if (!Intrinsics.areEqual(this.primary, var2.primary)) {
            return false;
         } else if (!Intrinsics.areEqual(this.power, var2.power)) {
            return false;
         } else if (!Intrinsics.areEqual(this.newChineseStudentId, var2.newChineseStudentId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.chineseInvalidTime, var2.chineseInvalidTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.versionCode, var2.versionCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.versionName, var2.versionName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.channel, var2.channel)) {
            return false;
         } else if (!Intrinsics.areEqual(this.downloadLink, var2.downloadLink)) {
            return false;
         } else if (!Intrinsics.areEqual(this.mathInvalidTime, var2.mathInvalidTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.examinationInvalidTime, var2.examinationInvalidTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.isForced, var2.isForced)) {
            return false;
         } else if (!Intrinsics.areEqual(this.isAvailable, var2.isAvailable)) {
            return false;
         } else if (!Intrinsics.areEqual(this.isSpecial, var2.isSpecial)) {
            return false;
         } else if (!Intrinsics.areEqual(this.isTesting, var2.isTesting)) {
            return false;
         } else if (!Intrinsics.areEqual(this.testType, var2.testType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.createTime, var2.createTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.updateTime, var2.updateTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.isValid, var2.isValid)) {
            return false;
         } else if (!Intrinsics.areEqual(this.englishInvalidTime, var2.englishInvalidTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.appName, var2.appName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.appIconLink, var2.appIconLink)) {
            return false;
         } else if (!Intrinsics.areEqual(this.versionInfo, var2.versionInfo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.packageName, var2.packageName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.appSize, var2.appSize)) {
            return false;
         } else if (!Intrinsics.areEqual(this.checkCode, var2.checkCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.midExaminationInvalidTime, var2.midExaminationInvalidTime)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.userAppInvalidDateList, var2.userAppInvalidDateList);
         }
      }
   }

   public final String getAppIconLink() {
      return this.appIconLink;
   }

   public final String getAppName() {
      return this.appName;
   }

   public final String getAppSize() {
      return this.appSize;
   }

   public final String getChannel() {
      return this.channel;
   }

   public final String getCheckCode() {
      return this.checkCode;
   }

   public final String getChineseInvalidTime() {
      return this.chineseInvalidTime;
   }

   public final String getCreateTime() {
      return this.createTime;
   }

   public final String getDownloadLink() {
      return this.downloadLink;
   }

   public final String getEnglishInvalidTime() {
      return this.englishInvalidTime;
   }

   public final String getExaminationInvalidTime() {
      return this.examinationInvalidTime;
   }

   public final String getIsAvailable() {
      return this.isAvailable;
   }

   public final String getIsForced() {
      return this.isForced;
   }

   public final String getIsSpecial() {
      return this.isSpecial;
   }

   public final String getIsTesting() {
      return this.isTesting;
   }

   public final String getIsValid() {
      return this.isValid;
   }

   public final String getMathInvalidTime() {
      return this.mathInvalidTime;
   }

   public final String getMidExaminationInvalidTime() {
      return this.midExaminationInvalidTime;
   }

   public final String getNewChineseStudentId() {
      return this.newChineseStudentId;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final String getPower() {
      return this.power;
   }

   public final String getPrimary() {
      return this.primary;
   }

   public final String getTestType() {
      return this.testType;
   }

   public final String getUpdateTime() {
      return this.updateTime;
   }

   public final List<DateList> getUserAppInvalidDateList() {
      return this.userAppInvalidDateList;
   }

   public final String getVersionCode() {
      return this.versionCode;
   }

   public final String getVersionInfo() {
      return this.versionInfo;
   }

   public final String getVersionName() {
      return this.versionName;
   }

   public int hashCode() {
      String var28 = this.primary;
      int var27 = 0;
      int var1;
      if (var28 == null) {
         var1 = 0;
      } else {
         var1 = var28.hashCode();
      }

      var28 = this.power;
      int var2;
      if (var28 == null) {
         var2 = 0;
      } else {
         var2 = var28.hashCode();
      }

      var28 = this.newChineseStudentId;
      int var3;
      if (var28 == null) {
         var3 = 0;
      } else {
         var3 = var28.hashCode();
      }

      var28 = this.chineseInvalidTime;
      int var4;
      if (var28 == null) {
         var4 = 0;
      } else {
         var4 = var28.hashCode();
      }

      var28 = this.versionCode;
      int var5;
      if (var28 == null) {
         var5 = 0;
      } else {
         var5 = var28.hashCode();
      }

      var28 = this.versionName;
      int var6;
      if (var28 == null) {
         var6 = 0;
      } else {
         var6 = var28.hashCode();
      }

      var28 = this.channel;
      int var7;
      if (var28 == null) {
         var7 = 0;
      } else {
         var7 = var28.hashCode();
      }

      var28 = this.downloadLink;
      int var8;
      if (var28 == null) {
         var8 = 0;
      } else {
         var8 = var28.hashCode();
      }

      var28 = this.mathInvalidTime;
      int var9;
      if (var28 == null) {
         var9 = 0;
      } else {
         var9 = var28.hashCode();
      }

      var28 = this.examinationInvalidTime;
      int var10;
      if (var28 == null) {
         var10 = 0;
      } else {
         var10 = var28.hashCode();
      }

      var28 = this.isForced;
      int var11;
      if (var28 == null) {
         var11 = 0;
      } else {
         var11 = var28.hashCode();
      }

      var28 = this.isAvailable;
      int var12;
      if (var28 == null) {
         var12 = 0;
      } else {
         var12 = var28.hashCode();
      }

      var28 = this.isSpecial;
      int var13;
      if (var28 == null) {
         var13 = 0;
      } else {
         var13 = var28.hashCode();
      }

      var28 = this.isTesting;
      int var14;
      if (var28 == null) {
         var14 = 0;
      } else {
         var14 = var28.hashCode();
      }

      var28 = this.testType;
      int var15;
      if (var28 == null) {
         var15 = 0;
      } else {
         var15 = var28.hashCode();
      }

      var28 = this.createTime;
      int var16;
      if (var28 == null) {
         var16 = 0;
      } else {
         var16 = var28.hashCode();
      }

      var28 = this.updateTime;
      int var17;
      if (var28 == null) {
         var17 = 0;
      } else {
         var17 = var28.hashCode();
      }

      var28 = this.isValid;
      int var18;
      if (var28 == null) {
         var18 = 0;
      } else {
         var18 = var28.hashCode();
      }

      var28 = this.englishInvalidTime;
      int var19;
      if (var28 == null) {
         var19 = 0;
      } else {
         var19 = var28.hashCode();
      }

      var28 = this.appName;
      int var20;
      if (var28 == null) {
         var20 = 0;
      } else {
         var20 = var28.hashCode();
      }

      var28 = this.appIconLink;
      int var21;
      if (var28 == null) {
         var21 = 0;
      } else {
         var21 = var28.hashCode();
      }

      var28 = this.versionInfo;
      int var22;
      if (var28 == null) {
         var22 = 0;
      } else {
         var22 = var28.hashCode();
      }

      var28 = this.packageName;
      int var23;
      if (var28 == null) {
         var23 = 0;
      } else {
         var23 = var28.hashCode();
      }

      var28 = this.appSize;
      int var24;
      if (var28 == null) {
         var24 = 0;
      } else {
         var24 = var28.hashCode();
      }

      var28 = this.checkCode;
      int var25;
      if (var28 == null) {
         var25 = 0;
      } else {
         var25 = var28.hashCode();
      }

      var28 = this.midExaminationInvalidTime;
      int var26;
      if (var28 == null) {
         var26 = 0;
      } else {
         var26 = var28.hashCode();
      }

      List var29 = this.userAppInvalidDateList;
      if (var29 != null) {
         var27 = var29.hashCode();
      }

      return (((((((((((((((((((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9) * 31 + var10) * 31 + var11) * 31 + var12) * 31 + var13) * 31 + var14) * 31 + var15) * 31 + var16) * 31 + var17) * 31 + var18) * 31 + var19) * 31 + var20) * 31 + var21) * 31 + var22) * 31 + var23) * 31 + var24) * 31 + var25) * 31 + var26) * 31 + var27;
   }

   public final void setAppIconLink(String var1) {
      this.appIconLink = var1;
   }

   public final void setAppName(String var1) {
      this.appName = var1;
   }

   public final void setAppSize(String var1) {
      this.appSize = var1;
   }

   public final void setChannel(String var1) {
      this.channel = var1;
   }

   public final void setCheckCode(String var1) {
      this.checkCode = var1;
   }

   public final void setChineseInvalidTime(String var1) {
      this.chineseInvalidTime = var1;
   }

   public final void setCreateTime(String var1) {
      this.createTime = var1;
   }

   public final void setDownloadLink(String var1) {
      this.downloadLink = var1;
   }

   public final void setEnglishInvalidTime(String var1) {
      this.englishInvalidTime = var1;
   }

   public final void setExaminationInvalidTime(String var1) {
      this.examinationInvalidTime = var1;
   }

   public final void setIsAvailable(String var1) {
      this.isAvailable = var1;
   }

   public final void setIsForced(String var1) {
      this.isForced = var1;
   }

   public final void setIsSpecial(String var1) {
      this.isSpecial = var1;
   }

   public final void setIsTesting(String var1) {
      this.isTesting = var1;
   }

   public final void setIsValid(String var1) {
      this.isValid = var1;
   }

   public final void setMathInvalidTime(String var1) {
      this.mathInvalidTime = var1;
   }

   public final void setMidExaminationInvalidTime(String var1) {
      this.midExaminationInvalidTime = var1;
   }

   public final void setNewChineseStudentId(String var1) {
      this.newChineseStudentId = var1;
   }

   public final void setPackageName(String var1) {
      this.packageName = var1;
   }

   public final void setPower(String var1) {
      this.power = var1;
   }

   public final void setPrimary(String var1) {
      this.primary = var1;
   }

   public final void setTestType(String var1) {
      this.testType = var1;
   }

   public final void setUpdateTime(String var1) {
      this.updateTime = var1;
   }

   public final void setUserAppInvalidDateList(List<DateList> var1) {
      this.userAppInvalidDateList = var1;
   }

   public final void setVersionCode(String var1) {
      this.versionCode = var1;
   }

   public final void setVersionInfo(String var1) {
      this.versionInfo = var1;
   }

   public final void setVersionName(String var1) {
      this.versionName = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DesktopPowerEntity(primary=");
      var1.append(this.primary);
      var1.append(", power=");
      var1.append(this.power);
      var1.append(", newChineseStudentId=");
      var1.append(this.newChineseStudentId);
      var1.append(", chineseInvalidTime=");
      var1.append(this.chineseInvalidTime);
      var1.append(", versionCode=");
      var1.append(this.versionCode);
      var1.append(", versionName=");
      var1.append(this.versionName);
      var1.append(", channel=");
      var1.append(this.channel);
      var1.append(", downloadLink=");
      var1.append(this.downloadLink);
      var1.append(", mathInvalidTime=");
      var1.append(this.mathInvalidTime);
      var1.append(", examinationInvalidTime=");
      var1.append(this.examinationInvalidTime);
      var1.append(", isForced=");
      var1.append(this.isForced);
      var1.append(", isAvailable=");
      var1.append(this.isAvailable);
      var1.append(", isSpecial=");
      var1.append(this.isSpecial);
      var1.append(", isTesting=");
      var1.append(this.isTesting);
      var1.append(", testType=");
      var1.append(this.testType);
      var1.append(", createTime=");
      var1.append(this.createTime);
      var1.append(", updateTime=");
      var1.append(this.updateTime);
      var1.append(", isValid=");
      var1.append(this.isValid);
      var1.append(", englishInvalidTime=");
      var1.append(this.englishInvalidTime);
      var1.append(", appName=");
      var1.append(this.appName);
      var1.append(", appIconLink=");
      var1.append(this.appIconLink);
      var1.append(", versionInfo=");
      var1.append(this.versionInfo);
      var1.append(", packageName=");
      var1.append(this.packageName);
      var1.append(", appSize=");
      var1.append(this.appSize);
      var1.append(", checkCode=");
      var1.append(this.checkCode);
      var1.append(", midExaminationInvalidTime=");
      var1.append(this.midExaminationInvalidTime);
      var1.append(", userAppInvalidDateList=");
      var1.append(this.userAppInvalidDateList);
      var1.append(')');
      return var1.toString();
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"},
      d2 = {"Lcom/tpln/core/bean/DesktopPowerEntity$DateList;", "", "(Lcom/tpln/core/bean/DesktopPowerEntity;)V", "appID", "", "getAppID", "()I", "setAppID", "(I)V", "invalidTime", "", "getInvalidTime", "()Ljava/lang/String;", "setInvalidTime", "(Ljava/lang/String;)V", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class DateList {
      private int appID;
      private String invalidTime;
      final DesktopPowerEntity this$0;

      public DateList(DesktopPowerEntity var1) {
         this.this$0 = var1;
      }

      public final int getAppID() {
         return this.appID;
      }

      public final String getInvalidTime() {
         return this.invalidTime;
      }

      public final void setAppID(int var1) {
         this.appID = var1;
      }

      public final void setInvalidTime(String var1) {
         this.invalidTime = var1;
      }
   }
}
