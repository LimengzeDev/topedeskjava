package io.netty.handler.codec.stomp;

import io.netty.handler.codec.Headers;
import io.netty.util.AsciiString;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public interface StompHeaders extends Headers<CharSequence, CharSequence, StompHeaders> {
   AsciiString ACCEPT_VERSION = AsciiString.cached("accept-version");
   AsciiString ACK = AsciiString.cached("ack");
   AsciiString CONTENT_LENGTH = AsciiString.cached("content-length");
   AsciiString CONTENT_TYPE = AsciiString.cached("content-type");
   AsciiString DESTINATION = AsciiString.cached("destination");
   AsciiString HEART_BEAT = AsciiString.cached("heart-beat");
   AsciiString HOST = AsciiString.cached("host");
   AsciiString ID = AsciiString.cached("id");
   AsciiString LOGIN = AsciiString.cached("login");
   AsciiString MESSAGE = AsciiString.cached("message");
   AsciiString MESSAGE_ID = AsciiString.cached("message-id");
   AsciiString PASSCODE = AsciiString.cached("passcode");
   AsciiString RECEIPT = AsciiString.cached("receipt");
   AsciiString RECEIPT_ID = AsciiString.cached("receipt-id");
   AsciiString SERVER = AsciiString.cached("server");
   AsciiString SESSION = AsciiString.cached("session");
   AsciiString SUBSCRIPTION = AsciiString.cached("subscription");
   AsciiString TRANSACTION = AsciiString.cached("transaction");
   AsciiString VERSION = AsciiString.cached("version");

   boolean contains(CharSequence var1, CharSequence var2, boolean var3);

   List<String> getAllAsString(CharSequence var1);

   String getAsString(CharSequence var1);

   Iterator<Map.Entry<String, String>> iteratorAsString();
}
