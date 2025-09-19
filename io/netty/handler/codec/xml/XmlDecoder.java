package io.netty.handler.codec.xml;

import com.fasterxml.aalto.AsyncByteArrayFeeder;
import com.fasterxml.aalto.AsyncXMLInputFactory;
import com.fasterxml.aalto.AsyncXMLStreamReader;
import com.fasterxml.aalto.stax.InputFactoryImpl;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;
import javax.xml.stream.XMLStreamException;

public class XmlDecoder extends ByteToMessageDecoder {
   private static final XmlDocumentEnd XML_DOCUMENT_END;
   private static final AsyncXMLInputFactory XML_INPUT_FACTORY = new InputFactoryImpl();
   private final AsyncByteArrayFeeder streamFeeder;
   private final AsyncXMLStreamReader<AsyncByteArrayFeeder> streamReader;

   static {
      XML_DOCUMENT_END = XmlDocumentEnd.INSTANCE;
   }

   public XmlDecoder() {
      AsyncXMLStreamReader var1 = XML_INPUT_FACTORY.createAsyncForByteArray();
      this.streamReader = var1;
      this.streamFeeder = (AsyncByteArrayFeeder)var1.getInputFeeder();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var4 = var2.readableBytes();
      byte[] var6 = new byte[var4];
      var2.readBytes(var6);

      try {
         this.streamFeeder.feedInput(var6, 0, var4);
      } catch (XMLStreamException var5) {
         var2.skipBytes(var2.readableBytes());
         throw var5;
      }

      while(true) {
         while(!this.streamFeeder.needMoreInput()) {
            switch (this.streamReader.next()) {
               case 1:
                  XmlElementStart var8 = new XmlElementStart(this.streamReader.getLocalName(), this.streamReader.getName().getNamespaceURI(), this.streamReader.getPrefix());

                  for(var4 = 0; var4 < this.streamReader.getAttributeCount(); ++var4) {
                     XmlAttribute var10 = new XmlAttribute(this.streamReader.getAttributeType(var4), this.streamReader.getAttributeLocalName(var4), this.streamReader.getAttributePrefix(var4), this.streamReader.getAttributeNamespace(var4), this.streamReader.getAttributeValue(var4));
                     var8.attributes().add(var10);
                  }

                  for(var4 = 0; var4 < this.streamReader.getNamespaceCount(); ++var4) {
                     XmlNamespace var11 = new XmlNamespace(this.streamReader.getNamespacePrefix(var4), this.streamReader.getNamespaceURI(var4));
                     var8.namespaces().add(var11);
                  }

                  var3.add(var8);
                  break;
               case 2:
                  XmlElementEnd var9 = new XmlElementEnd(this.streamReader.getLocalName(), this.streamReader.getName().getNamespaceURI(), this.streamReader.getPrefix());

                  for(var4 = 0; var4 < this.streamReader.getNamespaceCount(); ++var4) {
                     XmlNamespace var7 = new XmlNamespace(this.streamReader.getNamespacePrefix(var4), this.streamReader.getNamespaceURI(var4));
                     var9.namespaces().add(var7);
                  }

                  var3.add(var9);
                  break;
               case 3:
                  var3.add(new XmlProcessingInstruction(this.streamReader.getPIData(), this.streamReader.getPITarget()));
                  break;
               case 4:
                  var3.add(new XmlCharacters(this.streamReader.getText()));
                  break;
               case 5:
                  var3.add(new XmlComment(this.streamReader.getText()));
                  break;
               case 6:
                  var3.add(new XmlSpace(this.streamReader.getText()));
                  break;
               case 7:
                  var3.add(new XmlDocumentStart(this.streamReader.getEncoding(), this.streamReader.getVersion(), this.streamReader.isStandalone(), this.streamReader.getCharacterEncodingScheme()));
                  break;
               case 8:
                  var3.add(XML_DOCUMENT_END);
                  break;
               case 9:
                  var3.add(new XmlEntityReference(this.streamReader.getLocalName(), this.streamReader.getText()));
               case 10:
               default:
                  break;
               case 11:
                  var3.add(new XmlDTD(this.streamReader.getText()));
                  break;
               case 12:
                  var3.add(new XmlCdata(this.streamReader.getText()));
            }
         }

         return;
      }
   }
}
