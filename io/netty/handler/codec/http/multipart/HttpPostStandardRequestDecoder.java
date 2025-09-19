package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http.QueryStringDecoder;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class HttpPostStandardRequestDecoder implements InterfaceHttpPostRequestDecoder {
   private final List<InterfaceHttpData> bodyListHttpData;
   private int bodyListHttpDataRank;
   private final Map<String, List<InterfaceHttpData>> bodyMapHttpData;
   private final Charset charset;
   private Attribute currentAttribute;
   private HttpPostRequestDecoder.MultiPartStatus currentStatus;
   private boolean destroyed;
   private int discardThreshold;
   private final HttpDataFactory factory;
   private boolean isLastChunk;
   private final HttpRequest request;
   private ByteBuf undecodedChunk;

   public HttpPostStandardRequestDecoder(HttpRequest var1) {
      this(new DefaultHttpDataFactory(16384L), var1, HttpConstants.DEFAULT_CHARSET);
   }

   public HttpPostStandardRequestDecoder(HttpDataFactory var1, HttpRequest var2) {
      this(var1, var2, HttpConstants.DEFAULT_CHARSET);
   }

   public HttpPostStandardRequestDecoder(HttpDataFactory var1, HttpRequest var2, Charset var3) {
      this.bodyListHttpData = new ArrayList();
      this.bodyMapHttpData = new TreeMap(CaseIgnoringComparator.INSTANCE);
      this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.NOTSTARTED;
      this.discardThreshold = 10485760;
      this.request = (HttpRequest)ObjectUtil.checkNotNull(var2, "request");
      this.charset = (Charset)ObjectUtil.checkNotNull(var3, "charset");
      this.factory = (HttpDataFactory)ObjectUtil.checkNotNull(var1, "factory");
      if (var2 instanceof HttpContent) {
         this.offer((HttpContent)var2);
      } else {
         this.undecodedChunk = Unpooled.buffer();
         this.parseBody();
      }

   }

   private void checkDestroyed() {
      if (this.destroyed) {
         StringBuilder var1 = new StringBuilder();
         var1.append("HttpPostStandardRequestDecoder");
         var1.append(" was destroyed already");
         throw new IllegalStateException(var1.toString());
      }
   }

   private static String decodeAttribute(String var0, Charset var1) {
      try {
         String var5 = QueryStringDecoder.decodeComponent(var0, var1);
         return var5;
      } catch (IllegalArgumentException var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Bad string: '");
         var4.append(var0);
         var4.append('\'');
         throw new HttpPostRequestDecoder.ErrorDataDecoderException(var4.toString(), var3);
      }
   }

   private void parseBody() {
      if (this.currentStatus != HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE && this.currentStatus != HttpPostRequestDecoder.MultiPartStatus.EPILOGUE) {
         this.parseBodyAttributes();
      } else {
         if (this.isLastChunk) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.EPILOGUE;
         }

      }
   }

   private void parseBodyAttributes() {
      if (!this.undecodedChunk.hasArray()) {
         this.parseBodyAttributesStandard();
      } else {
         HttpPostBodyUtil.SeekAheadOptimize var11 = new HttpPostBodyUtil.SeekAheadOptimize(this.undecodedChunk);
         int var1 = this.undecodedChunk.readerIndex();
         int var2 = var1;
         if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.NOTSTARTED) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
            var2 = var1;
         }

         while(true) {
            var1 = var2;
            int var7 = var2;

            while(true) {
               int var4 = var1;
               int var6 = var1;
               int var5 = var1;

               label613: {
                  IllegalArgumentException var154;
                  label612: {
                     IllegalArgumentException var10000;
                     label611: {
                        IOException var155;
                        label610: {
                           IOException var158;
                           label609: {
                              HttpPostRequestDecoder.ErrorDataDecoderException var152;
                              label608: {
                                 HttpPostRequestDecoder.ErrorDataDecoderException var159;
                                 label642: {
                                    int var9;
                                    boolean var10001;
                                    try {
                                       var9 = var11.pos;
                                    } catch (HttpPostRequestDecoder.ErrorDataDecoderException var148) {
                                       var159 = var148;
                                       var10001 = false;
                                       break label642;
                                    } catch (IOException var149) {
                                       var158 = var149;
                                       var10001 = false;
                                       break label609;
                                    } catch (IllegalArgumentException var150) {
                                       var10000 = var150;
                                       var10001 = false;
                                       break label611;
                                    }

                                    var4 = var1;
                                    var6 = var1;
                                    var5 = var1;

                                    int var10;
                                    try {
                                       var10 = var11.limit;
                                    } catch (HttpPostRequestDecoder.ErrorDataDecoderException var145) {
                                       var159 = var145;
                                       var10001 = false;
                                       break label642;
                                    } catch (IOException var146) {
                                       var158 = var146;
                                       var10001 = false;
                                       break label609;
                                    } catch (IllegalArgumentException var147) {
                                       var10000 = var147;
                                       var10001 = false;
                                       break label611;
                                    }

                                    boolean var8 = true;
                                    var2 = var7;
                                    int var3 = var1;
                                    if (var9 < var10) {
                                       var4 = var1;
                                       var6 = var1;
                                       var5 = var1;

                                       byte[] var12;
                                       try {
                                          var12 = var11.bytes;
                                       } catch (HttpPostRequestDecoder.ErrorDataDecoderException var139) {
                                          var159 = var139;
                                          var10001 = false;
                                          break label642;
                                       } catch (IOException var140) {
                                          var158 = var140;
                                          var10001 = false;
                                          break label609;
                                       } catch (IllegalArgumentException var141) {
                                          var10000 = var141;
                                          var10001 = false;
                                          break label611;
                                       }

                                       var4 = var1;
                                       var6 = var1;
                                       var5 = var1;

                                       try {
                                          var2 = var11.pos;
                                       } catch (HttpPostRequestDecoder.ErrorDataDecoderException var136) {
                                          var159 = var136;
                                          var10001 = false;
                                          break label642;
                                       } catch (IOException var137) {
                                          var158 = var137;
                                          var10001 = false;
                                          break label609;
                                       } catch (IllegalArgumentException var138) {
                                          var10000 = var138;
                                          var10001 = false;
                                          break label611;
                                       }

                                       var4 = var1;
                                       var6 = var1;
                                       var5 = var1;

                                       try {
                                          var11.pos = var2 + 1;
                                       } catch (HttpPostRequestDecoder.ErrorDataDecoderException var133) {
                                          var159 = var133;
                                          var10001 = false;
                                          break label642;
                                       } catch (IOException var134) {
                                          var158 = var134;
                                          var10001 = false;
                                          break label609;
                                       } catch (IllegalArgumentException var135) {
                                          var10000 = var135;
                                          var10001 = false;
                                          break label611;
                                       }

                                       char var151 = (char)(var12[var2] & 255);
                                       var2 = var7 + 1;
                                       var4 = var1;
                                       var6 = var1;
                                       var5 = var1;

                                       try {
                                          var7 = null.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus[this.currentStatus.ordinal()];
                                       } catch (HttpPostRequestDecoder.ErrorDataDecoderException var130) {
                                          var159 = var130;
                                          var10001 = false;
                                          break label642;
                                       } catch (IOException var131) {
                                          var158 = var131;
                                          var10001 = false;
                                          break label609;
                                       } catch (IllegalArgumentException var132) {
                                          var10000 = var132;
                                          var10001 = false;
                                          break label611;
                                       }

                                       if (var7 == 1) {
                                          String var156;
                                          if (var151 == '=') {
                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.FIELD;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var55) {
                                                var159 = var55;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var56) {
                                                var158 = var56;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var57) {
                                                var10000 = var57;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                var156 = decodeAttribute(this.undecodedChunk.toString(var1, var2 - 1 - var1, this.charset), this.charset);
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var37) {
                                                var159 = var37;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var38) {
                                                var158 = var38;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var39) {
                                                var10000 = var39;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.currentAttribute = this.factory.createAttribute(this.request, var156);
                                                break;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var28) {
                                                var159 = var28;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var29) {
                                                var158 = var29;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var30) {
                                                var10000 = var30;
                                                var10001 = false;
                                                break label611;
                                             }
                                          } else {
                                             var7 = var2;
                                             if (var151 != '&') {
                                                continue;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var73) {
                                                var159 = var73;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var74) {
                                                var158 = var74;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var75) {
                                                var10000 = var75;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                var156 = decodeAttribute(this.undecodedChunk.toString(var1, var2 - 1 - var1, this.charset), this.charset);
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var70) {
                                                var159 = var70;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var71) {
                                                var158 = var71;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var72) {
                                                var10000 = var72;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             Attribute var157;
                                             try {
                                                var157 = this.factory.createAttribute(this.request, var156);
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var67) {
                                                var159 = var67;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var68) {
                                                var158 = var68;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var69) {
                                                var10000 = var69;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.currentAttribute = var157;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var64) {
                                                var159 = var64;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var65) {
                                                var158 = var65;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var66) {
                                                var10000 = var66;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                var157.setValue("");
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var61) {
                                                var159 = var61;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var62) {
                                                var158 = var62;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var63) {
                                                var10000 = var63;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.addHttpData(this.currentAttribute);
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var58) {
                                                var159 = var58;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var59) {
                                                var158 = var59;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var60) {
                                                var10000 = var60;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.currentAttribute = null;
                                                break;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var19) {
                                                var159 = var19;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var20) {
                                                var158 = var20;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var21) {
                                                var10000 = var21;
                                                var10001 = false;
                                                break label611;
                                             }
                                          }
                                       }

                                       if (var7 != 2) {
                                          var4 = var1;
                                          var6 = var1;
                                          var5 = var1;

                                          try {
                                             var11.setReadPosition(0);
                                          } catch (HttpPostRequestDecoder.ErrorDataDecoderException var127) {
                                             var159 = var127;
                                             var10001 = false;
                                             break label642;
                                          } catch (IOException var128) {
                                             var158 = var128;
                                             var10001 = false;
                                             break label609;
                                          } catch (IllegalArgumentException var129) {
                                             var10000 = var129;
                                             var10001 = false;
                                             break label611;
                                          }
                                       } else {
                                          if (var151 == '&') {
                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var34) {
                                                var159 = var34;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var35) {
                                                var158 = var35;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var36) {
                                                var10000 = var36;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.setFinalBuffer(this.undecodedChunk.copy(var1, var2 - 1 - var1));
                                                break;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var22) {
                                                var159 = var22;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var23) {
                                                var158 = var23;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var24) {
                                                var10000 = var24;
                                                var10001 = false;
                                                break label611;
                                             }
                                          }

                                          if (var151 == '\r') {
                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             label630: {
                                                try {
                                                   if (var11.pos < var11.limit) {
                                                      break label630;
                                                   }
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var142) {
                                                   var159 = var142;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var143) {
                                                   var158 = var143;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var144) {
                                                   var10000 = var144;
                                                   var10001 = false;
                                                   break label611;
                                                }

                                                var7 = var2;
                                                var4 = var1;
                                                var6 = var1;
                                                var5 = var1;

                                                try {
                                                   if (var11.limit <= 0) {
                                                      continue;
                                                   }
                                                   break label613;
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var25) {
                                                   var159 = var25;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var26) {
                                                   var158 = var26;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var27) {
                                                   var10000 = var27;
                                                   var10001 = false;
                                                   break label611;
                                                }
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                var12 = var11.bytes;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var124) {
                                                var159 = var124;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var125) {
                                                var158 = var125;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var126) {
                                                var10000 = var126;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                var3 = var11.pos;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var121) {
                                                var159 = var121;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var122) {
                                                var158 = var122;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var123) {
                                                var10000 = var123;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                var11.pos = var3 + 1;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var118) {
                                                var159 = var118;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var119) {
                                                var158 = var119;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var120) {
                                                var10000 = var120;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var151 = (char)(var12[var3] & 255);
                                             ++var2;
                                             if (var151 != '\n') {
                                                var4 = var1;
                                                var6 = var1;
                                                var5 = var1;

                                                try {
                                                   var11.setReadPosition(0);
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var82) {
                                                   var159 = var82;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var83) {
                                                   var158 = var83;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var84) {
                                                   var10000 = var84;
                                                   var10001 = false;
                                                   break label611;
                                                }

                                                var4 = var1;
                                                var6 = var1;
                                                var5 = var1;

                                                try {
                                                   var152 = new HttpPostRequestDecoder.ErrorDataDecoderException;
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var79) {
                                                   var159 = var79;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var80) {
                                                   var158 = var80;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var81) {
                                                   var10000 = var81;
                                                   var10001 = false;
                                                   break label611;
                                                }

                                                var4 = var1;
                                                var6 = var1;
                                                var5 = var1;

                                                try {
                                                   var152.<init>("Bad end of line");
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var76) {
                                                   var159 = var76;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var77) {
                                                   var158 = var77;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var78) {
                                                   var10000 = var78;
                                                   var10001 = false;
                                                   break label611;
                                                }

                                                var4 = var1;
                                                var6 = var1;
                                                var5 = var1;

                                                try {
                                                   throw var152;
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var16) {
                                                   var159 = var16;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var17) {
                                                   var158 = var17;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var18) {
                                                   var10000 = var18;
                                                   var10001 = false;
                                                   break label611;
                                                }
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var115) {
                                                var159 = var115;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var116) {
                                                var158 = var116;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var117) {
                                                var10000 = var117;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                var11.setReadPosition(0);
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var112) {
                                                var159 = var112;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var113) {
                                                var158 = var113;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var114) {
                                                var10000 = var114;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.setFinalBuffer(this.undecodedChunk.copy(var1, var2 - 2 - var1));
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var109) {
                                                var159 = var109;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var110) {
                                                var158 = var110;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var111) {
                                                var10000 = var111;
                                                var10001 = false;
                                                break label611;
                                             }
                                          } else {
                                             var7 = var2;
                                             if (var151 != '\n') {
                                                continue;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var106) {
                                                var159 = var106;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var107) {
                                                var158 = var107;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var108) {
                                                var10000 = var108;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                var11.setReadPosition(0);
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var103) {
                                                var159 = var103;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var104) {
                                                var158 = var104;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var105) {
                                                var10000 = var105;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.setFinalBuffer(this.undecodedChunk.copy(var1, var2 - 1 - var1));
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var100) {
                                                var159 = var100;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var101) {
                                                var158 = var101;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var102) {
                                                var10000 = var102;
                                                var10001 = false;
                                                break label611;
                                             }
                                          }

                                          var1 = var2;
                                       }

                                       var8 = false;
                                       var3 = var1;
                                    }

                                    var4 = var3;
                                    var6 = var3;
                                    var5 = var3;

                                    label632: {
                                       try {
                                          if (!this.isLastChunk) {
                                             break label632;
                                          }
                                       } catch (HttpPostRequestDecoder.ErrorDataDecoderException var97) {
                                          var159 = var97;
                                          var10001 = false;
                                          break label642;
                                       } catch (IOException var98) {
                                          var158 = var98;
                                          var10001 = false;
                                          break label609;
                                       } catch (IllegalArgumentException var99) {
                                          var10000 = var99;
                                          var10001 = false;
                                          break label611;
                                       }

                                       var4 = var3;
                                       var6 = var3;
                                       var5 = var3;

                                       Attribute var153;
                                       try {
                                          var153 = this.currentAttribute;
                                       } catch (HttpPostRequestDecoder.ErrorDataDecoderException var94) {
                                          var159 = var94;
                                          var10001 = false;
                                          break label642;
                                       } catch (IOException var95) {
                                          var158 = var95;
                                          var10001 = false;
                                          break label609;
                                       } catch (IllegalArgumentException var96) {
                                          var10000 = var96;
                                          var10001 = false;
                                          break label611;
                                       }

                                       if (var153 != null) {
                                          if (var2 > var3) {
                                             var4 = var3;
                                             var6 = var3;
                                             var5 = var3;

                                             try {
                                                this.setFinalBuffer(this.undecodedChunk.copy(var3, var2 - var3));
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var88) {
                                                var159 = var88;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var89) {
                                                var158 = var89;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var90) {
                                                var10000 = var90;
                                                var10001 = false;
                                                break label611;
                                             }
                                          } else {
                                             label633: {
                                                var4 = var3;
                                                var6 = var3;
                                                var5 = var3;

                                                try {
                                                   if (var153.isCompleted()) {
                                                      break label633;
                                                   }
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var91) {
                                                   var159 = var91;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var92) {
                                                   var158 = var92;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var93) {
                                                   var10000 = var93;
                                                   var10001 = false;
                                                   break label611;
                                                }

                                                var4 = var3;
                                                var6 = var3;
                                                var5 = var3;

                                                try {
                                                   this.setFinalBuffer(Unpooled.EMPTY_BUFFER);
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var85) {
                                                   var159 = var85;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var86) {
                                                   var158 = var86;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var87) {
                                                   var10000 = var87;
                                                   var10001 = false;
                                                   break label611;
                                                }
                                             }
                                          }

                                          try {
                                             this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.EPILOGUE;
                                             this.undecodedChunk.readerIndex(var2);
                                             return;
                                          } catch (HttpPostRequestDecoder.ErrorDataDecoderException var13) {
                                             var152 = var13;
                                             break label608;
                                          } catch (IOException var14) {
                                             var155 = var14;
                                             break label610;
                                          } catch (IllegalArgumentException var15) {
                                             var154 = var15;
                                             break label612;
                                          }
                                       }
                                    }

                                    label645: {
                                       if (var8) {
                                          label641: {
                                             var4 = var3;
                                             var6 = var3;
                                             var5 = var3;

                                             try {
                                                if (this.currentAttribute == null) {
                                                   break label641;
                                                }
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var52) {
                                                var159 = var52;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var53) {
                                                var158 = var53;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var54) {
                                                var10000 = var54;
                                                var10001 = false;
                                                break label611;
                                             }

                                             var1 = var3;
                                             var4 = var3;
                                             var6 = var3;
                                             var5 = var3;

                                             label636: {
                                                try {
                                                   if (this.currentStatus != HttpPostRequestDecoder.MultiPartStatus.FIELD) {
                                                      break label636;
                                                   }
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var49) {
                                                   var159 = var49;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var50) {
                                                   var158 = var50;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var51) {
                                                   var10000 = var51;
                                                   var10001 = false;
                                                   break label611;
                                                }

                                                var4 = var3;
                                                var6 = var3;
                                                var5 = var3;

                                                try {
                                                   this.currentAttribute.addContent(this.undecodedChunk.copy(var3, var2 - var3), false);
                                                } catch (HttpPostRequestDecoder.ErrorDataDecoderException var46) {
                                                   var159 = var46;
                                                   var10001 = false;
                                                   break label642;
                                                } catch (IOException var47) {
                                                   var158 = var47;
                                                   var10001 = false;
                                                   break label609;
                                                } catch (IllegalArgumentException var48) {
                                                   var10000 = var48;
                                                   var10001 = false;
                                                   break label611;
                                                }

                                                var1 = var2;
                                             }

                                             var4 = var1;
                                             var6 = var1;
                                             var5 = var1;

                                             try {
                                                this.undecodedChunk.readerIndex(var1);
                                                break label645;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var43) {
                                                var159 = var43;
                                                var10001 = false;
                                                break label642;
                                             } catch (IOException var44) {
                                                var158 = var44;
                                                var10001 = false;
                                                break label609;
                                             } catch (IllegalArgumentException var45) {
                                                var10000 = var45;
                                                var10001 = false;
                                                break label611;
                                             }
                                          }
                                       }

                                       var4 = var3;
                                       var6 = var3;
                                       var5 = var3;

                                       try {
                                          this.undecodedChunk.readerIndex(var3);
                                       } catch (HttpPostRequestDecoder.ErrorDataDecoderException var40) {
                                          var159 = var40;
                                          var10001 = false;
                                          break label642;
                                       } catch (IOException var41) {
                                          var158 = var41;
                                          var10001 = false;
                                          break label609;
                                       } catch (IllegalArgumentException var42) {
                                          var10000 = var42;
                                          var10001 = false;
                                          break label611;
                                       }
                                    }

                                    try {
                                       return;
                                    } catch (IllegalArgumentException var31) {
                                       var10000 = var31;
                                       var10001 = false;
                                       break label611;
                                    } catch (HttpPostRequestDecoder.ErrorDataDecoderException var32) {
                                       var159 = var32;
                                       var10001 = false;
                                    } catch (IOException var33) {
                                       var158 = var33;
                                       var10001 = false;
                                       break label609;
                                    }
                                 }

                                 var152 = var159;
                                 var2 = var5;
                              }

                              this.undecodedChunk.readerIndex(var2);
                              throw var152;
                           }

                           var155 = var158;
                           var2 = var6;
                        }

                        this.undecodedChunk.readerIndex(var2);
                        throw new HttpPostRequestDecoder.ErrorDataDecoderException(var155);
                     }

                     var154 = var10000;
                     var2 = var4;
                  }

                  this.undecodedChunk.readerIndex(var2);
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var154);
               }

               var7 = var2 - 1;
            }
         }
      }
   }

   private void parseBodyAttributesStandard() {
      int var1 = this.undecodedChunk.readerIndex();
      if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.NOTSTARTED) {
         this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
      }

      label251:
      while(true) {
         int var2 = var1;
         boolean var4 = true;

         while(true) {
            label247: {
               int var3;
               label246:
               while(true) {
                  label244:
                  while(true) {
                     label242: {
                        label263: {
                           IOException var46;
                           label239: {
                              IOException var10000;
                              label238: {
                                 label237: {
                                    label236: {
                                       HttpPostRequestDecoder.ErrorDataDecoderException var6;
                                       label235: {
                                          HttpPostRequestDecoder.ErrorDataDecoderException var47;
                                          label253: {
                                             boolean var10001;
                                             label233: {
                                                label254: {
                                                   Attribute var45;
                                                   while(true) {
                                                      try {
                                                         if (!this.undecodedChunk.isReadable()) {
                                                            break;
                                                         }
                                                      } catch (HttpPostRequestDecoder.ErrorDataDecoderException var41) {
                                                         var47 = var41;
                                                         var10001 = false;
                                                         break label254;
                                                      } catch (IOException var42) {
                                                         var10000 = var42;
                                                         var10001 = false;
                                                         break label237;
                                                      }

                                                      if (var4) {
                                                         char var5;
                                                         try {
                                                            var5 = (char)this.undecodedChunk.readUnsignedByte();
                                                         } catch (HttpPostRequestDecoder.ErrorDataDecoderException var31) {
                                                            var47 = var31;
                                                            var10001 = false;
                                                            break label254;
                                                         } catch (IOException var32) {
                                                            var10000 = var32;
                                                            var10001 = false;
                                                            break label237;
                                                         }

                                                         var3 = var1 + 1;

                                                         try {
                                                            var1 = null.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus[this.currentStatus.ordinal()];
                                                         } catch (HttpPostRequestDecoder.ErrorDataDecoderException var29) {
                                                            var47 = var29;
                                                            var10001 = false;
                                                            break label254;
                                                         } catch (IOException var30) {
                                                            var10000 = var30;
                                                            var10001 = false;
                                                            break label237;
                                                         }

                                                         if (var1 != 1) {
                                                            if (var1 != 2) {
                                                               var1 = var3;
                                                               break label247;
                                                            }

                                                            if (var5 == '&') {
                                                               try {
                                                                  this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
                                                                  this.setFinalBuffer(this.undecodedChunk.copy(var2, var3 - 1 - var2));
                                                                  break label246;
                                                               } catch (HttpPostRequestDecoder.ErrorDataDecoderException var15) {
                                                                  var47 = var15;
                                                                  var10001 = false;
                                                                  break label254;
                                                               } catch (IOException var16) {
                                                                  var10000 = var16;
                                                                  var10001 = false;
                                                                  break label237;
                                                               }
                                                            } else if (var5 == '\r') {
                                                               char var43;
                                                               try {
                                                                  if (!this.undecodedChunk.isReadable()) {
                                                                     break label244;
                                                                  }

                                                                  var43 = (char)this.undecodedChunk.readUnsignedByte();
                                                               } catch (HttpPostRequestDecoder.ErrorDataDecoderException var27) {
                                                                  var47 = var27;
                                                                  var10001 = false;
                                                                  break label254;
                                                               } catch (IOException var28) {
                                                                  var10000 = var28;
                                                                  var10001 = false;
                                                                  break label237;
                                                               }

                                                               ++var3;
                                                               if (var43 == '\n') {
                                                                  try {
                                                                     this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE;
                                                                     this.setFinalBuffer(this.undecodedChunk.copy(var2, var3 - 2 - var2));
                                                                     break label236;
                                                                  } catch (HttpPostRequestDecoder.ErrorDataDecoderException var21) {
                                                                     var47 = var21;
                                                                     var10001 = false;
                                                                     break label254;
                                                                  } catch (IOException var22) {
                                                                     var10000 = var22;
                                                                     var10001 = false;
                                                                     break label237;
                                                                  }
                                                               } else {
                                                                  try {
                                                                     var6 = new HttpPostRequestDecoder.ErrorDataDecoderException("Bad end of line");
                                                                     throw var6;
                                                                  } catch (HttpPostRequestDecoder.ErrorDataDecoderException var13) {
                                                                     var47 = var13;
                                                                     var10001 = false;
                                                                     break label254;
                                                                  } catch (IOException var14) {
                                                                     var10000 = var14;
                                                                     var10001 = false;
                                                                     break label237;
                                                                  }
                                                               }
                                                            } else {
                                                               var1 = var3;
                                                               if (var5 != '\n') {
                                                                  continue;
                                                               }

                                                               try {
                                                                  this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE;
                                                                  this.setFinalBuffer(this.undecodedChunk.copy(var2, var3 - 1 - var2));
                                                                  break label236;
                                                               } catch (HttpPostRequestDecoder.ErrorDataDecoderException var23) {
                                                                  var47 = var23;
                                                                  var10001 = false;
                                                                  break label254;
                                                               } catch (IOException var24) {
                                                                  var10000 = var24;
                                                                  var10001 = false;
                                                                  break label237;
                                                               }
                                                            }
                                                         } else {
                                                            String var44;
                                                            if (var5 == '=') {
                                                               try {
                                                                  this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.FIELD;
                                                                  var44 = decodeAttribute(this.undecodedChunk.toString(var2, var3 - 1 - var2, this.charset), this.charset);
                                                                  this.currentAttribute = this.factory.createAttribute(this.request, var44);
                                                                  break label242;
                                                               } catch (HttpPostRequestDecoder.ErrorDataDecoderException var17) {
                                                                  var47 = var17;
                                                                  var10001 = false;
                                                                  break label254;
                                                               } catch (IOException var18) {
                                                                  var10000 = var18;
                                                                  var10001 = false;
                                                                  break label237;
                                                               }
                                                            } else {
                                                               var1 = var3;
                                                               if (var5 != '&') {
                                                                  continue;
                                                               }

                                                               try {
                                                                  this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.DISPOSITION;
                                                                  var44 = decodeAttribute(this.undecodedChunk.toString(var2, var3 - 1 - var2, this.charset), this.charset);
                                                                  var45 = this.factory.createAttribute(this.request, var44);
                                                                  this.currentAttribute = var45;
                                                                  var45.setValue("");
                                                                  this.addHttpData(this.currentAttribute);
                                                                  this.currentAttribute = null;
                                                                  break label263;
                                                               } catch (HttpPostRequestDecoder.ErrorDataDecoderException var11) {
                                                                  var47 = var11;
                                                                  var10001 = false;
                                                                  break label254;
                                                               } catch (IOException var12) {
                                                                  var10000 = var12;
                                                                  var10001 = false;
                                                                  break label237;
                                                               }
                                                            }
                                                         }
                                                      }
                                                      break;
                                                   }

                                                   label225: {
                                                      try {
                                                         if (!this.isLastChunk) {
                                                            break label225;
                                                         }

                                                         var45 = this.currentAttribute;
                                                      } catch (HttpPostRequestDecoder.ErrorDataDecoderException var39) {
                                                         var47 = var39;
                                                         var10001 = false;
                                                         break label254;
                                                      } catch (IOException var40) {
                                                         var10000 = var40;
                                                         var10001 = false;
                                                         break label237;
                                                      }

                                                      if (var45 != null) {
                                                         if (var1 > var2) {
                                                            try {
                                                               this.setFinalBuffer(this.undecodedChunk.copy(var2, var1 - var2));
                                                            } catch (HttpPostRequestDecoder.ErrorDataDecoderException var35) {
                                                               var47 = var35;
                                                               var10001 = false;
                                                               break label254;
                                                            } catch (IOException var36) {
                                                               var10000 = var36;
                                                               var10001 = false;
                                                               break label237;
                                                            }
                                                         } else {
                                                            try {
                                                               if (!var45.isCompleted()) {
                                                                  this.setFinalBuffer(Unpooled.EMPTY_BUFFER);
                                                               }
                                                            } catch (HttpPostRequestDecoder.ErrorDataDecoderException var33) {
                                                               var47 = var33;
                                                               var10001 = false;
                                                               break label254;
                                                            } catch (IOException var34) {
                                                               var10000 = var34;
                                                               var10001 = false;
                                                               break label237;
                                                            }
                                                         }

                                                         var3 = var1;
                                                         var2 = var1;

                                                         try {
                                                            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.EPILOGUE;
                                                         } catch (HttpPostRequestDecoder.ErrorDataDecoderException var25) {
                                                            var47 = var25;
                                                            var10001 = false;
                                                            break label253;
                                                         } catch (IOException var26) {
                                                            var10000 = var26;
                                                            var10001 = false;
                                                            break label238;
                                                         }

                                                         var3 = var1;
                                                         var2 = var1;

                                                         try {
                                                            this.undecodedChunk.readerIndex(var1);
                                                            return;
                                                         } catch (HttpPostRequestDecoder.ErrorDataDecoderException var7) {
                                                            var47 = var7;
                                                            var10001 = false;
                                                            break label253;
                                                         } catch (IOException var8) {
                                                            var10000 = var8;
                                                            var10001 = false;
                                                            break label238;
                                                         }
                                                      }
                                                   }

                                                   label219: {
                                                      if (var4) {
                                                         try {
                                                            if (this.currentAttribute != null) {
                                                               if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.FIELD) {
                                                                  this.currentAttribute.addContent(this.undecodedChunk.copy(var2, var1 - var2), false);
                                                                  break label233;
                                                               }
                                                               break label219;
                                                            }
                                                         } catch (HttpPostRequestDecoder.ErrorDataDecoderException var37) {
                                                            var47 = var37;
                                                            var10001 = false;
                                                            break label254;
                                                         } catch (IOException var38) {
                                                            var10000 = var38;
                                                            var10001 = false;
                                                            break label237;
                                                         }
                                                      }

                                                      try {
                                                         this.undecodedChunk.readerIndex(var2);
                                                         return;
                                                      } catch (HttpPostRequestDecoder.ErrorDataDecoderException var19) {
                                                         var47 = var19;
                                                         var10001 = false;
                                                         break label254;
                                                      } catch (IOException var20) {
                                                         var10000 = var20;
                                                         var10001 = false;
                                                         break label237;
                                                      }
                                                   }

                                                   var1 = var2;
                                                   break label233;
                                                }

                                                var6 = var47;
                                                break label235;
                                             }

                                             var3 = var1;
                                             var2 = var1;

                                             try {
                                                this.undecodedChunk.readerIndex(var1);
                                                return;
                                             } catch (HttpPostRequestDecoder.ErrorDataDecoderException var9) {
                                                var47 = var9;
                                                var10001 = false;
                                             } catch (IOException var10) {
                                                var10000 = var10;
                                                var10001 = false;
                                                break label238;
                                             }
                                          }

                                          var6 = var47;
                                       }

                                       this.undecodedChunk.readerIndex(var2);
                                       throw var6;
                                    }

                                    var2 = var3;
                                    var1 = var3;
                                    break label247;
                                 }

                                 var46 = var10000;
                                 break label239;
                              }

                              var46 = var10000;
                              var2 = var3;
                           }

                           this.undecodedChunk.readerIndex(var2);
                           throw new HttpPostRequestDecoder.ErrorDataDecoderException(var46);
                        }

                        var1 = var3;
                        continue label251;
                     }

                     var2 = var3;
                     var1 = var3;
                  }

                  var1 = var3 - 1;
               }

               var1 = var3;
               break;
            }

            var4 = false;
         }
      }
   }

   private void setFinalBuffer(ByteBuf var1) throws IOException {
      this.currentAttribute.addContent(var1, true);
      String var2 = decodeAttribute(this.currentAttribute.getByteBuf().toString(this.charset), this.charset);
      this.currentAttribute.setValue(var2);
      this.addHttpData(this.currentAttribute);
      this.currentAttribute = null;
   }

   protected void addHttpData(InterfaceHttpData var1) {
      if (var1 != null) {
         List var3 = (List)this.bodyMapHttpData.get(var1.getName());
         Object var2 = var3;
         if (var3 == null) {
            var2 = new ArrayList(1);
            this.bodyMapHttpData.put(var1.getName(), var2);
         }

         ((List)var2).add(var1);
         this.bodyListHttpData.add(var1);
      }
   }

   public void cleanFiles() {
      this.checkDestroyed();
      this.factory.cleanRequestHttpData(this.request);
   }

   public InterfaceHttpData currentPartialHttpData() {
      return this.currentAttribute;
   }

   public void destroy() {
      this.cleanFiles();
      this.destroyed = true;
      ByteBuf var1 = this.undecodedChunk;
      if (var1 != null && var1.refCnt() > 0) {
         this.undecodedChunk.release();
         this.undecodedChunk = null;
      }

   }

   public InterfaceHttpData getBodyHttpData(String var1) {
      this.checkDestroyed();
      if (this.isLastChunk) {
         List var2 = (List)this.bodyMapHttpData.get(var1);
         return var2 != null ? (InterfaceHttpData)var2.get(0) : null;
      } else {
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
      }
   }

   public List<InterfaceHttpData> getBodyHttpDatas() {
      this.checkDestroyed();
      if (this.isLastChunk) {
         return this.bodyListHttpData;
      } else {
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
      }
   }

   public List<InterfaceHttpData> getBodyHttpDatas(String var1) {
      this.checkDestroyed();
      if (this.isLastChunk) {
         return (List)this.bodyMapHttpData.get(var1);
      } else {
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
      }
   }

   public int getDiscardThreshold() {
      return this.discardThreshold;
   }

   public boolean hasNext() {
      this.checkDestroyed();
      if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.EPILOGUE && this.bodyListHttpDataRank >= this.bodyListHttpData.size()) {
         throw new HttpPostRequestDecoder.EndOfDataDecoderException();
      } else {
         boolean var1;
         if (!this.bodyListHttpData.isEmpty() && this.bodyListHttpDataRank < this.bodyListHttpData.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public boolean isMultipart() {
      this.checkDestroyed();
      return false;
   }

   public InterfaceHttpData next() {
      this.checkDestroyed();
      if (this.hasNext()) {
         List var2 = this.bodyListHttpData;
         int var1 = this.bodyListHttpDataRank++;
         return (InterfaceHttpData)var2.get(var1);
      } else {
         return null;
      }
   }

   public HttpPostStandardRequestDecoder offer(HttpContent var1) {
      this.checkDestroyed();
      ByteBuf var3 = var1.content();
      ByteBuf var2 = this.undecodedChunk;
      if (var2 == null) {
         this.undecodedChunk = var3.copy();
      } else {
         var2.writeBytes(var3);
      }

      if (var1 instanceof LastHttpContent) {
         this.isLastChunk = true;
      }

      this.parseBody();
      ByteBuf var4 = this.undecodedChunk;
      if (var4 != null && var4.writerIndex() > this.discardThreshold) {
         this.undecodedChunk.discardReadBytes();
      }

      return this;
   }

   public void removeHttpDataFromClean(InterfaceHttpData var1) {
      this.checkDestroyed();
      this.factory.removeHttpDataFromClean(this.request, var1);
   }

   public void setDiscardThreshold(int var1) {
      this.discardThreshold = ObjectUtil.checkPositiveOrZero(var1, "discardThreshold");
   }
}
