package io.netty.util;

import io.netty.util.internal.PlatformDependent;
import java.io.InputStream;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;

public final class Version {
   private static final String PROP_BUILD_DATE = ".buildDate";
   private static final String PROP_COMMIT_DATE = ".commitDate";
   private static final String PROP_LONG_COMMIT_HASH = ".longCommitHash";
   private static final String PROP_REPO_STATUS = ".repoStatus";
   private static final String PROP_SHORT_COMMIT_HASH = ".shortCommitHash";
   private static final String PROP_VERSION = ".version";
   private final String artifactId;
   private final String artifactVersion;
   private final long buildTimeMillis;
   private final long commitTimeMillis;
   private final String longCommitHash;
   private final String repositoryStatus;
   private final String shortCommitHash;

   private Version(String var1, String var2, long var3, long var5, String var7, String var8, String var9) {
      this.artifactId = var1;
      this.artifactVersion = var2;
      this.buildTimeMillis = var3;
      this.commitTimeMillis = var5;
      this.shortCommitHash = var7;
      this.longCommitHash = var8;
      this.repositoryStatus = var9;
   }

   public static Map<String, Version> identify() {
      return identify((ClassLoader)null);
   }

   public static Map<String, Version> identify(ClassLoader var0) {
      if (var0 == null) {
         var0 = PlatformDependent.getContextClassLoader();
      }

      Properties var6 = new Properties();

      label156: {
         Enumeration var7;
         boolean var10001;
         try {
            var7 = var0.getResources("META-INF/io.netty.versions.properties");
         } catch (Exception var23) {
            var10001 = false;
            break label156;
         }

         while(true) {
            InputStream var24;
            try {
               if (!var7.hasMoreElements()) {
                  break;
               }

               var24 = ((URL)var7.nextElement()).openStream();
            } catch (Exception var22) {
               var10001 = false;
               break;
            }

            try {
               var6.load(var24);
            } finally {
               try {
                  var24.close();
               } catch (Exception var19) {
               }

               try {
                  ;
               } catch (Exception var20) {
                  var10001 = false;
                  break;
               }
            }
         }
      }

      HashSet var25 = new HashSet();
      Iterator var27 = var6.keySet().iterator();

      String var8;
      StringBuilder var9;
      while(var27.hasNext()) {
         var8 = (String)var27.next();
         int var1 = var8.indexOf(46);
         if (var1 > 0) {
            var8 = var8.substring(0, var1);
            var9 = new StringBuilder();
            var9.append(var8);
            var9.append(".version");
            if (var6.containsKey(var9.toString())) {
               var9 = new StringBuilder();
               var9.append(var8);
               var9.append(".buildDate");
               if (var6.containsKey(var9.toString())) {
                  var9 = new StringBuilder();
                  var9.append(var8);
                  var9.append(".commitDate");
                  if (var6.containsKey(var9.toString())) {
                     var9 = new StringBuilder();
                     var9.append(var8);
                     var9.append(".shortCommitHash");
                     if (var6.containsKey(var9.toString())) {
                        var9 = new StringBuilder();
                        var9.append(var8);
                        var9.append(".longCommitHash");
                        if (var6.containsKey(var9.toString())) {
                           var9 = new StringBuilder();
                           var9.append(var8);
                           var9.append(".repoStatus");
                           if (var6.containsKey(var9.toString())) {
                              var25.add(var8);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      TreeMap var28 = new TreeMap();
      Iterator var26 = var25.iterator();

      while(var26.hasNext()) {
         var8 = (String)var26.next();
         var9 = new StringBuilder();
         var9.append(var8);
         var9.append(".version");
         String var30 = var6.getProperty(var9.toString());
         StringBuilder var10 = new StringBuilder();
         var10.append(var8);
         var10.append(".buildDate");
         long var2 = parseIso8601(var6.getProperty(var10.toString()));
         var10 = new StringBuilder();
         var10.append(var8);
         var10.append(".commitDate");
         long var4 = parseIso8601(var6.getProperty(var10.toString()));
         var10 = new StringBuilder();
         var10.append(var8);
         var10.append(".shortCommitHash");
         String var29 = var6.getProperty(var10.toString());
         StringBuilder var11 = new StringBuilder();
         var11.append(var8);
         var11.append(".longCommitHash");
         String var12 = var6.getProperty(var11.toString());
         var11 = new StringBuilder();
         var11.append(var8);
         var11.append(".repoStatus");
         var28.put(var8, new Version(var8, var30, var2, var4, var29, var12, var6.getProperty(var11.toString())));
      }

      return var28;
   }

   public static void main(String[] var0) {
      Iterator var1 = identify().values().iterator();

      while(var1.hasNext()) {
         Version var2 = (Version)var1.next();
         System.err.println(var2);
      }

   }

   private static long parseIso8601(String var0) {
      try {
         SimpleDateFormat var3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
         long var1 = var3.parse(var0).getTime();
         return var1;
      } catch (ParseException var4) {
         return 0L;
      }
   }

   public String artifactId() {
      return this.artifactId;
   }

   public String artifactVersion() {
      return this.artifactVersion;
   }

   public long buildTimeMillis() {
      return this.buildTimeMillis;
   }

   public long commitTimeMillis() {
      return this.commitTimeMillis;
   }

   public String longCommitHash() {
      return this.longCommitHash;
   }

   public String repositoryStatus() {
      return this.repositoryStatus;
   }

   public String shortCommitHash() {
      return this.shortCommitHash;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.artifactId);
      var2.append('-');
      var2.append(this.artifactVersion);
      var2.append('.');
      var2.append(this.shortCommitHash);
      String var1;
      if ("clean".equals(this.repositoryStatus)) {
         var1 = "";
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(" (repository: ");
         var3.append(this.repositoryStatus);
         var3.append(')');
         var1 = var3.toString();
      }

      var2.append(var1);
      return var2.toString();
   }
}
