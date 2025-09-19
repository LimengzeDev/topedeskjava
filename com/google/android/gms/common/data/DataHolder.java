package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.sqlite.CursorWrapper;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class DataHolder extends AbstractSafeParcelable implements Closeable {
   public static final Parcelable.Creator<DataHolder> CREATOR = new zac();
   private static final Builder zaly = new zab(new String[0], (String)null);
   private boolean mClosed;
   private final int zalf;
   private final String[] zalq;
   private Bundle zalr;
   private final CursorWindow[] zals;
   private final int zalt;
   private final Bundle zalu;
   private int[] zalv;
   private int zalw;
   private boolean zalx;

   DataHolder(int var1, String[] var2, CursorWindow[] var3, int var4, Bundle var5) {
      this.mClosed = false;
      this.zalx = true;
      this.zalf = var1;
      this.zalq = var2;
      this.zals = var3;
      this.zalt = var4;
      this.zalu = var5;
   }

   public DataHolder(Cursor var1, int var2, Bundle var3) {
      this(new CursorWrapper(var1), var2, var3);
   }

   private DataHolder(Builder var1, int var2, Bundle var3) {
      this(var1.zalq, zaa((Builder)var1, -1), var2, (Bundle)null);
   }

   private DataHolder(Builder var1, int var2, Bundle var3, int var4) {
      this(var1.zalq, zaa((Builder)var1, -1), var2, var3);
   }

   // $FF: synthetic method
   DataHolder(Builder var1, int var2, Bundle var3, int var4, zab var5) {
      this(var1, var2, var3, -1);
   }

   // $FF: synthetic method
   DataHolder(Builder var1, int var2, Bundle var3, zab var4) {
      this((Builder)var1, var2, (Bundle)null);
   }

   private DataHolder(CursorWrapper var1, int var2, Bundle var3) {
      this(var1.getColumnNames(), zaa(var1), var2, var3);
   }

   public DataHolder(String[] var1, CursorWindow[] var2, int var3, Bundle var4) {
      this.mClosed = false;
      this.zalx = true;
      this.zalf = 1;
      this.zalq = (String[])Preconditions.checkNotNull(var1);
      this.zals = (CursorWindow[])Preconditions.checkNotNull(var2);
      this.zalt = var3;
      this.zalu = var4;
      this.zaca();
   }

   public static Builder builder(String[] var0) {
      return new Builder(var0, (String)null, (zab)null);
   }

   public static DataHolder empty(int var0) {
      return new DataHolder(zaly, var0, (Bundle)null);
   }

   private final void zaa(String var1, int var2) {
      Bundle var3 = this.zalr;
      if (var3 != null && var3.containsKey(var1)) {
         if (!this.isClosed()) {
            if (var2 < 0 || var2 >= this.zalw) {
               throw new CursorIndexOutOfBoundsException(var2, this.zalw);
            }
         } else {
            throw new IllegalArgumentException("Buffer is closed.");
         }
      } else {
         var1 = String.valueOf(var1);
         if (var1.length() != 0) {
            var1 = "No such column: ".concat(var1);
         } else {
            var1 = new String("No such column: ");
         }

         throw new IllegalArgumentException(var1);
      }
   }

   private static CursorWindow[] zaa(Builder var0, int var1) {
      int var2 = var0.zalq.length;
      byte var4 = 0;
      if (var2 == 0) {
         return new CursorWindow[0];
      } else {
         Object var10;
         if (var1 >= 0 && var1 < var0.zalz.size()) {
            var10 = var0.zalz.subList(0, var1);
         } else {
            var10 = var0.zalz;
         }

         int var5 = ((List)var10).size();
         CursorWindow var9 = new CursorWindow(false);
         ArrayList var12 = new ArrayList();
         var12.add(var9);
         var9.setNumColumns(var0.zalq.length);
         var1 = 0;

         for(boolean var36 = false; var1 < var5; ++var1) {
            RuntimeException var10000;
            label206: {
               boolean var6;
               boolean var10001;
               try {
                  var6 = var9.allocRow();
               } catch (RuntimeException var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label206;
               }

               if (!var6) {
                  CursorWindow var11;
                  try {
                     StringBuilder var37 = new StringBuilder(72);
                     var37.append("Allocating additional cursor window for large data set (row ");
                     var37.append(var1);
                     var37.append(")");
                     Log.d("DataHolder", var37.toString());
                     var11 = new CursorWindow(false);
                     var11.setStartPosition(var1);
                     var11.setNumColumns(var0.zalq.length);
                     var12.add(var11);
                  } catch (RuntimeException var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label206;
                  }

                  var9 = var11;

                  try {
                     if (!var11.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        var12.remove(var11);
                        return (CursorWindow[])var12.toArray(new CursorWindow[var12.size()]);
                     }
                  } catch (RuntimeException var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label206;
                  }
               }

               Map var14;
               try {
                  var14 = (Map)((List)var10).get(var1);
               } catch (RuntimeException var29) {
                  var10000 = var29;
                  var10001 = false;
                  break label206;
               }

               int var3 = 0;
               var6 = true;

               while(true) {
                  try {
                     if (var3 >= var0.zalq.length) {
                        break;
                     }
                  } catch (RuntimeException var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label206;
                  }

                  if (var6) {
                     Object var13;
                     String var40;
                     try {
                        var40 = var0.zalq[var3];
                        var13 = var14.get(var40);
                     } catch (RuntimeException var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label206;
                     }

                     label213: {
                        if (var13 == null) {
                           try {
                              var6 = var9.putNull(var1, var3);
                           } catch (RuntimeException var19) {
                              var10000 = var19;
                              var10001 = false;
                              break label206;
                           }
                        } else {
                           label211: {
                              try {
                                 if (var13 instanceof String) {
                                    var6 = var9.putString((String)var13, var1, var3);
                                    break label211;
                                 }
                              } catch (RuntimeException var24) {
                                 var10000 = var24;
                                 var10001 = false;
                                 break label206;
                              }

                              try {
                                 if (var13 instanceof Long) {
                                    var6 = var9.putLong((Long)var13, var1, var3);
                                    break label211;
                                 }
                              } catch (RuntimeException var27) {
                                 var10000 = var27;
                                 var10001 = false;
                                 break label206;
                              }

                              try {
                                 if (var13 instanceof Integer) {
                                    var6 = var9.putLong((long)(Integer)var13, var1, var3);
                                    break label211;
                                 }
                              } catch (RuntimeException var23) {
                                 var10000 = var23;
                                 var10001 = false;
                                 break label206;
                              }

                              label156: {
                                 long var7;
                                 label155: {
                                    label154: {
                                       try {
                                          if (!(var13 instanceof Boolean)) {
                                             break label156;
                                          }

                                          if ((Boolean)var13) {
                                             break label154;
                                          }
                                       } catch (RuntimeException var26) {
                                          var10000 = var26;
                                          var10001 = false;
                                          break label206;
                                       }

                                       var7 = 0L;
                                       break label155;
                                    }

                                    var7 = 1L;
                                 }

                                 try {
                                    var6 = var9.putLong(var7, var1, var3);
                                    break label211;
                                 } catch (RuntimeException var18) {
                                    var10000 = var18;
                                    var10001 = false;
                                    break label206;
                                 }
                              }

                              try {
                                 if (var13 instanceof byte[]) {
                                    var6 = var9.putBlob((byte[])var13, var1, var3);
                                    break label211;
                                 }
                              } catch (RuntimeException var22) {
                                 var10000 = var22;
                                 var10001 = false;
                                 break label206;
                              }

                              try {
                                 if (var13 instanceof Double) {
                                    var6 = var9.putDouble((Double)var13, var1, var3);
                                    break label211;
                                 }
                              } catch (RuntimeException var25) {
                                 var10000 = var25;
                                 var10001 = false;
                                 break label206;
                              }

                              try {
                                 if (!(var13 instanceof Float)) {
                                    break label213;
                                 }

                                 var6 = var9.putDouble((double)(Float)var13, var1, var3);
                              } catch (RuntimeException var21) {
                                 var10000 = var21;
                                 var10001 = false;
                                 break label206;
                              }
                           }
                        }

                        ++var3;
                        continue;
                     }

                     try {
                        String var38 = String.valueOf(var13);
                        var2 = String.valueOf(var40).length();
                        var1 = String.valueOf(var38).length();
                        StringBuilder var39 = new StringBuilder(var2 + 32 + var1);
                        var39.append("Unsupported object for column ");
                        var39.append(var40);
                        var39.append(": ");
                        var39.append(var38);
                        IllegalArgumentException var33 = new IllegalArgumentException(var39.toString());
                        throw var33;
                     } catch (RuntimeException var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label206;
                     }
                  }
                  break;
               }

               if (var6) {
                  var36 = false;
                  continue;
               }

               if (!var36) {
                  label119: {
                     try {
                        StringBuilder var41 = new StringBuilder(74);
                        var41.append("Couldn't populate window data for row ");
                        var41.append(var1);
                        var41.append(" - allocating new window.");
                        Log.d("DataHolder", var41.toString());
                        var9.freeLastRow();
                        var9 = new CursorWindow(false);
                        var9.setStartPosition(var1);
                        var9.setNumColumns(var0.zalq.length);
                        var12.add(var9);
                     } catch (RuntimeException var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label119;
                     }

                     --var1;
                     var36 = true;
                     continue;
                  }
               } else {
                  try {
                     zaa var35 = new zaa("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                     throw var35;
                  } catch (RuntimeException var16) {
                     var10000 = var16;
                     var10001 = false;
                  }
               }
            }

            RuntimeException var34 = var10000;
            var2 = var12.size();

            for(var1 = var4; var1 < var2; ++var1) {
               ((CursorWindow)var12.get(var1)).close();
            }

            throw var34;
         }

         return (CursorWindow[])var12.toArray(new CursorWindow[var12.size()]);
      }
   }

   private static CursorWindow[] zaa(CursorWrapper var0) {
      ArrayList var5 = new ArrayList();

      label430: {
         Throwable var10000;
         label434: {
            int var2;
            CursorWindow var4;
            boolean var10001;
            try {
               var2 = var0.getCount();
               var4 = var0.getWindow();
            } catch (Throwable var47) {
               var10000 = var47;
               var10001 = false;
               break label434;
            }

            int var1;
            label425: {
               if (var4 != null) {
                  try {
                     if (var4.getStartPosition() == 0) {
                        var4.acquireReference();
                        var0.setWindow((CursorWindow)null);
                        var5.add(var4);
                        var1 = var4.getNumRows();
                        break label425;
                     }
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label434;
                  }
               }

               var1 = 0;
            }

            while(true) {
               if (var1 >= var2) {
                  break label430;
               }

               try {
                  if (!var0.moveToPosition(var1)) {
                     break label430;
                  }

                  var4 = var0.getWindow();
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break;
               }

               if (var4 != null) {
                  try {
                     var4.acquireReference();
                     var0.setWindow((CursorWindow)null);
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break;
                  }
               } else {
                  try {
                     var4 = new CursorWindow(false);
                     var4.setStartPosition(var1);
                     var0.fillWindow(var1, var4);
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break;
                  }
               }

               int var3;
               try {
                  if (var4.getNumRows() == 0) {
                     break label430;
                  }

                  var5.add(var4);
                  var1 = var4.getStartPosition();
                  var3 = var4.getNumRows();
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break;
               }

               var1 += var3;
            }
         }

         Throwable var48 = var10000;
         var0.close();
         throw var48;
      }

      var0.close();
      return (CursorWindow[])var5.toArray(new CursorWindow[var5.size()]);
   }

   public final void close() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label217: {
         label221: {
            try {
               if (this.mClosed) {
                  break label221;
               }

               this.mClosed = true;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label217;
            }

            int var1 = 0;

            while(true) {
               try {
                  CursorWindow[] var2 = this.zals;
                  if (var1 >= var2.length) {
                     break;
                  }

                  var2[var1].close();
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label217;
               }

               ++var1;
            }
         }

         label204:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label204;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   protected final void finalize() throws Throwable {
      try {
         if (this.zalx && this.zals.length > 0 && !this.isClosed()) {
            this.close();
            String var2 = this.toString();
            int var1 = String.valueOf(var2).length();
            StringBuilder var3 = new StringBuilder(var1 + 178);
            var3.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
            var3.append(var2);
            var3.append(")");
            Log.e("DataBuffer", var3.toString());
         }
      } finally {
         super.finalize();
      }

   }

   public final boolean getBoolean(String var1, int var2, int var3) {
      this.zaa(var1, var2);
      return Long.valueOf(this.zals[var3].getLong(var2, this.zalr.getInt(var1))) == 1L;
   }

   public final byte[] getByteArray(String var1, int var2, int var3) {
      this.zaa(var1, var2);
      return this.zals[var3].getBlob(var2, this.zalr.getInt(var1));
   }

   public final int getCount() {
      return this.zalw;
   }

   public final int getInteger(String var1, int var2, int var3) {
      this.zaa(var1, var2);
      return this.zals[var3].getInt(var2, this.zalr.getInt(var1));
   }

   public final long getLong(String var1, int var2, int var3) {
      this.zaa(var1, var2);
      return this.zals[var3].getLong(var2, this.zalr.getInt(var1));
   }

   public final Bundle getMetadata() {
      return this.zalu;
   }

   public final int getStatusCode() {
      return this.zalt;
   }

   public final String getString(String var1, int var2, int var3) {
      this.zaa(var1, var2);
      return this.zals[var3].getString(var2, this.zalr.getInt(var1));
   }

   public final int getWindowIndex(int var1) {
      int var3 = 0;
      boolean var4;
      if (var1 >= 0 && var1 < this.zalw) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkState(var4);

      int var2;
      int[] var5;
      while(true) {
         var5 = this.zalv;
         var2 = var3;
         if (var3 >= var5.length) {
            break;
         }

         if (var1 < var5[var3]) {
            var2 = var3 - 1;
            break;
         }

         ++var3;
      }

      var1 = var2;
      if (var2 == var5.length) {
         var1 = var2 - 1;
      }

      return var1;
   }

   public final boolean hasColumn(String var1) {
      return this.zalr.containsKey(var1);
   }

   public final boolean hasNull(String var1, int var2, int var3) {
      this.zaa(var1, var2);
      return this.zals[var3].isNull(var2, this.zalr.getInt(var1));
   }

   public final boolean isClosed() {
      // $FF: Couldn't be decompiled
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeStringArray(var1, 1, this.zalq, false);
      SafeParcelWriter.writeTypedArray(var1, 2, this.zals, var2, false);
      SafeParcelWriter.writeInt(var1, 3, this.getStatusCode());
      SafeParcelWriter.writeBundle(var1, 4, this.getMetadata(), false);
      SafeParcelWriter.writeInt(var1, 1000, this.zalf);
      SafeParcelWriter.finishObjectHeader(var1, var3);
      if ((var2 & 1) != 0) {
         this.close();
      }

   }

   public final float zaa(String var1, int var2, int var3) {
      this.zaa(var1, var2);
      return this.zals[var3].getFloat(var2, this.zalr.getInt(var1));
   }

   public final void zaa(String var1, int var2, int var3, CharArrayBuffer var4) {
      this.zaa(var1, var2);
      this.zals[var3].copyStringToBuffer(var2, this.zalr.getInt(var1), var4);
   }

   public final double zab(String var1, int var2, int var3) {
      this.zaa(var1, var2);
      return this.zals[var3].getDouble(var2, this.zalr.getInt(var1));
   }

   public final void zaca() {
      this.zalr = new Bundle();
      int var2 = 0;
      int var1 = 0;

      while(true) {
         String[] var4 = this.zalq;
         if (var1 >= var4.length) {
            this.zalv = new int[this.zals.length];
            var1 = 0;

            while(true) {
               CursorWindow[] var5 = this.zals;
               if (var2 >= var5.length) {
                  this.zalw = var1;
                  return;
               }

               this.zalv[var2] = var1;
               int var3 = var5[var2].getStartPosition();
               var1 += this.zals[var2].getNumRows() - (var1 - var3);
               ++var2;
            }
         }

         this.zalr.putInt(var4[var1], var1);
         ++var1;
      }
   }

   public static class Builder {
      private final String[] zalq;
      private final ArrayList<HashMap<String, Object>> zalz;
      private final String zama;
      private final HashMap<Object, Integer> zamb;
      private boolean zamc;
      private String zamd;

      private Builder(String[] var1, String var2) {
         this.zalq = (String[])Preconditions.checkNotNull(var1);
         this.zalz = new ArrayList();
         this.zama = var2;
         this.zamb = new HashMap();
         this.zamc = false;
         this.zamd = null;
      }

      // $FF: synthetic method
      Builder(String[] var1, String var2, zab var3) {
         this(var1, (String)null);
      }

      public DataHolder build(int var1) {
         return new DataHolder(this, var1, (Bundle)null, (zab)null);
      }

      public DataHolder build(int var1, Bundle var2) {
         return new DataHolder(this, var1, var2, -1, (zab)null);
      }

      public Builder withRow(ContentValues var1) {
         Asserts.checkNotNull(var1);
         HashMap var2 = new HashMap(var1.size());
         Iterator var3 = var1.valueSet().iterator();

         while(var3.hasNext()) {
            Map.Entry var4 = (Map.Entry)var3.next();
            var2.put((String)var4.getKey(), var4.getValue());
         }

         return this.zaa(var2);
      }

      public Builder zaa(HashMap<String, Object> var1) {
         int var2;
         label22: {
            Asserts.checkNotNull(var1);
            String var3 = this.zama;
            if (var3 != null) {
               Object var5 = var1.get(var3);
               if (var5 != null) {
                  Integer var4 = (Integer)this.zamb.get(var5);
                  if (var4 != null) {
                     var2 = var4;
                     break label22;
                  }

                  this.zamb.put(var5, this.zalz.size());
               }
            }

            var2 = -1;
         }

         if (var2 == -1) {
            this.zalz.add(var1);
         } else {
            this.zalz.remove(var2);
            this.zalz.add(var2, var1);
         }

         this.zamc = false;
         return this;
      }
   }

   public static final class zaa extends RuntimeException {
      public zaa(String var1) {
         super(var1);
      }
   }
}
