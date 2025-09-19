package io.sentry;

import io.sentry.protocol.User;

public interface IScopeObserver {
   void addBreadcrumb(Breadcrumb var1);

   void removeExtra(String var1);

   void removeTag(String var1);

   void setExtra(String var1, String var2);

   void setTag(String var1, String var2);

   void setUser(User var1);
}
