package io.netty.handler.ssl;

import java.nio.ByteBuffer;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;

class JdkSslEngine extends SSLEngine implements ApplicationProtocolAccessor {
   private volatile String applicationProtocol;
   private final SSLEngine engine;

   JdkSslEngine(SSLEngine var1) {
      this.engine = var1;
   }

   public void beginHandshake() throws SSLException {
      this.engine.beginHandshake();
   }

   public void closeInbound() throws SSLException {
      this.engine.closeInbound();
   }

   public void closeOutbound() {
      this.engine.closeOutbound();
   }

   public Runnable getDelegatedTask() {
      return this.engine.getDelegatedTask();
   }

   public boolean getEnableSessionCreation() {
      return this.engine.getEnableSessionCreation();
   }

   public String[] getEnabledCipherSuites() {
      return this.engine.getEnabledCipherSuites();
   }

   public String[] getEnabledProtocols() {
      return this.engine.getEnabledProtocols();
   }

   public SSLSession getHandshakeSession() {
      return this.engine.getHandshakeSession();
   }

   public SSLEngineResult.HandshakeStatus getHandshakeStatus() {
      return this.engine.getHandshakeStatus();
   }

   public boolean getNeedClientAuth() {
      return this.engine.getNeedClientAuth();
   }

   public String getNegotiatedApplicationProtocol() {
      return this.applicationProtocol;
   }

   public String getPeerHost() {
      return this.engine.getPeerHost();
   }

   public int getPeerPort() {
      return this.engine.getPeerPort();
   }

   public SSLParameters getSSLParameters() {
      return this.engine.getSSLParameters();
   }

   public SSLSession getSession() {
      return this.engine.getSession();
   }

   public String[] getSupportedCipherSuites() {
      return this.engine.getSupportedCipherSuites();
   }

   public String[] getSupportedProtocols() {
      return this.engine.getSupportedProtocols();
   }

   public boolean getUseClientMode() {
      return this.engine.getUseClientMode();
   }

   public boolean getWantClientAuth() {
      return this.engine.getWantClientAuth();
   }

   public SSLEngine getWrappedEngine() {
      return this.engine;
   }

   public boolean isInboundDone() {
      return this.engine.isInboundDone();
   }

   public boolean isOutboundDone() {
      return this.engine.isOutboundDone();
   }

   public void setEnableSessionCreation(boolean var1) {
      this.engine.setEnableSessionCreation(var1);
   }

   public void setEnabledCipherSuites(String[] var1) {
      this.engine.setEnabledCipherSuites(var1);
   }

   public void setEnabledProtocols(String[] var1) {
      this.engine.setEnabledProtocols(var1);
   }

   public void setNeedClientAuth(boolean var1) {
      this.engine.setNeedClientAuth(var1);
   }

   void setNegotiatedApplicationProtocol(String var1) {
      this.applicationProtocol = var1;
   }

   public void setSSLParameters(SSLParameters var1) {
      this.engine.setSSLParameters(var1);
   }

   public void setUseClientMode(boolean var1) {
      this.engine.setUseClientMode(var1);
   }

   public void setWantClientAuth(boolean var1) {
      this.engine.setWantClientAuth(var1);
   }

   public SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer var2) throws SSLException {
      return this.engine.unwrap(var1, var2);
   }

   public SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer[] var2) throws SSLException {
      return this.engine.unwrap(var1, var2);
   }

   public SSLEngineResult unwrap(ByteBuffer var1, ByteBuffer[] var2, int var3, int var4) throws SSLException {
      return this.engine.unwrap(var1, var2, var3, var4);
   }

   public SSLEngineResult wrap(ByteBuffer var1, ByteBuffer var2) throws SSLException {
      return this.engine.wrap(var1, var2);
   }

   public SSLEngineResult wrap(ByteBuffer[] var1, int var2, int var3, ByteBuffer var4) throws SSLException {
      return this.engine.wrap(var1, var2, var3, var4);
   }

   public SSLEngineResult wrap(ByteBuffer[] var1, ByteBuffer var2) throws SSLException {
      return this.engine.wrap(var1, var2);
   }
}
