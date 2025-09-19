package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.util.Log;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MMKV implements SharedPreferences, SharedPreferences.Editor {
   private static final int ASHMEM_MODE = 8;
   private static final int CONTEXT_MODE_MULTI_PROCESS = 4;
   public static final int MULTI_PROCESS_MODE = 2;
   public static final int SINGLE_PROCESS_MODE = 1;
   private static MMKVHandler gCallbackHandler;
   private static MMKVContentChangeNotification gContentChangeNotify;
   private static boolean gWantLogReDirecting;
   private static MMKVLogLevel[] index2LogLevel;
   private static EnumMap<MMKVLogLevel, Integer> logLevel2Index;
   private static final HashMap<String, Parcelable.Creator<?>> mCreators;
   private static EnumMap<MMKVRecoverStrategic, Integer> recoverIndex;
   private static String rootDir;
   private long nativeHandle;

   static {
      EnumMap var1 = new EnumMap(MMKVRecoverStrategic.class);
      recoverIndex = var1;
      MMKVRecoverStrategic var2 = MMKVRecoverStrategic.OnErrorDiscard;
      Integer var0 = 0;
      var1.put(var2, var0);
      EnumMap var3 = recoverIndex;
      var2 = MMKVRecoverStrategic.OnErrorRecover;
      Integer var4 = 1;
      var3.put(var2, var4);
      EnumMap var5 = new EnumMap(MMKVLogLevel.class);
      logLevel2Index = var5;
      var5.put(MMKVLogLevel.LevelDebug, var0);
      logLevel2Index.put(MMKVLogLevel.LevelInfo, var4);
      logLevel2Index.put(MMKVLogLevel.LevelWarning, 2);
      logLevel2Index.put(MMKVLogLevel.LevelError, 3);
      logLevel2Index.put(MMKVLogLevel.LevelNone, 4);
      index2LogLevel = new MMKVLogLevel[]{MMKVLogLevel.LevelDebug, MMKVLogLevel.LevelInfo, MMKVLogLevel.LevelWarning, MMKVLogLevel.LevelError, MMKVLogLevel.LevelNone};
      rootDir = null;
      mCreators = new HashMap();
      gWantLogReDirecting = false;
   }

   private MMKV(long var1) {
      this.nativeHandle = var1;
   }

   private native boolean containsKey(long var1, String var3);

   private native long count(long var1);

   private static native long createNB(int var0);

   public static NativeBuffer createNativeBuffer(int var0) {
      long var1 = createNB(var0);
      return var1 <= 0L ? null : new NativeBuffer(var1, var0);
   }

   private native boolean decodeBool(long var1, String var3, boolean var4);

   private native byte[] decodeBytes(long var1, String var3);

   private native double decodeDouble(long var1, String var3, double var4);

   private native float decodeFloat(long var1, String var3, float var4);

   private native int decodeInt(long var1, String var3, int var4);

   private native long decodeLong(long var1, String var3, long var4);

   private native String decodeString(long var1, String var3, String var4);

   private native String[] decodeStringSet(long var1, String var3);

   public static MMKV defaultMMKV() {
      if (rootDir != null) {
         return new MMKV(getDefaultMMKV(1, (String)null));
      } else {
         throw new IllegalStateException("You should Call MMKV.initialize() first.");
      }
   }

   public static MMKV defaultMMKV(int var0, String var1) {
      if (rootDir != null) {
         return new MMKV(getDefaultMMKV(var0, var1));
      } else {
         throw new IllegalStateException("You should Call MMKV.initialize() first.");
      }
   }

   private static native void destroyNB(long var0, int var2);

   public static void destroyNativeBuffer(NativeBuffer var0) {
      destroyNB(var0.pointer, var0.size);
   }

   private native boolean encodeBool(long var1, String var3, boolean var4);

   private native boolean encodeBytes(long var1, String var3, byte[] var4);

   private native boolean encodeDouble(long var1, String var3, double var4);

   private native boolean encodeFloat(long var1, String var3, float var4);

   private native boolean encodeInt(long var1, String var3, int var4);

   private native boolean encodeLong(long var1, String var3, long var4);

   private native boolean encodeSet(long var1, String var3, String[] var4);

   private native boolean encodeString(long var1, String var3, String var4);

   private static native long getDefaultMMKV(int var0, String var1);

   private static native long getMMKVWithAshmemFD(String var0, int var1, int var2, String var3);

   private static native long getMMKVWithID(String var0, int var1, String var2, String var3);

   private static native long getMMKVWithIDAndSize(String var0, int var1, int var2, String var3);

   public static String getRootDir() {
      return rootDir;
   }

   public static String initialize(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getFilesDir().getAbsolutePath());
      var1.append("/mmkv");
      return initialize(var1.toString(), (LibLoader)null, MMKVLogLevel.LevelInfo);
   }

   public static String initialize(Context var0, MMKVLogLevel var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0.getFilesDir().getAbsolutePath());
      var2.append("/mmkv");
      return initialize(var2.toString(), (LibLoader)null, var1);
   }

   public static String initialize(String var0) {
      return initialize(var0, (LibLoader)null, MMKVLogLevel.LevelInfo);
   }

   public static String initialize(String var0, LibLoader var1) {
      return initialize(var0, var1, MMKVLogLevel.LevelInfo);
   }

   public static String initialize(String var0, LibLoader var1, MMKVLogLevel var2) {
      if (var1 != null) {
         var1.loadLibrary("mmkv");
      } else {
         System.loadLibrary("mmkv");
      }

      rootDir = var0;
      jniInitialize(var0, logLevel2Int(var2));
      return var0;
   }

   public static String initialize(String var0, MMKVLogLevel var1) {
      return initialize(var0, (LibLoader)null, var1);
   }

   public static native boolean isFileValid(String var0);

   private static native void jniInitialize(String var0, int var1);

   private static int logLevel2Int(MMKVLogLevel var0) {
      int var2 = null.$SwitchMap$com$tencent$mmkv$MMKVLogLevel[var0.ordinal()];
      byte var1 = 4;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               var1 = 2;
               return var1;
            }

            if (var2 == 4) {
               var1 = 3;
               return var1;
            }

            if (var2 == 5) {
               return var1;
            }
         }

         var1 = 1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   private static void mmkvLogImp(int var0, String var1, int var2, String var3, String var4) {
      MMKVHandler var5 = gCallbackHandler;
      if (var5 != null && gWantLogReDirecting) {
         var5.mmkvLog(index2LogLevel[var0], var1, var2, var3, var4);
      } else {
         var0 = null.$SwitchMap$com$tencent$mmkv$MMKVLogLevel[index2LogLevel[var0].ordinal()];
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 == 4) {
                     Log.e("MMKV", var4);
                  }
               } else {
                  Log.w("MMKV", var4);
               }
            } else {
               Log.i("MMKV", var4);
            }
         } else {
            Log.d("MMKV", var4);
         }
      }

   }

   public static MMKV mmkvWithAshmemFD(String var0, int var1, int var2, String var3) {
      return new MMKV(getMMKVWithAshmemFD(var0, var1, var2, var3));
   }

   public static MMKV mmkvWithAshmemID(Context var0, String var1, int var2, int var3, String var4) {
      if (rootDir != null) {
         String var5 = MMKVContentProvider.getProcessNameByPID(var0, Process.myPid());
         if (var5 != null && var5.length() != 0) {
            if (var5.contains(":")) {
               Uri var13 = MMKVContentProvider.contentUri(var0);
               if (var13 == null) {
                  simpleLog(MMKVLogLevel.LevelError, "MMKVContentProvider has invalid authority");
                  return null;
               } else {
                  MMKVLogLevel var6 = MMKVLogLevel.LevelInfo;
                  StringBuilder var7 = new StringBuilder();
                  var7.append("getting parcelable mmkv in process, Uri = ");
                  var7.append(var13);
                  simpleLog(var6, var7.toString());
                  Bundle var14 = new Bundle();
                  var14.putInt("KEY_SIZE", var2);
                  var14.putInt("KEY_MODE", var3);
                  if (var4 != null) {
                     var14.putString("KEY_CRYPT", var4);
                  }

                  Bundle var8 = var0.getContentResolver().call(var13, "mmkvFromAshmemID", var1, var14);
                  if (var8 != null) {
                     var8.setClassLoader(ParcelableMMKV.class.getClassLoader());
                     ParcelableMMKV var9 = (ParcelableMMKV)var8.getParcelable("KEY");
                     if (var9 != null) {
                        MMKV var11 = var9.toMMKV();
                        if (var11 != null) {
                           MMKVLogLevel var12 = MMKVLogLevel.LevelInfo;
                           StringBuilder var10 = new StringBuilder();
                           var10.append(var11.mmapID());
                           var10.append(" fd = ");
                           var10.append(var11.ashmemFD());
                           var10.append(", meta fd = ");
                           var10.append(var11.ashmemMetaFD());
                           simpleLog(var12, var10.toString());
                        }

                        return var11;
                     }
                  }

                  return null;
               }
            } else {
               simpleLog(MMKVLogLevel.LevelInfo, "getting mmkv in main process");
               return new MMKV(getMMKVWithIDAndSize(var1, var2, var3 | 8, var4));
            }
         } else {
            simpleLog(MMKVLogLevel.LevelError, "process name detect fail, try again later");
            return null;
         }
      } else {
         throw new IllegalStateException("You should Call MMKV.initialize() first.");
      }
   }

   public static MMKV mmkvWithID(String var0) {
      if (rootDir != null) {
         return new MMKV(getMMKVWithID(var0, 1, (String)null, (String)null));
      } else {
         throw new IllegalStateException("You should Call MMKV.initialize() first.");
      }
   }

   public static MMKV mmkvWithID(String var0, int var1) {
      if (rootDir != null) {
         return new MMKV(getMMKVWithID(var0, var1, (String)null, (String)null));
      } else {
         throw new IllegalStateException("You should Call MMKV.initialize() first.");
      }
   }

   public static MMKV mmkvWithID(String var0, int var1, String var2) {
      if (rootDir != null) {
         return new MMKV(getMMKVWithID(var0, var1, var2, (String)null));
      } else {
         throw new IllegalStateException("You should Call MMKV.initialize() first.");
      }
   }

   public static MMKV mmkvWithID(String var0, int var1, String var2, String var3) {
      if (rootDir != null) {
         long var4 = getMMKVWithID(var0, var1, var2, var3);
         return var4 == 0L ? null : new MMKV(var4);
      } else {
         throw new IllegalStateException("You should Call MMKV.initialize() first.");
      }
   }

   public static MMKV mmkvWithID(String var0, String var1) {
      if (rootDir != null) {
         long var2 = getMMKVWithID(var0, 1, (String)null, var1);
         return var2 == 0L ? null : new MMKV(var2);
      } else {
         throw new IllegalStateException("You should Call MMKV.initialize() first.");
      }
   }

   private static void onContentChangedByOuterProcess(String var0) {
      MMKVContentChangeNotification var1 = gContentChangeNotify;
      if (var1 != null) {
         var1.onContentChangedByOuterProcess(var0);
      }

   }

   public static native void onExit();

   private static int onMMKVCRCCheckFail(String var0) {
      MMKVRecoverStrategic var2 = MMKVRecoverStrategic.OnErrorDiscard;
      MMKVHandler var3 = gCallbackHandler;
      if (var3 != null) {
         var2 = var3.onMMKVCRCCheckFail(var0);
      }

      MMKVLogLevel var6 = MMKVLogLevel.LevelInfo;
      StringBuilder var4 = new StringBuilder();
      var4.append("Recover strategic for ");
      var4.append(var0);
      var4.append(" is ");
      var4.append(var2);
      simpleLog(var6, var4.toString());
      Integer var5 = (Integer)recoverIndex.get(var2);
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5;
      }

      return var1;
   }

   private static int onMMKVFileLengthError(String var0) {
      MMKVRecoverStrategic var2 = MMKVRecoverStrategic.OnErrorDiscard;
      MMKVHandler var3 = gCallbackHandler;
      if (var3 != null) {
         var2 = var3.onMMKVFileLengthError(var0);
      }

      MMKVLogLevel var6 = MMKVLogLevel.LevelInfo;
      StringBuilder var4 = new StringBuilder();
      var4.append("Recover strategic for ");
      var4.append(var0);
      var4.append(" is ");
      var4.append(var2);
      simpleLog(var6, var4.toString());
      Integer var5 = (Integer)recoverIndex.get(var2);
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5;
      }

      return var1;
   }

   public static native int pageSize();

   public static void registerContentChangeNotify(MMKVContentChangeNotification var0) {
      gContentChangeNotify = var0;
      boolean var1;
      if (var0 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      setWantsContentChangeNotify(var1);
   }

   public static void registerHandler(MMKVHandler var0) {
      gCallbackHandler = var0;
      if (var0.wantLogRedirecting()) {
         setCallbackHandler(true, true);
         gWantLogReDirecting = true;
      } else {
         setCallbackHandler(false, true);
         gWantLogReDirecting = false;
      }

   }

   private native void removeValueForKey(long var1, String var3);

   private static native void setCallbackHandler(boolean var0, boolean var1);

   private static native void setLogLevel(int var0);

   public static void setLogLevel(MMKVLogLevel var0) {
      setLogLevel(logLevel2Int(var0));
   }

   private static native void setWantsContentChangeNotify(boolean var0);

   private static void simpleLog(MMKVLogLevel var0, String var1) {
      StackTraceElement[] var3 = Thread.currentThread().getStackTrace();
      StackTraceElement var5 = var3[var3.length - 1];
      Integer var4 = (Integer)logLevel2Index.get(var0);
      int var2;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4;
      }

      mmkvLogImp(var2, var5.getFileName(), var5.getLineNumber(), var5.getMethodName(), var1);
   }

   private native void sync(boolean var1);

   private native long totalSize(long var1);

   public static void unregisterContentChangeNotify() {
      gContentChangeNotify = null;
      setWantsContentChangeNotify(false);
   }

   public static void unregisterHandler() {
      gCallbackHandler = null;
      setCallbackHandler(false, false);
      gWantLogReDirecting = false;
   }

   private native int valueSize(long var1, String var3, boolean var4);

   private native int writeValueToNB(long var1, String var3, long var4, int var6);

   public native String[] allKeys();

   public void apply() {
      this.sync(false);
   }

   public native int ashmemFD();

   public native int ashmemMetaFD();

   public void async() {
      this.sync(false);
   }

   public native void checkContentChangedByOuterProcess();

   public native void checkReSetCryptKey(String var1);

   public SharedPreferences.Editor clear() {
      this.clearAll();
      return this;
   }

   public native void clearAll();

   public native void clearMemoryCache();

   public native void close();

   public boolean commit() {
      this.sync(true);
      return true;
   }

   public boolean contains(String var1) {
      return this.containsKey(var1);
   }

   public boolean containsKey(String var1) {
      return this.containsKey(this.nativeHandle, var1);
   }

   public long count() {
      return this.count(this.nativeHandle);
   }

   public native String cryptKey();

   public boolean decodeBool(String var1) {
      return this.decodeBool(this.nativeHandle, var1, false);
   }

   public boolean decodeBool(String var1, boolean var2) {
      return this.decodeBool(this.nativeHandle, var1, var2);
   }

   public byte[] decodeBytes(String var1) {
      return this.decodeBytes(var1, (byte[])null);
   }

   public byte[] decodeBytes(String var1, byte[] var2) {
      byte[] var3 = this.decodeBytes(this.nativeHandle, var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   public double decodeDouble(String var1) {
      return this.decodeDouble(this.nativeHandle, var1, 0.0);
   }

   public double decodeDouble(String var1, double var2) {
      return this.decodeDouble(this.nativeHandle, var1, var2);
   }

   public float decodeFloat(String var1) {
      return this.decodeFloat(this.nativeHandle, var1, 0.0F);
   }

   public float decodeFloat(String var1, float var2) {
      return this.decodeFloat(this.nativeHandle, var1, var2);
   }

   public int decodeInt(String var1) {
      return this.decodeInt(this.nativeHandle, var1, 0);
   }

   public int decodeInt(String var1, int var2) {
      return this.decodeInt(this.nativeHandle, var1, var2);
   }

   public long decodeLong(String var1) {
      return this.decodeLong(this.nativeHandle, var1, 0L);
   }

   public long decodeLong(String var1, long var2) {
      return this.decodeLong(this.nativeHandle, var1, var2);
   }

   public <T extends Parcelable> T decodeParcelable(String var1, Class<T> var2) {
      return this.decodeParcelable(var1, var2, (Parcelable)null);
   }

   public <T extends Parcelable> T decodeParcelable(String param1, Class<T> param2, T param3) {
      // $FF: Couldn't be decompiled
   }

   public String decodeString(String var1) {
      return this.decodeString(this.nativeHandle, var1, (String)null);
   }

   public String decodeString(String var1, String var2) {
      return this.decodeString(this.nativeHandle, var1, var2);
   }

   public Set<String> decodeStringSet(String var1) {
      return this.decodeStringSet(var1, (Set)null);
   }

   public Set<String> decodeStringSet(String var1, Set<String> var2) {
      return this.decodeStringSet(var1, var2, HashSet.class);
   }

   public Set<String> decodeStringSet(String var1, Set<String> var2, Class<? extends Set> var3) {
      String[] var5 = this.decodeStringSet(this.nativeHandle, var1);
      if (var5 == null) {
         return var2;
      } else {
         Set var6;
         try {
            var6 = (Set)var3.newInstance();
         } catch (InstantiationException | IllegalAccessException var4) {
            return var2;
         }

         var6.addAll(Arrays.asList(var5));
         return var6;
      }
   }

   public SharedPreferences.Editor edit() {
      return this;
   }

   public boolean encode(String var1, double var2) {
      return this.encodeDouble(this.nativeHandle, var1, var2);
   }

   public boolean encode(String var1, float var2) {
      return this.encodeFloat(this.nativeHandle, var1, var2);
   }

   public boolean encode(String var1, int var2) {
      return this.encodeInt(this.nativeHandle, var1, var2);
   }

   public boolean encode(String var1, long var2) {
      return this.encodeLong(this.nativeHandle, var1, var2);
   }

   public boolean encode(String var1, Parcelable var2) {
      Parcel var3 = Parcel.obtain();
      var2.writeToParcel(var3, var2.describeContents());
      byte[] var4 = var3.marshall();
      var3.recycle();
      return this.encodeBytes(this.nativeHandle, var1, var4);
   }

   public boolean encode(String var1, String var2) {
      return this.encodeString(this.nativeHandle, var1, var2);
   }

   public boolean encode(String var1, Set<String> var2) {
      return this.encodeSet(this.nativeHandle, var1, (String[])var2.toArray(new String[0]));
   }

   public boolean encode(String var1, boolean var2) {
      return this.encodeBool(this.nativeHandle, var1, var2);
   }

   public boolean encode(String var1, byte[] var2) {
      return this.encodeBytes(this.nativeHandle, var1, var2);
   }

   public Map<String, ?> getAll() {
      throw new UnsupportedOperationException("use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
   }

   public boolean getBoolean(String var1, boolean var2) {
      return this.decodeBool(this.nativeHandle, var1, var2);
   }

   public byte[] getBytes(String var1, byte[] var2) {
      return this.decodeBytes(var1, var2);
   }

   public float getFloat(String var1, float var2) {
      return this.decodeFloat(this.nativeHandle, var1, var2);
   }

   public int getInt(String var1, int var2) {
      return this.decodeInt(this.nativeHandle, var1, var2);
   }

   public long getLong(String var1, long var2) {
      return this.decodeLong(this.nativeHandle, var1, var2);
   }

   public String getString(String var1, String var2) {
      return this.decodeString(this.nativeHandle, var1, var2);
   }

   public Set<String> getStringSet(String var1, Set<String> var2) {
      return this.decodeStringSet(var1, var2);
   }

   public int getValueActualSize(String var1) {
      return this.valueSize(this.nativeHandle, var1, true);
   }

   public int getValueSize(String var1) {
      return this.valueSize(this.nativeHandle, var1, false);
   }

   public int importFromSharedPreferences(SharedPreferences var1) {
      Map var6 = var1.getAll();
      if (var6 != null && var6.size() > 0) {
         Iterator var2 = var6.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            String var4 = (String)var3.getKey();
            Object var7 = var3.getValue();
            if (var4 != null && var7 != null) {
               if (var7 instanceof Boolean) {
                  this.encodeBool(this.nativeHandle, var4, (Boolean)var7);
               } else if (var7 instanceof Integer) {
                  this.encodeInt(this.nativeHandle, var4, (Integer)var7);
               } else if (var7 instanceof Long) {
                  this.encodeLong(this.nativeHandle, var4, (Long)var7);
               } else if (var7 instanceof Float) {
                  this.encodeFloat(this.nativeHandle, var4, (Float)var7);
               } else if (var7 instanceof Double) {
                  this.encodeDouble(this.nativeHandle, var4, (Double)var7);
               } else if (var7 instanceof String) {
                  this.encodeString(this.nativeHandle, var4, (String)var7);
               } else if (var7 instanceof Set) {
                  this.encode(var4, (Set)var7);
               } else {
                  MMKVLogLevel var5 = MMKVLogLevel.LevelError;
                  StringBuilder var8 = new StringBuilder();
                  var8.append("unknown type: ");
                  var8.append(var7.getClass());
                  simpleLog(var5, var8.toString());
               }
            }
         }

         return var6.size();
      } else {
         return 0;
      }
   }

   public native void lock();

   public native String mmapID();

   public SharedPreferences.Editor putBoolean(String var1, boolean var2) {
      this.encodeBool(this.nativeHandle, var1, var2);
      return this;
   }

   public SharedPreferences.Editor putBytes(String var1, byte[] var2) {
      this.encode(var1, var2);
      return this;
   }

   public SharedPreferences.Editor putFloat(String var1, float var2) {
      this.encodeFloat(this.nativeHandle, var1, var2);
      return this;
   }

   public SharedPreferences.Editor putInt(String var1, int var2) {
      this.encodeInt(this.nativeHandle, var1, var2);
      return this;
   }

   public SharedPreferences.Editor putLong(String var1, long var2) {
      this.encodeLong(this.nativeHandle, var1, var2);
      return this;
   }

   public SharedPreferences.Editor putString(String var1, String var2) {
      this.encodeString(this.nativeHandle, var1, var2);
      return this;
   }

   public SharedPreferences.Editor putStringSet(String var1, Set<String> var2) {
      this.encode(var1, var2);
      return this;
   }

   public native boolean reKey(String var1);

   public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener var1) {
      throw new UnsupportedOperationException("Not implement in MMKV");
   }

   public SharedPreferences.Editor remove(String var1) {
      this.removeValueForKey(var1);
      return this;
   }

   public void removeValueForKey(String var1) {
      this.removeValueForKey(this.nativeHandle, var1);
   }

   public native void removeValuesForKeys(String[] var1);

   public void sync() {
      this.sync(true);
   }

   public long totalSize() {
      return this.totalSize(this.nativeHandle);
   }

   public native void trim();

   public native boolean tryLock();

   public native void unlock();

   public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener var1) {
      throw new UnsupportedOperationException("Not implement in MMKV");
   }

   public int writeValueToNativeBuffer(String var1, NativeBuffer var2) {
      return this.writeValueToNB(this.nativeHandle, var1, var2.pointer, var2.size);
   }

   public interface LibLoader {
      void loadLibrary(String var1);
   }
}
