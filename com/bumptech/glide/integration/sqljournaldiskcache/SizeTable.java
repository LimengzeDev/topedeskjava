package com.bumptech.glide.integration.sqljournaldiskcache;

final class SizeTable {
   static final String TABLE_NAME = "size";

   static String getSqlCreateStatement() {
      return "CREATE TABLE size (id INTEGER PRIMARY KEY, size INTEGER NOT NULL DEFAULT 0)";
   }

   interface Columns {
      String ID = "id";
      String SIZE = "size";
   }
}
