package org.eclipse.paho.client.mqttv3.internal.websocket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class WebSocketHandshake {
   private static final String ACCEPT_SALT = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
   private static final String EMPTY = "";
   private static final String HTTP_HEADER_CONNECTION = "connection";
   private static final String HTTP_HEADER_CONNECTION_VALUE = "upgrade";
   private static final String HTTP_HEADER_SEC_WEBSOCKET_ACCEPT = "sec-websocket-accept";
   private static final String HTTP_HEADER_SEC_WEBSOCKET_PROTOCOL = "sec-websocket-protocol";
   private static final String HTTP_HEADER_UPGRADE = "upgrade";
   private static final String HTTP_HEADER_UPGRADE_WEBSOCKET = "websocket";
   private static final String LINE_SEPARATOR = "\r\n";
   private static final String SHA1_PROTOCOL = "SHA1";
   String host;
   InputStream input;
   OutputStream output;
   int port;
   String uri;

   public WebSocketHandshake(InputStream var1, OutputStream var2, String var3, String var4, int var5) {
      this.input = var1;
      this.output = var2;
      this.uri = var3;
      this.host = var4;
      this.port = var5;
   }

   private Map getHeaders(ArrayList var1) {
      HashMap var4 = new HashMap();

      for(int var2 = 1; var2 < var1.size(); ++var2) {
         String[] var3 = ((String)var1.get(var2)).split(":");
         var4.put(var3[0].toLowerCase(), var3[1]);
      }

      return var4;
   }

   private void receiveHandshakeResponse(String var1) throws IOException {
      BufferedReader var3 = new BufferedReader(new InputStreamReader(this.input));
      ArrayList var4 = new ArrayList();
      String var2 = var3.readLine();
      if (var2 == null) {
         throw new IOException("WebSocket Response header: Invalid response from Server, It may not support WebSockets.");
      } else {
         while(!var2.equals("")) {
            var4.add(var2);
            var2 = var3.readLine();
         }

         Map var7 = this.getHeaders(var4);
         String var8 = (String)var7.get("connection");
         if (var8 != null && !var8.equalsIgnoreCase("upgrade")) {
            var8 = (String)var7.get("upgrade");
            if (var8 != null && var8.toLowerCase().contains("websocket")) {
               if ((String)var7.get("sec-websocket-protocol") != null) {
                  if (var7.containsKey("sec-websocket-accept")) {
                     try {
                        this.verifyWebSocketKey(var1, (String)var7.get("sec-websocket-accept"));
                     } catch (NoSuchAlgorithmException var5) {
                        throw new IOException(var5.getMessage());
                     } catch (HandshakeFailedException var6) {
                        throw new IOException("WebSocket Response header: Incorrect Sec-WebSocket-Key");
                     }
                  } else {
                     throw new IOException("WebSocket Response header: Missing Sec-WebSocket-Accept");
                  }
               } else {
                  throw new IOException("WebSocket Response header: empty sec-websocket-protocol");
               }
            } else {
               throw new IOException("WebSocket Response header: Incorrect upgrade.");
            }
         } else {
            throw new IOException("WebSocket Response header: Incorrect connection header");
         }
      }
   }

   private void sendHandshakeRequest(String var1) throws IOException {
      String var4 = "/mqtt";

      URISyntaxException var10000;
      label102: {
         URI var5;
         boolean var10001;
         try {
            var5 = new URI(this.uri);
         } catch (URISyntaxException var17) {
            var10000 = var17;
            var10001 = false;
            break label102;
         }

         String var3 = var4;

         StringBuilder var20;
         label101: {
            try {
               if (var5.getRawPath() == null) {
                  break label101;
               }
            } catch (URISyntaxException var16) {
               var10000 = var16;
               var10001 = false;
               break label102;
            }

            var3 = var4;

            try {
               if (var5.getRawPath().isEmpty()) {
                  break label101;
               }

               var4 = var5.getRawPath();
            } catch (URISyntaxException var15) {
               var10000 = var15;
               var10001 = false;
               break label102;
            }

            var3 = var4;

            try {
               if (var5.getRawQuery() == null) {
                  break label101;
               }
            } catch (URISyntaxException var14) {
               var10000 = var14;
               var10001 = false;
               break label102;
            }

            var3 = var4;

            try {
               if (!var5.getRawQuery().isEmpty()) {
                  var20 = new StringBuilder(String.valueOf(var4));
                  var20.append("?");
                  var20.append(var5.getRawQuery());
                  var3 = var20.toString();
               }
            } catch (URISyntaxException var13) {
               var10000 = var13;
               var10001 = false;
               break label102;
            }
         }

         int var2;
         PrintWriter var21;
         try {
            var21 = new PrintWriter(this.output);
            StringBuilder var6 = new StringBuilder("GET ");
            var6.append(var3);
            var6.append(" HTTP/1.1");
            var6.append("\r\n");
            var21.print(var6.toString());
            var2 = this.port;
         } catch (URISyntaxException var12) {
            var10000 = var12;
            var10001 = false;
            break label102;
         }

         if (var2 != 80 && var2 != 443) {
            try {
               var20 = new StringBuilder("Host: ");
               var20.append(this.host);
               var20.append(":");
               var20.append(this.port);
               var20.append("\r\n");
               var21.print(var20.toString());
            } catch (URISyntaxException var11) {
               var10000 = var11;
               var10001 = false;
               break label102;
            }
         } else {
            try {
               var20 = new StringBuilder("Host: ");
               var20.append(this.host);
               var20.append("\r\n");
               var21.print(var20.toString());
            } catch (URISyntaxException var10) {
               var10000 = var10;
               var10001 = false;
               break label102;
            }
         }

         try {
            var21.print("Upgrade: websocket\r\n");
            var21.print("Connection: Upgrade\r\n");
            var20 = new StringBuilder("Sec-WebSocket-Key: ");
            var20.append(var1);
            var20.append("\r\n");
            var21.print(var20.toString());
            var21.print("Sec-WebSocket-Protocol: mqtt\r\n");
            var21.print("Sec-WebSocket-Version: 13\r\n");
            var3 = var5.getUserInfo();
         } catch (URISyntaxException var9) {
            var10000 = var9;
            var10001 = false;
            break label102;
         }

         if (var3 != null) {
            try {
               StringBuilder var18 = new StringBuilder("Authorization: Basic ");
               var18.append(Base64.encode(var3));
               var18.append("\r\n");
               var21.print(var18.toString());
            } catch (URISyntaxException var8) {
               var10000 = var8;
               var10001 = false;
               break label102;
            }
         }

         try {
            var21.print("\r\n");
            var21.flush();
            return;
         } catch (URISyntaxException var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      URISyntaxException var19 = var10000;
      throw new IllegalStateException(var19.getMessage());
   }

   private byte[] sha1(String var1) throws NoSuchAlgorithmException {
      return MessageDigest.getInstance("SHA1").digest(var1.getBytes());
   }

   private void verifyWebSocketKey(String var1, String var2) throws NoSuchAlgorithmException, HandshakeFailedException {
      StringBuilder var3 = new StringBuilder(String.valueOf(var1));
      var3.append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
      if (!Base64.encodeBytes(this.sha1(var3.toString())).trim().equals(var2.trim())) {
         throw new HandshakeFailedException();
      }
   }

   public void execute() throws IOException {
      byte[] var1 = new byte[16];
      System.arraycopy(UUID.randomUUID().toString().getBytes(), 0, var1, 0, 16);
      String var2 = Base64.encodeBytes(var1);
      this.sendHandshakeRequest(var2);
      this.receiveHandshakeResponse(var2);
   }
}
