package com.bumptech.glide.integration.sqljournaldiskcache;

final class JournalTable {
   private static final String INDEX_TIMESTAMP_KEY = "journal_timestamp_key_idx";
   static final String TABLE_NAME = "journal";

   static String getIndexString() {
      return "CREATE INDEX journal_timestamp_key_idx ON journal (last_modified_time, key)";
   }

   static String getSqlCreateStatement() {
      return "CREATE TABLE journal (key STRING PRIMARY KEY, last_modified_time INTEGER NOT NULL, pending_delete INTEGER NOT NULL DEFAULT 0, size INTEGER NOT NULL)";
   }

   interface Columns {
      String KEY = "key";
      String LAST_MODIFIED_TIME = "last_modified_time";
      String PENDING_DELETE = "pending_delete";
      String SIZE = "size";
   }
}
