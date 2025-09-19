package com.tope.db.db;

import androidx.room.RoomDatabase;
import com.tope.db.dao.DaoSet;
import kotlin.Metadata;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"},
   d2 = {"Lcom/tope/db/db/TpDatabase;", "Landroidx/room/RoomDatabase;", "Lcom/tope/db/dao/DaoSet;", "()V", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class TpDatabase extends RoomDatabase implements DaoSet {
}
