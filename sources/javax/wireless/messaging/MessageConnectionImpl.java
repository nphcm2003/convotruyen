package javax.wireless.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.telephony.gsm.SmsManager;
import android.telephony.gsm.SmsMessage;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Date;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: classes2.dex */
public class MessageConnectionImpl extends BroadcastReceiver implements MessageConnection {
    private static final String ACTION = "android.provider.Telephony.SMS_RECEIVED";
    private boolean isListeningForMessages;
    private MessageListener messageListener;
    private short port;
    private final Object receiveLock;
    private final ArrayList receivedMessages;
    private final String url;

    public MessageConnectionImpl(String str, int i, boolean z) {
        String strSubstring = str.substring(6);
        this.url = strSubstring;
        this.receiveLock = new Object();
        this.receivedMessages = new ArrayList();
        int iIndexOf = strSubstring.indexOf(58);
        if (iIndexOf != -1 && iIndexOf < strSubstring.length() - 1) {
            String strSubstring2 = strSubstring.substring(iIndexOf + 1);
            for (int i2 = 0; i2 < strSubstring2.length(); i2++) {
                if (!Character.isDigit(strSubstring2.charAt(i2))) {
                    this.port = (short) Integer.parseInt(strSubstring2.substring(0, i2));
                    return;
                }
            }
            this.port = (short) Integer.parseInt(strSubstring2);
        }
    }

    private void setupMessageReceiver() {
        this.isListeningForMessages = true;
        MIDlet.DEFAULT_ACTIVITY.registerReceiver(this, new IntentFilter(ACTION));
    }

    @Override // javax.microedition.io.Connection
    public void close() throws IOException {
        synchronized (this.receiveLock) {
            this.receiveLock.notify();
        }
        if (this.isListeningForMessages) {
            MIDlet.DEFAULT_ACTIVITY.unregisterReceiver(this);
            this.isListeningForMessages = false;
        }
    }

    @Override // javax.wireless.messaging.MessageConnection
    public Message newMessage(String str) {
        return newMessage(str, this.url);
    }

    @Override // javax.wireless.messaging.MessageConnection
    public Message newMessage(String str, String str2) {
        Message binaryMessageImpl;
        if ("text".equals(str)) {
            binaryMessageImpl = new TextMessageImpl(str2);
        } else if ("binary".equals(str)) {
            binaryMessageImpl = new BinaryMessageImpl(str2);
        } else {
            throw new IllegalArgumentException();
        }
        return binaryMessageImpl;
    }

    @Override // javax.wireless.messaging.MessageConnection
    public int numberOfSegments(Message message) {
        int length;
        if (message instanceof TextMessage) {
            String payloadText = ((TextMessage) message).getPayloadText();
            if (payloadText == null) {
                return 1;
            }
            length = payloadText.length() / 160;
        } else {
            if (!(message instanceof BinaryMessage)) {
                return 0;
            }
            byte[] payloadData = ((BinaryMessage) message).getPayloadData();
            if (payloadData == null) {
                return 1;
            }
            length = payloadData.length / 140;
        }
        return 1 + length;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Object[] objArr = (Object[]) intent.getExtras().get("pdus");
        for (Object obj : objArr) {
            SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) obj);
            this.receivedMessages.add(new TextMessageImpl(smsMessageCreateFromPdu.getOriginatingAddress(), new Date(smsMessageCreateFromPdu.getTimestampMillis())));
            synchronized (this.receiveLock) {
                this.receiveLock.notify();
            }
            MessageListener messageListener = this.messageListener;
            if (messageListener != null) {
                messageListener.notifyIncomingMessage(this);
            }
        }
    }

    @Override // javax.wireless.messaging.MessageConnection
    public Message receive() throws IOException {
        if (!this.isListeningForMessages) {
            setupMessageReceiver();
        }
        synchronized (this.receiveLock) {
            if (this.receivedMessages.size() <= 0) {
                try {
                    this.receiveLock.wait();
                } catch (InterruptedException unused) {
                }
                if (this.receivedMessages.size() > 0) {
                    return (Message) this.receivedMessages.remove(0);
                }
                throw new InterruptedIOException();
            }
            return (Message) this.receivedMessages.remove(0);
        }
    }

    @Override // javax.wireless.messaging.MessageConnection
    public void send(Message message) throws IOException {
        String address = message.getAddress();
        if (message instanceof TextMessage) {
            String payloadText = ((TextMessage) message).getPayloadText();
            SmsManager.getDefault().sendTextMessage(address, null, payloadText, null, null);
        } else if (message instanceof BinaryMessage) {
            SmsManager.getDefault().sendDataMessage(address, null, this.port, ((BinaryMessage) message).getPayloadData(), null, null);
        } else {
            throw new IOException("invalid type: " + message);
        }
    }

    @Override // javax.wireless.messaging.MessageConnection
    public void setMessageListener(MessageListener messageListener) throws IOException {
        if (!this.isListeningForMessages) {
            setupMessageReceiver();
        }
        this.messageListener = messageListener;
    }
}
