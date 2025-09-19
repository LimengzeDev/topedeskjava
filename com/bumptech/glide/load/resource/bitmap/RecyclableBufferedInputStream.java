package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class RecyclableBufferedInputStream extends FilterInputStream {
   private volatile byte[] buf;
   private final ArrayPool byteArrayPool;
   private int count;
   private int marklimit;
   private int markpos;
   private int pos;

   public RecyclableBufferedInputStream(InputStream var1, ArrayPool var2) {
      this(var1, var2, 65536);
   }

   RecyclableBufferedInputStream(InputStream var1, ArrayPool var2, int var3) {
      super(var1);
      this.markpos = -1;
      this.byteArrayPool = var2;
      this.buf = (byte[])var2.get(var3, byte[].class);
   }

   private int fillbuf(InputStream var1, byte[] var2) throws IOException {
      int var4 = this.markpos;
      int var3;
      if (var4 != -1) {
         int var5 = this.pos;
         var3 = this.marklimit;
         if (var5 - var4 < var3) {
            byte[] var6;
            if (var4 == 0 && var3 > var2.length && this.count == var2.length) {
               var4 = var2.length * 2;
               if (var4 <= var3) {
                  var3 = var4;
               }

               var6 = (byte[])this.byteArrayPool.get(var3, byte[].class);
               System.arraycopy(var2, 0, var6, 0, var2.length);
               this.buf = var6;
               this.byteArrayPool.put(var2);
            } else {
               var6 = var2;
               if (var4 > 0) {
                  System.arraycopy(var2, var4, var2, 0, var2.length - var4);
                  var6 = var2;
               }
            }

            var3 = this.pos - this.markpos;
            this.pos = var3;
            this.markpos = 0;
            this.count = 0;
            var4 = var1.read(var6, var3, var6.length - var3);
            var3 = this.pos;
            if (var4 > 0) {
               var3 += var4;
            }

            this.count = var3;
            return var4;
         }
      }

      var3 = var1.read(var2);
      if (var3 > 0) {
         this.markpos = -1;
         this.pos = 0;
         this.count = var3;
      }

      return var3;
   }

   private static IOException streamClosed() throws IOException {
      throw new IOException("BufferedInputStream is closed");
   }

   public int available() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label117: {
         boolean var10001;
         label116: {
            InputStream var4;
            try {
               var4 = this.in;
               if (this.buf == null) {
                  break label116;
               }
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label117;
            }

            if (var4 != null) {
               int var1;
               int var2;
               int var3;
               try {
                  var2 = this.count;
                  var3 = this.pos;
                  var1 = var4.available();
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label117;
               }

               return var2 - var3 + var1;
            }
         }

         label110:
         try {
            throw streamClosed();
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label110;
         }
      }

      Throwable var17 = var10000;
      throw var17;
   }

   public void close() throws IOException {
      if (this.buf != null) {
         this.byteArrayPool.put(this.buf);
         this.buf = null;
      }

      InputStream var1 = this.in;
      this.in = null;
      if (var1 != null) {
         var1.close();
      }

   }

   public void fixMarkLimit() {
      synchronized(this){}

      try {
         this.marklimit = this.buf.length;
      } finally {
         ;
      }

   }

   public void mark(int var1) {
      synchronized(this){}

      try {
         this.marklimit = Math.max(this.marklimit, var1);
         this.markpos = this.pos;
      } finally {
         ;
      }

   }

   public boolean markSupported() {
      return true;
   }

   public int read() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label584: {
         InputStream var3;
         byte[] var4;
         boolean var10001;
         try {
            var4 = this.buf;
            var3 = this.in;
         } catch (Throwable var60) {
            var10000 = var60;
            var10001 = false;
            break label584;
         }

         if (var4 != null && var3 != null) {
            label585: {
               int var1;
               label570: {
                  try {
                     if (this.pos < this.count) {
                        break label570;
                     }

                     var1 = this.fillbuf(var3, var4);
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break label585;
                  }

                  if (var1 == -1) {
                     return -1;
                  }
               }

               byte[] var62 = var4;

               label562: {
                  try {
                     if (var4 == this.buf) {
                        break label562;
                     }

                     var62 = this.buf;
                  } catch (Throwable var57) {
                     var10000 = var57;
                     var10001 = false;
                     break label585;
                  }

                  if (var62 == null) {
                     try {
                        throw streamClosed();
                     } catch (Throwable var54) {
                        var10000 = var54;
                        var10001 = false;
                        break label585;
                     }
                  }
               }

               int var2;
               try {
                  var1 = this.count;
                  var2 = this.pos;
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  break label585;
               }

               if (var1 - var2 <= 0) {
                  return -1;
               }

               try {
                  this.pos = var2 + 1;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break label585;
               }

               byte var61 = var62[var2];
               return var61 & 255;
            }
         } else {
            label573:
            try {
               throw streamClosed();
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label573;
            }
         }
      }

      Throwable var63 = var10000;
      throw var63;
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label2573: {
         byte[] var9;
         boolean var10001;
         try {
            var9 = this.buf;
         } catch (Throwable var248) {
            var10000 = var248;
            var10001 = false;
            break label2573;
         }

         if (var9 == null) {
            label2503:
            try {
               throw streamClosed();
            } catch (Throwable var238) {
               var10000 = var238;
               var10001 = false;
               break label2503;
            }
         } else {
            label2578: {
               if (var3 == 0) {
                  return 0;
               }

               InputStream var10;
               try {
                  var10 = this.in;
               } catch (Throwable var247) {
                  var10000 = var247;
                  var10001 = false;
                  break label2578;
               }

               if (var10 == null) {
                  label2501:
                  try {
                     throw streamClosed();
                  } catch (Throwable var237) {
                     var10000 = var237;
                     var10001 = false;
                     break label2501;
                  }
               } else {
                  label2579: {
                     int var4;
                     int var5;
                     try {
                        var5 = this.pos;
                        var4 = this.count;
                     } catch (Throwable var246) {
                        var10000 = var246;
                        var10001 = false;
                        break label2579;
                     }

                     if (var5 < var4) {
                        if (var4 - var5 >= var3) {
                           var4 = var3;
                        } else {
                           var4 -= var5;
                        }

                        try {
                           System.arraycopy(var9, var5, var1, var2, var4);
                           this.pos += var4;
                        } catch (Throwable var242) {
                           var10000 = var242;
                           var10001 = false;
                           break label2579;
                        }

                        if (var4 == var3) {
                           return var4;
                        }

                        try {
                           var5 = var10.available();
                        } catch (Throwable var241) {
                           var10000 = var241;
                           var10001 = false;
                           break label2579;
                        }

                        if (var5 == 0) {
                           return var4;
                        }

                        var5 = var2 + var4;
                        var2 = var3 - var4;
                        var4 = var5;
                     } else {
                        var4 = var2;
                        var2 = var3;
                     }

                     while(true) {
                        int var6;
                        try {
                           var6 = this.markpos;
                        } catch (Throwable var240) {
                           var10000 = var240;
                           var10001 = false;
                           break;
                        }

                        byte[] var8;
                        label2581: {
                           var5 = -1;
                           if (var6 == -1) {
                              label2580: {
                                 int var7;
                                 try {
                                    if (var2 < var9.length) {
                                       break label2580;
                                    }

                                    var7 = var10.read(var1, var4, var2);
                                 } catch (Throwable var250) {
                                    var10000 = var250;
                                    var10001 = false;
                                    break;
                                 }

                                 var8 = var9;
                                 var6 = var7;
                                 if (var7 == -1) {
                                    if (var2 != var3) {
                                       var5 = var3 - var2;
                                    }

                                    return var5;
                                 }
                                 break label2581;
                              }
                           }

                           try {
                              var6 = this.fillbuf(var10, var9);
                           } catch (Throwable var239) {
                              var10000 = var239;
                              var10001 = false;
                              break;
                           }

                           if (var6 == -1) {
                              if (var2 != var3) {
                                 var5 = var3 - var2;
                              }

                              return var5;
                           }

                           var8 = var9;

                           label2550: {
                              try {
                                 if (var9 == this.buf) {
                                    break label2550;
                                 }

                                 var8 = this.buf;
                              } catch (Throwable var249) {
                                 var10000 = var249;
                                 var10001 = false;
                                 break;
                              }

                              if (var8 == null) {
                                 try {
                                    throw streamClosed();
                                 } catch (Throwable var236) {
                                    var10000 = var236;
                                    var10001 = false;
                                    break;
                                 }
                              }
                           }

                           try {
                              var5 = this.count;
                              var6 = this.pos;
                           } catch (Throwable var245) {
                              var10000 = var245;
                              var10001 = false;
                              break;
                           }

                           if (var5 - var6 >= var2) {
                              var5 = var2;
                           } else {
                              var5 -= var6;
                           }

                           try {
                              System.arraycopy(var8, var6, var1, var4, var5);
                              this.pos += var5;
                           } catch (Throwable var244) {
                              var10000 = var244;
                              var10001 = false;
                              break;
                           }

                           var6 = var5;
                        }

                        var2 -= var6;
                        if (var2 == 0) {
                           return var3;
                        }

                        try {
                           var5 = var10.available();
                        } catch (Throwable var243) {
                           var10000 = var243;
                           var10001 = false;
                           break;
                        }

                        if (var5 == 0) {
                           return var3 - var2;
                        }

                        var4 += var6;
                        var9 = var8;
                     }
                  }
               }
            }
         }
      }

      Throwable var251 = var10000;
      throw var251;
   }

   public void release() {
      synchronized(this){}

      try {
         if (this.buf != null) {
            this.byteArrayPool.put(this.buf);
            this.buf = null;
         }
      } finally {
         ;
      }

   }

   public void reset() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label182: {
         int var1;
         boolean var10001;
         label181: {
            try {
               if (this.buf != null) {
                  var1 = this.markpos;
                  break label181;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label182;
            }

            try {
               IOException var2 = new IOException("Stream is closed");
               throw var2;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label182;
            }
         }

         if (-1 != var1) {
            label169: {
               try {
                  this.pos = var1;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label169;
               }

               return;
            }
         } else {
            label171:
            try {
               StringBuilder var25 = new StringBuilder();
               var25.append("Mark has been invalidated, pos: ");
               var25.append(this.pos);
               var25.append(" markLimit: ");
               var25.append(this.marklimit);
               InvalidMarkException var3 = new InvalidMarkException(var25.toString());
               throw var3;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label171;
            }
         }
      }

      Throwable var24 = var10000;
      throw var24;
   }

   public long skip(long var1) throws IOException {
      synchronized(this){}
      if (var1 < 1L) {
         return 0L;
      } else {
         Throwable var10000;
         label1337: {
            byte[] var9;
            boolean var10001;
            try {
               var9 = this.buf;
            } catch (Throwable var166) {
               var10000 = var166;
               var10001 = false;
               break label1337;
            }

            if (var9 != null) {
               label1331: {
                  InputStream var10;
                  try {
                     var10 = this.in;
                  } catch (Throwable var164) {
                     var10000 = var164;
                     var10001 = false;
                     break label1331;
                  }

                  if (var10 != null) {
                     label1325: {
                        int var3;
                        int var4;
                        try {
                           var4 = this.count;
                           var3 = this.pos;
                        } catch (Throwable var162) {
                           var10000 = var162;
                           var10001 = false;
                           break label1325;
                        }

                        if ((long)(var4 - var3) >= var1) {
                           label1291: {
                              try {
                                 this.pos = (int)((long)var3 + var1);
                              } catch (Throwable var155) {
                                 var10000 = var155;
                                 var10001 = false;
                                 break label1291;
                              }

                              return var1;
                           }
                        } else {
                           label1342: {
                              long var5 = (long)var4 - (long)var3;

                              label1343: {
                                 try {
                                    this.pos = var4;
                                    if (this.markpos != -1 && var1 <= (long)this.marklimit) {
                                       var3 = this.fillbuf(var10, var9);
                                       break label1343;
                                    }
                                 } catch (Throwable var161) {
                                    var10000 = var161;
                                    var10001 = false;
                                    break label1342;
                                 }

                                 try {
                                    var1 = var10.skip(var1 - var5);
                                 } catch (Throwable var160) {
                                    var10000 = var160;
                                    var10001 = false;
                                    break label1342;
                                 }

                                 if (var1 > 0L) {
                                    try {
                                       this.markpos = -1;
                                    } catch (Throwable var159) {
                                       var10000 = var159;
                                       var10001 = false;
                                       break label1342;
                                    }
                                 }

                                 return var5 + var1;
                              }

                              if (var3 == -1) {
                                 return var5;
                              }

                              try {
                                 var3 = this.count;
                                 var4 = this.pos;
                              } catch (Throwable var158) {
                                 var10000 = var158;
                                 var10001 = false;
                                 break label1342;
                              }

                              if ((long)(var3 - var4) >= var1 - var5) {
                                 label1294: {
                                    try {
                                       this.pos = (int)((long)var4 + var1 - var5);
                                    } catch (Throwable var156) {
                                       var10000 = var156;
                                       var10001 = false;
                                       break label1294;
                                    }

                                    return var1;
                                 }
                              } else {
                                 label1344: {
                                    var1 = (long)var3;
                                    long var7 = (long)var4;

                                    try {
                                       this.pos = var3;
                                    } catch (Throwable var157) {
                                       var10000 = var157;
                                       var10001 = false;
                                       break label1344;
                                    }

                                    return var5 + var1 - var7;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     label1327:
                     try {
                        throw streamClosed();
                     } catch (Throwable var163) {
                        var10000 = var163;
                        var10001 = false;
                        break label1327;
                     }
                  }
               }
            } else {
               label1333:
               try {
                  throw streamClosed();
               } catch (Throwable var165) {
                  var10000 = var165;
                  var10001 = false;
                  break label1333;
               }
            }
         }

         Throwable var167 = var10000;
         throw var167;
      }
   }

   static class InvalidMarkException extends IOException {
      private static final long serialVersionUID = -4338378848813561757L;

      InvalidMarkException(String var1) {
         super(var1);
      }
   }
}
