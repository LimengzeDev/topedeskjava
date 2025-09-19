package com.tpln.core.share;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J/\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016JK\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u0018J9\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lcom/tpln/core/share/TplnShareProvider;", "Landroid/content/ContentProvider;", "()V", "dbHelper", "Lcom/tpln/core/share/TplnShareDBHelper;", "delete", "", "uri", "Landroid/net/Uri;", "selection", "", "selectionArgs", "", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "getType", "insert", "values", "Landroid/content/ContentValues;", "onCreate", "", "query", "Landroid/database/Cursor;", "projection", "sortOrder", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TplnShareProvider extends ContentProvider {
   private TplnShareDBHelper dbHelper;

   public int delete(Uri var1, String var2, String[] var3) {
      Intrinsics.checkNotNullParameter(var1, "uri");
      TplnShareDBHelper var6 = this.dbHelper;
      TplnShareDBHelper var5 = var6;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("dbHelper");
         var5 = null;
      }

      int var4 = var5.getWritableDatabase().delete("tpln_shared_data", var2, var3);
      Context var7 = this.getContext();
      if (var7 != null) {
         ContentResolver var8 = var7.getContentResolver();
         if (var8 != null) {
            var8.notifyChange(var1, (ContentObserver)null);
         }
      }

      return var4;
   }

   public String getType(Uri var1) {
      Intrinsics.checkNotNullParameter(var1, "uri");
      return null;
   }

   public Uri insert(Uri var1, ContentValues var2) {
      Intrinsics.checkNotNullParameter(var1, "uri");
      TplnShareDBHelper var4 = this.dbHelper;
      TplnShareDBHelper var3 = var4;
      if (var4 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("dbHelper");
         var3 = null;
      }

      var1 = ContentUris.withAppendedId(var1, var3.getWritableDatabase().insert("tpln_shared_data", (String)null, var2));
      Intrinsics.checkNotNullExpressionValue(var1, "withAppendedId(uri, id)");
      Context var5 = this.getContext();
      if (var5 != null) {
         ContentResolver var6 = var5.getContentResolver();
         if (var6 != null) {
            var6.notifyChange(var1, (ContentObserver)null);
         }
      }

      return var1;
   }

   public boolean onCreate() {
      this.dbHelper = new TplnShareDBHelper(this.getContext());
      return true;
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "uri");
      TplnShareDBHelper var6 = this.dbHelper;
      TplnShareDBHelper var7 = var6;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("dbHelper");
         var7 = null;
      }

      return var7.getReadableDatabase().query("tpln_shared_data", var2, var3, var4, (String)null, (String)null, var5);
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      Intrinsics.checkNotNullParameter(var1, "uri");
      TplnShareDBHelper var7 = this.dbHelper;
      TplnShareDBHelper var6 = var7;
      if (var7 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("dbHelper");
         var6 = null;
      }

      int var5 = var6.getReadableDatabase().update("tpln_shared_data", var2, var3, var4);
      Context var8 = this.getContext();
      if (var8 != null) {
         ContentResolver var9 = var8.getContentResolver();
         if (var9 != null) {
            var9.notifyChange(var1, (ContentObserver)null);
         }
      }

      return var5;
   }
}
