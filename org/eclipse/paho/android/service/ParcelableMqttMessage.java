package org.eclipse.paho.android.service;

import android.os.Parcel;
import android.os.Parcelable;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class ParcelableMqttMessage extends MqttMessage implements Parcelable {
   public static final Parcelable.Creator<ParcelableMqttMessage> CREATOR = new Parcelable.Creator<ParcelableMqttMessage>() {
      public ParcelableMqttMessage createFromParcel(Parcel var1) {
         return new ParcelableMqttMessage(var1);
      }

      public ParcelableMqttMessage[] newArray(int var1) {
         return new ParcelableMqttMessage[var1];
      }
   };
   String messageId = null;

   ParcelableMqttMessage(Parcel var1) {
      super(var1.createByteArray());
      this.setQos(var1.readInt());
      boolean[] var2 = var1.createBooleanArray();
      this.setRetained(var2[0]);
      this.setDuplicate(var2[1]);
      this.messageId = var1.readString();
   }

   ParcelableMqttMessage(MqttMessage var1) {
      super(var1.getPayload());
      this.setQos(var1.getQos());
      this.setRetained(var1.isRetained());
      this.setDuplicate(var1.isDuplicate());
   }

   public int describeContents() {
      return 0;
   }

   public String getMessageId() {
      return this.messageId;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeByteArray(this.getPayload());
      var1.writeInt(this.getQos());
      var1.writeBooleanArray(new boolean[]{this.isRetained(), this.isDuplicate()});
      var1.writeString(this.messageId);
   }
}
