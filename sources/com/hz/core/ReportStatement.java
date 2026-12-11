package com.hz.core;

import com.hz.actor.Model;
import com.hz.main.ChatMsg;
import com.hz.main.GameText2;
import com.hz.main.MsgHandler;
import com.hz.net.Message;
import com.hz.ui.UIHandler;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class ReportStatement {
    private static ChatMsg msg;
    private final byte REPORT_STATEMENT_SIGN_1 = 1;
    private final byte REPORT_STATEMENT_SIGN_2 = 2;
    private final byte REPORT_STATEMENT_SIGN_3 = 3;
    private final byte REPORT_STATEMENT_SIGN_4 = 4;
    private final byte REPORT_STATEMENT_SIGN_5 = 5;
    private final byte REPORT_STATEMENT_SIGN_6 = 6;
    private final byte REPORT_STATEMENT_SIGN_7 = 7;
    private final byte REPORT_STATEMENT_SIGN_8 = 8;
    private Vector reportStatementList = new Vector();
    private Model b_player = null;
    private Model j_player = null;

    public ReportStatement(Model model, Model model2) {
        setJ_player(model);
        setB_player(model2);
        init();
    }

    private void init() {
        this.reportStatementList = null;
        Vector vector = new Vector();
        this.reportStatementList = vector;
        vector.addElement(new ReportStatementData(GameText2.STR_REPORT_STATEMENT_TXT_1, (byte) 1));
        this.reportStatementList.addElement(new ReportStatementData(GameText2.STR_REPORT_STATEMENT_TXT_2, (byte) 2));
        this.reportStatementList.addElement(new ReportStatementData(GameText2.STR_REPORT_STATEMENT_TXT_3, (byte) 3));
        this.reportStatementList.addElement(new ReportStatementData(GameText2.STR_REPORT_STATEMENT_TXT_4, (byte) 4));
        this.reportStatementList.addElement(new ReportStatementData(GameText2.STR_REPORT_STATEMENT_TXT_5, (byte) 5));
        this.reportStatementList.addElement(new ReportStatementData(GameText2.STR_REPORT_STATEMENT_TXT_6, (byte) 6));
        this.reportStatementList.addElement(new ReportStatementData(GameText2.STR_REPORT_STATEMENT_TXT_7, (byte) 7));
        this.reportStatementList.addElement(new ReportStatementData(GameText2.STR_REPORT_STATEMENT_TXT_8, (byte) 8));
    }

    public Vector getreportStatementList() {
        return this.reportStatementList;
    }

    public Model getJ_player() {
        return this.j_player;
    }

    public void setJ_player(Model model) {
        this.j_player = model;
    }

    public Model getB_player() {
        return this.b_player;
    }

    public void setB_player(Model model) {
        this.b_player = model;
    }

    public static ChatMsg getMsg() {
        return msg;
    }

    public static void setMsg(ChatMsg chatMsg) {
        msg = chatMsg;
    }

    private Vector getSignLibList() {
        Vector vector = this.reportStatementList;
        if (vector == null || vector.size() <= 0) {
            return null;
        }
        Vector vector2 = new Vector();
        for (int i = 0; i < this.reportStatementList.size(); i++) {
            ReportStatementData reportStatementData = (ReportStatementData) this.reportStatementList.elementAt(i);
            if (reportStatementData.isSign()) {
                vector2.addElement(reportStatementData);
            }
        }
        return vector2;
    }

    public void submitReport() {
        Message receiveMsg;
        Vector signLibList = getSignLibList();
        if (getJ_player() == null || getB_player() == null || getMsg() == null || signLibList == null) {
            UIHandler.alertMessage(GameText2.STR_REPORT_STATEMENT_LIBLIST_ERROR);
            return;
        }
        if (signLibList.size() <= 0) {
            UIHandler.alertMessage(GameText2.STR_REPORT_STATEMENT_SUBMIT_NULL);
            return;
        }
        Message message = new Message(13559);
        message.putString(getB_player().getName());
        message.putInt(getB_player().getId());
        message.putString(getMsg().getText());
        message.putByte((byte) signLibList.size());
        for (int i = 0; i < signLibList.size(); i++) {
            message.putByte(((ReportStatementData) signLibList.elementAt(i)).getNumber());
        }
        if (MsgHandler.waitForRequest(message) && (receiveMsg = MsgHandler.getReceiveMsg()) != null) {
            UIHandler.alertMessage(receiveMsg.getString());
        }
    }
}
