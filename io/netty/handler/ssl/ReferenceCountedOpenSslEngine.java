package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.SSL;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.Lock;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSessionBindingEvent;
import javax.net.ssl.SSLSessionBindingListener;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLEngineResult.HandshakeStatus;
import javax.net.ssl.SSLEngineResult.Status;
import javax.security.cert.X509Certificate;

public class ReferenceCountedOpenSslEngine extends SSLEngine implements ReferenceCounted, ApplicationProtocolAccessor {
   static final boolean $assertionsDisabled = false;
   private static final SSLException BEGIN_HANDSHAKE_ENGINE_CLOSED;
   private static final SSLEngineResult CLOSED_NOT_HANDSHAKING;
   private static final int DEFAULT_HOSTNAME_VALIDATION_FLAGS = 0;
   private static final AtomicIntegerFieldUpdater<ReferenceCountedOpenSslEngine> DESTROYED_UPDATER;
   private static final SSLException HANDSHAKE_ENGINE_CLOSED;
   private static final String INVALID_CIPHER = "SSL_NULL_WITH_NULL_NULL";
   static final int MAX_PLAINTEXT_LENGTH;
   private static final int MAX_RECORD_SIZE;
   private static final SSLEngineResult NEED_UNWRAP_CLOSED;
   private static final SSLEngineResult NEED_UNWRAP_OK;
   private static final SSLEngineResult NEED_WRAP_CLOSED;
   private static final SSLEngineResult NEED_WRAP_OK;
   private static final int[] OPENSSL_OP_NO_PROTOCOLS;
   private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV2 = 0;
   private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV3 = 1;
   private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1 = 2;
   private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_1 = 3;
   private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_2 = 4;
   private static final SSLException RENEGOTIATION_UNSUPPORTED;
   private static final ResourceLeakDetector<ReferenceCountedOpenSslEngine> leakDetector;
   private static final InternalLogger logger;
   private Object algorithmConstraints;
   private final ByteBufAllocator alloc;
   private final OpenSslApplicationProtocolNegotiator apn;
   private volatile String applicationProtocol;
   private boolean certificateSet;
   private volatile ClientAuth clientAuth;
   private final boolean clientMode;
   private volatile int destroyed;
   private final boolean enableOcsp;
   private String endPointIdentificationAlgorithm;
   private final OpenSslEngineMap engineMap;
   SSLHandshakeException handshakeException;
   private HandshakeState handshakeState;
   private boolean isInboundDone;
   final boolean jdkCompatibilityMode;
   private final OpenSslKeyMaterialManager keyMaterialManager;
   private volatile long lastAccessed;
   private final ResourceLeakTracker<ReferenceCountedOpenSslEngine> leak;
   private final Certificate[] localCerts;
   private volatile Collection<?> matchers;
   private int maxWrapBufferSize;
   private int maxWrapOverhead;
   private long networkBIO;
   private boolean outboundClosed;
   private boolean receivedShutdown;
   private final AbstractReferenceCounted refCnt;
   private final OpenSslSession session;
   private final ByteBuffer[] singleDstBuffer;
   private final ByteBuffer[] singleSrcBuffer;
   private List<String> sniHostNames;
   private long ssl;

   static {
      Class var0 = ReferenceCountedOpenSslEngine.class;
      logger = InternalLoggerFactory.getInstance(var0);
      BEGIN_HANDSHAKE_ENGINE_CLOSED = (SSLException)ThrowableUtil.unknownStackTrace(new SSLException("engine closed"), var0, "beginHandshake()");
      HANDSHAKE_ENGINE_CLOSED = (SSLException)ThrowableUtil.unknownStackTrace(new SSLException("engine closed"), var0, "handshake()");
      RENEGOTIATION_UNSUPPORTED = (SSLException)ThrowableUtil.unknownStackTrace(new SSLException("renegotiation unsupported"), var0, "beginHandshake()");
      leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(var0);
      OPENSSL_OP_NO_PROTOCOLS = new int[]{SSL.SSL_OP_NO_SSLv2, SSL.SSL_OP_NO_SSLv3, SSL.SSL_OP_NO_TLSv1, SSL.SSL_OP_NO_TLSv1_1, SSL.SSL_OP_NO_TLSv1_2};
      MAX_PLAINTEXT_LENGTH = SSL.SSL_MAX_PLAINTEXT_LENGTH;
      MAX_RECORD_SIZE = SSL.SSL_MAX_RECORD_LENGTH;
      DESTROYED_UPDATER = AtomicIntegerFieldUpdater.newUpdater(var0, "destroyed");
      NEED_UNWRAP_OK = new SSLEngineResult(Status.OK, HandshakeStatus.NEED_UNWRAP, 0, 0);
      NEED_UNWRAP_CLOSED = new SSLEngineResult(Status.CLOSED, HandshakeStatus.NEED_UNWRAP, 0, 0);
      NEED_WRAP_OK = new SSLEngineResult(Status.OK, HandshakeStatus.NEED_WRAP, 0, 0);
      NEED_WRAP_CLOSED = new SSLEngineResult(Status.CLOSED, HandshakeStatus.NEED_WRAP, 0, 0);
      CLOSED_NOT_HANDSHAKING = new SSLEngineResult(Status.CLOSED, HandshakeStatus.NOT_HANDSHAKING, 0, 0);
   }

   ReferenceCountedOpenSslEngine(ReferenceCountedOpenSslContext var1, ByteBufAllocator var2, String var3, int var4, boolean var5, boolean var6) {
      super(var3, var4);
      this.handshakeState = ReferenceCountedOpenSslEngine.HandshakeState.NOT_STARTED;
      this.refCnt = new AbstractReferenceCounted(this) {
         static final boolean $assertionsDisabled = false;
         final ReferenceCountedOpenSslEngine this$0;

         {
            this.this$0 = var1;
         }

         protected void deallocate() {
            this.this$0.shutdown();
            if (this.this$0.leak != null) {
               this.this$0.leak.close(this.this$0);
            }

         }

         public ReferenceCounted touch(Object var1) {
            if (this.this$0.leak != null) {
               this.this$0.leak.record(var1);
            }

            return this.this$0;
         }
      };
      this.clientAuth = ClientAuth.NONE;
      this.lastAccessed = -1L;
      boolean var7 = true;
      this.singleSrcBuffer = new ByteBuffer[1];
      this.singleDstBuffer = new ByteBuffer[1];
      OpenSsl.ensureAvailability();
      this.alloc = (ByteBufAllocator)ObjectUtil.checkNotNull(var2, "alloc");
      this.apn = (OpenSslApplicationProtocolNegotiator)var1.applicationProtocolNegotiator();
      this.session = new OpenSslSession(this, var1.sessionContext());
      boolean var8 = var1.isClient();
      this.clientMode = var8;
      this.engineMap = var1.engineMap;
      this.localCerts = var1.keyCertChain;
      this.keyMaterialManager = var1.keyMaterialManager();
      boolean var9 = var1.enableOcsp;
      this.enableOcsp = var9;
      this.jdkCompatibilityMode = var5;
      Lock var223 = var1.ctxLock.readLock();
      var223.lock();

      long var10;
      Throwable var10000;
      boolean var10001;
      Throwable var222;
      label1794: {
         label1802: {
            label1791: {
               try {
                  var10 = var1.ctx;
                  if (!var1.isClient()) {
                     break label1791;
                  }
               } catch (Throwable var221) {
                  var10000 = var221;
                  var10001 = false;
                  break label1802;
               }

               var7 = false;
            }

            label1785:
            try {
               var10 = SSL.newSSL(var10, var7);
               break label1794;
            } catch (Throwable var220) {
               var10000 = var220;
               var10001 = false;
               break label1785;
            }
         }

         var222 = var10000;
         var223.unlock();
         throw var222;
      }

      var223.unlock();
      synchronized(this){}

      label1798: {
         label1799: {
            try {
               this.ssl = var10;
            } catch (Throwable var219) {
               var10000 = var219;
               var10001 = false;
               break label1799;
            }

            label1800: {
               label1801: {
                  try {
                     this.networkBIO = SSL.bioNewByteBuffer(var10, var1.getBioNonApplicationBufferSize());
                  } catch (Throwable var218) {
                     var10000 = var218;
                     var10001 = false;
                     break label1801;
                  }

                  ClientAuth var225;
                  if (var8) {
                     try {
                        var225 = ClientAuth.NONE;
                     } catch (Throwable var217) {
                        var10000 = var217;
                        var10001 = false;
                        break label1801;
                     }
                  } else {
                     try {
                        var225 = var1.clientAuth;
                     } catch (Throwable var216) {
                        var10000 = var216;
                        var10001 = false;
                        break label1801;
                     }
                  }

                  try {
                     this.setClientAuth(var225);
                     if (var1.protocols != null) {
                        this.setEnabledProtocols(var1.protocols);
                     }
                  } catch (Throwable var215) {
                     var10000 = var215;
                     var10001 = false;
                     break label1801;
                  }

                  if (var8 && var3 != null) {
                     try {
                        SSL.setTlsExtHostName(this.ssl, var3);
                     } catch (Throwable var214) {
                        var10000 = var214;
                        var10001 = false;
                        break label1801;
                     }
                  }

                  if (var9) {
                     try {
                        SSL.enableOcsp(this.ssl);
                     } catch (Throwable var213) {
                        var10000 = var213;
                        var10001 = false;
                        break label1801;
                     }
                  }

                  if (!var5) {
                     try {
                        var10 = this.ssl;
                        SSL.setMode(var10, SSL.getMode(var10) | SSL.SSL_MODE_ENABLE_PARTIAL_WRITE);
                     } catch (Throwable var212) {
                        var10000 = var212;
                        var10001 = false;
                        break label1801;
                     }
                  }

                  label1749:
                  try {
                     this.calculateMaxWrapOverhead();
                     break label1800;
                  } catch (Throwable var211) {
                     var10000 = var211;
                     var10001 = false;
                     break label1749;
                  }
               }

               var222 = var10000;

               try {
                  SSL.freeSSL(this.ssl);
                  PlatformDependent.throwException(var222);
               } catch (Throwable var210) {
                  var10000 = var210;
                  var10001 = false;
                  break label1799;
               }
            }

            label1743:
            try {
               break label1798;
            } catch (Throwable var209) {
               var10000 = var209;
               var10001 = false;
               break label1743;
            }
         }

         while(true) {
            var222 = var10000;

            try {
               throw var222;
            } catch (Throwable var208) {
               var10000 = var208;
               var10001 = false;
               continue;
            }
         }
      }

      ResourceLeakTracker var224;
      if (var6) {
         var224 = leakDetector.track(this);
      } else {
         var224 = null;
      }

      this.leak = var224;
   }

   private static long bufferAddress(ByteBuffer var0) {
      return PlatformDependent.hasUnsafe() ? PlatformDependent.directBufferAddress(var0) : Buffer.address(var0);
   }

   private void calculateMaxWrapOverhead() {
      this.maxWrapOverhead = SSL.getMaxWrapOverhead(this.ssl);
      int var1;
      if (this.jdkCompatibilityMode) {
         var1 = this.maxEncryptedPacketLength0();
      } else {
         var1 = this.maxEncryptedPacketLength0() << 4;
      }

      this.maxWrapBufferSize = var1;
   }

   private void checkEngineClosed(SSLException var1) throws SSLException {
      if (this.isDestroyed()) {
         throw var1;
      }
   }

   private void closeAll() throws SSLException {
      this.receivedShutdown = true;
      this.closeOutbound();
      this.closeInbound();
   }

   private boolean doSSLShutdown() {
      if (SSL.isInInit(this.ssl) != 0) {
         return false;
      } else {
         int var1 = SSL.shutdownSSL(this.ssl);
         if (var1 < 0) {
            var1 = SSL.getError(this.ssl, var1);
            if (var1 == SSL.SSL_ERROR_SYSCALL || var1 == SSL.SSL_ERROR_SSL) {
               InternalLogger var2 = logger;
               if (var2.isDebugEnabled()) {
                  var2.debug("SSL_shutdown failed: OpenSSL error: {}", (Object)SSL.getLastError());
               }

               this.shutdown();
               return false;
            }

            SSL.clearError();
         }

         return true;
      }
   }

   private SSLEngineResult.HandshakeStatus getHandshakeStatus(int var1) {
      SSLEngineResult.HandshakeStatus var2;
      if (this.needPendingStatus()) {
         var2 = pendingStatus(var1);
      } else {
         var2 = HandshakeStatus.NOT_HANDSHAKING;
      }

      return var2;
   }

   private SSLEngineResult.HandshakeStatus handshake() throws SSLException {
      if (this.handshakeState == ReferenceCountedOpenSslEngine.HandshakeState.FINISHED) {
         return HandshakeStatus.FINISHED;
      } else {
         this.checkEngineClosed(HANDSHAKE_ENGINE_CLOSED);
         SSLHandshakeException var2 = this.handshakeException;
         if (var2 != null) {
            if (SSL.bioLengthNonApplication(this.networkBIO) > 0) {
               return HandshakeStatus.NEED_WRAP;
            } else {
               this.handshakeException = null;
               this.shutdown();
               throw var2;
            }
         } else {
            this.engineMap.add(this);
            if (this.lastAccessed == -1L) {
               this.lastAccessed = System.currentTimeMillis();
            }

            if (!this.certificateSet) {
               OpenSslKeyMaterialManager var3 = this.keyMaterialManager;
               if (var3 != null) {
                  this.certificateSet = true;
                  var3.setKeyMaterial(this);
               }
            }

            int var1 = SSL.doHandshake(this.ssl);
            if (var1 <= 0) {
               var2 = this.handshakeException;
               if (var2 == null) {
                  var1 = SSL.getError(this.ssl, var1);
                  if (var1 != SSL.SSL_ERROR_WANT_READ && var1 != SSL.SSL_ERROR_WANT_WRITE) {
                     throw this.shutdownWithError("SSL_do_handshake");
                  } else {
                     return pendingStatus(SSL.bioLengthNonApplication(this.networkBIO));
                  }
               } else {
                  this.handshakeException = null;
                  this.shutdown();
                  throw var2;
               }
            } else {
               this.session.handshakeFinished();
               this.engineMap.remove(this.ssl);
               return HandshakeStatus.FINISHED;
            }
         }
      }
   }

   private boolean isBytesAvailableEnoughForWrap(int var1, int var2, int var3) {
      boolean var4;
      if ((long)var1 - (long)this.maxWrapOverhead * (long)var3 >= (long)var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private boolean isDestroyed() {
      boolean var1;
      if (this.destroyed != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isEmpty(byte[] var0) {
      boolean var1;
      if (var0 != null && var0.length != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isEmpty(Object[] var0) {
      boolean var1;
      if (var0 != null && var0.length != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isProtocolEnabled(int var0, int var1, String var2) {
      boolean var3;
      if ((var0 & var1) == 0 && OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private SSLEngineResult.HandshakeStatus mayFinishHandshake(SSLEngineResult.HandshakeStatus var1) throws SSLException {
      SSLEngineResult.HandshakeStatus var2 = var1;
      if (var1 == HandshakeStatus.NOT_HANDSHAKING) {
         var2 = var1;
         if (this.handshakeState != ReferenceCountedOpenSslEngine.HandshakeState.FINISHED) {
            var2 = this.handshake();
         }
      }

      return var2;
   }

   private boolean needPendingStatus() {
      boolean var1;
      if (this.handshakeState == ReferenceCountedOpenSslEngine.HandshakeState.NOT_STARTED || this.isDestroyed() || this.handshakeState == ReferenceCountedOpenSslEngine.HandshakeState.FINISHED && !this.isInboundDone() && !this.isOutboundDone()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private SSLEngineResult newResult(SSLEngineResult.HandshakeStatus var1, int var2, int var3) {
      return this.newResult(Status.OK, var1, var2, var3);
   }

   private SSLEngineResult newResult(SSLEngineResult.Status var1, SSLEngineResult.HandshakeStatus var2, int var3, int var4) {
      if (this.isOutboundDone()) {
         if (this.isInboundDone()) {
            var2 = HandshakeStatus.NOT_HANDSHAKING;
            this.shutdown();
         }

         return new SSLEngineResult(Status.CLOSED, var2, var3, var4);
      } else {
         return new SSLEngineResult(var1, var2, var3, var4);
      }
   }

   private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult.HandshakeStatus var1, int var2, int var3) throws SSLException {
      if (var1 != HandshakeStatus.FINISHED) {
         var1 = this.getHandshakeStatus();
      } else {
         var1 = HandshakeStatus.FINISHED;
      }

      return this.newResult(this.mayFinishHandshake(var1), var2, var3);
   }

   private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult.Status var1, SSLEngineResult.HandshakeStatus var2, int var3, int var4) throws SSLException {
      if (var2 != HandshakeStatus.FINISHED) {
         var2 = this.getHandshakeStatus();
      } else {
         var2 = HandshakeStatus.FINISHED;
      }

      return this.newResult(var1, this.mayFinishHandshake(var2), var3, var4);
   }

   private static SSLEngineResult.HandshakeStatus pendingStatus(int var0) {
      SSLEngineResult.HandshakeStatus var1;
      if (var0 > 0) {
         var1 = HandshakeStatus.NEED_WRAP;
      } else {
         var1 = HandshakeStatus.NEED_UNWRAP;
      }

      return var1;
   }

   private int readPlaintextData(ByteBuffer var1) {
      int var4 = var1.position();
      int var2;
      int var3;
      if (var1.isDirect()) {
         var3 = SSL.readFromSSL(this.ssl, bufferAddress(var1) + (long)var4, var1.limit() - var4);
         var2 = var3;
         if (var3 > 0) {
            var1.position(var4 + var3);
            var2 = var3;
         }
      } else {
         var3 = var1.limit();
         var2 = Math.min(this.maxEncryptedPacketLength0(), var3 - var4);
         ByteBuf var5 = this.alloc.directBuffer(var2);

         label98: {
            Throwable var10000;
            label105: {
               boolean var10001;
               try {
                  var2 = SSL.readFromSSL(this.ssl, OpenSsl.memoryAddress(var5), var2);
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label105;
               }

               if (var2 <= 0) {
                  break label98;
               }

               label93:
               try {
                  var1.limit(var4 + var2);
                  var5.getBytes(var5.readerIndex(), var1);
                  var1.limit(var3);
                  break label98;
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label93;
               }
            }

            Throwable var12 = var10000;
            var5.release();
            throw var12;
         }

         var5.release();
      }

      return var2;
   }

   private void rejectRemoteInitiatedRenegotiation() throws SSLHandshakeException {
      if (!this.isDestroyed() && SSL.getHandshakeCount(this.ssl) > 1) {
         this.shutdown();
         throw new SSLHandshakeException("remote-initiated renegotiation not allowed");
      }
   }

   private void resetSingleDstBuffer() {
      this.singleDstBuffer[0] = null;
   }

   private void resetSingleSrcBuffer() {
      this.singleSrcBuffer[0] = null;
   }

   private void setClientAuth(ClientAuth var1) {
      if (!this.clientMode) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label613: {
            try {
               if (this.clientAuth == var1) {
                  return;
               }
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label613;
            }

            int var2;
            try {
               var2 = null.$SwitchMap$io$netty$handler$ssl$ClientAuth[var1.ordinal()];
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label613;
            }

            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     try {
                        Error var3 = new Error(var1.toString());
                        throw var3;
                     } catch (Throwable var69) {
                        var10000 = var69;
                        var10001 = false;
                        break label613;
                     }
                  }

                  try {
                     SSL.setVerify(this.ssl, 1, 10);
                  } catch (Throwable var73) {
                     var10000 = var73;
                     var10001 = false;
                     break label613;
                  }
               } else {
                  try {
                     SSL.setVerify(this.ssl, 2, 10);
                  } catch (Throwable var72) {
                     var10000 = var72;
                     var10001 = false;
                     break label613;
                  }
               }
            } else {
               try {
                  SSL.setVerify(this.ssl, 0, 10);
               } catch (Throwable var71) {
                  var10000 = var71;
                  var10001 = false;
                  break label613;
               }
            }

            label587:
            try {
               this.clientAuth = var1;
               return;
            } catch (Throwable var70) {
               var10000 = var70;
               var10001 = false;
               break label587;
            }
         }

         while(true) {
            Throwable var76 = var10000;

            try {
               throw var76;
            } catch (Throwable var68) {
               var10000 = var68;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private SSLException shutdownWithError(String var1) {
      return this.shutdownWithError(var1, SSL.getLastError());
   }

   private SSLException shutdownWithError(String var1, String var2) {
      InternalLogger var3 = logger;
      if (var3.isDebugEnabled()) {
         var3.debug("{} failed: OpenSSL error: {}", var1, var2);
      }

      this.shutdown();
      return (SSLException)(this.handshakeState == ReferenceCountedOpenSslEngine.HandshakeState.FINISHED ? new SSLException(var2) : new SSLHandshakeException(var2));
   }

   private ByteBuffer[] singleDstBuffer(ByteBuffer var1) {
      ByteBuffer[] var2 = this.singleDstBuffer;
      var2[0] = var1;
      return var2;
   }

   private ByteBuffer[] singleSrcBuffer(ByteBuffer var1) {
      ByteBuffer[] var2 = this.singleSrcBuffer;
      var2[0] = var1;
      return var2;
   }

   private int sslPending0() {
      int var1;
      if (this.handshakeState != ReferenceCountedOpenSslEngine.HandshakeState.FINISHED) {
         var1 = 0;
      } else {
         var1 = SSL.sslPending(this.ssl);
      }

      return var1;
   }

   private SSLEngineResult sslReadErrorResult(int var1, int var2, int var3) throws SSLException {
      String var4 = SSL.getErrorString((long)var1);
      if (SSL.bioLengthNonApplication(this.networkBIO) > 0) {
         if (this.handshakeException == null && this.handshakeState != ReferenceCountedOpenSslEngine.HandshakeState.FINISHED) {
            this.handshakeException = new SSLHandshakeException(var4);
         }

         return new SSLEngineResult(Status.OK, HandshakeStatus.NEED_WRAP, var2, var3);
      } else {
         throw this.shutdownWithError("SSL_read", var4);
      }
   }

   private String toJavaCipherSuite(String var1) {
      return var1 == null ? null : CipherSuiteConverter.toJava(var1, toJavaCipherSuitePrefix(SSL.getVersion(this.ssl)));
   }

   private static String toJavaCipherSuitePrefix(String var0) {
      byte var2 = 0;
      char var1 = (char)var2;
      if (var0 != null) {
         if (var0.isEmpty()) {
            var1 = (char)var2;
         } else {
            var1 = var0.charAt(0);
         }
      }

      if (var1 != 'S') {
         return var1 != 'T' ? "UNKNOWN" : "TLS";
      } else {
         return "SSL";
      }
   }

   private ByteBuf writeEncryptedData(ByteBuffer var1, int var2) {
      int var3 = var1.position();
      if (var1.isDirect()) {
         SSL.bioSetByteBuffer(this.networkBIO, bufferAddress(var1) + (long)var3, var2, false);
         return null;
      } else {
         ByteBuf var5 = this.alloc.directBuffer(var2);

         try {
            int var4 = var1.limit();
            var1.limit(var3 + var2);
            var5.writeBytes(var1);
            var1.position(var3);
            var1.limit(var4);
            SSL.bioSetByteBuffer(this.networkBIO, OpenSsl.memoryAddress(var5), var2, false);
            return var5;
         } catch (Throwable var7) {
            var5.release();
            PlatformDependent.throwException(var7);
            return null;
         }
      }
   }

   private int writePlaintextData(ByteBuffer var1, int var2) {
      int var4 = var1.position();
      int var3 = var1.limit();
      if (var1.isDirect()) {
         var3 = SSL.writeToSSL(this.ssl, bufferAddress(var1) + (long)var4, var2);
         var2 = var3;
         if (var3 > 0) {
            var1.position(var4 + var3);
            var2 = var3;
         }
      } else {
         ByteBuf var5 = this.alloc.directBuffer(var2);

         label143: {
            Throwable var10000;
            label142: {
               boolean var10001;
               try {
                  var1.limit(var4 + var2);
                  var5.setBytes(0, (ByteBuffer)var1);
                  var1.limit(var3);
                  var2 = SSL.writeToSSL(this.ssl, OpenSsl.memoryAddress(var5), var2);
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label142;
               }

               if (var2 > 0) {
                  label136:
                  try {
                     var1.position(var4 + var2);
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label136;
                  }
               } else {
                  label138:
                  try {
                     var1.position(var4);
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label138;
                  }
               }
               break label143;
            }

            Throwable var18 = var10000;
            var5.release();
            throw var18;
         }

         var5.release();
      }

      return var2;
   }

   public final void beginHandshake() throws SSLException {
      synchronized(this){}

      Throwable var10000;
      label248: {
         int var1;
         boolean var10001;
         try {
            var1 = null.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()];
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label248;
         }

         if (var1 != 1) {
            if (var1 == 2) {
               try {
                  throw RENEGOTIATION_UNSUPPORTED;
               } catch (Throwable var29) {
                  var10000 = var29;
                  var10001 = false;
                  break label248;
               }
            }

            if (var1 != 3) {
               if (var1 != 4) {
                  try {
                     Error var2 = new Error();
                     throw var2;
                  } catch (Throwable var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label248;
                  }
               }
            } else {
               try {
                  this.checkEngineClosed(BEGIN_HANDSHAKE_ENGINE_CLOSED);
                  this.handshakeState = ReferenceCountedOpenSslEngine.HandshakeState.STARTED_EXPLICITLY;
                  this.calculateMaxWrapOverhead();
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label248;
               }
            }
         } else {
            try {
               this.handshakeState = ReferenceCountedOpenSslEngine.HandshakeState.STARTED_EXPLICITLY;
               this.handshake();
               this.calculateMaxWrapOverhead();
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label248;
            }
         }

         return;
      }

      Throwable var33 = var10000;
      throw var33;
   }

   final int calculateMaxLengthForWrap(int var1, int var2) {
      return (int)Math.min((long)this.maxWrapBufferSize, (long)var1 + (long)this.maxWrapOverhead * (long)var2);
   }

   final boolean checkSniHostnameMatch(String var1) {
      return Java8SslUtils.checkSniHostnameMatch(this.matchers, var1);
   }

   public final void closeInbound() throws SSLException {
      synchronized(this){}

      Throwable var10000;
      label214: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.isInboundDone;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label214;
         }

         if (var1) {
            return;
         }

         try {
            this.isInboundDone = true;
            if (this.isOutboundDone()) {
               this.shutdown();
            }
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label214;
         }

         label205: {
            try {
               if (this.handshakeState != ReferenceCountedOpenSslEngine.HandshakeState.NOT_STARTED && !this.receivedShutdown) {
                  break label205;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label214;
            }

            return;
         }

         label194:
         try {
            SSLException var23 = new SSLException("Inbound closed before receiving peer's close_notify: possible truncation attack?");
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label194;
         }
      }

      Throwable var2 = var10000;
      throw var2;
   }

   public final void closeOutbound() {
      synchronized(this){}

      Throwable var10000;
      label157: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.outboundClosed;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label157;
         }

         if (var1) {
            return;
         }

         try {
            this.outboundClosed = true;
            if (this.handshakeState != ReferenceCountedOpenSslEngine.HandshakeState.NOT_STARTED && !this.isDestroyed()) {
               if ((SSL.getShutdown(this.ssl) & SSL.SSL_SENT_SHUTDOWN) != SSL.SSL_SENT_SHUTDOWN) {
                  this.doSSLShutdown();
               }

               return;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label157;
         }

         label145:
         try {
            this.shutdown();
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label145;
         }
      }

      Throwable var2 = var10000;
      throw var2;
   }

   public final Runnable getDelegatedTask() {
      return null;
   }

   public final boolean getEnableSessionCreation() {
      return false;
   }

   public final String[] getEnabledCipherSuites() {
      synchronized(this){}

      Throwable var2;
      Throwable var10000;
      boolean var10001;
      label513: {
         String[] var3;
         label508: {
            try {
               if (!this.isDestroyed()) {
                  var3 = SSL.getCiphers(this.ssl);
                  break label508;
               }
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label513;
            }

            try {
               String[] var46 = EmptyArrays.EMPTY_STRINGS;
               return var46;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label513;
            }
         }

         if (var3 == null) {
            return EmptyArrays.EMPTY_STRINGS;
         }

         synchronized(this){}
         int var1 = 0;

         label496: {
            while(true) {
               String var47;
               try {
                  if (var1 >= var3.length) {
                     break;
                  }

                  var47 = this.toJavaCipherSuite(var3[var1]);
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label496;
               }

               if (var47 != null) {
                  var3[var1] = var47;
               }

               ++var1;
            }

            label488:
            try {
               return var3;
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label488;
            }
         }

         while(true) {
            var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               continue;
            }
         }
      }

      while(true) {
         var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            continue;
         }
      }
   }

   public final String[] getEnabledProtocols() {
      ArrayList var2 = new ArrayList(6);
      var2.add("SSLv2Hello");
      synchronized(this){}

      int var1;
      label220: {
         Throwable var10000;
         boolean var10001;
         label215: {
            try {
               if (!this.isDestroyed()) {
                  var1 = SSL.getOptions(this.ssl);
                  break label220;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label215;
            }

            label208:
            try {
               String[] var16 = (String[])var2.toArray(new String[1]);
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label208;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      if (isProtocolEnabled(var1, SSL.SSL_OP_NO_TLSv1, "TLSv1")) {
         var2.add("TLSv1");
      }

      if (isProtocolEnabled(var1, SSL.SSL_OP_NO_TLSv1_1, "TLSv1.1")) {
         var2.add("TLSv1.1");
      }

      if (isProtocolEnabled(var1, SSL.SSL_OP_NO_TLSv1_2, "TLSv1.2")) {
         var2.add("TLSv1.2");
      }

      if (isProtocolEnabled(var1, SSL.SSL_OP_NO_SSLv2, "SSLv2")) {
         var2.add("SSLv2");
      }

      if (isProtocolEnabled(var1, SSL.SSL_OP_NO_SSLv3, "SSLv3")) {
         var2.add("SSLv3");
      }

      return (String[])var2.toArray(new String[var2.size()]);
   }

   public final SSLSession getHandshakeSession() {
      synchronized(this){}

      Throwable var10000;
      label93: {
         int var1;
         boolean var10001;
         try {
            var1 = null.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()];
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label93;
         }

         if (var1 == 1 || var1 == 2) {
            return null;
         }

         OpenSslSession var9;
         try {
            var9 = this.session;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label93;
         }

         return var9;
      }

      Throwable var2 = var10000;
      throw var2;
   }

   public final SSLEngineResult.HandshakeStatus getHandshakeStatus() {
      synchronized(this){}

      SSLEngineResult.HandshakeStatus var1;
      try {
         if (this.needPendingStatus()) {
            var1 = pendingStatus(SSL.bioLengthNonApplication(this.networkBIO));
         } else {
            var1 = HandshakeStatus.NOT_HANDSHAKING;
         }
      } finally {
         ;
      }

      return var1;
   }

   public final boolean getNeedClientAuth() {
      boolean var1;
      if (this.clientAuth == ClientAuth.REQUIRE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String getNegotiatedApplicationProtocol() {
      return this.applicationProtocol;
   }

   public byte[] getOcspResponse() {
      // $FF: Couldn't be decompiled
   }

   public final SSLParameters getSSLParameters() {
      synchronized(this){}

      Throwable var10000;
      label520: {
         int var1;
         SSLParameters var4;
         boolean var10001;
         try {
            var4 = super.getSSLParameters();
            var1 = PlatformDependent.javaVersion();
         } catch (Throwable var60) {
            var10000 = var60;
            var10001 = false;
            break label520;
         }

         if (var1 < 7) {
            return var4;
         }

         try {
            var4.setEndpointIdentificationAlgorithm(this.endPointIdentificationAlgorithm);
            Java7SslParametersUtils.setAlgorithmConstraints(var4, this.algorithmConstraints);
         } catch (Throwable var59) {
            var10000 = var59;
            var10001 = false;
            break label520;
         }

         if (var1 < 8) {
            return var4;
         }

         List var3;
         try {
            var3 = this.sniHostNames;
         } catch (Throwable var58) {
            var10000 = var58;
            var10001 = false;
            break label520;
         }

         if (var3 != null) {
            try {
               Java8SslUtils.setSniHostNames(var4, var3);
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label520;
            }
         }

         label499: {
            boolean var2;
            label498: {
               label497: {
                  try {
                     if (this.isDestroyed()) {
                        break label499;
                     }

                     if ((SSL.getOptions(this.ssl) & SSL.SSL_OP_CIPHER_SERVER_PREFERENCE) != 0) {
                        break label497;
                     }
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break label520;
                  }

                  var2 = false;
                  break label498;
               }

               var2 = true;
            }

            try {
               Java8SslUtils.setUseCipherSuitesOrder(var4, var2);
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label520;
            }
         }

         label487:
         try {
            Java8SslUtils.setSNIMatchers(var4, this.matchers);
            return var4;
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            break label487;
         }
      }

      Throwable var61 = var10000;
      throw var61;
   }

   public final SSLSession getSession() {
      return this.session;
   }

   public final String[] getSupportedCipherSuites() {
      return (String[])OpenSsl.AVAILABLE_CIPHER_SUITES.toArray(new String[OpenSsl.AVAILABLE_CIPHER_SUITES.size()]);
   }

   public final String[] getSupportedProtocols() {
      return (String[])OpenSsl.SUPPORTED_PROTOCOLS_SET.toArray(new String[OpenSsl.SUPPORTED_PROTOCOLS_SET.size()]);
   }

   public final boolean getUseClientMode() {
      return this.clientMode;
   }

   public final boolean getWantClientAuth() {
      boolean var1;
      if (this.clientAuth == ClientAuth.OPTIONAL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isInboundDone() {
      synchronized(this){}

      boolean var1;
      try {
         var1 = this.isInboundDone;
      } finally {
         ;
      }

      return var1;
   }

   public final boolean isOutboundDone() {
      synchronized(this){}

      boolean var2;
      label116: {
         label105: {
            Throwable var10000;
            label111: {
               boolean var10001;
               long var3;
               try {
                  if (!this.outboundClosed) {
                     break label105;
                  }

                  var3 = this.networkBIO;
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label111;
               }

               if (var3 == 0L) {
                  break label116;
               }

               int var1;
               try {
                  var1 = SSL.bioLengthNonApplication(var3);
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label111;
               }

               if (var1 == 0) {
                  break label116;
               }
               break label105;
            }

            Throwable var5 = var10000;
            throw var5;
         }

         var2 = false;
         return var2;
      }

      var2 = true;
      return var2;
   }

   final int maxEncryptedPacketLength() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.maxEncryptedPacketLength0();
      } finally {
         ;
      }

      return var1;
   }

   final int maxEncryptedPacketLength0() {
      return this.maxWrapOverhead + MAX_PLAINTEXT_LENGTH;
   }

   final int maxWrapOverhead() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.maxWrapOverhead;
      } finally {
         ;
      }

      return var1;
   }

   public final int refCnt() {
      return this.refCnt.refCnt();
   }

   public final boolean release() {
      return this.refCnt.release();
   }

   public final boolean release(int var1) {
      return this.refCnt.release(var1);
   }

   public final ReferenceCounted retain() {
      this.refCnt.retain();
      return this;
   }

   public final ReferenceCounted retain(int var1) {
      this.refCnt.retain(var1);
      return this;
   }

   public final void setEnableSessionCreation(boolean var1) {
      if (var1) {
         throw new UnsupportedOperationException();
      }
   }

   public final void setEnabledCipherSuites(String[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void setEnabledProtocols(String[] var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      } else {
         int var2 = OPENSSL_OP_NO_PROTOCOLS.length;
         int var9 = var1.length;
         byte var8 = 0;
         int var7 = 0;

         int var3;
         int var4;
         byte var6;
         for(var6 = 0; var7 < var9; var6 = (byte)var4) {
            String var10 = var1[var7];
            if (!OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(var10)) {
               StringBuilder var54 = new StringBuilder();
               var54.append("Protocol ");
               var54.append(var10);
               var54.append(" is not supported.");
               throw new IllegalArgumentException(var54.toString());
            }

            int var5;
            if (var10.equals("SSLv2")) {
               var5 = var2;
               if (var2 > 0) {
                  var5 = 0;
               }

               var3 = var5;
               var4 = var6;
               if (var6 < 0) {
                  var4 = 0;
                  var3 = var5;
               }
            } else if (var10.equals("SSLv3")) {
               var5 = var2;
               if (var2 > 1) {
                  var5 = 1;
               }

               var3 = var5;
               var4 = var6;
               if (var6 < 1) {
                  var4 = 1;
                  var3 = var5;
               }
            } else if (var10.equals("TLSv1")) {
               var5 = var2;
               if (var2 > 2) {
                  var5 = 2;
               }

               var3 = var5;
               var4 = var6;
               if (var6 < 2) {
                  var4 = 2;
                  var3 = var5;
               }
            } else if (var10.equals("TLSv1.1")) {
               var5 = var2;
               if (var2 > 3) {
                  var5 = 3;
               }

               var3 = var5;
               var4 = var6;
               if (var6 < 3) {
                  var4 = 3;
                  var3 = var5;
               }
            } else {
               var3 = var2;
               var4 = var6;
               if (var10.equals("TLSv1.2")) {
                  var5 = var2;
                  if (var2 > 4) {
                     var5 = 4;
                  }

                  var3 = var5;
                  var4 = var6;
                  if (var6 < 4) {
                     var4 = 4;
                     var3 = var5;
                  }
               }
            }

            ++var7;
            var2 = var3;
         }

         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label903: {
            label891: {
               try {
                  if (!this.isDestroyed()) {
                     SSL.clearOptions(this.ssl, SSL.SSL_OP_NO_SSLv2 | SSL.SSL_OP_NO_SSLv3 | SSL.SSL_OP_NO_TLSv1 | SSL.SSL_OP_NO_TLSv1_1 | SSL.SSL_OP_NO_TLSv1_2);
                     break label891;
                  }
               } catch (Throwable var53) {
                  var10000 = var53;
                  var10001 = false;
                  break label903;
               }

               try {
                  StringBuilder var57 = new StringBuilder();
                  var57.append("failed to enable protocols: ");
                  var57.append(Arrays.asList(var1));
                  IllegalStateException var11 = new IllegalStateException(var57.toString());
                  throw var11;
               } catch (Throwable var52) {
                  var10000 = var52;
                  var10001 = false;
                  break label903;
               }
            }

            var3 = 0;

            for(var4 = var8; var4 < var2; ++var4) {
               try {
                  var3 |= OPENSSL_OP_NO_PROTOCOLS[var4];
               } catch (Throwable var51) {
                  var10000 = var51;
                  var10001 = false;
                  break label903;
               }
            }

            var2 = var6 + 1;

            while(true) {
               int[] var55;
               try {
                  var55 = OPENSSL_OP_NO_PROTOCOLS;
                  if (var2 >= var55.length) {
                     break;
                  }
               } catch (Throwable var50) {
                  var10000 = var50;
                  var10001 = false;
                  break label903;
               }

               var3 |= var55[var2];
               ++var2;
            }

            label865:
            try {
               SSL.setOptions(this.ssl, var3);
               return;
            } catch (Throwable var49) {
               var10000 = var49;
               var10001 = false;
               break label865;
            }
         }

         while(true) {
            Throwable var56 = var10000;

            try {
               throw var56;
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public final void setNeedClientAuth(boolean var1) {
      ClientAuth var2;
      if (var1) {
         var2 = ClientAuth.REQUIRE;
      } else {
         var2 = ClientAuth.NONE;
      }

      this.setClientAuth(var2);
   }

   public void setOcspResponse(byte[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void setSSLParameters(SSLParameters var1) {
      synchronized(this){}

      Throwable var10000;
      label2539: {
         int var2;
         boolean var10001;
         try {
            var2 = PlatformDependent.javaVersion();
         } catch (Throwable var313) {
            var10000 = var313;
            var10001 = false;
            break label2539;
         }

         label2540: {
            if (var2 >= 7) {
               try {
                  if (var1.getAlgorithmConstraints() != null) {
                     break label2540;
                  }
               } catch (Throwable var312) {
                  var10000 = var312;
                  var10001 = false;
                  break label2539;
               }

               String var6;
               if (var2 >= 8) {
                  label2548: {
                     label2544: {
                        List var5;
                        Iterator var7;
                        try {
                           if (this.isDestroyed()) {
                              break label2548;
                           }

                           if (!this.clientMode) {
                              break label2544;
                           }

                           var5 = Java8SslUtils.getSniHostNames(var1);
                           var7 = var5.iterator();
                        } catch (Throwable var310) {
                           var10000 = var310;
                           var10001 = false;
                           break label2539;
                        }

                        while(true) {
                           try {
                              if (!var7.hasNext()) {
                                 break;
                              }

                              var6 = (String)var7.next();
                              SSL.setTlsExtHostName(this.ssl, var6);
                           } catch (Throwable var311) {
                              var10000 = var311;
                              var10001 = false;
                              break label2539;
                           }
                        }

                        try {
                           this.sniHostNames = var5;
                        } catch (Throwable var306) {
                           var10000 = var306;
                           var10001 = false;
                           break label2539;
                        }
                     }

                     try {
                        if (Java8SslUtils.getUseCipherSuitesOrder(var1)) {
                           SSL.setOptions(this.ssl, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                           break label2548;
                        }
                     } catch (Throwable var309) {
                        var10000 = var309;
                        var10001 = false;
                        break label2539;
                     }

                     try {
                        SSL.clearOptions(this.ssl, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                     } catch (Throwable var305) {
                        var10000 = var305;
                        var10001 = false;
                        break label2539;
                     }
                  }

                  try {
                     this.matchers = var1.getSNIMatchers();
                  } catch (Throwable var304) {
                     var10000 = var304;
                     var10001 = false;
                     break label2539;
                  }
               }

               try {
                  var6 = var1.getEndpointIdentificationAlgorithm();
               } catch (Throwable var303) {
                  var10000 = var303;
                  var10001 = false;
                  break label2539;
               }

               boolean var316;
               label2494: {
                  label2493: {
                     if (var6 != null) {
                        try {
                           if (!var6.isEmpty()) {
                              break label2493;
                           }
                        } catch (Throwable var308) {
                           var10000 = var308;
                           var10001 = false;
                           break label2539;
                        }
                     }

                     var316 = false;
                     break label2494;
                  }

                  var316 = true;
               }

               long var3;
               try {
                  var3 = this.ssl;
               } catch (Throwable var302) {
                  var10000 = var302;
                  var10001 = false;
                  break label2539;
               }

               String var317;
               if (var316) {
                  try {
                     var317 = this.getPeerHost();
                  } catch (Throwable var301) {
                     var10000 = var301;
                     var10001 = false;
                     break label2539;
                  }
               } else {
                  var317 = null;
               }

               label2485: {
                  try {
                     SSL.setHostNameValidation(var3, 0, var317);
                     if (!this.clientMode) {
                        break label2485;
                     }
                  } catch (Throwable var307) {
                     var10000 = var307;
                     var10001 = false;
                     break label2539;
                  }

                  if (var316) {
                     try {
                        SSL.setVerify(this.ssl, 2, -1);
                     } catch (Throwable var300) {
                        var10000 = var300;
                        var10001 = false;
                        break label2539;
                     }
                  }
               }

               try {
                  this.endPointIdentificationAlgorithm = var6;
                  this.algorithmConstraints = var1.getAlgorithmConstraints();
               } catch (Throwable var299) {
                  var10000 = var299;
                  var10001 = false;
                  break label2539;
               }
            }

            try {
               super.setSSLParameters(var1);
            } catch (Throwable var298) {
               var10000 = var298;
               var10001 = false;
               break label2539;
            }

            return;
         }

         label2464:
         try {
            IllegalArgumentException var315 = new IllegalArgumentException("AlgorithmConstraints are not supported.");
            throw var315;
         } catch (Throwable var297) {
            var10000 = var297;
            var10001 = false;
            break label2464;
         }
      }

      Throwable var314 = var10000;
      throw var314;
   }

   public final void setUseClientMode(boolean var1) {
      if (var1 != this.clientMode) {
         throw new UnsupportedOperationException();
      }
   }

   public final void setVerify(int var1, int var2) {
      synchronized(this){}

      try {
         SSL.setVerify(this.ssl, var1, var2);
      } finally {
         ;
      }

   }

   public final void setWantClientAuth(boolean var1) {
      ClientAuth var2;
      if (var1) {
         var2 = ClientAuth.OPTIONAL;
      } else {
         var2 = ClientAuth.NONE;
      }

      this.setClientAuth(var2);
   }

   public final void shutdown() {
      synchronized(this){}

      try {
         if (DESTROYED_UPDATER.compareAndSet(this, 0, 1)) {
            this.engineMap.remove(this.ssl);
            SSL.freeSSL(this.ssl);
            this.networkBIO = 0L;
            this.ssl = 0L;
            this.outboundClosed = true;
            this.isInboundDone = true;
         }

         SSL.clearError();
      } finally {
         ;
      }

   }

   final int sslPending() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.sslPending0();
      } finally {
         ;
      }

      return var1;
   }

   public final long sslPointer() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.ssl;
      } finally {
         ;
      }

      return var1;
   }

   public final ReferenceCounted touch() {
      this.refCnt.touch();
      return this;
   }

   public final ReferenceCounted touch(Object var1) {
      this.refCnt.touch(var1);
      return this;
   }

   public final SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer var2) throws SSLException {
      synchronized(this){}

      SSLEngineResult var14;
      try {
         var14 = this.unwrap(this.singleSrcBuffer(var1), this.singleDstBuffer(var2));
      } finally {
         try {
            this.resetSingleSrcBuffer();
            this.resetSingleDstBuffer();
         } catch (Throwable var12) {
            boolean var10001 = false;
            throw var12;
         }
      }

      return var14;
   }

   public final SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer[] var2) throws SSLException {
      synchronized(this){}

      SSLEngineResult var14;
      try {
         var14 = this.unwrap(this.singleSrcBuffer(var1), var2);
      } finally {
         try {
            this.resetSingleSrcBuffer();
         } catch (Throwable var12) {
            boolean var10001 = false;
            throw var12;
         }
      }

      return var14;
   }

   public final SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer[] var2, int var3, int var4) throws SSLException {
      synchronized(this){}

      SSLEngineResult var16;
      try {
         var16 = this.unwrap(this.singleSrcBuffer(var1), 0, 1, var2, var3, var4);
      } finally {
         try {
            this.resetSingleSrcBuffer();
         } catch (Throwable var14) {
            boolean var10001 = false;
            throw var14;
         }
      }

      return var16;
   }

   public final SSLEngineResult unwrap(ByteBuffer[] var1, int var2, int var3, ByteBuffer[] var4, int var5, int var6) throws SSLException {
      int var7 = var2;
      Objects.requireNonNull(var1, "srcs");
      StringBuilder var2781;
      if (var2 < var1.length) {
         int var8 = var2 + var3;
         if (var8 <= var1.length) {
            if (var4 == null) {
               throw new IllegalArgumentException("dsts is null");
            }

            StringBuilder var2779;
            if (var5 < var4.length) {
               int var13 = var5 + var6;
               if (var13 <= var4.length) {
                  var3 = var5;

                  long var14;
                  ByteBuffer var19;
                  for(var14 = 0L; var3 < var13; ++var3) {
                     var19 = var4[var3];
                     if (var19 == null) {
                        var2779 = new StringBuilder();
                        var2779.append("dsts[");
                        var2779.append(var3);
                        var2779.append("] is null");
                        throw new IllegalArgumentException(var2779.toString());
                     }

                     if (var19.isReadOnly()) {
                        throw new ReadOnlyBufferException();
                     }

                     var14 += (long)var19.remaining();
                  }

                  var3 = var2;

                  long var16;
                  for(var16 = 0L; var3 < var8; ++var3) {
                     var19 = var1[var3];
                     if (var19 == null) {
                        var2779 = new StringBuilder();
                        var2779.append("srcs[");
                        var2779.append(var3);
                        var2779.append("] is null");
                        throw new IllegalArgumentException(var2779.toString());
                     }

                     var16 += (long)var19.remaining();
                  }

                  synchronized(this){}

                  Throwable var10000;
                  boolean var10001;
                  Throwable var2788;
                  label26345: {
                     SSLEngineResult var2780;
                     label26318: {
                        label26317: {
                           label26366: {
                              try {
                                 if (!this.isInboundDone()) {
                                    break label26318;
                                 }

                                 if (this.isOutboundDone() || this.isDestroyed()) {
                                    break label26366;
                                 }
                              } catch (Throwable var2778) {
                                 var10000 = var2778;
                                 var10001 = false;
                                 break label26345;
                              }

                              try {
                                 var2780 = NEED_WRAP_CLOSED;
                                 break label26317;
                              } catch (Throwable var2769) {
                                 var10000 = var2769;
                                 var10001 = false;
                                 break label26345;
                              }
                           }

                           try {
                              var2780 = CLOSED_NOT_HANDSHAKING;
                           } catch (Throwable var2768) {
                              var10000 = var2768;
                              var10001 = false;
                              break label26345;
                           }
                        }

                        try {
                           return var2780;
                        } catch (Throwable var2730) {
                           var10000 = var2730;
                           var10001 = false;
                           break label26345;
                        }
                     }

                     SSLEngineResult.HandshakeStatus var2789;
                     try {
                        var2789 = HandshakeStatus.NOT_HANDSHAKING;
                     } catch (Throwable var2773) {
                        var10000 = var2773;
                        var10001 = false;
                        break label26345;
                     }

                     label26348: {
                        try {
                           if (this.handshakeState == ReferenceCountedOpenSslEngine.HandshakeState.FINISHED) {
                              break label26348;
                           }

                           if (this.handshakeState != ReferenceCountedOpenSslEngine.HandshakeState.STARTED_EXPLICITLY) {
                              this.handshakeState = ReferenceCountedOpenSslEngine.HandshakeState.STARTED_IMPLICITLY;
                           }
                        } catch (Throwable var2776) {
                           var10000 = var2776;
                           var10001 = false;
                           break label26345;
                        }

                        try {
                           var2789 = this.handshake();
                           if (var2789 == HandshakeStatus.NEED_WRAP) {
                              var2780 = NEED_WRAP_OK;
                              return var2780;
                           }
                        } catch (Throwable var2777) {
                           var10000 = var2777;
                           var10001 = false;
                           break label26345;
                        }

                        try {
                           if (this.isInboundDone) {
                              var2780 = NEED_WRAP_CLOSED;
                              return var2780;
                           }
                        } catch (Throwable var2772) {
                           var10000 = var2772;
                           var10001 = false;
                           break label26345;
                        }
                     }

                     int var9;
                     label26349: {
                        label26350: {
                           try {
                              var9 = this.sslPending0();
                              if (!this.jdkCompatibilityMode) {
                                 break label26350;
                              }
                           } catch (Throwable var2775) {
                              var10000 = var2775;
                              var10001 = false;
                              break label26345;
                           }

                           if (var16 < 5L) {
                              try {
                                 var2780 = this.newResultMayFinishHandshake(Status.BUFFER_UNDERFLOW, var2789, 0, 0);
                                 return var2780;
                              } catch (Throwable var2731) {
                                 var10000 = var2731;
                                 var10001 = false;
                                 break label26345;
                              }
                           }

                           try {
                              var2 = SslUtils.getEncryptedPacketLength(var1, var2);
                           } catch (Throwable var2771) {
                              var10000 = var2771;
                              var10001 = false;
                              break label26345;
                           }

                           if (var2 == -2) {
                              try {
                                 NotSslRecordException var2783 = new NotSslRecordException("not an SSL/TLS record");
                                 throw var2783;
                              } catch (Throwable var2734) {
                                 var10000 = var2734;
                                 var10001 = false;
                                 break label26345;
                              }
                           }

                           var3 = var2 - 5;
                           if ((long)var3 > var14) {
                              try {
                                 if (var3 <= MAX_RECORD_SIZE) {
                                    this.session.tryExpandApplicationBufferSize(var3);
                                    var2780 = this.newResultMayFinishHandshake(Status.BUFFER_OVERFLOW, var2789, 0, 0);
                                    return var2780;
                                 }
                              } catch (Throwable var2774) {
                                 var10000 = var2774;
                                 var10001 = false;
                                 break label26345;
                              }

                              try {
                                 var2781 = new StringBuilder();
                                 var2781.append("Illegal packet length: ");
                                 var2781.append(var3);
                                 var2781.append(" > ");
                                 var2781.append(this.session.getApplicationBufferSize());
                                 SSLException var2782 = new SSLException(var2781.toString());
                                 throw var2782;
                              } catch (Throwable var2732) {
                                 var10000 = var2732;
                                 var10001 = false;
                                 break label26345;
                              }
                           }

                           if (var16 < (long)var2) {
                              try {
                                 var2780 = this.newResultMayFinishHandshake(Status.BUFFER_UNDERFLOW, var2789, 0, 0);
                                 return var2780;
                              } catch (Throwable var2733) {
                                 var10000 = var2733;
                                 var10001 = false;
                                 break label26345;
                              }
                           }
                           break label26349;
                        }

                        if (var16 == 0L && var9 <= 0) {
                           try {
                              var2780 = this.newResultMayFinishHandshake(Status.BUFFER_UNDERFLOW, var2789, 0, 0);
                              return var2780;
                           } catch (Throwable var2735) {
                              var10000 = var2735;
                              var10001 = false;
                              break label26345;
                           }
                        }

                        if (var14 == 0L) {
                           try {
                              var2780 = this.newResultMayFinishHandshake(Status.BUFFER_OVERFLOW, var2789, 0, 0);
                              return var2780;
                           } catch (Throwable var2736) {
                              var10000 = var2736;
                              var10001 = false;
                              break label26345;
                           }
                        }

                        try {
                           var14 = Math.min(2147483647L, var16);
                        } catch (Throwable var2770) {
                           var10000 = var2770;
                           var10001 = false;
                           break label26345;
                        }

                        var2 = (int)var14;
                     }

                     var3 = 0;
                     byte var2786 = 0;
                     int var10 = var2;
                     var2 = var2786;
                     int var12 = var5;
                     var6 = var7;

                     label26254:
                     while(true) {
                        ByteBuffer var22 = var1[var6];

                        SSLEngineResult.HandshakeStatus var2785;
                        label26353: {
                           label26354: {
                              try {
                                 var5 = var22.remaining();
                              } catch (Throwable var2752) {
                                 var10000 = var2752;
                                 var10001 = false;
                                 break label26354;
                              }

                              int var11;
                              ByteBuf var21;
                              if (var5 == 0) {
                                 if (var9 <= 0) {
                                    var5 = var6 + 1;
                                    var6 = var5;
                                    if (var5 < var8) {
                                       continue;
                                    }

                                    var2785 = var2789;
                                    var5 = var3;
                                    var6 = var2;
                                    break label26353;
                                 }

                                 try {
                                    var11 = SSL.bioLengthByteBuffer(this.networkBIO);
                                 } catch (Throwable var2751) {
                                    var10000 = var2751;
                                    var10001 = false;
                                    break label26354;
                                 }

                                 var21 = null;
                                 var7 = var12;
                                 var5 = var9;
                              } else {
                                 try {
                                    var11 = Math.min(var10, var5);
                                    var21 = this.writeEncryptedData(var22, var11);
                                 } catch (Throwable var2750) {
                                    var10000 = var2750;
                                    var10001 = false;
                                    break label26354;
                                 }

                                 var5 = var9;
                                 var7 = var12;
                              }

                              while(true) {
                                 ByteBuffer var20 = var4[var7];

                                 label26358: {
                                    label26364: {
                                       boolean var18;
                                       try {
                                          var18 = var20.hasRemaining();
                                       } catch (Throwable var2766) {
                                          var10000 = var2766;
                                          var10001 = false;
                                          break label26364;
                                       }

                                       if (!var18) {
                                          var9 = var7 + 1;
                                          var7 = var9;
                                          if (var9 < var13) {
                                             continue;
                                          }

                                          var2785 = var2789;
                                          var5 = var3;
                                          var6 = var2;
                                          if (var21 == null) {
                                             break label26353;
                                          }

                                          var2785 = var2789;
                                          break label26358;
                                       }

                                       try {
                                          var9 = this.readPlaintextData(var20);
                                          var12 = var11 - SSL.bioLengthByteBuffer(this.networkBIO);
                                       } catch (Throwable var2765) {
                                          var10000 = var2765;
                                          var10001 = false;
                                          break label26364;
                                       }

                                       var2 += var12;
                                       var10 -= var12;
                                       var11 -= var12;

                                       try {
                                          var22.position(var22.position() + var12);
                                       } catch (Throwable var2764) {
                                          var10000 = var2764;
                                          var10001 = false;
                                          break label26364;
                                       }

                                       SSLEngineResult.Status var2787;
                                       if (var9 > 0) {
                                          label26360: {
                                             var3 += var9;

                                             label26361: {
                                                try {
                                                   if (var20.hasRemaining()) {
                                                      break label26361;
                                                   }

                                                   var5 = this.sslPending0();
                                                } catch (Throwable var2763) {
                                                   var10000 = var2763;
                                                   var10001 = false;
                                                   break label26360;
                                                }

                                                ++var7;
                                                if (var7 < var13) {
                                                   continue;
                                                }

                                                if (var5 > 0) {
                                                   try {
                                                      var2780 = this.newResult(Status.BUFFER_OVERFLOW, var2789, var2, var3);
                                                   } catch (Throwable var2755) {
                                                      var10000 = var2755;
                                                      var10001 = false;
                                                      break label26360;
                                                   }
                                                } else {
                                                   label26367: {
                                                      try {
                                                         if (this.isInboundDone()) {
                                                            var2787 = Status.CLOSED;
                                                            break label26367;
                                                         }
                                                      } catch (Throwable var2756) {
                                                         var10000 = var2756;
                                                         var10001 = false;
                                                         break label26360;
                                                      }

                                                      try {
                                                         var2787 = Status.OK;
                                                      } catch (Throwable var2754) {
                                                         var10000 = var2754;
                                                         var10001 = false;
                                                         break label26360;
                                                      }
                                                   }

                                                   try {
                                                      var2780 = this.newResultMayFinishHandshake(var2787, var2789, var2, var3);
                                                   } catch (Throwable var2753) {
                                                      var10000 = var2753;
                                                      var10001 = false;
                                                      break label26360;
                                                   }
                                                }

                                                if (var21 != null) {
                                                   try {
                                                      var21.release();
                                                   } catch (Throwable var2745) {
                                                      var10000 = var2745;
                                                      var10001 = false;
                                                      break;
                                                   }
                                                }

                                                try {
                                                   SSL.bioClearByteBuffer(this.networkBIO);
                                                   this.rejectRemoteInitiatedRenegotiation();
                                                   return var2780;
                                                } catch (Throwable var2737) {
                                                   var10000 = var2737;
                                                   var10001 = false;
                                                   break label26254;
                                                }
                                             }

                                             if (var10 != 0) {
                                                try {
                                                   if (!this.jdkCompatibilityMode) {
                                                      continue;
                                                   }
                                                } catch (Throwable var2762) {
                                                   var10000 = var2762;
                                                   var10001 = false;
                                                   break label26360;
                                                }
                                             }

                                             var2785 = var2789;
                                             var5 = var3;
                                             var6 = var2;
                                             if (var21 == null) {
                                                break label26353;
                                             }

                                             var2785 = var2789;
                                             break label26358;
                                          }
                                       } else {
                                          label26365: {
                                             label26362: {
                                                try {
                                                   var9 = SSL.getError(this.ssl, var9);
                                                   if (var9 != SSL.SSL_ERROR_WANT_READ && var9 != SSL.SSL_ERROR_WANT_WRITE) {
                                                      break label26362;
                                                   }
                                                } catch (Throwable var2767) {
                                                   var10000 = var2767;
                                                   var10001 = false;
                                                   break label26365;
                                                }

                                                ++var6;
                                                if (var6 < var8) {
                                                   if (var21 != null) {
                                                      try {
                                                         var21.release();
                                                      } catch (Throwable var2748) {
                                                         var10000 = var2748;
                                                         var10001 = false;
                                                         break;
                                                      }
                                                   }

                                                   var12 = var7;
                                                   var9 = var5;
                                                   continue label26254;
                                                }

                                                var2785 = var2789;
                                                var5 = var3;
                                                var6 = var2;
                                                if (var21 == null) {
                                                   break label26353;
                                                }

                                                var2785 = var2789;
                                                break label26358;
                                             }

                                             label26363: {
                                                try {
                                                   if (var9 == SSL.SSL_ERROR_ZERO_RETURN) {
                                                      if (!this.receivedShutdown) {
                                                         this.closeAll();
                                                      }
                                                      break label26363;
                                                   }
                                                } catch (Throwable var2761) {
                                                   var10000 = var2761;
                                                   var10001 = false;
                                                   break label26365;
                                                }

                                                try {
                                                   var2780 = this.sslReadErrorResult(SSL.getLastErrorNumber(), var2, var3);
                                                } catch (Throwable var2760) {
                                                   var10000 = var2760;
                                                   var10001 = false;
                                                   break label26365;
                                                }

                                                if (var21 != null) {
                                                   try {
                                                      var21.release();
                                                   } catch (Throwable var2747) {
                                                      var10000 = var2747;
                                                      var10001 = false;
                                                      break;
                                                   }
                                                }

                                                try {
                                                   SSL.bioClearByteBuffer(this.networkBIO);
                                                   this.rejectRemoteInitiatedRenegotiation();
                                                   return var2780;
                                                } catch (Throwable var2739) {
                                                   var10000 = var2739;
                                                   var10001 = false;
                                                   break label26254;
                                                }
                                             }

                                             label26195: {
                                                try {
                                                   if (this.isInboundDone()) {
                                                      var2787 = Status.CLOSED;
                                                      break label26195;
                                                   }
                                                } catch (Throwable var2759) {
                                                   var10000 = var2759;
                                                   var10001 = false;
                                                   break label26365;
                                                }

                                                try {
                                                   var2787 = Status.OK;
                                                } catch (Throwable var2758) {
                                                   var10000 = var2758;
                                                   var10001 = false;
                                                   break label26365;
                                                }
                                             }

                                             try {
                                                var2780 = this.newResultMayFinishHandshake(var2787, var2789, var2, var3);
                                             } catch (Throwable var2757) {
                                                var10000 = var2757;
                                                var10001 = false;
                                                break label26365;
                                             }

                                             if (var21 != null) {
                                                try {
                                                   var21.release();
                                                } catch (Throwable var2746) {
                                                   var10000 = var2746;
                                                   var10001 = false;
                                                   break;
                                                }
                                             }

                                             try {
                                                SSL.bioClearByteBuffer(this.networkBIO);
                                                this.rejectRemoteInitiatedRenegotiation();
                                                return var2780;
                                             } catch (Throwable var2738) {
                                                var10000 = var2738;
                                                var10001 = false;
                                                break label26254;
                                             }
                                          }
                                       }
                                    }

                                    var2788 = var10000;
                                    if (var21 != null) {
                                       try {
                                          var21.release();
                                       } catch (Throwable var2744) {
                                          var10000 = var2744;
                                          var10001 = false;
                                          break;
                                       }
                                    }

                                    try {
                                       throw var2788;
                                    } catch (Throwable var2729) {
                                       var10000 = var2729;
                                       var10001 = false;
                                       break;
                                    }
                                 }

                                 try {
                                    var21.release();
                                 } catch (Throwable var2749) {
                                    var10000 = var2749;
                                    var10001 = false;
                                    break;
                                 }

                                 var5 = var3;
                                 var6 = var2;
                                 break label26353;
                              }
                           }

                           var2788 = var10000;

                           try {
                              SSL.bioClearByteBuffer(this.networkBIO);
                              this.rejectRemoteInitiatedRenegotiation();
                              throw var2788;
                           } catch (Throwable var2728) {
                              var10000 = var2728;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           SSL.bioClearByteBuffer(this.networkBIO);
                           this.rejectRemoteInitiatedRenegotiation();
                           if (!this.receivedShutdown && (SSL.getShutdown(this.ssl) & SSL.SSL_RECEIVED_SHUTDOWN) == SSL.SSL_RECEIVED_SHUTDOWN) {
                              this.closeAll();
                           }
                        } catch (Throwable var2743) {
                           var10000 = var2743;
                           var10001 = false;
                           break;
                        }

                        SSLEngineResult.Status var2784;
                        label26368: {
                           try {
                              if (this.isInboundDone()) {
                                 var2784 = Status.CLOSED;
                                 break label26368;
                              }
                           } catch (Throwable var2742) {
                              var10000 = var2742;
                              var10001 = false;
                              break;
                           }

                           try {
                              var2784 = Status.OK;
                           } catch (Throwable var2741) {
                              var10000 = var2741;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           var2780 = this.newResultMayFinishHandshake(var2784, var2785, var6, var5);
                           return var2780;
                        } catch (Throwable var2740) {
                           var10000 = var2740;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  while(true) {
                     var2788 = var10000;

                     try {
                        throw var2788;
                     } catch (Throwable var2727) {
                        var10000 = var2727;
                        var10001 = false;
                        continue;
                     }
                  }
               }
            }

            var2779 = new StringBuilder();
            var2779.append("offset: ");
            var2779.append(var5);
            var2779.append(", length: ");
            var2779.append(var6);
            var2779.append(" (expected: offset <= offset + length <= dsts.length (");
            var2779.append(var4.length);
            var2779.append("))");
            throw new IndexOutOfBoundsException(var2779.toString());
         }
      }

      var2781 = new StringBuilder();
      var2781.append("offset: ");
      var2781.append(var2);
      var2781.append(", length: ");
      var2781.append(var3);
      var2781.append(" (expected: offset <= offset + length <= srcs.length (");
      var2781.append(var1.length);
      var2781.append("))");
      throw new IndexOutOfBoundsException(var2781.toString());
   }

   public final SSLEngineResult unwrap(ByteBuffer[] var1, ByteBuffer[] var2) throws SSLException {
      return this.unwrap(var1, 0, var1.length, var2, 0, var2.length);
   }

   public final SSLEngineResult wrap(ByteBuffer var1, ByteBuffer var2) throws SSLException {
      synchronized(this){}

      SSLEngineResult var14;
      try {
         var14 = this.wrap(this.singleSrcBuffer(var1), var2);
      } finally {
         try {
            this.resetSingleSrcBuffer();
         } catch (Throwable var12) {
            boolean var10001 = false;
            throw var12;
         }
      }

      return var14;
   }

   public final SSLEngineResult wrap(ByteBuffer[] var1, int var2, int var3, ByteBuffer var4) throws SSLException {
      if (var1 != null) {
         if (var4 == null) {
            throw new IllegalArgumentException("dst is null");
         } else {
            if (var2 < var1.length) {
               int var11 = var2 + var3;
               if (var11 <= var1.length) {
                  if (!var4.isReadOnly()) {
                     synchronized(this){}

                     Throwable var10000;
                     boolean var10001;
                     Throwable var20897;
                     label154640: {
                        SSLEngineResult var20895;
                        label154626: {
                           label154625: {
                              label154683: {
                                 try {
                                    if (!this.isOutboundDone()) {
                                       break label154626;
                                    }

                                    if (this.isInboundDone() || this.isDestroyed()) {
                                       break label154683;
                                    }
                                 } catch (Throwable var20894) {
                                    var10000 = var20894;
                                    var10001 = false;
                                    break label154640;
                                 }

                                 try {
                                    var20895 = NEED_UNWRAP_CLOSED;
                                    break label154625;
                                 } catch (Throwable var20893) {
                                    var10000 = var20893;
                                    var10001 = false;
                                    break label154640;
                                 }
                              }

                              try {
                                 var20895 = CLOSED_NOT_HANDSHAKING;
                              } catch (Throwable var20892) {
                                 var10000 = var20892;
                                 var10001 = false;
                                 break label154640;
                              }
                           }

                           try {
                              return var20895;
                           } catch (Throwable var20756) {
                              var10000 = var20756;
                              var10001 = false;
                              break label154640;
                           }
                        }

                        SSLEngineResult.HandshakeStatus var14 = null;
                        ByteBuf var12 = null;
                        byte var20896 = 0;
                        int var9 = 0;
                        ByteBuf var13 = var14;

                        label154606: {
                           label154643: {
                              label154644: {
                                 label154645: {
                                    try {
                                       if (var4.isDirect()) {
                                          break label154645;
                                       }
                                    } catch (Throwable var20891) {
                                       var10000 = var20891;
                                       var10001 = false;
                                       break label154643;
                                    }

                                    var13 = var14;

                                    try {
                                       var12 = this.alloc.directBuffer(var4.remaining());
                                    } catch (Throwable var20889) {
                                       var10000 = var20889;
                                       var10001 = false;
                                       break label154643;
                                    }

                                    var13 = var12;

                                    try {
                                       SSL.bioSetByteBuffer(this.networkBIO, OpenSsl.memoryAddress(var12), var12.writableBytes(), true);
                                       break label154644;
                                    } catch (Throwable var20888) {
                                       var10000 = var20888;
                                       var10001 = false;
                                       break label154643;
                                    }
                                 }

                                 var13 = var14;

                                 try {
                                    SSL.bioSetByteBuffer(this.networkBIO, bufferAddress(var4) + (long)var4.position(), var4.remaining(), true);
                                 } catch (Throwable var20890) {
                                    var10000 = var20890;
                                    var10001 = false;
                                    break label154643;
                                 }
                              }

                              var13 = var12;

                              int var8;
                              try {
                                 var8 = SSL.bioLengthByteBuffer(this.networkBIO);
                              } catch (Throwable var20887) {
                                 var10000 = var20887;
                                 var10001 = false;
                                 break label154643;
                              }

                              var13 = var12;

                              label154584: {
                                 label154646: {
                                    int var5;
                                    label154647: {
                                       try {
                                          if (!this.outboundClosed) {
                                             break label154647;
                                          }
                                       } catch (Throwable var20886) {
                                          var10000 = var20886;
                                          var10001 = false;
                                          break label154643;
                                       }

                                       var13 = var12;

                                       try {
                                          var5 = SSL.bioFlushByteBuffer(this.networkBIO);
                                       } catch (Throwable var20854) {
                                          var10000 = var20854;
                                          var10001 = false;
                                          break label154643;
                                       }

                                       if (var5 <= 0) {
                                          var2 = var5;

                                          try {
                                             var20895 = this.newResultMayFinishHandshake(HandshakeStatus.NOT_HANDSHAKING, 0, 0);
                                          } catch (Throwable var20825) {
                                             var10000 = var20825;
                                             var10001 = false;
                                             break label154584;
                                          }

                                          try {
                                             SSL.bioClearByteBuffer(this.networkBIO);
                                          } catch (Throwable var20760) {
                                             var10000 = var20760;
                                             var10001 = false;
                                             break label154640;
                                          }

                                          if (var12 == null) {
                                             try {
                                                var4.position(var4.position() + var5);
                                             } catch (Throwable var20759) {
                                                var10000 = var20759;
                                                var10001 = false;
                                                break label154640;
                                             }
                                          } else {
                                             try {
                                                var4.put(var12.internalNioBuffer(var12.readerIndex(), var5));
                                                var12.release();
                                             } catch (Throwable var20758) {
                                                var10000 = var20758;
                                                var10001 = false;
                                                break label154640;
                                             }
                                          }

                                          try {
                                             return var20895;
                                          } catch (Throwable var20757) {
                                             var10000 = var20757;
                                             var10001 = false;
                                             break label154640;
                                          }
                                       }

                                       var2 = var5;

                                       label154649: {
                                          try {
                                             if (!this.doSSLShutdown()) {
                                                break label154649;
                                             }
                                          } catch (Throwable var20865) {
                                             var10000 = var20865;
                                             var10001 = false;
                                             break label154584;
                                          }

                                          var2 = var5;

                                          try {
                                             var3 = SSL.bioLengthByteBuffer(this.networkBIO);
                                          } catch (Throwable var20858) {
                                             var10000 = var20858;
                                             var10001 = false;
                                             break label154584;
                                          }

                                          var3 = var8 - var3;
                                          var2 = var3;

                                          try {
                                             var20895 = this.newResultMayFinishHandshake(HandshakeStatus.NEED_WRAP, 0, var3);
                                          } catch (Throwable var20828) {
                                             var10000 = var20828;
                                             var10001 = false;
                                             break label154646;
                                          }

                                          try {
                                             SSL.bioClearByteBuffer(this.networkBIO);
                                          } catch (Throwable var20768) {
                                             var10000 = var20768;
                                             var10001 = false;
                                             break label154640;
                                          }

                                          if (var12 == null) {
                                             try {
                                                var4.position(var4.position() + var3);
                                             } catch (Throwable var20767) {
                                                var10000 = var20767;
                                                var10001 = false;
                                                break label154640;
                                             }
                                          } else {
                                             try {
                                                var4.put(var12.internalNioBuffer(var12.readerIndex(), var3));
                                                var12.release();
                                             } catch (Throwable var20766) {
                                                var10000 = var20766;
                                                var10001 = false;
                                                break label154640;
                                             }
                                          }

                                          try {
                                             return var20895;
                                          } catch (Throwable var20765) {
                                             var10000 = var20765;
                                             var10001 = false;
                                             break label154640;
                                          }
                                       }

                                       var2 = var5;

                                       try {
                                          var20895 = this.newResultMayFinishHandshake(HandshakeStatus.NOT_HANDSHAKING, 0, var5);
                                       } catch (Throwable var20827) {
                                          var10000 = var20827;
                                          var10001 = false;
                                          break label154584;
                                       }

                                       try {
                                          SSL.bioClearByteBuffer(this.networkBIO);
                                       } catch (Throwable var20764) {
                                          var10000 = var20764;
                                          var10001 = false;
                                          break label154640;
                                       }

                                       if (var12 == null) {
                                          try {
                                             var4.position(var4.position() + var5);
                                          } catch (Throwable var20763) {
                                             var10000 = var20763;
                                             var10001 = false;
                                             break label154640;
                                          }
                                       } else {
                                          try {
                                             var4.put(var12.internalNioBuffer(var12.readerIndex(), var5));
                                             var12.release();
                                          } catch (Throwable var20762) {
                                             var10000 = var20762;
                                             var10001 = false;
                                             break label154640;
                                          }
                                       }

                                       try {
                                          return var20895;
                                       } catch (Throwable var20761) {
                                          var10000 = var20761;
                                          var10001 = false;
                                          break label154640;
                                       }
                                    }

                                    var13 = var12;

                                    try {
                                       var14 = HandshakeStatus.NOT_HANDSHAKING;
                                    } catch (Throwable var20857) {
                                       var10000 = var20857;
                                       var10001 = false;
                                       break label154643;
                                    }

                                    var13 = var12;

                                    SSLEngineResult.HandshakeStatus var20898;
                                    SSLEngineResult.HandshakeStatus var20902;
                                    label154650: {
                                       label154575: {
                                          try {
                                             if (this.handshakeState != ReferenceCountedOpenSslEngine.HandshakeState.FINISHED) {
                                                break label154575;
                                             }
                                          } catch (Throwable var20885) {
                                             var10000 = var20885;
                                             var10001 = false;
                                             break label154643;
                                          }

                                          var5 = 0;
                                          var20902 = var14;
                                          break label154650;
                                       }

                                       var13 = var12;

                                       label154651: {
                                          try {
                                             if (this.handshakeState == ReferenceCountedOpenSslEngine.HandshakeState.STARTED_EXPLICITLY) {
                                                break label154651;
                                             }
                                          } catch (Throwable var20884) {
                                             var10000 = var20884;
                                             var10001 = false;
                                             break label154643;
                                          }

                                          var13 = var12;

                                          try {
                                             this.handshakeState = ReferenceCountedOpenSslEngine.HandshakeState.STARTED_IMPLICITLY;
                                          } catch (Throwable var20856) {
                                             var10000 = var20856;
                                             var10001 = false;
                                             break label154643;
                                          }
                                       }

                                       var13 = var12;

                                       try {
                                          var5 = SSL.bioFlushByteBuffer(this.networkBIO);
                                       } catch (Throwable var20855) {
                                          var10000 = var20855;
                                          var10001 = false;
                                          break label154643;
                                       }

                                       label154652: {
                                          label154653: {
                                             if (var5 > 0) {
                                                var3 = var5;

                                                try {
                                                   if (this.handshakeException != null) {
                                                      break label154653;
                                                   }
                                                } catch (Throwable var20883) {
                                                   var10000 = var20883;
                                                   var10001 = false;
                                                   break label154652;
                                                }
                                             }

                                             var3 = var5;

                                             try {
                                                var20902 = this.handshake();
                                             } catch (Throwable var20882) {
                                                var10000 = var20882;
                                                var10001 = false;
                                                break label154652;
                                             }

                                             var3 = var5;

                                             try {
                                                var5 = var8 - SSL.bioLengthByteBuffer(this.networkBIO);
                                             } catch (Throwable var20881) {
                                                var10000 = var20881;
                                                var10001 = false;
                                                break label154652;
                                             }

                                             if (var5 > 0) {
                                                var3 = var5;

                                                label154655: {
                                                   label154324: {
                                                      try {
                                                         if (var20902 == HandshakeStatus.FINISHED) {
                                                            break label154324;
                                                         }
                                                      } catch (Throwable var20839) {
                                                         var10000 = var20839;
                                                         var10001 = false;
                                                         break label154652;
                                                      }

                                                      if (var5 == var8) {
                                                         var3 = var5;

                                                         try {
                                                            var20898 = HandshakeStatus.NEED_WRAP;
                                                         } catch (Throwable var20838) {
                                                            var10000 = var20838;
                                                            var10001 = false;
                                                            break label154652;
                                                         }
                                                      } else {
                                                         var3 = var5;

                                                         try {
                                                            var20898 = this.getHandshakeStatus(SSL.bioLengthNonApplication(this.networkBIO));
                                                         } catch (Throwable var20837) {
                                                            var10000 = var20837;
                                                            var10001 = false;
                                                            break label154652;
                                                         }
                                                      }
                                                      break label154655;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      var20898 = HandshakeStatus.FINISHED;
                                                   } catch (Throwable var20836) {
                                                      var10000 = var20836;
                                                      var10001 = false;
                                                      break label154652;
                                                   }
                                                }

                                                var3 = var5;

                                                try {
                                                   var20895 = this.newResult(this.mayFinishHandshake(var20898), 0, var5);
                                                } catch (Throwable var20830) {
                                                   var10000 = var20830;
                                                   var10001 = false;
                                                   break label154652;
                                                }

                                                try {
                                                   SSL.bioClearByteBuffer(this.networkBIO);
                                                } catch (Throwable var20776) {
                                                   var10000 = var20776;
                                                   var10001 = false;
                                                   break label154640;
                                                }

                                                if (var12 == null) {
                                                   try {
                                                      var4.position(var4.position() + var5);
                                                   } catch (Throwable var20775) {
                                                      var10000 = var20775;
                                                      var10001 = false;
                                                      break label154640;
                                                   }
                                                } else {
                                                   try {
                                                      var4.put(var12.internalNioBuffer(var12.readerIndex(), var5));
                                                      var12.release();
                                                   } catch (Throwable var20774) {
                                                      var10000 = var20774;
                                                      var10001 = false;
                                                      break label154640;
                                                   }
                                                }

                                                try {
                                                   return var20895;
                                                } catch (Throwable var20773) {
                                                   var10000 = var20773;
                                                   var10001 = false;
                                                   break label154640;
                                                }
                                             } else {
                                                var3 = var5;

                                                label154657: {
                                                   try {
                                                      if (var20902 == HandshakeStatus.NEED_UNWRAP) {
                                                         break label154657;
                                                      }
                                                   } catch (Throwable var20880) {
                                                      var10000 = var20880;
                                                      var10001 = false;
                                                      break label154652;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      if (!this.outboundClosed) {
                                                         break label154650;
                                                      }
                                                   } catch (Throwable var20879) {
                                                      var10000 = var20879;
                                                      var10001 = false;
                                                      break label154652;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      var5 = SSL.bioFlushByteBuffer(this.networkBIO);
                                                   } catch (Throwable var20859) {
                                                      var10000 = var20859;
                                                      var10001 = false;
                                                      break label154652;
                                                   }

                                                   var2 = var5;

                                                   try {
                                                      var20895 = this.newResultMayFinishHandshake(var20902, 0, var5);
                                                   } catch (Throwable var20826) {
                                                      var10000 = var20826;
                                                      var10001 = false;
                                                      break label154584;
                                                   }

                                                   try {
                                                      SSL.bioClearByteBuffer(this.networkBIO);
                                                   } catch (Throwable var20784) {
                                                      var10000 = var20784;
                                                      var10001 = false;
                                                      break label154640;
                                                   }

                                                   if (var12 == null) {
                                                      try {
                                                         var4.position(var4.position() + var5);
                                                      } catch (Throwable var20783) {
                                                         var10000 = var20783;
                                                         var10001 = false;
                                                         break label154640;
                                                      }
                                                   } else {
                                                      try {
                                                         var4.put(var12.internalNioBuffer(var12.readerIndex(), var5));
                                                         var12.release();
                                                      } catch (Throwable var20782) {
                                                         var10000 = var20782;
                                                         var10001 = false;
                                                         break label154640;
                                                      }
                                                   }

                                                   try {
                                                      return var20895;
                                                   } catch (Throwable var20781) {
                                                      var10000 = var20781;
                                                      var10001 = false;
                                                      break label154640;
                                                   }
                                                }

                                                var3 = var5;

                                                label154658: {
                                                   label154659: {
                                                      try {
                                                         if (this.isOutboundDone()) {
                                                            break label154659;
                                                         }
                                                      } catch (Throwable var20834) {
                                                         var10000 = var20834;
                                                         var10001 = false;
                                                         break label154652;
                                                      }

                                                      var3 = var5;

                                                      try {
                                                         var20895 = NEED_UNWRAP_OK;
                                                         break label154658;
                                                      } catch (Throwable var20832) {
                                                         var10000 = var20832;
                                                         var10001 = false;
                                                         break label154652;
                                                      }
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      var20895 = NEED_UNWRAP_CLOSED;
                                                   } catch (Throwable var20833) {
                                                      var10000 = var20833;
                                                      var10001 = false;
                                                      break label154652;
                                                   }
                                                }

                                                try {
                                                   SSL.bioClearByteBuffer(this.networkBIO);
                                                } catch (Throwable var20780) {
                                                   var10000 = var20780;
                                                   var10001 = false;
                                                   break label154640;
                                                }

                                                if (var12 == null) {
                                                   try {
                                                      var4.position(var4.position() + var5);
                                                   } catch (Throwable var20779) {
                                                      var10000 = var20779;
                                                      var10001 = false;
                                                      break label154640;
                                                   }
                                                } else {
                                                   try {
                                                      var4.put(var12.internalNioBuffer(var12.readerIndex(), var5));
                                                      var12.release();
                                                   } catch (Throwable var20778) {
                                                      var10000 = var20778;
                                                      var10001 = false;
                                                      break label154640;
                                                   }
                                                }

                                                try {
                                                   return var20895;
                                                } catch (Throwable var20777) {
                                                   var10000 = var20777;
                                                   var10001 = false;
                                                   break label154640;
                                                }
                                             }
                                          }

                                          var3 = var5;

                                          try {
                                             var20895 = this.newResult(HandshakeStatus.NEED_WRAP, 0, var5);
                                          } catch (Throwable var20831) {
                                             var10000 = var20831;
                                             var10001 = false;
                                             break label154652;
                                          }

                                          try {
                                             SSL.bioClearByteBuffer(this.networkBIO);
                                          } catch (Throwable var20772) {
                                             var10000 = var20772;
                                             var10001 = false;
                                             break label154640;
                                          }

                                          if (var12 == null) {
                                             try {
                                                var4.position(var4.position() + var5);
                                             } catch (Throwable var20771) {
                                                var10000 = var20771;
                                                var10001 = false;
                                                break label154640;
                                             }
                                          } else {
                                             try {
                                                var4.put(var12.internalNioBuffer(var12.readerIndex(), var5));
                                                var12.release();
                                             } catch (Throwable var20770) {
                                                var10000 = var20770;
                                                var10001 = false;
                                                break label154640;
                                             }
                                          }

                                          try {
                                             return var20895;
                                          } catch (Throwable var20769) {
                                             var10000 = var20769;
                                             var10001 = false;
                                             break label154640;
                                          }
                                       }

                                       var20897 = var10000;
                                       var2 = var3;
                                       break label154606;
                                    }

                                    var3 = var5;

                                    label154660: {
                                       label154690: {
                                          int var6;
                                          int var7;
                                          ByteBuffer var20901;
                                          label154662: {
                                             try {
                                                if (!this.jdkCompatibilityMode) {
                                                   break label154662;
                                                }
                                             } catch (Throwable var20878) {
                                                var10000 = var20878;
                                                var10001 = false;
                                                break label154660;
                                             }

                                             var6 = var2;
                                             var7 = 0;

                                             while(true) {
                                                if (var6 >= var11) {
                                                   var3 = var5;

                                                   try {
                                                      if (!this.isBytesAvailableEnoughForWrap(var4.remaining(), var7, 1)) {
                                                         break label154690;
                                                      }
                                                      break;
                                                   } catch (Throwable var20877) {
                                                      var10000 = var20877;
                                                      var10001 = false;
                                                      break label154660;
                                                   }
                                                }

                                                var20901 = var1[var6];
                                                if (var20901 == null) {
                                                   var3 = var5;

                                                   IllegalArgumentException var20900;
                                                   try {
                                                      var20900 = new IllegalArgumentException;
                                                   } catch (Throwable var20851) {
                                                      var10000 = var20851;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   var3 = var5;

                                                   StringBuilder var20903;
                                                   try {
                                                      var20903 = new StringBuilder;
                                                   } catch (Throwable var20850) {
                                                      var10000 = var20850;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      var20903.<init>();
                                                   } catch (Throwable var20849) {
                                                      var10000 = var20849;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      var20903.append("srcs[");
                                                   } catch (Throwable var20848) {
                                                      var10000 = var20848;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      var20903.append(var6);
                                                   } catch (Throwable var20847) {
                                                      var10000 = var20847;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      var20903.append("] is null");
                                                   } catch (Throwable var20846) {
                                                      var10000 = var20846;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      var20900.<init>(var20903.toString());
                                                   } catch (Throwable var20845) {
                                                      var10000 = var20845;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   var3 = var5;

                                                   try {
                                                      throw var20900;
                                                   } catch (Throwable var20785) {
                                                      var10000 = var20785;
                                                      var10001 = false;
                                                      break label154660;
                                                   }
                                                }

                                                var3 = var5;

                                                int var10;
                                                try {
                                                   var10 = MAX_PLAINTEXT_LENGTH;
                                                } catch (Throwable var20873) {
                                                   var10000 = var20873;
                                                   var10001 = false;
                                                   break label154660;
                                                }

                                                if (var7 == var10) {
                                                   var3 = var7;
                                                } else {
                                                   label154664: {
                                                      var3 = var5;

                                                      try {
                                                         var7 += var20901.remaining();
                                                      } catch (Throwable var20872) {
                                                         var10000 = var20872;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      if (var7 <= var10) {
                                                         var3 = var7;
                                                         if (var7 >= 0) {
                                                            break label154664;
                                                         }
                                                      }

                                                      var3 = var10;
                                                   }
                                                }

                                                ++var6;
                                                var7 = var3;
                                             }
                                          }

                                          var3 = var5;

                                          try {
                                             var6 = SSL.bioFlushByteBuffer(this.networkBIO);
                                          } catch (Throwable var20871) {
                                             var10000 = var20871;
                                             var10001 = false;
                                             break label154660;
                                          }

                                          var5 = var2;
                                          var2 = var6;
                                          var6 = var8;

                                          for(var7 = var9; var5 < var11; ++var5) {
                                             var20901 = var1[var5];
                                             var3 = var2;

                                             try {
                                                var8 = var20901.remaining();
                                             } catch (Throwable var20870) {
                                                var10000 = var20870;
                                                var10001 = false;
                                                break label154660;
                                             }

                                             if (var8 != 0) {
                                                var3 = var2;

                                                label154668: {
                                                   label154669: {
                                                      try {
                                                         if (!this.jdkCompatibilityMode) {
                                                            break label154669;
                                                         }
                                                      } catch (Throwable var20876) {
                                                         var10000 = var20876;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      var3 = var2;

                                                      try {
                                                         var8 = this.writePlaintextData(var20901, Math.min(var8, MAX_PLAINTEXT_LENGTH - var7));
                                                         break label154668;
                                                      } catch (Throwable var20869) {
                                                         var10000 = var20869;
                                                         var10001 = false;
                                                         break label154660;
                                                      }
                                                   }

                                                   var3 = var2;

                                                   try {
                                                      var9 = var4.remaining() - var2 - this.maxWrapOverhead;
                                                   } catch (Throwable var20868) {
                                                      var10000 = var20868;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   if (var9 <= 0) {
                                                      var3 = var2;

                                                      try {
                                                         var20895 = new SSLEngineResult(Status.BUFFER_OVERFLOW, this.getHandshakeStatus(), var7, var2);
                                                      } catch (Throwable var20820) {
                                                         var10000 = var20820;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      try {
                                                         SSL.bioClearByteBuffer(this.networkBIO);
                                                      } catch (Throwable var20793) {
                                                         var10000 = var20793;
                                                         var10001 = false;
                                                         break label154640;
                                                      }

                                                      if (var12 == null) {
                                                         try {
                                                            var4.position(var4.position() + var2);
                                                         } catch (Throwable var20792) {
                                                            var10000 = var20792;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      } else {
                                                         try {
                                                            var4.put(var12.internalNioBuffer(var12.readerIndex(), var2));
                                                            var12.release();
                                                         } catch (Throwable var20791) {
                                                            var10000 = var20791;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      }

                                                      try {
                                                         return var20895;
                                                      } catch (Throwable var20790) {
                                                         var10000 = var20790;
                                                         var10001 = false;
                                                         break label154640;
                                                      }
                                                   }

                                                   var3 = var2;

                                                   try {
                                                      var8 = this.writePlaintextData(var20901, Math.min(var8, var9));
                                                   } catch (Throwable var20867) {
                                                      var10000 = var20867;
                                                      var10001 = false;
                                                      break label154660;
                                                   }
                                                }

                                                if (var8 <= 0) {
                                                   var3 = var2;

                                                   try {
                                                      var5 = SSL.getError(this.ssl, var8);
                                                   } catch (Throwable var20864) {
                                                      var10000 = var20864;
                                                      var10001 = false;
                                                      break label154660;
                                                   }

                                                   var3 = var2;

                                                   label154673: {
                                                      try {
                                                         if (var5 != SSL.SSL_ERROR_ZERO_RETURN) {
                                                            break label154673;
                                                         }
                                                      } catch (Throwable var20863) {
                                                         var10000 = var20863;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      var3 = var2;

                                                      label154674: {
                                                         try {
                                                            if (!this.receivedShutdown) {
                                                               break label154674;
                                                            }
                                                         } catch (Throwable var20862) {
                                                            var10000 = var20862;
                                                            var10001 = false;
                                                            break label154660;
                                                         }

                                                         var3 = var2;

                                                         try {
                                                            var20895 = this.newResult(HandshakeStatus.NOT_HANDSHAKING, var7, var2);
                                                         } catch (Throwable var20821) {
                                                            var10000 = var20821;
                                                            var10001 = false;
                                                            break label154660;
                                                         }

                                                         try {
                                                            SSL.bioClearByteBuffer(this.networkBIO);
                                                         } catch (Throwable var20805) {
                                                            var10000 = var20805;
                                                            var10001 = false;
                                                            break label154640;
                                                         }

                                                         if (var12 == null) {
                                                            try {
                                                               var4.position(var4.position() + var2);
                                                            } catch (Throwable var20804) {
                                                               var10000 = var20804;
                                                               var10001 = false;
                                                               break label154640;
                                                            }
                                                         } else {
                                                            try {
                                                               var4.put(var12.internalNioBuffer(var12.readerIndex(), var2));
                                                               var12.release();
                                                            } catch (Throwable var20803) {
                                                               var10000 = var20803;
                                                               var10001 = false;
                                                               break label154640;
                                                            }
                                                         }

                                                         try {
                                                            return var20895;
                                                         } catch (Throwable var20802) {
                                                            var10000 = var20802;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      }

                                                      var3 = var2;

                                                      try {
                                                         this.closeAll();
                                                      } catch (Throwable var20861) {
                                                         var10000 = var20861;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      var3 = var2;

                                                      try {
                                                         var5 = SSL.bioLengthByteBuffer(this.networkBIO);
                                                      } catch (Throwable var20860) {
                                                         var10000 = var20860;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      var3 = var2 + (var6 - var5);
                                                      var2 = var3;

                                                      label154675: {
                                                         label154676: {
                                                            try {
                                                               if (var20902 != HandshakeStatus.FINISHED) {
                                                                  break label154676;
                                                               }
                                                            } catch (Throwable var20844) {
                                                               var10000 = var20844;
                                                               var10001 = false;
                                                               break label154584;
                                                            }

                                                            var2 = var3;

                                                            try {
                                                               var20898 = HandshakeStatus.FINISHED;
                                                               break label154675;
                                                            } catch (Throwable var20840) {
                                                               var10000 = var20840;
                                                               var10001 = false;
                                                               break label154584;
                                                            }
                                                         }

                                                         var2 = var3;

                                                         label154677: {
                                                            try {
                                                               if (var3 == var4.remaining()) {
                                                                  break label154677;
                                                               }
                                                            } catch (Throwable var20843) {
                                                               var10000 = var20843;
                                                               var10001 = false;
                                                               break label154584;
                                                            }

                                                            var2 = var3;

                                                            try {
                                                               var20898 = this.getHandshakeStatus(SSL.bioLengthNonApplication(this.networkBIO));
                                                               break label154675;
                                                            } catch (Throwable var20841) {
                                                               var10000 = var20841;
                                                               var10001 = false;
                                                               break label154584;
                                                            }
                                                         }

                                                         var2 = var3;

                                                         try {
                                                            var20898 = HandshakeStatus.NEED_WRAP;
                                                         } catch (Throwable var20842) {
                                                            var10000 = var20842;
                                                            var10001 = false;
                                                            break label154584;
                                                         }
                                                      }

                                                      var2 = var3;

                                                      try {
                                                         var20895 = this.newResult(this.mayFinishHandshake(var20898), var7, var3);
                                                      } catch (Throwable var20824) {
                                                         var10000 = var20824;
                                                         var10001 = false;
                                                         break label154584;
                                                      }

                                                      try {
                                                         SSL.bioClearByteBuffer(this.networkBIO);
                                                      } catch (Throwable var20801) {
                                                         var10000 = var20801;
                                                         var10001 = false;
                                                         break label154640;
                                                      }

                                                      if (var12 == null) {
                                                         try {
                                                            var4.position(var4.position() + var3);
                                                         } catch (Throwable var20800) {
                                                            var10000 = var20800;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      } else {
                                                         try {
                                                            var4.put(var12.internalNioBuffer(var12.readerIndex(), var3));
                                                            var12.release();
                                                         } catch (Throwable var20799) {
                                                            var10000 = var20799;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      }

                                                      try {
                                                         return var20895;
                                                      } catch (Throwable var20798) {
                                                         var10000 = var20798;
                                                         var10001 = false;
                                                         break label154640;
                                                      }
                                                   }

                                                   var3 = var2;

                                                   label154678: {
                                                      try {
                                                         if (var5 != SSL.SSL_ERROR_WANT_READ) {
                                                            break label154678;
                                                         }
                                                      } catch (Throwable var20853) {
                                                         var10000 = var20853;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      var3 = var2;

                                                      try {
                                                         var20895 = this.newResult(HandshakeStatus.NEED_UNWRAP, var7, var2);
                                                      } catch (Throwable var20823) {
                                                         var10000 = var20823;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      try {
                                                         SSL.bioClearByteBuffer(this.networkBIO);
                                                      } catch (Throwable var20809) {
                                                         var10000 = var20809;
                                                         var10001 = false;
                                                         break label154640;
                                                      }

                                                      if (var12 == null) {
                                                         try {
                                                            var4.position(var4.position() + var2);
                                                         } catch (Throwable var20808) {
                                                            var10000 = var20808;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      } else {
                                                         try {
                                                            var4.put(var12.internalNioBuffer(var12.readerIndex(), var2));
                                                            var12.release();
                                                         } catch (Throwable var20807) {
                                                            var10000 = var20807;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      }

                                                      try {
                                                         return var20895;
                                                      } catch (Throwable var20806) {
                                                         var10000 = var20806;
                                                         var10001 = false;
                                                         break label154640;
                                                      }
                                                   }

                                                   var3 = var2;

                                                   label154679: {
                                                      try {
                                                         if (var5 != SSL.SSL_ERROR_WANT_WRITE) {
                                                            break label154679;
                                                         }
                                                      } catch (Throwable var20852) {
                                                         var10000 = var20852;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      var3 = var2;

                                                      try {
                                                         var20895 = this.newResult(Status.BUFFER_OVERFLOW, var20902, var7, var2);
                                                      } catch (Throwable var20819) {
                                                         var10000 = var20819;
                                                         var10001 = false;
                                                         break label154660;
                                                      }

                                                      try {
                                                         SSL.bioClearByteBuffer(this.networkBIO);
                                                      } catch (Throwable var20813) {
                                                         var10000 = var20813;
                                                         var10001 = false;
                                                         break label154640;
                                                      }

                                                      if (var12 == null) {
                                                         try {
                                                            var4.position(var4.position() + var2);
                                                         } catch (Throwable var20812) {
                                                            var10000 = var20812;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      } else {
                                                         try {
                                                            var4.put(var12.internalNioBuffer(var12.readerIndex(), var2));
                                                            var12.release();
                                                         } catch (Throwable var20811) {
                                                            var10000 = var20811;
                                                            var10001 = false;
                                                            break label154640;
                                                         }
                                                      }

                                                      try {
                                                         return var20895;
                                                      } catch (Throwable var20810) {
                                                         var10000 = var20810;
                                                         var10001 = false;
                                                         break label154640;
                                                      }
                                                   }

                                                   var3 = var2;

                                                   try {
                                                      throw this.shutdownWithError("SSL_write");
                                                   } catch (Throwable var20814) {
                                                      var10000 = var20814;
                                                      var10001 = false;
                                                      break label154660;
                                                   }
                                                }

                                                var7 += var8;
                                                var3 = var2;

                                                try {
                                                   var8 = SSL.bioLengthByteBuffer(this.networkBIO);
                                                } catch (Throwable var20866) {
                                                   var10000 = var20866;
                                                   var10001 = false;
                                                   break label154660;
                                                }

                                                var3 = var6 - var8 + var2;
                                                var2 = var3;

                                                label154671: {
                                                   label154672: {
                                                      try {
                                                         if (this.jdkCompatibilityMode) {
                                                            break label154672;
                                                         }
                                                      } catch (Throwable var20875) {
                                                         var10000 = var20875;
                                                         var10001 = false;
                                                         break label154646;
                                                      }

                                                      var2 = var3;

                                                      try {
                                                         if (var3 != var4.remaining()) {
                                                            break label154671;
                                                         }
                                                      } catch (Throwable var20874) {
                                                         var10000 = var20874;
                                                         var10001 = false;
                                                         break label154646;
                                                      }
                                                   }

                                                   var2 = var3;

                                                   try {
                                                      var20895 = this.newResultMayFinishHandshake(var20902, var7, var3);
                                                   } catch (Throwable var20829) {
                                                      var10000 = var20829;
                                                      var10001 = false;
                                                      break label154646;
                                                   }

                                                   try {
                                                      SSL.bioClearByteBuffer(this.networkBIO);
                                                   } catch (Throwable var20797) {
                                                      var10000 = var20797;
                                                      var10001 = false;
                                                      break label154640;
                                                   }

                                                   if (var12 == null) {
                                                      try {
                                                         var4.position(var4.position() + var3);
                                                      } catch (Throwable var20796) {
                                                         var10000 = var20796;
                                                         var10001 = false;
                                                         break label154640;
                                                      }
                                                   } else {
                                                      try {
                                                         var4.put(var12.internalNioBuffer(var12.readerIndex(), var3));
                                                         var12.release();
                                                      } catch (Throwable var20795) {
                                                         var10000 = var20795;
                                                         var10001 = false;
                                                         break label154640;
                                                      }
                                                   }

                                                   try {
                                                      return var20895;
                                                   } catch (Throwable var20794) {
                                                      var10000 = var20794;
                                                      var10001 = false;
                                                      break label154640;
                                                   }
                                                }

                                                var2 = var3;
                                                var6 = var8;
                                             }
                                          }

                                          var3 = var2;

                                          try {
                                             var20895 = this.newResultMayFinishHandshake(var20902, var7, var2);
                                          } catch (Throwable var20835) {
                                             var10000 = var20835;
                                             var10001 = false;
                                             break label154660;
                                          }

                                          try {
                                             SSL.bioClearByteBuffer(this.networkBIO);
                                          } catch (Throwable var20818) {
                                             var10000 = var20818;
                                             var10001 = false;
                                             break label154640;
                                          }

                                          if (var12 == null) {
                                             try {
                                                var4.position(var4.position() + var2);
                                             } catch (Throwable var20817) {
                                                var10000 = var20817;
                                                var10001 = false;
                                                break label154640;
                                             }
                                          } else {
                                             try {
                                                var4.put(var12.internalNioBuffer(var12.readerIndex(), var2));
                                                var12.release();
                                             } catch (Throwable var20816) {
                                                var10000 = var20816;
                                                var10001 = false;
                                                break label154640;
                                             }
                                          }

                                          try {
                                             return var20895;
                                          } catch (Throwable var20815) {
                                             var10000 = var20815;
                                             var10001 = false;
                                             break label154640;
                                          }
                                       }

                                       var3 = var5;

                                       try {
                                          var20895 = new SSLEngineResult(Status.BUFFER_OVERFLOW, this.getHandshakeStatus(), 0, 0);
                                       } catch (Throwable var20822) {
                                          var10000 = var20822;
                                          var10001 = false;
                                          break label154660;
                                       }

                                       try {
                                          SSL.bioClearByteBuffer(this.networkBIO);
                                       } catch (Throwable var20789) {
                                          var10000 = var20789;
                                          var10001 = false;
                                          break label154640;
                                       }

                                       if (var12 == null) {
                                          try {
                                             var4.position(var4.position() + var5);
                                          } catch (Throwable var20788) {
                                             var10000 = var20788;
                                             var10001 = false;
                                             break label154640;
                                          }
                                       } else {
                                          try {
                                             var4.put(var12.internalNioBuffer(var12.readerIndex(), var5));
                                             var12.release();
                                          } catch (Throwable var20787) {
                                             var10000 = var20787;
                                             var10001 = false;
                                             break label154640;
                                          }
                                       }

                                       try {
                                          return var20895;
                                       } catch (Throwable var20786) {
                                          var10000 = var20786;
                                          var10001 = false;
                                          break label154640;
                                       }
                                    }

                                    var20897 = var10000;
                                    var2 = var3;
                                    break label154606;
                                 }

                                 var20897 = var10000;
                                 break label154606;
                              }

                              var20897 = var10000;
                              break label154606;
                           }

                           var20897 = var10000;
                           var12 = var13;
                           var2 = var20896;
                        }

                        try {
                           SSL.bioClearByteBuffer(this.networkBIO);
                        } catch (Throwable var20755) {
                           var10000 = var20755;
                           var10001 = false;
                           break label154640;
                        }

                        if (var12 != null) {
                           try {
                              var4.put(var12.internalNioBuffer(var12.readerIndex(), var2));
                              var12.release();
                           } catch (Throwable var20754) {
                              var10000 = var20754;
                              var10001 = false;
                              break label154640;
                           }
                        } else {
                           try {
                              var4.position(var4.position() + var2);
                           } catch (Throwable var20753) {
                              var10000 = var20753;
                              var10001 = false;
                              break label154640;
                           }
                        }

                        label154058:
                        try {
                           throw var20897;
                        } catch (Throwable var20752) {
                           var10000 = var20752;
                           var10001 = false;
                           break label154058;
                        }
                     }

                     while(true) {
                        var20897 = var10000;

                        try {
                           throw var20897;
                        } catch (Throwable var20751) {
                           var10000 = var20751;
                           var10001 = false;
                           continue;
                        }
                     }
                  }

                  throw new ReadOnlyBufferException();
               }
            }

            StringBuilder var20899 = new StringBuilder();
            var20899.append("offset: ");
            var20899.append(var2);
            var20899.append(", length: ");
            var20899.append(var3);
            var20899.append(" (expected: offset <= offset + length <= srcs.length (");
            var20899.append(var1.length);
            var20899.append("))");
            throw new IndexOutOfBoundsException(var20899.toString());
         }
      } else {
         throw new IllegalArgumentException("srcs is null");
      }
   }

   private static enum HandshakeState {
      private static final HandshakeState[] $VALUES;
      FINISHED,
      NOT_STARTED,
      STARTED_EXPLICITLY,
      STARTED_IMPLICITLY;

      static {
         HandshakeState var1 = new HandshakeState("NOT_STARTED", 0);
         NOT_STARTED = var1;
         HandshakeState var3 = new HandshakeState("STARTED_IMPLICITLY", 1);
         STARTED_IMPLICITLY = var3;
         HandshakeState var2 = new HandshakeState("STARTED_EXPLICITLY", 2);
         STARTED_EXPLICITLY = var2;
         HandshakeState var0 = new HandshakeState("FINISHED", 3);
         FINISHED = var0;
         $VALUES = new HandshakeState[]{var1, var3, var2, var0};
      }
   }

   private final class OpenSslSession implements SSLSession {
      static final boolean $assertionsDisabled = false;
      private volatile int applicationBufferSize;
      private String cipher;
      private long creationTime;
      private byte[] id;
      private Certificate[] peerCerts;
      private String protocol;
      private final OpenSslSessionContext sessionContext;
      final ReferenceCountedOpenSslEngine this$0;
      private Map<String, Object> values;
      private X509Certificate[] x509PeerCerts;

      OpenSslSession(ReferenceCountedOpenSslEngine var1, OpenSslSessionContext var2) {
         this.this$0 = var1;
         this.applicationBufferSize = ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH;
         this.sessionContext = var2;
      }

      private void initCerts(byte[][] var1, int var2) {
         for(int var3 = 0; var3 < var1.length; ++var3) {
            int var4 = var2 + var3;
            this.peerCerts[var4] = new OpenSslX509Certificate(var1[var3]);
            this.x509PeerCerts[var4] = new OpenSslJavaxX509Certificate(var1[var3]);
         }

      }

      private void initPeerCerts() {
         byte[][] var1 = SSL.getPeerCertChain(this.this$0.ssl);
         if (this.this$0.clientMode) {
            if (ReferenceCountedOpenSslEngine.isEmpty((Object[])var1)) {
               this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
               this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
            } else {
               this.peerCerts = new Certificate[var1.length];
               this.x509PeerCerts = new X509Certificate[var1.length];
               this.initCerts(var1, 0);
            }
         } else {
            byte[] var2 = SSL.getPeerCertificate(this.this$0.ssl);
            if (ReferenceCountedOpenSslEngine.isEmpty(var2)) {
               this.peerCerts = EmptyArrays.EMPTY_CERTIFICATES;
               this.x509PeerCerts = EmptyArrays.EMPTY_JAVAX_X509_CERTIFICATES;
            } else if (ReferenceCountedOpenSslEngine.isEmpty((Object[])var1)) {
               this.peerCerts = new Certificate[]{new OpenSslX509Certificate(var2)};
               this.x509PeerCerts = new X509Certificate[]{new OpenSslJavaxX509Certificate(var2)};
            } else {
               Certificate[] var3 = new Certificate[var1.length + 1];
               this.peerCerts = var3;
               this.x509PeerCerts = new X509Certificate[var1.length + 1];
               var3[0] = new OpenSslX509Certificate(var2);
               this.x509PeerCerts[0] = new OpenSslJavaxX509Certificate(var2);
               this.initCerts(var1, 1);
            }
         }

      }

      private void notifyUnbound(Object var1, String var2) {
         if (var1 instanceof SSLSessionBindingListener) {
            ((SSLSessionBindingListener)var1).valueUnbound(new SSLSessionBindingEvent(this, var2));
         }

      }

      private String selectApplicationProtocol(List<String> var1, ApplicationProtocolConfig.SelectedListenerFailureBehavior var2, String var3) throws SSLException {
         if (var2 == ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT) {
            return var3;
         } else {
            int var4 = var1.size();
            if (var1.contains(var3)) {
               return var3;
            } else if (var2 == ApplicationProtocolConfig.SelectedListenerFailureBehavior.CHOOSE_MY_LAST_PROTOCOL) {
               return (String)var1.get(var4 - 1);
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("unknown protocol ");
               var5.append(var3);
               throw new SSLException(var5.toString());
            }
         }
      }

      private void selectApplicationProtocol() throws SSLException {
         ApplicationProtocolConfig.SelectedListenerFailureBehavior var4 = this.this$0.apn.selectedListenerFailureBehavior();
         List var5 = this.this$0.apn.protocols();
         int var1 = null.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[this.this$0.apn.protocol().ordinal()];
         if (var1 != 1) {
            String var2;
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     throw new Error();
                  }

                  String var3 = SSL.getAlpnSelected(this.this$0.ssl);
                  var2 = var3;
                  if (var3 == null) {
                     var2 = SSL.getNextProtoNegotiated(this.this$0.ssl);
                  }

                  if (var2 != null) {
                     this.this$0.applicationProtocol = this.selectApplicationProtocol(var5, var4, var2);
                  }
               } else {
                  var2 = SSL.getNextProtoNegotiated(this.this$0.ssl);
                  if (var2 != null) {
                     this.this$0.applicationProtocol = this.selectApplicationProtocol(var5, var4, var2);
                  }
               }
            } else {
               var2 = SSL.getAlpnSelected(this.this$0.ssl);
               if (var2 != null) {
                  this.this$0.applicationProtocol = this.selectApplicationProtocol(var5, var4, var2);
               }
            }
         }

      }

      public int getApplicationBufferSize() {
         return this.applicationBufferSize;
      }

      public String getCipherSuite() {
         ReferenceCountedOpenSslEngine var1 = this.this$0;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label164: {
            String var2;
            try {
               var2 = this.cipher;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label164;
            }

            if (var2 == null) {
               label158:
               try {
                  return "SSL_NULL_WITH_NULL_NULL";
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label158;
               }
            } else {
               label160:
               try {
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label160;
               }
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public long getCreationTime() {
         ReferenceCountedOpenSslEngine var1 = this.this$0;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label139: {
            try {
               if (this.creationTime == 0L && !this.this$0.isDestroyed()) {
                  this.creationTime = SSL.getTime(this.this$0.ssl) * 1000L;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label139;
            }

            label136:
            try {
               return this.creationTime;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label136;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public byte[] getId() {
         ReferenceCountedOpenSslEngine var1 = this.this$0;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label164: {
            byte[] var2;
            try {
               var2 = this.id;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label164;
            }

            if (var2 == null) {
               label158:
               try {
                  var2 = EmptyArrays.EMPTY_BYTES;
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label158;
               }
            } else {
               label160:
               try {
                  var2 = (byte[])var2.clone();
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label160;
               }
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public long getLastAccessedTime() {
         long var3 = this.this$0.lastAccessed;
         long var1 = var3;
         if (var3 == -1L) {
            var1 = this.getCreationTime();
         }

         return var1;
      }

      public Certificate[] getLocalCertificates() {
         return this.this$0.localCerts == null ? null : (Certificate[])this.this$0.localCerts.clone();
      }

      public Principal getLocalPrincipal() {
         Certificate[] var1 = this.this$0.localCerts;
         return var1 != null && var1.length != 0 ? ((java.security.cert.X509Certificate)var1[0]).getIssuerX500Principal() : null;
      }

      public int getPacketBufferSize() {
         return this.this$0.maxEncryptedPacketLength();
      }

      public X509Certificate[] getPeerCertificateChain() throws SSLPeerUnverifiedException {
         ReferenceCountedOpenSslEngine var1 = this.this$0;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (!ReferenceCountedOpenSslEngine.isEmpty((Object[])this.x509PeerCerts)) {
                  X509Certificate[] var16 = (X509Certificate[])this.x509PeerCerts.clone();
                  return var16;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label116:
            try {
               SSLPeerUnverifiedException var15 = new SSLPeerUnverifiedException("peer not verified");
               throw var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label116;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public Certificate[] getPeerCertificates() throws SSLPeerUnverifiedException {
         ReferenceCountedOpenSslEngine var1 = this.this$0;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (!ReferenceCountedOpenSslEngine.isEmpty((Object[])this.peerCerts)) {
                  Certificate[] var16 = (Certificate[])this.peerCerts.clone();
                  return var16;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label116:
            try {
               SSLPeerUnverifiedException var15 = new SSLPeerUnverifiedException("peer not verified");
               throw var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label116;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public String getPeerHost() {
         return this.this$0.getPeerHost();
      }

      public int getPeerPort() {
         return this.this$0.getPeerPort();
      }

      public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
         return ((java.security.cert.X509Certificate)this.getPeerCertificates()[0]).getSubjectX500Principal();
      }

      public String getProtocol() {
         String var2 = this.protocol;
         String var1 = var2;
         if (var2 == null) {
            ReferenceCountedOpenSslEngine var16 = this.this$0;
            synchronized(var16){}

            Throwable var10000;
            boolean var10001;
            label174: {
               label166: {
                  try {
                     if (!this.this$0.isDestroyed()) {
                        var1 = SSL.getVersion(this.this$0.ssl);
                        break label166;
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label174;
                  }

                  var1 = "";
               }

               label158:
               try {
                  return var1;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label158;
               }
            }

            while(true) {
               Throwable var15 = var10000;

               try {
                  throw var15;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  continue;
               }
            }
         } else {
            return var1;
         }
      }

      public SSLSessionContext getSessionContext() {
         return this.sessionContext;
      }

      public Object getValue(String var1) {
         Objects.requireNonNull(var1, "name");
         Map var2 = this.values;
         return var2 == null ? null : var2.get(var1);
      }

      public String[] getValueNames() {
         Map var1 = this.values;
         return var1 != null && !var1.isEmpty() ? (String[])var1.keySet().toArray(new String[var1.size()]) : EmptyArrays.EMPTY_STRINGS;
      }

      void handshakeFinished() throws SSLException {
         ReferenceCountedOpenSslEngine var1 = this.this$0;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (!this.this$0.isDestroyed()) {
                  this.id = SSL.getSessionId(this.this$0.ssl);
                  ReferenceCountedOpenSslEngine var16 = this.this$0;
                  this.cipher = var16.toJavaCipherSuite(SSL.getCipherForSSL(var16.ssl));
                  this.protocol = SSL.getVersion(this.this$0.ssl);
                  this.initPeerCerts();
                  this.selectApplicationProtocol();
                  this.this$0.calculateMaxWrapOverhead();
                  this.this$0.handshakeState = ReferenceCountedOpenSslEngine.HandshakeState.FINISHED;
                  return;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label116:
            try {
               SSLException var15 = new SSLException("Already closed");
               throw var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label116;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public void invalidate() {
         ReferenceCountedOpenSslEngine var1 = this.this$0;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (!this.this$0.isDestroyed()) {
                  SSL.setTimeout(this.this$0.ssl, 0L);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public boolean isValid() {
         ReferenceCountedOpenSslEngine var4 = this.this$0;
         synchronized(var4){}

         Throwable var10000;
         boolean var10001;
         label251: {
            boolean var2;
            try {
               var2 = this.this$0.isDestroyed();
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label251;
            }

            boolean var1 = false;
            if (!var2) {
               label245: {
                  label244: {
                     try {
                        if (System.currentTimeMillis() - SSL.getTimeout(this.this$0.ssl) * 1000L >= SSL.getTime(this.this$0.ssl) * 1000L) {
                           break label244;
                        }
                     } catch (Throwable var32) {
                        var10000 = var32;
                        var10001 = false;
                        break label245;
                     }

                     var1 = true;
                  }

                  label239:
                  try {
                     return var1;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label239;
                  }
               }
            } else {
               label247:
               try {
                  return false;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label247;
               }
            }
         }

         while(true) {
            Throwable var3 = var10000;

            try {
               throw var3;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               continue;
            }
         }
      }

      public void putValue(String var1, Object var2) {
         Objects.requireNonNull(var1, "name");
         Objects.requireNonNull(var2, "value");
         Map var4 = this.values;
         Object var3 = var4;
         if (var4 == null) {
            var3 = new HashMap(2);
            this.values = (Map)var3;
         }

         var3 = ((Map)var3).put(var1, var2);
         if (var2 instanceof SSLSessionBindingListener) {
            ((SSLSessionBindingListener)var2).valueBound(new SSLSessionBindingEvent(this, var1));
         }

         this.notifyUnbound(var3, var1);
      }

      public void removeValue(String var1) {
         Objects.requireNonNull(var1, "name");
         Map var2 = this.values;
         if (var2 != null) {
            this.notifyUnbound(var2.remove(var1), var1);
         }
      }

      void tryExpandApplicationBufferSize(int var1) {
         if (var1 > ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH && this.applicationBufferSize != ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE) {
            this.applicationBufferSize = ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE;
         }

      }
   }
}
