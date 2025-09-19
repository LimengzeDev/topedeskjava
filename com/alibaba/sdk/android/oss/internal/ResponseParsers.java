package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import android.util.Xml;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.AppendObjectResult;
import com.alibaba.sdk.android.oss.model.BucketLifecycleRule;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.CopyObjectResult;
import com.alibaba.sdk.android.oss.model.CreateBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectResult;
import com.alibaba.sdk.android.oss.model.DeleteObjectResult;
import com.alibaba.sdk.android.oss.model.GetBucketACLResult;
import com.alibaba.sdk.android.oss.model.GetBucketInfoResult;
import com.alibaba.sdk.android.oss.model.GetBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.GetBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.GetBucketRefererResult;
import com.alibaba.sdk.android.oss.model.GetObjectACLResult;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.GetSymlinkResult;
import com.alibaba.sdk.android.oss.model.HeadObjectResult;
import com.alibaba.sdk.android.oss.model.ImagePersistResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListBucketsResult;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsResult;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.OSSBucketSummary;
import com.alibaba.sdk.android.oss.model.OSSObjectSummary;
import com.alibaba.sdk.android.oss.model.ObjectMetadata;
import com.alibaba.sdk.android.oss.model.Owner;
import com.alibaba.sdk.android.oss.model.PartSummary;
import com.alibaba.sdk.android.oss.model.PutBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.PutBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.PutBucketRefererResult;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.model.PutSymlinkResult;
import com.alibaba.sdk.android.oss.model.RestoreObjectResult;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class ResponseParsers {
   private static ListBucketsResult parseBucketListResponse(InputStream var0, ListBucketsResult var1) throws Exception {
      var1.clearBucketList();
      XmlPullParser var5 = Xml.newPullParser();
      var5.setInput(var0, "utf-8");
      int var2 = var5.getEventType();
      OSSBucketSummary var4 = null;

      while(var2 != 1) {
         OSSBucketSummary var7;
         if (var2 != 2) {
            if (var2 != 3) {
               var7 = var4;
            } else {
               var7 = var4;
               if ("Bucket".equals(var5.getName())) {
                  var7 = var4;
                  if (var4 != null) {
                     var1.addBucket(var4);
                     var7 = var4;
                  }
               }
            }
         } else {
            String var6 = var5.getName();
            if (var6 == null) {
               var7 = var4;
            } else if ("Prefix".equals(var6)) {
               var1.setPrefix(var5.nextText());
               var7 = var4;
            } else if ("Marker".equals(var6)) {
               var1.setMarker(var5.nextText());
               var7 = var4;
            } else if ("MaxKeys".equals(var6)) {
               var6 = var5.nextText();
               var7 = var4;
               if (var6 != null) {
                  var1.setMaxKeys(Integer.valueOf(var6));
                  var7 = var4;
               }
            } else if ("IsTruncated".equals(var6)) {
               var6 = var5.nextText();
               var7 = var4;
               if (var6 != null) {
                  var1.setTruncated(Boolean.valueOf(var6));
                  var7 = var4;
               }
            } else if ("NextMarker".equals(var6)) {
               var1.setNextMarker(var5.nextText());
               var7 = var4;
            } else if ("ID".equals(var6)) {
               var1.setOwnerId(var5.nextText());
               var7 = var4;
            } else if ("DisplayName".equals(var6)) {
               var1.setOwnerDisplayName(var5.nextText());
               var7 = var4;
            } else if ("Bucket".equals(var6)) {
               var7 = new OSSBucketSummary();
            } else if ("CreationDate".equals(var6)) {
               var7 = var4;
               if (var4 != null) {
                  var4.createDate = DateUtil.parseIso8601Date(var5.nextText());
                  var7 = var4;
               }
            } else if ("ExtranetEndpoint".equals(var6)) {
               var7 = var4;
               if (var4 != null) {
                  var4.extranetEndpoint = var5.nextText();
                  var7 = var4;
               }
            } else if ("IntranetEndpoint".equals(var6)) {
               var7 = var4;
               if (var4 != null) {
                  var4.intranetEndpoint = var5.nextText();
                  var7 = var4;
               }
            } else if ("Location".equals(var6)) {
               var7 = var4;
               if (var4 != null) {
                  var4.location = var5.nextText();
                  var7 = var4;
               }
            } else if ("Name".equals(var6)) {
               var7 = var4;
               if (var4 != null) {
                  var4.name = var5.nextText();
                  var7 = var4;
               }
            } else {
               var7 = var4;
               if ("StorageClass".equals(var6)) {
                  var7 = var4;
                  if (var4 != null) {
                     var4.storageClass = var5.nextText();
                     var7 = var4;
                  }
               }
            }
         }

         int var3 = var5.next();
         var4 = var7;
         var2 = var3;
         if (var3 == 4) {
            var2 = var5.next();
            var4 = var7;
         }
      }

      return var1;
   }

   private static CompleteMultipartUploadResult parseCompleteMultipartUploadResponseXML(InputStream var0, CompleteMultipartUploadResult var1) throws Exception {
      XmlPullParser var4 = Xml.newPullParser();
      var4.setInput(var0, "utf-8");
      int var2 = var4.getEventType();

      while(var2 != 1) {
         if (var2 == 2) {
            String var5 = var4.getName();
            if ("Location".equals(var5)) {
               var1.setLocation(var4.nextText());
            } else if ("Bucket".equals(var5)) {
               var1.setBucketName(var4.nextText());
            } else if ("Key".equals(var5)) {
               var1.setObjectKey(var4.nextText());
            } else if ("ETag".equals(var5)) {
               var1.setETag(var4.nextText());
            }
         }

         int var3 = var4.next();
         var2 = var3;
         if (var3 == 4) {
            var2 = var4.next();
         }
      }

      return var1;
   }

   private static CopyObjectResult parseCopyObjectResponseXML(InputStream var0, CopyObjectResult var1) throws Exception {
      XmlPullParser var4 = Xml.newPullParser();
      var4.setInput(var0, "utf-8");
      int var2 = var4.getEventType();

      while(var2 != 1) {
         if (var2 == 2) {
            String var5 = var4.getName();
            if ("LastModified".equals(var5)) {
               var1.setLastModified(DateUtil.parseIso8601Date(var4.nextText()));
            } else if ("ETag".equals(var5)) {
               var1.setEtag(var4.nextText());
            }
         }

         int var3 = var4.next();
         var2 = var3;
         if (var3 == 4) {
            var2 = var4.next();
         }
      }

      return var1;
   }

   private static DeleteMultipleObjectResult parseDeleteMultipleObjectResponse(InputStream var0, DeleteMultipleObjectResult var1) throws Exception {
      XmlPullParser var4 = Xml.newPullParser();
      var4.setInput(var0, "utf-8");
      int var2 = var4.getEventType();

      while(var2 != 1) {
         if (var2 == 2 && "Key".equals(var4.getName())) {
            var1.addDeletedObject(var4.nextText());
         }

         int var3 = var4.next();
         var2 = var3;
         if (var3 == 4) {
            var2 = var4.next();
         }
      }

      return var1;
   }

   private static GetBucketACLResult parseGetBucketACLResponse(InputStream var0, GetBucketACLResult var1) throws Exception {
      XmlPullParser var4 = Xml.newPullParser();
      var4.setInput(var0, "utf-8");
      int var2 = var4.getEventType();

      while(var2 != 1) {
         if (var2 == 2) {
            String var5 = var4.getName();
            if ("Grant".equals(var5)) {
               var1.setBucketACL(var4.nextText());
            } else if ("ID".equals(var5)) {
               var1.setBucketOwnerID(var4.nextText());
            } else if ("DisplayName".equals(var5)) {
               var1.setBucketOwner(var4.nextText());
            }
         }

         int var3 = var4.next();
         var2 = var3;
         if (var3 == 4) {
            var2 = var4.next();
         }
      }

      return var1;
   }

   private static GetBucketInfoResult parseGetBucketInfoResponse(InputStream var0, GetBucketInfoResult var1) throws Exception {
      XmlPullParser var7 = Xml.newPullParser();
      var7.setInput(var0, "utf-8");
      int var2 = var7.getEventType();
      OSSBucketSummary var4 = null;
      Owner var9 = null;

      while(var2 != 1) {
         OSSBucketSummary var5;
         Owner var6;
         String var8;
         if (var2 != 2) {
            if (var2 != 3) {
               var5 = var4;
               var6 = var9;
            } else {
               var8 = var7.getName();
               if (var8 == null) {
                  var5 = var4;
                  var6 = var9;
               } else if ("Bucket".equals(var8)) {
                  var5 = var4;
                  var6 = var9;
                  if (var4 != null) {
                     var1.setBucket(var4);
                     var5 = var4;
                     var6 = var9;
                  }
               } else {
                  var5 = var4;
                  var6 = var9;
                  if ("Owner".equals(var8)) {
                     var5 = var4;
                     var6 = var9;
                     if (var4 != null) {
                        var4.owner = var9;
                        var5 = var4;
                        var6 = var9;
                     }
                  }
               }
            }
         } else {
            var8 = var7.getName();
            if (var8 == null) {
               var5 = var4;
               var6 = var9;
            } else if ("Owner".equals(var8)) {
               var6 = new Owner();
               var5 = var4;
            } else if ("ID".equals(var8)) {
               var5 = var4;
               var6 = var9;
               if (var9 != null) {
                  var9.setId(var7.nextText());
                  var5 = var4;
                  var6 = var9;
               }
            } else if ("DisplayName".equals(var8)) {
               var5 = var4;
               var6 = var9;
               if (var9 != null) {
                  var9.setDisplayName(var7.nextText());
                  var5 = var4;
                  var6 = var9;
               }
            } else if ("Bucket".equals(var8)) {
               var5 = new OSSBucketSummary();
               var6 = var9;
            } else if ("CreationDate".equals(var8)) {
               var5 = var4;
               var6 = var9;
               if (var4 != null) {
                  var4.createDate = DateUtil.parseIso8601Date(var7.nextText());
                  var5 = var4;
                  var6 = var9;
               }
            } else if ("ExtranetEndpoint".equals(var8)) {
               var5 = var4;
               var6 = var9;
               if (var4 != null) {
                  var4.extranetEndpoint = var7.nextText();
                  var5 = var4;
                  var6 = var9;
               }
            } else if ("IntranetEndpoint".equals(var8)) {
               var5 = var4;
               var6 = var9;
               if (var4 != null) {
                  var4.intranetEndpoint = var7.nextText();
                  var5 = var4;
                  var6 = var9;
               }
            } else if ("Location".equals(var8)) {
               var5 = var4;
               var6 = var9;
               if (var4 != null) {
                  var4.location = var7.nextText();
                  var5 = var4;
                  var6 = var9;
               }
            } else if ("Name".equals(var8)) {
               var5 = var4;
               var6 = var9;
               if (var4 != null) {
                  var4.name = var7.nextText();
                  var5 = var4;
                  var6 = var9;
               }
            } else if ("StorageClass".equals(var8)) {
               var5 = var4;
               var6 = var9;
               if (var4 != null) {
                  var4.storageClass = var7.nextText();
                  var5 = var4;
                  var6 = var9;
               }
            } else {
               var5 = var4;
               var6 = var9;
               if ("Grant".equals(var8)) {
                  var5 = var4;
                  var6 = var9;
                  if (var4 != null) {
                     var4.setAcl(var7.nextText());
                     var6 = var9;
                     var5 = var4;
                  }
               }
            }
         }

         int var3 = var7.next();
         var4 = var5;
         var9 = var6;
         var2 = var3;
         if (var3 == 4) {
            var2 = var7.next();
            var4 = var5;
            var9 = var6;
         }
      }

      return var1;
   }

   private static GetBucketLifecycleResult parseGetBucketLifecycleResponse(InputStream var0, GetBucketLifecycleResult var1) throws Exception {
      XmlPullParser var17 = Xml.newPullParser();
      var17.setInput(var0, "utf-8");
      int var5 = var17.getEventType();
      BucketLifecycleRule var19 = null;
      boolean var8 = false;
      boolean var7 = false;
      boolean var6 = false;
      String var15 = null;
      String var14 = null;
      String var13 = null;

      while(var5 != 1) {
         boolean var2;
         boolean var3;
         boolean var4;
         String var11;
         String var12;
         BucketLifecycleRule var16;
         String var20;
         label108: {
            BucketLifecycleRule var10;
            if (var5 != 2) {
               if (var5 != 3) {
                  var10 = var19;
               } else {
                  var11 = var17.getName();
                  if ("Rule".equals(var11)) {
                     var1.addLifecycleRule(var19);
                     var10 = var19;
                  } else {
                     if ("Expiration".equals(var11)) {
                        var2 = false;
                        var16 = var19;
                        var3 = var7;
                        var4 = var6;
                        var20 = var15;
                        var11 = var14;
                        var12 = var13;
                        break label108;
                     }

                     if ("AbortMultipartUpload".equals(var11)) {
                        var3 = false;
                        var16 = var19;
                        var2 = var8;
                        var4 = var6;
                        var20 = var15;
                        var11 = var14;
                        var12 = var13;
                        break label108;
                     }

                     var10 = var19;
                     if ("Transition".equals(var11)) {
                        var4 = false;
                        var20 = null;
                        var11 = null;
                        var12 = null;
                        var16 = var19;
                        var2 = var8;
                        var3 = var7;
                        break label108;
                     }
                  }
               }
            } else {
               String var18 = var17.getName();
               if ("Rule".equals(var18)) {
                  var10 = new BucketLifecycleRule();
               } else if ("ID".equals(var18)) {
                  var19.setIdentifier(var17.nextText());
                  var10 = var19;
               } else if ("Prefix".equals(var18)) {
                  var19.setPrefix(var17.nextText());
                  var10 = var19;
               } else {
                  if (!"Status".equals(var18)) {
                     if ("Expiration".equals(var18)) {
                        var2 = true;
                        var16 = var19;
                        var3 = var7;
                        var4 = var6;
                        var20 = var15;
                        var11 = var14;
                        var12 = var13;
                     } else if ("AbortMultipartUpload".equals(var18)) {
                        var3 = true;
                        var16 = var19;
                        var2 = var8;
                        var4 = var6;
                        var20 = var15;
                        var11 = var14;
                        var12 = var13;
                     } else if ("Transition".equals(var18)) {
                        var4 = true;
                        var16 = var19;
                        var2 = var8;
                        var3 = var7;
                        var20 = var15;
                        var11 = var14;
                        var12 = var13;
                     } else if ("Days".equals(var18)) {
                        var15 = var17.nextText();
                        var16 = var19;
                        var2 = var8;
                        var3 = var7;
                        var4 = var6;
                        var20 = var15;
                        var11 = var14;
                        var12 = var13;
                        if (var19 != null) {
                           if (var8) {
                              var19.setDays(var15);
                              var16 = var19;
                              var2 = var8;
                              var3 = var7;
                              var4 = var6;
                              var20 = var15;
                              var11 = var14;
                              var12 = var13;
                           } else if (var7) {
                              var19.setMultipartDays(var15);
                              var16 = var19;
                              var2 = var8;
                              var3 = var7;
                              var4 = var6;
                              var20 = var15;
                              var11 = var14;
                              var12 = var13;
                           } else {
                              var16 = var19;
                              var2 = var8;
                              var3 = var7;
                              var4 = var6;
                              var20 = var15;
                              var11 = var14;
                              var12 = var13;
                              if (var6) {
                                 var16 = var19;
                                 var2 = var8;
                                 var3 = var7;
                                 var4 = var6;
                                 var20 = var15;
                                 var11 = var14;
                                 var12 = var13;
                                 if (var13 != null) {
                                    if ("IA".equals(var13)) {
                                       var19.setIADays(var15);
                                       var16 = var19;
                                       var2 = var8;
                                       var3 = var7;
                                       var4 = var6;
                                       var20 = var15;
                                       var11 = var14;
                                       var12 = var13;
                                    } else {
                                       var16 = var19;
                                       var2 = var8;
                                       var3 = var7;
                                       var4 = var6;
                                       var20 = var15;
                                       var11 = var14;
                                       var12 = var13;
                                       if ("Archive".equals(var13)) {
                                          var19.setArchiveDays(var15);
                                          var16 = var19;
                                          var2 = var8;
                                          var3 = var7;
                                          var4 = var6;
                                          var20 = var15;
                                          var11 = var14;
                                          var12 = var13;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else if ("Date".equals(var18)) {
                        var14 = var17.nextText();
                        var16 = var19;
                        var2 = var8;
                        var3 = var7;
                        var4 = var6;
                        var20 = var15;
                        var11 = var14;
                        var12 = var13;
                        if (var19 != null) {
                           if (var8) {
                              var19.setExpireDate(var14);
                              var16 = var19;
                              var2 = var8;
                              var3 = var7;
                              var4 = var6;
                              var20 = var15;
                              var11 = var14;
                              var12 = var13;
                           } else if (var7) {
                              var19.setMultipartExpireDate(var14);
                              var16 = var19;
                              var2 = var8;
                              var3 = var7;
                              var4 = var6;
                              var20 = var15;
                              var11 = var14;
                              var12 = var13;
                           } else {
                              var16 = var19;
                              var2 = var8;
                              var3 = var7;
                              var4 = var6;
                              var20 = var15;
                              var11 = var14;
                              var12 = var13;
                              if (var6) {
                                 var16 = var19;
                                 var2 = var8;
                                 var3 = var7;
                                 var4 = var6;
                                 var20 = var15;
                                 var11 = var14;
                                 var12 = var13;
                                 if (var13 != null) {
                                    if ("IA".equals(var13)) {
                                       var19.setIAExpireDate(var14);
                                       var16 = var19;
                                       var2 = var8;
                                       var3 = var7;
                                       var4 = var6;
                                       var20 = var15;
                                       var11 = var14;
                                       var12 = var13;
                                    } else {
                                       var16 = var19;
                                       var2 = var8;
                                       var3 = var7;
                                       var4 = var6;
                                       var20 = var15;
                                       var11 = var14;
                                       var12 = var13;
                                       if ("Archive".equals(var13)) {
                                          var19.setArchiveExpireDate(var14);
                                          var16 = var19;
                                          var2 = var8;
                                          var3 = var7;
                                          var4 = var6;
                                          var20 = var15;
                                          var11 = var14;
                                          var12 = var13;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        var16 = var19;
                        var2 = var8;
                        var3 = var7;
                        var4 = var6;
                        var20 = var15;
                        var11 = var14;
                        var12 = var13;
                        if ("StorageClass".equals(var18)) {
                           var13 = var17.nextText();
                           var16 = var19;
                           var2 = var8;
                           var3 = var7;
                           var4 = var6;
                           var20 = var15;
                           var11 = var14;
                           var12 = var13;
                           if (var19 != null) {
                              if ("IA".equals(var13)) {
                                 var19.setIADays(var15);
                                 var19.setIAExpireDate(var14);
                                 var16 = var19;
                                 var2 = var8;
                                 var3 = var7;
                                 var4 = var6;
                                 var20 = var15;
                                 var11 = var14;
                                 var12 = var13;
                              } else {
                                 var16 = var19;
                                 var2 = var8;
                                 var3 = var7;
                                 var4 = var6;
                                 var20 = var15;
                                 var11 = var14;
                                 var12 = var13;
                                 if ("Archive".equals(var13)) {
                                    var19.setArchiveDays(var14);
                                    var19.setArchiveExpireDate(var14);
                                    var12 = var13;
                                    var11 = var14;
                                    var20 = var15;
                                    var4 = var6;
                                    var3 = var7;
                                    var2 = var8;
                                    var16 = var19;
                                 }
                              }
                           }
                        }
                     }
                     break label108;
                  }

                  if (!"Enabled".equals(var17.nextText())) {
                     var19.setStatus(false);
                     var16 = var19;
                     var2 = var8;
                     var3 = var7;
                     var4 = var6;
                     var20 = var15;
                     var11 = var14;
                     var12 = var13;
                     break label108;
                  }

                  var19.setStatus(true);
                  var10 = var19;
               }
            }

            var16 = var10;
            var2 = var8;
            var3 = var7;
            var4 = var6;
            var20 = var15;
            var11 = var14;
            var12 = var13;
         }

         int var9 = var17.next();
         var5 = var9;
         var19 = var16;
         var8 = var2;
         var7 = var3;
         var6 = var4;
         var15 = var20;
         var14 = var11;
         var13 = var12;
         if (var9 == 4) {
            var5 = var17.next();
            var19 = var16;
            var8 = var2;
            var7 = var3;
            var6 = var4;
            var15 = var20;
            var14 = var11;
            var13 = var12;
         }
      }

      return var1;
   }

   private static GetBucketLoggingResult parseGetBucketLoggingResponse(InputStream var0, GetBucketLoggingResult var1) throws Exception {
      XmlPullParser var4 = Xml.newPullParser();
      var4.setInput(var0, "utf-8");
      int var2 = var4.getEventType();

      while(var2 != 1) {
         if (var2 == 2) {
            String var5 = var4.getName();
            if ("LoggingEnabled".equals(var5)) {
               var1.setLoggingEnabled(true);
            } else if ("TargetBucket".equals(var5)) {
               var1.setTargetBucketName(var4.nextText());
            } else if ("TargetPrefix".equals(var5)) {
               var1.setTargetPrefix(var4.nextText());
            }
         }

         int var3 = var4.next();
         var2 = var3;
         if (var3 == 4) {
            var2 = var4.next();
         }
      }

      return var1;
   }

   private static GetBucketRefererResult parseGetBucketRefererResponse(InputStream var0, GetBucketRefererResult var1) throws Exception {
      XmlPullParser var4 = Xml.newPullParser();
      var4.setInput(var0, "utf-8");
      int var2 = var4.getEventType();

      while(var2 != 1) {
         if (var2 == 2 && "Referer".equals(var4.getName())) {
            var1.addReferer(var4.nextText());
         }

         int var3 = var4.next();
         var2 = var3;
         if (var3 == 4) {
            var2 = var4.next();
         }
      }

      return var1;
   }

   private static GetObjectACLResult parseGetObjectACLResponse(InputStream var0, GetObjectACLResult var1) throws Exception {
      XmlPullParser var4 = Xml.newPullParser();
      var4.setInput(var0, "utf-8");
      int var2 = var4.getEventType();

      while(var2 != 1) {
         if (var2 == 2) {
            String var5 = var4.getName();
            if ("Grant".equals(var5)) {
               var1.setObjectACL(var4.nextText());
            } else if ("ID".equals(var5)) {
               var1.setObjectOwnerID(var4.nextText());
            } else if ("DisplayName".equals(var5)) {
               var1.setObjectOwner(var4.nextText());
            }
         }

         int var3 = var4.next();
         var2 = var3;
         if (var3 == 4) {
            var2 = var4.next();
         }
      }

      return var1;
   }

   private static InitiateMultipartUploadResult parseInitMultipartResponseXML(InputStream var0, InitiateMultipartUploadResult var1) throws Exception {
      XmlPullParser var4 = Xml.newPullParser();
      var4.setInput(var0, "utf-8");
      int var2 = var4.getEventType();

      while(var2 != 1) {
         if (var2 == 2) {
            String var5 = var4.getName();
            if ("Bucket".equals(var5)) {
               var1.setBucketName(var4.nextText());
            } else if ("Key".equals(var5)) {
               var1.setObjectKey(var4.nextText());
            } else if ("UploadId".equals(var5)) {
               var1.setUploadId(var4.nextText());
            }
         }

         int var3 = var4.next();
         var2 = var3;
         if (var3 == 4) {
            var2 = var4.next();
         }
      }

      return var1;
   }

   private static ListPartsResult parseListPartsResponseXML(InputStream var0, ListPartsResult var1) throws Exception {
      ArrayList var5 = new ArrayList();
      XmlPullParser var6 = Xml.newPullParser();
      var6.setInput(var0, "utf-8");
      int var2 = var6.getEventType();
      PartSummary var4 = null;

      while(var2 != 1) {
         PartSummary var8;
         if (var2 != 2) {
            if (var2 != 3) {
               var8 = var4;
            } else {
               var8 = var4;
               if ("Part".equals(var6.getName())) {
                  var5.add(var4);
                  var8 = var4;
               }
            }
         } else {
            String var7 = var6.getName();
            if ("Bucket".equals(var7)) {
               var1.setBucketName(var6.nextText());
               var8 = var4;
            } else if ("Key".equals(var7)) {
               var1.setKey(var6.nextText());
               var8 = var4;
            } else if ("UploadId".equals(var7)) {
               var1.setUploadId(var6.nextText());
               var8 = var4;
            } else if ("PartNumberMarker".equals(var7)) {
               var7 = var6.nextText();
               var8 = var4;
               if (!OSSUtils.isEmptyString(var7)) {
                  var1.setPartNumberMarker(Integer.parseInt(var7));
                  var8 = var4;
               }
            } else if ("NextPartNumberMarker".equals(var7)) {
               var7 = var6.nextText();
               var8 = var4;
               if (!OSSUtils.isEmptyString(var7)) {
                  var1.setNextPartNumberMarker(Integer.parseInt(var7));
                  var8 = var4;
               }
            } else if ("MaxParts".equals(var7)) {
               var7 = var6.nextText();
               var8 = var4;
               if (!OSSUtils.isEmptyString(var7)) {
                  var1.setMaxParts(Integer.parseInt(var7));
                  var8 = var4;
               }
            } else if ("IsTruncated".equals(var7)) {
               var7 = var6.nextText();
               var8 = var4;
               if (!OSSUtils.isEmptyString(var7)) {
                  var1.setTruncated(Boolean.valueOf(var7));
                  var8 = var4;
               }
            } else if ("StorageClass".equals(var7)) {
               var1.setStorageClass(var6.nextText());
               var8 = var4;
            } else if ("Part".equals(var7)) {
               var8 = new PartSummary();
            } else if ("PartNumber".equals(var7)) {
               var7 = var6.nextText();
               var8 = var4;
               if (!OSSUtils.isEmptyString(var7)) {
                  var4.setPartNumber(Integer.valueOf(var7));
                  var8 = var4;
               }
            } else if ("LastModified".equals(var7)) {
               var4.setLastModified(DateUtil.parseIso8601Date(var6.nextText()));
               var8 = var4;
            } else if ("ETag".equals(var7)) {
               var4.setETag(var6.nextText());
               var8 = var4;
            } else {
               var8 = var4;
               if ("Size".equals(var7)) {
                  var7 = var6.nextText();
                  var8 = var4;
                  if (!OSSUtils.isEmptyString(var7)) {
                     var4.setSize(Long.valueOf(var7));
                     var8 = var4;
                  }
               }
            }
         }

         int var3 = var6.next();
         var4 = var8;
         var2 = var3;
         if (var3 == 4) {
            var2 = var6.next();
            var4 = var8;
         }
      }

      if (var5.size() > 0) {
         var1.setParts(var5);
      }

      return var1;
   }

   private static ListObjectsResult parseObjectListResponse(InputStream var0, ListObjectsResult var1) throws Exception {
      var1.clearCommonPrefixes();
      var1.clearObjectSummaries();
      XmlPullParser var9 = Xml.newPullParser();
      var9.setInput(var0, "utf-8");
      int var2 = var9.getEventType();
      Owner var7 = null;
      OSSObjectSummary var11 = null;
      boolean var4 = false;

      while(var2 != 1) {
         boolean var3;
         Owner var6;
         OSSObjectSummary var8;
         String var10;
         if (var2 != 2) {
            if (var2 != 3) {
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else {
               var10 = var9.getName();
               if ("Owner".equals(var9.getName())) {
                  var6 = var7;
                  var8 = var11;
                  var3 = var4;
                  if (var7 != null) {
                     var11.setOwner(var7);
                     var6 = var7;
                     var8 = var11;
                     var3 = var4;
                  }
               } else if ("Contents".equals(var10)) {
                  var6 = var7;
                  var8 = var11;
                  var3 = var4;
                  if (var11 != null) {
                     var11.setBucketName(var1.getBucketName());
                     var1.addObjectSummary(var11);
                     var6 = var7;
                     var8 = var11;
                     var3 = var4;
                  }
               } else {
                  var6 = var7;
                  var8 = var11;
                  var3 = var4;
                  if ("CommonPrefixes".equals(var10)) {
                     var3 = false;
                     var6 = var7;
                     var8 = var11;
                  }
               }
            }
         } else {
            var10 = var9.getName();
            if ("Name".equals(var10)) {
               var1.setBucketName(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("Prefix".equals(var10)) {
               if (var4) {
                  var10 = var9.nextText();
                  var6 = var7;
                  var8 = var11;
                  var3 = var4;
                  if (!OSSUtils.isEmptyString(var10)) {
                     var1.addCommonPrefix(var10);
                     var6 = var7;
                     var8 = var11;
                     var3 = var4;
                  }
               } else {
                  var1.setPrefix(var9.nextText());
                  var6 = var7;
                  var8 = var11;
                  var3 = var4;
               }
            } else if ("Marker".equals(var10)) {
               var1.setMarker(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("Delimiter".equals(var10)) {
               var1.setDelimiter(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("EncodingType".equals(var10)) {
               var1.setEncodingType(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("MaxKeys".equals(var10)) {
               var10 = var9.nextText();
               var6 = var7;
               var8 = var11;
               var3 = var4;
               if (!OSSUtils.isEmptyString(var10)) {
                  var1.setMaxKeys(Integer.valueOf(var10));
                  var6 = var7;
                  var8 = var11;
                  var3 = var4;
               }
            } else if ("NextMarker".equals(var10)) {
               var1.setNextMarker(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("IsTruncated".equals(var10)) {
               var10 = var9.nextText();
               var6 = var7;
               var8 = var11;
               var3 = var4;
               if (!OSSUtils.isEmptyString(var10)) {
                  var1.setTruncated(Boolean.valueOf(var10));
                  var6 = var7;
                  var8 = var11;
                  var3 = var4;
               }
            } else if ("Contents".equals(var10)) {
               var8 = new OSSObjectSummary();
               var6 = var7;
               var3 = var4;
            } else if ("Key".equals(var10)) {
               var11.setKey(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("LastModified".equals(var10)) {
               var11.setLastModified(DateUtil.parseIso8601Date(var9.nextText()));
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("Size".equals(var10)) {
               var10 = var9.nextText();
               var6 = var7;
               var8 = var11;
               var3 = var4;
               if (!OSSUtils.isEmptyString(var10)) {
                  var11.setSize(Long.valueOf(var10));
                  var6 = var7;
                  var8 = var11;
                  var3 = var4;
               }
            } else if ("ETag".equals(var10)) {
               var11.setETag(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("Type".equals(var10)) {
               var11.setType(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("StorageClass".equals(var10)) {
               var11.setStorageClass(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("Owner".equals(var10)) {
               var6 = new Owner();
               var8 = var11;
               var3 = var4;
            } else if ("ID".equals(var10)) {
               var7.setId(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else if ("DisplayName".equals(var10)) {
               var7.setDisplayName(var9.nextText());
               var6 = var7;
               var8 = var11;
               var3 = var4;
            } else {
               var6 = var7;
               var8 = var11;
               var3 = var4;
               if ("CommonPrefixes".equals(var10)) {
                  var3 = true;
                  var8 = var11;
                  var6 = var7;
               }
            }
         }

         int var5 = var9.next();
         var7 = var6;
         var11 = var8;
         var4 = var3;
         var2 = var5;
         if (var5 == 4) {
            var2 = var9.next();
            var7 = var6;
            var11 = var8;
            var4 = var3;
         }
      }

      return var1;
   }

   public static ObjectMetadata parseObjectMetadata(Map<String, String> param0) throws Exception {
      // $FF: Couldn't be decompiled
   }

   public static ServiceException parseResponseErrorXML(ResponseMessage var0, boolean var1) throws ClientException {
      int var4 = var0.getStatusCode();
      String var8 = var0.getResponse().header("x-oss-request-id");
      String var11 = null;
      String var9 = null;
      String var5;
      String var6;
      String var7;
      String var10;
      if (!var1) {
         label145: {
            IOException var42;
            label144: {
               XmlPullParserException var10000;
               label150: {
                  int var2;
                  String var16;
                  XmlPullParser var17;
                  boolean var10001;
                  try {
                     var16 = var0.getResponse().body().string();
                     StringBuilder var36 = new StringBuilder();
                     var36.append("errorMessage  ：  \n ");
                     var36.append(var16);
                     OSSLog.logDebug(var36.toString());
                     ByteArrayInputStream var37 = new ByteArrayInputStream(var16.getBytes());
                     var17 = Xml.newPullParser();
                     var17.setInput(var37, "utf-8");
                     var2 = var17.getEventType();
                  } catch (IOException var34) {
                     var42 = var34;
                     var10001 = false;
                     break label144;
                  } catch (XmlPullParserException var35) {
                     var10000 = var35;
                     var10001 = false;
                     break label150;
                  }

                  var7 = null;
                  var5 = null;
                  var6 = var5;
                  String var38 = var5;

                  while(true) {
                     if (var2 == 1) {
                        var11 = var7;
                        var10 = var8;
                        var7 = var6;
                        var8 = var9;
                        var9 = var10;
                        var10 = var5;
                        var5 = var16;
                        var6 = var38;
                        break label145;
                     }

                     String var12;
                     String var13;
                     String var14;
                     String var15;
                     if (var2 != 2) {
                        var10 = var8;
                        var11 = var9;
                        var12 = var7;
                        var13 = var5;
                        var15 = var6;
                        var14 = var38;
                     } else {
                        label152: {
                           label134: {
                              try {
                                 if (!"Code".equals(var17.getName())) {
                                    break label134;
                                 }

                                 var11 = var17.nextText();
                              } catch (IOException var32) {
                                 var42 = var32;
                                 var10001 = false;
                                 break label144;
                              } catch (XmlPullParserException var33) {
                                 var10000 = var33;
                                 var10001 = false;
                                 break;
                              }

                              var10 = var8;
                              var12 = var7;
                              var13 = var5;
                              var15 = var6;
                              var14 = var38;
                              break label152;
                           }

                           label127: {
                              try {
                                 if (!"Message".equals(var17.getName())) {
                                    break label127;
                                 }

                                 var12 = var17.nextText();
                              } catch (IOException var30) {
                                 var42 = var30;
                                 var10001 = false;
                                 break label144;
                              } catch (XmlPullParserException var31) {
                                 var10000 = var31;
                                 var10001 = false;
                                 break;
                              }

                              var10 = var8;
                              var11 = var9;
                              var13 = var5;
                              var15 = var6;
                              var14 = var38;
                              break label152;
                           }

                           label120: {
                              try {
                                 if (!"RequestId".equals(var17.getName())) {
                                    break label120;
                                 }

                                 var10 = var17.nextText();
                              } catch (IOException var28) {
                                 var42 = var28;
                                 var10001 = false;
                                 break label144;
                              } catch (XmlPullParserException var29) {
                                 var10000 = var29;
                                 var10001 = false;
                                 break;
                              }

                              var11 = var9;
                              var12 = var7;
                              var13 = var5;
                              var15 = var6;
                              var14 = var38;
                              break label152;
                           }

                           label153: {
                              try {
                                 if ("HostId".equals(var17.getName())) {
                                    var13 = var17.nextText();
                                    break label153;
                                 }
                              } catch (IOException var26) {
                                 var42 = var26;
                                 var10001 = false;
                                 break label144;
                              } catch (XmlPullParserException var27) {
                                 var10000 = var27;
                                 var10001 = false;
                                 break;
                              }

                              label105: {
                                 try {
                                    if (!"PartNumber".equals(var17.getName())) {
                                       break label105;
                                    }

                                    var15 = var17.nextText();
                                 } catch (IOException var24) {
                                    var42 = var24;
                                    var10001 = false;
                                    break label144;
                                 } catch (XmlPullParserException var25) {
                                    var10000 = var25;
                                    var10001 = false;
                                    break;
                                 }

                                 var10 = var8;
                                 var11 = var9;
                                 var12 = var7;
                                 var13 = var5;
                                 var14 = var38;
                                 break label152;
                              }

                              var10 = var8;
                              var11 = var9;
                              var12 = var7;
                              var13 = var5;
                              var15 = var6;
                              var14 = var38;

                              try {
                                 if (!"PartEtag".equals(var17.getName())) {
                                    break label152;
                                 }

                                 var14 = var17.nextText();
                              } catch (IOException var22) {
                                 var42 = var22;
                                 var10001 = false;
                                 break label144;
                              } catch (XmlPullParserException var23) {
                                 var10000 = var23;
                                 var10001 = false;
                                 break;
                              }

                              var15 = var6;
                              var13 = var5;
                              var12 = var7;
                              var11 = var9;
                              var10 = var8;
                              break label152;
                           }

                           var10 = var8;
                           var11 = var9;
                           var12 = var7;
                           var15 = var6;
                           var14 = var38;
                        }
                     }

                     int var3;
                     try {
                        var3 = var17.next();
                     } catch (IOException var20) {
                        var42 = var20;
                        var10001 = false;
                        break label144;
                     } catch (XmlPullParserException var21) {
                        var10000 = var21;
                        var10001 = false;
                        break;
                     }

                     var8 = var10;
                     var9 = var11;
                     var7 = var12;
                     var5 = var13;
                     var6 = var15;
                     var38 = var14;
                     var2 = var3;
                     if (var3 == 4) {
                        try {
                           var2 = var17.next();
                        } catch (IOException var18) {
                           var42 = var18;
                           var10001 = false;
                           break label144;
                        } catch (XmlPullParserException var19) {
                           var10000 = var19;
                           var10001 = false;
                           break;
                        }

                        var8 = var10;
                        var9 = var11;
                        var7 = var12;
                        var5 = var13;
                        var6 = var15;
                        var38 = var14;
                     }
                  }
               }

               XmlPullParserException var39 = var10000;
               throw new ClientException(var39);
            }

            IOException var40 = var42;
            throw new ClientException(var40);
         }
      } else {
         var9 = var8;
         var7 = null;
         var8 = null;
         var5 = var8;
         var6 = var8;
         var10 = var8;
      }

      ServiceException var41 = new ServiceException(var4, var11, var8, var9, var10, var5);
      if (!TextUtils.isEmpty(var6)) {
         var41.setPartEtag(var6);
      }

      if (!TextUtils.isEmpty(var7)) {
         var41.setPartNumber(var7);
      }

      return var41;
   }

   public static String trimQuotes(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.trim();
         var0 = var1;
         if (var1.startsWith("\"")) {
            var0 = var1.substring(1);
         }

         var1 = var0;
         if (var0.endsWith("\"")) {
            var1 = var0.substring(0, var0.length() - 1);
         }

         return var1;
      }
   }

   public static final class AbortMultipartUploadResponseParser extends AbstractResponseParser<AbortMultipartUploadResult> {
      public AbortMultipartUploadResult parseData(ResponseMessage var1, AbortMultipartUploadResult var2) throws Exception {
         return var2;
      }
   }

   public static final class AppendObjectResponseParser extends AbstractResponseParser<AppendObjectResult> {
      public AppendObjectResult parseData(ResponseMessage var1, AppendObjectResult var2) throws IOException {
         String var3 = (String)var1.getHeaders().get("x-oss-next-append-position");
         if (var3 != null) {
            var2.setNextPosition(Long.valueOf(var3));
         }

         var2.setObjectCRC64((String)var1.getHeaders().get("x-oss-hash-crc64ecma"));
         return var2;
      }
   }

   public static final class CompleteMultipartUploadResponseParser extends AbstractResponseParser<CompleteMultipartUploadResult> {
      public CompleteMultipartUploadResult parseData(ResponseMessage var1, CompleteMultipartUploadResult var2) throws Exception {
         CompleteMultipartUploadResult var4;
         if (((String)var1.getHeaders().get("Content-Type")).equals("application/xml")) {
            var4 = ResponseParsers.parseCompleteMultipartUploadResponseXML(var1.getContent(), var2);
         } else {
            String var3 = var1.getResponse().body().string();
            var4 = var2;
            if (!TextUtils.isEmpty(var3)) {
               var2.setServerCallbackReturnBody(var3);
               var4 = var2;
            }
         }

         return var4;
      }
   }

   public static final class CopyObjectResponseParser extends AbstractResponseParser<CopyObjectResult> {
      public CopyObjectResult parseData(ResponseMessage var1, CopyObjectResult var2) throws Exception {
         return ResponseParsers.parseCopyObjectResponseXML(var1.getContent(), var2);
      }
   }

   public static final class CreateBucketResponseParser extends AbstractResponseParser<CreateBucketResult> {
      public CreateBucketResult parseData(ResponseMessage var1, CreateBucketResult var2) throws Exception {
         if (var2.getResponseHeader().containsKey("Location")) {
            var2.bucketLocation = (String)var2.getResponseHeader().get("Location");
         }

         return var2;
      }
   }

   public static final class DeleteBucketLifecycleResponseParser extends AbstractResponseParser<DeleteBucketLifecycleResult> {
      public DeleteBucketLifecycleResult parseData(ResponseMessage var1, DeleteBucketLifecycleResult var2) throws Exception {
         return var2;
      }
   }

   public static final class DeleteBucketLoggingResponseParser extends AbstractResponseParser<DeleteBucketLoggingResult> {
      public DeleteBucketLoggingResult parseData(ResponseMessage var1, DeleteBucketLoggingResult var2) throws Exception {
         return var2;
      }
   }

   public static final class DeleteBucketResponseParser extends AbstractResponseParser<DeleteBucketResult> {
      public DeleteBucketResult parseData(ResponseMessage var1, DeleteBucketResult var2) throws Exception {
         return var2;
      }
   }

   public static final class DeleteMultipleObjectResponseParser extends AbstractResponseParser<DeleteMultipleObjectResult> {
      DeleteMultipleObjectResult parseData(ResponseMessage var1, DeleteMultipleObjectResult var2) throws Exception {
         return ResponseParsers.parseDeleteMultipleObjectResponse(var1.getContent(), var2);
      }
   }

   public static final class DeleteObjectResponseParser extends AbstractResponseParser<DeleteObjectResult> {
      public DeleteObjectResult parseData(ResponseMessage var1, DeleteObjectResult var2) throws Exception {
         return var2;
      }
   }

   public static final class GetBucketACLResponseParser extends AbstractResponseParser<GetBucketACLResult> {
      public GetBucketACLResult parseData(ResponseMessage var1, GetBucketACLResult var2) throws Exception {
         return ResponseParsers.parseGetBucketACLResponse(var1.getContent(), var2);
      }
   }

   public static final class GetBucketInfoResponseParser extends AbstractResponseParser<GetBucketInfoResult> {
      public GetBucketInfoResult parseData(ResponseMessage var1, GetBucketInfoResult var2) throws Exception {
         return ResponseParsers.parseGetBucketInfoResponse(var1.getContent(), var2);
      }
   }

   public static final class GetBucketLifecycleResponseParser extends AbstractResponseParser<GetBucketLifecycleResult> {
      public GetBucketLifecycleResult parseData(ResponseMessage var1, GetBucketLifecycleResult var2) throws Exception {
         return ResponseParsers.parseGetBucketLifecycleResponse(var1.getContent(), var2);
      }
   }

   public static final class GetBucketLoggingResponseParser extends AbstractResponseParser<GetBucketLoggingResult> {
      public GetBucketLoggingResult parseData(ResponseMessage var1, GetBucketLoggingResult var2) throws Exception {
         return ResponseParsers.parseGetBucketLoggingResponse(var1.getContent(), var2);
      }
   }

   public static final class GetBucketRefererResponseParser extends AbstractResponseParser<GetBucketRefererResult> {
      public GetBucketRefererResult parseData(ResponseMessage var1, GetBucketRefererResult var2) throws Exception {
         return ResponseParsers.parseGetBucketRefererResponse(var1.getContent(), var2);
      }
   }

   public static final class GetObjectACLResponseParser extends AbstractResponseParser<GetObjectACLResult> {
      GetObjectACLResult parseData(ResponseMessage var1, GetObjectACLResult var2) throws Exception {
         return ResponseParsers.parseGetObjectACLResponse(var1.getContent(), var2);
      }
   }

   public static final class GetObjectResponseParser extends AbstractResponseParser<GetObjectResult> {
      public boolean needCloseResponse() {
         return false;
      }

      public GetObjectResult parseData(ResponseMessage var1, GetObjectResult var2) throws Exception {
         var2.setMetadata(ResponseParsers.parseObjectMetadata(var2.getResponseHeader()));
         var2.setContentLength(var1.getContentLength());
         if (var1.getRequest().isCheckCRC64()) {
            var2.setObjectContent(new CheckCRC64DownloadInputStream(var1.getContent(), new CRC64(), var1.getContentLength(), var2.getServerCRC(), var2.getRequestId()));
         } else {
            var2.setObjectContent(var1.getContent());
         }

         return var2;
      }
   }

   public static final class GetSymlinkResponseParser extends AbstractResponseParser<GetSymlinkResult> {
      GetSymlinkResult parseData(ResponseMessage var1, GetSymlinkResult var2) throws Exception {
         var2.setTargetObjectName((String)var1.getHeaders().get("x-oss-symlink-target"));
         return var2;
      }
   }

   public static final class HeadObjectResponseParser extends AbstractResponseParser<HeadObjectResult> {
      public HeadObjectResult parseData(ResponseMessage var1, HeadObjectResult var2) throws Exception {
         var2.setMetadata(ResponseParsers.parseObjectMetadata(var2.getResponseHeader()));
         return var2;
      }
   }

   public static final class ImagePersistResponseParser extends AbstractResponseParser<ImagePersistResult> {
      public ImagePersistResult parseData(ResponseMessage var1, ImagePersistResult var2) throws Exception {
         return var2;
      }
   }

   public static final class InitMultipartResponseParser extends AbstractResponseParser<InitiateMultipartUploadResult> {
      public InitiateMultipartUploadResult parseData(ResponseMessage var1, InitiateMultipartUploadResult var2) throws Exception {
         return ResponseParsers.parseInitMultipartResponseXML(var1.getContent(), var2);
      }
   }

   public static final class ListBucketResponseParser extends AbstractResponseParser<ListBucketsResult> {
      ListBucketsResult parseData(ResponseMessage var1, ListBucketsResult var2) throws Exception {
         return ResponseParsers.parseBucketListResponse(var1.getContent(), var2);
      }
   }

   public static final class ListMultipartUploadsResponseParser extends AbstractResponseParser<ListMultipartUploadsResult> {
      public ListMultipartUploadsResult parseData(ResponseMessage var1, ListMultipartUploadsResult var2) throws Exception {
         return var2.parseData(var1);
      }
   }

   public static final class ListObjectsResponseParser extends AbstractResponseParser<ListObjectsResult> {
      public ListObjectsResult parseData(ResponseMessage var1, ListObjectsResult var2) throws Exception {
         return ResponseParsers.parseObjectListResponse(var1.getContent(), var2);
      }
   }

   public static final class ListPartsResponseParser extends AbstractResponseParser<ListPartsResult> {
      public ListPartsResult parseData(ResponseMessage var1, ListPartsResult var2) throws Exception {
         return ResponseParsers.parseListPartsResponseXML(var1.getContent(), var2);
      }
   }

   public static final class PutBucketLifecycleResponseParser extends AbstractResponseParser<PutBucketLifecycleResult> {
      public PutBucketLifecycleResult parseData(ResponseMessage var1, PutBucketLifecycleResult var2) throws Exception {
         return var2;
      }
   }

   public static final class PutBucketLoggingResponseParser extends AbstractResponseParser<PutBucketLoggingResult> {
      public PutBucketLoggingResult parseData(ResponseMessage var1, PutBucketLoggingResult var2) throws Exception {
         return var2;
      }
   }

   public static final class PutBucketRefererResponseParser extends AbstractResponseParser<PutBucketRefererResult> {
      public PutBucketRefererResult parseData(ResponseMessage var1, PutBucketRefererResult var2) throws Exception {
         return var2;
      }
   }

   public static final class PutObjectResponseParser extends AbstractResponseParser<PutObjectResult> {
      public PutObjectResult parseData(ResponseMessage var1, PutObjectResult var2) throws IOException {
         var2.setETag(ResponseParsers.trimQuotes((String)var1.getHeaders().get("ETag")));
         String var3 = var1.getResponse().body().string();
         if (!TextUtils.isEmpty(var3)) {
            var2.setServerCallbackReturnBody(var3);
         }

         return var2;
      }
   }

   public static final class PutSymlinkResponseParser extends AbstractResponseParser<PutSymlinkResult> {
      PutSymlinkResult parseData(ResponseMessage var1, PutSymlinkResult var2) throws Exception {
         return var2;
      }
   }

   public static final class RestoreObjectResponseParser extends AbstractResponseParser<RestoreObjectResult> {
      RestoreObjectResult parseData(ResponseMessage var1, RestoreObjectResult var2) throws Exception {
         return var2;
      }
   }

   public static final class TriggerCallbackResponseParser extends AbstractResponseParser<TriggerCallbackResult> {
      public TriggerCallbackResult parseData(ResponseMessage var1, TriggerCallbackResult var2) throws Exception {
         String var3 = var1.getResponse().body().string();
         if (!TextUtils.isEmpty(var3)) {
            var2.setServerCallbackReturnBody(var3);
         }

         return var2;
      }
   }

   public static final class UploadPartResponseParser extends AbstractResponseParser<UploadPartResult> {
      public UploadPartResult parseData(ResponseMessage var1, UploadPartResult var2) throws Exception {
         var2.setETag(ResponseParsers.trimQuotes((String)var1.getHeaders().get("ETag")));
         return var2;
      }
   }
}
