package androidx.sqlite.db;

public interface SupportSQLiteQuery {
   void bindTo(SupportSQLiteProgram var1);

   int getArgCount();

   String getSql();
}
