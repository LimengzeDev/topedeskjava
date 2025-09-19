package com.alibaba.sdk.android.httpdns.l;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

public class l {
   private final int a;
   private final String a;
   private final String[] a;
   private final String b;
   private final String[] b;
   private final String c;

   public l(String var1, String[] var2, String[] var3, int var4, String var5, String var6) {
      this.a = var1;
      if (var2 != null) {
         this.a = var2;
      } else {
         this.a = new String[0];
      }

      if (var3 != null) {
         this.b = var3;
      } else {
         this.b = new String[0];
      }

      if (var4 > 0) {
         this.a = var4;
      } else {
         this.a = 60;
      }

      this.b = var5;
      this.c = var6;
   }

   public static l a(String var0, int var1) {
      return new l(var0, (String[])null, (String[])null, var1, (String)null, (String)null);
   }

   public static l a(String var0, String var1) {
      JSONObject var13 = new JSONObject(var1);
      String var12 = var13.getString("host");
      Object var11 = null;

      String[] var6;
      String[] var10;
      String[] var25;
      String[] var27;
      String var28;
      label144: {
         Exception var8;
         label125: {
            String[] var7;
            Exception var10000;
            label131: {
               boolean var10001;
               label123: {
                  label132: {
                     boolean var5;
                     try {
                        var5 = var13.has("ips");
                     } catch (Exception var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label132;
                     }

                     label118: {
                        label137: {
                           byte var3 = 0;
                           int var2;
                           if (var5) {
                              int var4;
                              JSONArray var26;
                              try {
                                 var26 = var13.getJSONArray("ips");
                                 var4 = var26.length();
                                 var6 = new String[var4];
                              } catch (Exception var19) {
                                 var10000 = var19;
                                 var10001 = false;
                                 break label132;
                              }

                              var2 = 0;

                              while(true) {
                                 var25 = var6;
                                 if (var2 >= var4) {
                                    break;
                                 }

                                 var7 = var6;

                                 try {
                                    var6[var2] = var26.getString(var2);
                                 } catch (Exception var23) {
                                    var10000 = var23;
                                    var10001 = false;
                                    break label137;
                                 }

                                 ++var2;
                              }
                           } else {
                              var25 = null;
                           }

                           var7 = var25;

                           try {
                              if (!var13.has("ipsv6")) {
                                 break label118;
                              }
                           } catch (Exception var22) {
                              var10000 = var22;
                              var10001 = false;
                              break label137;
                           }

                           var7 = var25;

                           JSONArray var9;
                           try {
                              var9 = var13.getJSONArray("ipsv6");
                           } catch (Exception var21) {
                              var10000 = var21;
                              var10001 = false;
                              break label137;
                           }

                           var7 = var25;

                           try {
                              if (var9.length() == 0) {
                                 break label118;
                              }
                           } catch (Exception var20) {
                              var10000 = var20;
                              var10001 = false;
                              break label137;
                           }

                           var7 = var25;

                           try {
                              var27 = new String[var9.length()];
                           } catch (Exception var18) {
                              var10000 = var18;
                              var10001 = false;
                              break label137;
                           }

                           var2 = var3;

                           while(true) {
                              var6 = var27;
                              var7 = var27;

                              try {
                                 if (var2 >= var9.length()) {
                                    break label123;
                                 }
                              } catch (Exception var17) {
                                 var10000 = var17;
                                 var10001 = false;
                                 break label131;
                              }

                              var7 = var27;

                              try {
                                 var27[var2] = var9.getString(var2);
                              } catch (Exception var16) {
                                 var10000 = var16;
                                 var10001 = false;
                                 break label131;
                              }

                              ++var2;
                           }
                        }

                        var8 = var10000;
                        var6 = null;
                        var25 = var7;
                        break label125;
                     }

                     var6 = null;
                     break label123;
                  }

                  var8 = var10000;
                  var6 = null;
                  var25 = null;
                  break label125;
               }

               var7 = var6;
               var10 = var6;
               var27 = var25;
               var28 = (String)var11;

               try {
                  if (!var13.has("extra")) {
                     return new l(var12, var27, var10, var13.getInt("ttl"), var28, var0);
                  }
               } catch (Exception var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label131;
               }

               var7 = var6;

               try {
                  var28 = var13.getString("extra");
                  break label144;
               } catch (Exception var14) {
                  var10000 = var14;
                  var10001 = false;
               }
            }

            var8 = var10000;
            var6 = var7;
         }

         var8.printStackTrace();
         var28 = (String)var11;
         var27 = var25;
         var10 = var6;
         return new l(var12, var27, var10, var13.getInt("ttl"), var28, var0);
      }

      var10 = var6;
      var27 = var25;
      return new l(var12, var27, var10, var13.getInt("ttl"), var28, var0);
   }

   public int a() {
      return this.a;
   }

   public String a() {
      return this.b;
   }

   public String[] a() {
      return this.a;
   }

   public String b() {
      return this.c;
   }

   public String[] b() {
      return this.b;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         l var3 = (l)var1;
         if (this.a != var3.a || !this.a.equals(var3.a) || !Arrays.equals(this.a, var3.a) || !Arrays.equals(this.b, var3.b) || !CommonUtil.equals(this.b, var3.b)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return (Arrays.hashCode(new Object[]{this.a, this.a, this.b}) * 31 + Arrays.hashCode(this.a)) * 31 + Arrays.hashCode(this.b);
   }

   public String toString() {
      StringBuilder var4 = new StringBuilder();
      var4.append("host: ");
      var4.append(this.a);
      var4.append(" ip cnt: ");
      var4.append(this.a.length);
      var4.append(" ttl: ");
      var4.append(this.a);
      var4 = new StringBuilder(var4.toString());
      String[] var6 = this.a;
      int var3 = var6.length;
      byte var2 = 0;

      int var1;
      for(var1 = 0; var1 < var3; ++var1) {
         String var5 = var6[var1];
         var4.append("\n ip: ");
         var4.append(var5);
      }

      var4.append("\n ipv6 cnt: ");
      var4.append(this.b.length);
      String[] var7 = this.b;
      var3 = var7.length;

      for(var1 = var2; var1 < var3; ++var1) {
         String var8 = var7[var1];
         var4.append("\n ipv6: ");
         var4.append(var8);
      }

      var4.append("\n extra: ");
      var4.append(this.b);
      return var4.toString();
   }
}
