package com.hz.core;

import com.hz.common.Tool;
import com.hz.main.MsgHandler;
import com.hz.net.Message;
import com.hz.ui.UIHandler;
import com.lori.app.PipActivity;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class FeedbackApp {
    public static boolean FeedbackApp_isOpen = false;
    public static boolean ShowPopupEvent_isOpen = false;
    public String little = "";
    public String info = "";
    public Vector items = new Vector();

    public static void doOpenFeedback() {
        FeedbackApp feedbackInfo = getFeedbackInfo();
        if (feedbackInfo == null) {
            Tool.debug("谷歌评价，数据获取错误");
        } else {
            UIHandler.createFeedbackUI(feedbackInfo);
        }
    }

    public static FeedbackApp getFeedbackInfo() {
        Message receiveMsg;
        Tool.debug("FeedbackApp.getFeedbackInfo()");
        if (!MsgHandler.waitForRequest(new Message(11169)) || (receiveMsg = MsgHandler.getReceiveMsg()) == null) {
            return null;
        }
        byte b = receiveMsg.getByte();
        Tool.debug("FeedbackApp.getFeedbackInfo() result = " + ((int) b));
        if (b < 0) {
            UIHandler.errorMessage(receiveMsg.getString());
            return null;
        }
        return fromByte(receiveMsg);
    }

    public static FeedbackApp fromByte(Message message) {
        FeedbackApp feedbackApp = new FeedbackApp();
        try {
            feedbackApp.little = message.getString();
            feedbackApp.info = message.getString();
            byte b = message.getByte();
            for (int i = 0; i < b; i++) {
                Item item = new Item();
                Item.fromBytesAtts2(item, message);
                item.quantity = message.getByte();
                item.durability = item.durMax;
                feedbackApp.items.addElement(item);
            }
            Tool.debug(feedbackApp.toString());
            return feedbackApp;
        } catch (Exception e) {
            Tool.error("feedbackApp(Message) is ERROR!!!!!!!!");
            e.printStackTrace();
            return null;
        }
    }

    public void ClickFeedbackAppBtn() {
        Message receiveMsg;
        if (MsgHandler.waitForRequest(new Message(UIHandler.EVENT_ALL_PLAYERCARD_TITLE)) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            byte b = receiveMsg.getByte();
            Tool.debug("FeedbackApp.ClickFeedbackAppBtn() result = " + ((int) b));
            if (b < 0) {
                UIHandler.errorMessage(receiveMsg.getString());
            } else {
                UIHandler.alertMessage(receiveMsg.getString());
                PipActivity.DEFAULT_ACTIVITY.cmnManager.FeedbackApp(PipActivity.context);
            }
        }
    }
}
