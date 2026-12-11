package com.hz.ui;

import com.hz.actor.ListPlayer;
import com.hz.actor.Mercenary;
import com.hz.actor.Model;
import com.hz.actor.MyPet;
import com.hz.actor.Player;
import com.hz.battle.Battle;
import com.hz.common.Tool;
import com.hz.common.Utilities;
import com.hz.core.Define;
import com.hz.core.Item;
import com.hz.core.MessageFrame;
import com.hz.core.Photo;
import com.hz.core.PlayerCard;
import com.hz.core.PlayerRaiders;
import com.hz.core.Skill;
import com.hz.core.SpriteGuide;
import com.hz.core.Talent;
import com.hz.core.TitleInfo;
import com.hz.gui.GContainer;
import com.hz.gui.GGameBar;
import com.hz.gui.GGameIcon;
import com.hz.gui.GIcon;
import com.hz.gui.GLabel;
import com.hz.gui.GLinePanel;
import com.hz.gui.GTextArea;
import com.hz.gui.GWidget;
import com.hz.gui.GWindow;
import com.hz.main.GameText;
import com.hz.main.GameText2;
import com.hz.main.GameWorld;
import com.hz.main.MsgHandler;
import com.hz.main.SafeLock;
import com.hz.main.WorldMessage;
import com.hz.net.Message;
import com.hz.sprite.GameSprite;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class PlayerInfoUIAction implements UIListener {
    public static final int ATTR_ARENA = 36;
    public static final int ATTR_ATK_AGI = 8;
    public static final int ATTR_ATK_MAGIC = 9;
    public static final int ATTR_ATK_STR = 7;
    public static final int ATTR_ATK_TIME = 6;
    public static final int ATTR_AUTO_HP = 23;
    public static final int ATTR_AUTO_MP = 24;
    public static final int ATTR_BACK = 26;
    public static final int ATTR_BLOCK = 19;
    public static final int ATTR_BORNSTATUS = 3;
    public static final int ATTR_BRK = 20;
    public static final int ATTR_COMBAT = 38;
    public static final int ATTR_CRITICAL = 16;
    public static final int ATTR_DEF_AGI = 11;
    public static final int ATTR_DEF_FIELD = 25;
    public static final int ATTR_DEF_MAGIC = 12;
    public static final int ATTR_DEF_STR = 10;
    public static final int ATTR_DMG = 5;
    public static final int ATTR_DODGE = 13;
    public static final int ATTR_FORCE_HIT = 22;
    public static final int ATTR_GET_HP = 28;
    public static final int ATTR_GET_MP = 29;
    public static final int ATTR_HIT_MAGIC = 15;
    public static final int ATTR_HIT_RATE = 14;
    public static final int ATTR_HP = 0;
    public static final int ATTR_IGNORE_BACK = 39;
    public static final int ATTR_IGNORE_BLOCK = 41;
    public static final int ATTR_IGNORE_INSIGHT = 42;
    public static final int ATTR_IGNORE_MAGIC_BACK = 40;
    public static final int ATTR_IGNORE_TOUCH = 44;
    public static final int ATTR_IGNORE_WIL = 43;
    public static final int ATTR_INSIGHT = 30;
    public static final int ATTR_INTEGRAL = 35;
    public static final int ATTR_KEEPOUT_ATK_TIME = 31;
    public static final int ATTR_LEVEL2 = 2;
    public static final int ATTR_MAGIC_BACK = 27;
    public static final int ATTR_MAGIC_PEN = 21;
    public static final int ATTR_MONEY1 = 32;
    public static final int ATTR_MONEY2 = 33;
    public static final int ATTR_MONEY3 = 34;
    public static final int ATTR_MP = 1;
    public static final int ATTR_SKY_ARENA = 37;
    public static final int ATTR_SPEED = 4;
    public static final int ATTR_TOUGH = 18;
    public static final int ATTR_WIL = 17;
    private String[][] CHANGE_TEXT = null;
    private String[][] SOCIETY_CHANGE_TEXT = null;
    short[] baseAtt;
    int baseCP;
    int baseHP;
    int baseMP;
    Player basePlayer;
    int[] buffAtt;
    Player opePlayer;
    public static int[] DEL_ARRTIBUTE = {12, 2, 100};
    public static final String[] ATTRIBUTE_TEXT = {"HP:/c00FF00%U/p", "Pháp lực:/c00FF00%U/p", "HP tối đa:/c00FF00%U/p\nMP tối đa:/c00FF00%U/p\nTăng tỉ lệ rớt bảo vật (Bao gồm quái rớt, bảo rương mở ra). Tỉ lệ rớt tăng theo cấp thần kỳ.\n\nGiảm địch thủ: Đỡ Đòn, Thấu Rõ, Phản Kích, Hồi Ma Pháp, Phòng Chém, Phòng Thủ Pháp Thuật, Phòng Đâm, Chí Mạng, Chuẩn Pháp Thuật. Cấp thần kỳ càng cao hiệu quả càng rõ ràng.", GameText.STR_STALL_PLACE, "Tốc Độ Ra Đòn quyết định thứ tự hành động trong mỗi hiệp đấu. Nhanh Nhẹn (Lớn) và Cảm Trí (Nhỏ) có thể tăng Tốc Độ Ra Đòn.", "Sát thương hiện tại/c00FF00%U/p, Sát Thương Vũ Khí càng cao, sát thương trong chiến đấu càng lớn.", "1 lệnh tấn công của bạn, sẽ tấn công mục tiêu /c00FF00%U/p lần. Tỉ lệ Chuẩn Xác, Chí Mạng mỗi lần sẽ tính độc lập. Tổng lực công/Số lần tấn công + Sát Thương Vũ Khí = Lực tấn công của mỗi lần.", "Khi dùng vũ khí, kĩ năng loại chém sẽ dùng Lực Chém tính sát thương. Mục tiêu dùng Phòng Chém để tính phòng thủ. Sức Mạnh (Lớn) và Nhanh Nhẹn (Nhỏ) có thể tăng Lực Chém.", "Khi dùng vũ khí, kĩ năng loại đâm sẽ dùng Lực Đâm tính sát thương. Mục tiêu dùng Phòng Đâm tính phòng thủ. Sức Mạnh và Nhanh Nhẹn có thể tăng Lực Đâm.", "Khi dùng vũ khí, kĩ năng loại ma pháp sẽ dùng Ma Công tính sát thương. Mục tiêu dùng Ma Thủ tính phòng thủ. Trí Lực (Lớn) và Cảm Trí (Nhỏ) có thể tăng Ma Công.", "Khi chịu tấn công chém cùng cấp (/c00FF00%U/p) của địch, sẽ giảm /c00FF00%U%/p sát thương gây ra cho bạn. Cấp của địch càng cao, hiệu ứng giảm càng thấp và ngược lại. Thể Lực (Lớn) có thể tăng Phòng Chém.", "Khi chịu tấn công đâm cùng cấp (/c00FF00%U/p) của địch, sẽ giảm /c00FF00%U%/p sát thương gây ra cho bạn. Cấp của địch càng cao, hiệu ứng giảm càng thấp và ngược lại. Thể Lực (Lớn) có thể tăng Phòng Chém.", "Khi chịu tấn công ma pháp cùng cấp (/c00FF00%U /p) của địch, sẽ giảm /c00FF00%U%/p sát thương gây ra cho bạn. Cấp của địch càng cao, hiệu ứng giảm càng thấp và ngược lại. Cảm Trí (Lớn) và Trí Lực (Nhỏ) có thể tăng Ma Thủ.", "Né Tránh càng cao, tỉ lệ Chuẩn Xác của địch càng thấp. Nhanh Nhẹn và Cảm Trí có thể tăng Né Tránh.", "Chuẩn Vật Lý giảm Né Tránh của mục tiêu bằng tỉ lệ Chuẩn Xác. Chuẩn Vật Lý càng cao, tỉ lệ trúng địch của tấn công vật lý càng lớn.", "Dùng Ma Công tấn công địch cùng cấp (/c00FF00%U/p), sẽ có /c00FF00%U%/p  trúng kẻ địch. Và Ma Công của bạn sẽ tăng /c00FF00%U%/p.", "Khi tấn công địch cùng cấp (/c00FF00%U/p), sẽ có /c00FF00%U%/p gây ra x1.5 sát thương chí mạng.", "Khi bạn chịu trạng thái bất lợi, có /c00FF00%U%/p khiến trạng thái này vô hiệu. Khi hiệp đấu kết thúc, có /c00FF00%U%/p hủy bỏ 1 trạng thái bất lợi trên người. Cảm Trí (Lớn) và Trí Lực (Nhỏ) có thể tăng Kháng Trạng Thái.", "Khi chịu sát thương, sẽ giảm /c00FF00%U%/p sát thương. Khi gặp giảm %HP, sẽ giảm /c00FF00%U%/p hiệu ứng giảm trừ. Cao nhất 70%.", "Khi chịu tấn công vật lý cùng cấp (/c00FF00%U/p) của địch, sẽ có /c00FF00%U%/p cơ hội đỡ tấn công của đối phương, tỉ lệ Đỡ Đòn cao nhất là /c00FF0070%/p. Đỡ đòn thành công, sẽ không phải chịu sát thương. Nếu lần tấn công này, có nhiều lần tấn công, mỗi khi đỡ đòn thành công sẽ giảm 10% tỉ lệ Đỡ Đòn.", "Khi tấn công vật lý, bỏ qua /c00FF00%U/p điểm Chém và Phòng Đâm của mục tiêu.", "Khi tấn công ma pháp, bỏ qua /c00FF00%U/p điểm Ma Thủ của mục tiêu.", "Khi dùng tấn công vật lý, có /c00FF00%U%/p tỉ lệ Chuẩn Xác tất nhiên. Tối đa /c00FF00%U%/p.", "Trước mỗi hiệp đấu tự động hồi /c00FF00%U/p điểm HP.", "Trước mỗi hiệp đấu tự động hồi /c00FF00%U/p điểm MP.", "Thuẫn Pháp Lực có thể triệt tiêu bất cứ sát thương và hiệu ứng bất lợi nào trong chiến đấu. Mỗi khi triệt tiêu 1 điểm sát thương cần 1 điểm Thuẫn Pháp Lực và 1điểm MP. Khi MP không đủ, Thuẫn Pháp Lực vô hiệu.", "Có /c00FF00%U%/p xác suất tự động phản kích tấn công loại vật lý, khiến /c00FF00%U%/p sát thương phản thương lại cho kẻ tấn công. Tối đa có thể phản kích 70% sát thương.", "Có /c00FF00%U%/p xác suất tự động phản kích tấn công loại ma pháp, khiến /c00FF00%U%/p sát thương phản thương lại cho kẻ tấn công. Tối đa có thể phản kích 70% sát thương.", "Khi gây sát thương cho mục tiêu, tự hồi phục HP tương đương /c00FF00%U%/p sát thương.", "Khi gây sát thương cho mục tiêu, tự hồi phục MP tương đương /c00FF00%U%/p sát thương.", "Có /c00FF00%U%/p xác suất vô hiệu hiệu ứng tấn công ma pháp, phù chú gây ra cho bạn.Thấu rõ pháp thuật cần tiêu hao điểm MP đối phương dùng ma pháp. MP không đủ sẽ không thể thi triển.", "Mi có thể giảm /c00FF00%U/p lần sát thương tấn công. Chú ý, hộ thuẫn miễn thương không thể làm mất đi các trạng thái bất lợi khác ngoài sát thương", "Giá trị bỏ qua phản kích hiện tại：/c00FF00%U/p", "Giá trị bỏ qua hồi ma pháp hiện tại：/c00FF00%U/p", "Giá trị bỏ qua đỡ hiện tại：/c00FF00%U/p", "Giá trị bỏ qua động sát hiện tại：/c00FF00%U/p", "Giá trị bỏ qua kháng trạng thái hiện tại：/c00FF00%U/p", "Giá trị bỏ qua miễn sát thương hiện tại：/c00FF00%U/p"};
    public static final String[] SOCIETY_EXPLAIN = {"Tiền hiện tại /cFFFF00%U/p\n Vàng có thể tri trả phí dịch vụ tăng thêm, có thể thay thế Kim Diệp để chi trả. Vàng có được khi nạp thẻ.", "Tiền hiện tại/c9acaff%U/p\n Kim Diệp là tiền khóa, không thể giao dịch, có thể dùng mua đạo cụ tăng điểm khóa. Kim Diệp nhận được khi làm nhiệm vụ và nạp tiền.", "Tiền hiện tại/cc45712%U/p\n Đồng là tiền game, dùng để mua các loại đạo cụ. Đồng có được khi làm nhiệm vụ, quái đánh rơi.", "Vào thời gian chỉ định của mỗi ngày có thể tham gia phó bản đoàn đội, nhận Điểm Vinh Dự.", "Vào thời gian chỉ định mỗi ngày tham gia Đấu Trường thi đấu cùng người chơi khác, thắng sẽ nhận được Điểm Thi Đấu.", "Hàng ngày vào Đấu Trường Thiên Không khiêu chiến thủ vệ, chiến thắng sẽ nhận được Điểm Khiêu Chiến.", "Lực chiến hiện tạ:%U\nTính tổng Lực Chiến theo danh sách thuộc tính người chơi mỗi thuộc tính nhân cho hệ số.", "Độ Phù ma：%U/10000\nCó thể nhận được thông qua hấp thu trang bị, tiến hành phù ma trang bị thông qua tiêu hao điểm Phù ma, sắp chỉ định thuộc tính Phù ma đính kèm lên trang bị. Đồng thời cần đạo cụ Phù ma tương ứng khi Phù ma", "Khi nhân vật /c00FF00 của bạn max level/p, toàn bộ EXP bạn nhận được sẽ chuyển thành EXP Thần Kì. Dùng EXP Thần Kì thăng Cấp Thần Kì.Cấp Thần Kì /c00FF00tăng thuộc tính chiến đấu của bạn/p, giúp bạn chiếm ưu thế trong chiến đấu; tăng Cấp Thần Kì còn có thể /c00FF00tăng tỉ lệ rớt bảo của quái vật/p, và /c00FF00tăng tỉ lệ rớt cực phẩm của bảo rương /p.", GameText.STR_STALL_PLACE, "Dùng đạo cụ mở rộng kho có thể tăng ô kho.", "Tổng số quái tiêu diệt tới giờ.", "Số lần quyết đấu thắng.", "Tỉ lệ quyết đấu thắng.", "Bạn đời \nPhu thê đồng thời online có thể nhận 1.1 exp\nPhu thê dịch chuyển qua lại không cần dùng đá dịch chuyển", "Người chơi chỉ có thể trở thành đệ tử hoặc sư phụ (có thể nhận 5 đệ tử). Khi quan hệ duy trì 3 ngày trở lên, sư phụ có thể nhận được Kim Diệp của 5% số tiền đệ tử nạp. Đệ tử cấp 40 hoặc cao hơn cấp sư phụ, sẽ tự động thoát khỏi quan hệ sư đồ.", "/c00FF00%U/p", "Khi nước liên minh xảy ra quốc chiến, bạn có thể xin vào viện quân, giúp nước liên minh tác chiến!", "Khi tra album của người khác, có thể chọn đối tượng yêu thầm!"};

    void setPlayer(Player player) {
        this.opePlayer = player;
    }

    public PlayerInfoUIAction(Player player) {
        init(player, false);
    }

    void init(Player player, boolean z) {
        this.opePlayer = player;
        short[] sArr = new short[5];
        this.baseAtt = sArr;
        this.buffAtt = new int[5];
        if (player == null) {
            return;
        }
        sArr[0] = player.str;
        this.baseAtt[1] = this.opePlayer.con;
        this.baseAtt[2] = this.opePlayer.agi;
        this.baseAtt[3] = this.opePlayer.ilt;
        this.baseAtt[4] = this.opePlayer.wis;
        for (int i = 0; i < 5; i++) {
            this.buffAtt[i] = this.baseAtt[i];
        }
        this.baseCP = this.opePlayer.get(4);
        this.baseHP = this.opePlayer.hp;
        this.baseMP = this.opePlayer.mp;
        if (z) {
            this.basePlayer = this.opePlayer.clonePlayer();
        }
    }

    private boolean isVaileAttBuff(int i, int i2, boolean z) {
        int i3 = i - 6;
        if (i3 >= 0) {
            int[] iArr = this.buffAtt;
            if (i3 >= iArr.length || iArr[i3] + i2 < 0 || this.opePlayer.get(4) - i2 < 0) {
                return false;
            }
            if (z) {
                if (!Tool.isArrayIndexOutOfBounds(i3, this.baseAtt) && this.buffAtt[i3] + i2 < this.baseAtt[i3]) {
                    if (WorldMessage.isPromptEmtry()) {
                        WorldMessage.addPromptMsg("Nhấn vào /c00ff00“+”/p tiến hành /c00ff00cộng điểm/p");
                    }
                    return false;
                }
                if (this.basePlayer == null) {
                    GameWorld.setGuide(22);
                }
            }
            int[] iArr2 = this.buffAtt;
            iArr2[i3] = iArr2[i3] + i2;
            if (this.basePlayer == null) {
                this.basePlayer = this.opePlayer.clonePlayer();
            }
            this.opePlayer.addValue(i, i2);
            this.opePlayer.addValue(4, -i2);
            return true;
        }
        return false;
    }

    private boolean isChangeAttValue() {
        return isChangeAttValue(this.buffAtt, this.baseAtt);
    }

    private static boolean isChangeAttValue(int[] iArr, short[] sArr) {
        if (iArr != null && sArr != null) {
            for (int i = 0; i < iArr.length; i++) {
                if (iArr[i] != sArr[i]) {
                    return true;
                }
            }
        }
        return false;
    }

    private String getChangeAttDesc() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.basePlayer != null) {
            stringBuffer.append(GameText.STR_CHANGE_ATT_DESC_INFO);
            getChangeAttDesc(stringBuffer, 29, "HP Tối Đa");
            getChangeAttDesc(stringBuffer, 30, "MP Tối Đa");
            getChangeAttDesc(stringBuffer, 31, GameText.STR_SPEED);
            getChangeAttDesc(stringBuffer, 36, GameText.STR_CHANGE_ATT_DESC_ATK_STR);
            getChangeAttDesc(stringBuffer, 37, GameText.STR_CHANGE_ATT_DESC_ATK_AGI);
            getChangeAttDesc(stringBuffer, 38, GameText.STR_CHANGE_ATT_DESC_ATK_MAGIC);
            getChangeAttDesc(stringBuffer, 39, GameText.STR_CHANGE_ATT_DESC_DEF_STR);
            getChangeAttDesc(stringBuffer, 40, GameText.STR_CHANGE_ATT_DESC_DEF_AGI);
            getChangeAttDesc(stringBuffer, 41, GameText.STR_CHANGE_ATT_DESC_DEF_MAGIC);
            getChangeAttDesc(stringBuffer, 42, GameText.STR_CHANGE_ATT_DESC_DODGE);
            getChangeAttDesc(stringBuffer, 48, "Kháng Trạng Thái");
            getChangeAttDesc(stringBuffer, 49, "Miễn Sát Thương");
            getChangeAttDesc(stringBuffer, 53, "Thấu Rõ");
        }
        return stringBuffer.toString();
    }

    public void getChangeAttDesc(StringBuffer stringBuffer, int i, String str) {
        int i2 = this.basePlayer.get(i);
        int i3 = this.opePlayer.get(i);
        if (i2 != i3) {
            stringBuffer.append(str + "：" + Utilities.compareColorText(i2, i3) + "\n");
        }
    }

    private static void setText(GLabel gLabel, int i, int i2, int i3) {
        if (i > i2) {
            gLabel.setLabelColor(65280);
        } else if (i < i2) {
            gLabel.setLabelColor(16711680);
        } else {
            gLabel.setLabelColor(i3);
        }
        gLabel.setText("" + i);
    }

    private Vector getChangeAttVector() {
        Vector vector = new Vector();
        int i = 0;
        while (true) {
            short[] sArr = this.baseAtt;
            if (i >= sArr.length) {
                return vector;
            }
            short s = sArr[i];
            int i2 = this.buffAtt[i];
            if (s != i2) {
                vector.addElement(new short[]{(short) (i + 6), (short) (i2 - s)});
            }
            i++;
        }
    }

    private int[] getNeedMoneyArray(StringBuffer stringBuffer) {
        short s;
        if (stringBuffer == null) {
            stringBuffer = new StringBuffer();
        }
        Vector changeAttVector = getChangeAttVector();
        int i = 0;
        for (int i2 = 0; i2 < changeAttVector.size(); i2++) {
            short[] sArr = (short[]) changeAttVector.elementAt(i2);
            if (sArr != null && (s = sArr[1]) < 0) {
                i += -s;
            }
        }
        if (i > 0) {
            stringBuffer.append(Utilities.manageString(GameText.STR_NEED_MONEY_ARRAY, new String[]{Model.getMoneyText(DEL_ARRTIBUTE[0]) + (DEL_ARRTIBUTE[1] * i), DEL_ARRTIBUTE[2] + ""}));
        }
        int[] iArr = DEL_ARRTIBUTE;
        return GameWorld.getMoneyArrayValue(new int[]{iArr[0], iArr[1] * i}, iArr[2]);
    }

    private void cancelChangeAttValue() {
        this.opePlayer.str = this.baseAtt[0];
        this.opePlayer.con = this.baseAtt[1];
        this.opePlayer.agi = this.baseAtt[2];
        this.opePlayer.ilt = this.baseAtt[3];
        this.opePlayer.wis = this.baseAtt[4];
        this.opePlayer.cp = (short) this.baseCP;
        this.opePlayer.hp = this.baseHP;
        this.opePlayer.mp = this.baseMP;
    }

    private void doSureAddValue(UIHandler uIHandler, boolean z) {
        if (z) {
            int[] needMoneyArray = getNeedMoneyArray(null);
            if (!Model.checkEnoughMoney(needMoneyArray[0], needMoneyArray[1], needMoneyArray[2], false)) {
                return;
            }
            if (!MsgHandler.waitForRequest(MsgHandler.createAttrAddMessage(getChangeAttVector()))) {
                cancelChangeAttValue();
                return;
            }
        } else {
            cancelChangeAttValue();
        }
        UIHandler parent = uIHandler.getParent();
        if (parent == null) {
            init(this.opePlayer, true);
            UIHandler.closeAllUI();
        } else {
            uIHandler.close();
            init(this.opePlayer, true);
            try {
                updatePlayerBaseUI(parent, this.opePlayer, true, false, false);
            } catch (Exception unused) {
            }
        }
        if (uIHandler.isStatusFlag(256)) {
            UIHandler.closeAllUI();
            GameWorld.setGuide(24);
        }
    }

    private void processTwiceSureAction(UIHandler uIHandler, int i) {
        if (i != 0) {
            if (i == 1) {
                doSureAddValue(uIHandler, false);
                return;
            }
            return;
        }
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 2) {
            doSureAddValue(uIHandler, true);
        } else if (eventType == 3) {
            doSureAddValue(uIHandler, false);
        }
    }

    private void processPetMerInfoAction(UIHandler uIHandler, int i) {
        if (i == 1) {
            if (uIHandler.getParent() != null) {
                uIHandler.getParent().notifyLayerAction(107);
            }
            uIHandler.close();
            return;
        }
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(2);
        if (gWindow == null || gWindow.focusWidget == null) {
            return;
        }
        int eventType = gWindow.focusWidget.getEventType();
        if (eventType == 30) {
            processAttributeAction(uIHandler, i);
        } else if (eventType == 31) {
            processSkillListAction(uIHandler, i);
        } else {
            if (eventType != 60) {
                return;
            }
            processMerPetAction(uIHandler, i);
        }
    }

    private void processMerPetAction(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (i == 107 || i == 50) {
            updatePlayerBaseUI(uIHandler, this.opePlayer, true, true, false);
            if (uIHandler.getType() == 62) {
                updateMerOpeMenu(uIHandler, (Mercenary) uIHandler.getObj());
                return;
            } else {
                updatePetOpeMenuNew(uIHandler, (MyPet) uIHandler.getObj());
                return;
            }
        }
        if (i == 112) {
            if (uIHandler.getParent() != null) {
                uIHandler.getParent().notifyLayerAction(112);
            }
            uIHandler.notifyLayerAction(1);
        } else {
            if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
                return;
            }
            int eventType = actionGWidget.getEventType();
            if (eventType == 7) {
                processMerIconAction(uIHandler, this.opePlayer);
            } else if (eventType == 73) {
                processMerIconAction(uIHandler, this.opePlayer.getPet());
            }
            if (actionGWidget instanceof GLabel) {
                UIAction.doMerPetMenuButton(this.opePlayer, uIHandler, eventType);
            }
        }
    }

    public static void processMerIconAction(UIHandler uIHandler, Model model) {
        if (model == null) {
            return;
        }
        updatePlayerBaseUI(uIHandler, (Player) model, true, true, false);
        uIHandler.getFrameContainer().setObj(model);
    }

    private final boolean doChangeAttAction(UIHandler uIHandler, boolean z) {
        if (!isChangeAttValue()) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer();
        getNeedMoneyArray(stringBuffer);
        UIHandler uIHandlerCreateTwiceSureUI = UIHandler.createTwiceSureUI(GameText.getText(139), Utilities.manageString(GameText.STR_CHANGE_ATT_ASK, stringBuffer.toString() + "\n" + getChangeAttDesc()), 6);
        uIHandlerCreateTwiceSureUI.setListener(this);
        uIHandlerCreateTwiceSureUI.setParent(uIHandler);
        if (z) {
            uIHandlerCreateTwiceSureUI.setStatusFlag(true, 256);
            GameWorld.setGuide(23);
        }
        return true;
    }

    private void processPlayerInfoAction(UIHandler uIHandler, int i) {
        if (i == 14) {
            cancelChangeAttValue();
            return;
        }
        if (i == 1) {
            if (doChangeAttAction(null, uIHandler.isStatusFlag(128))) {
                return;
            }
            UIHandler.closeTopUI();
            return;
        }
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(2);
        if (gWindow == null) {
            return;
        }
        GWidget gWidget = gWindow.focusWidget;
        int iIntValue = gWidget != null ? ((Integer) gWidget.getObj()).intValue() : 29;
        if (iIntValue == 34) {
            processPhotoAction(uIHandler, i);
            return;
        }
        if (iIntValue != 93) {
            switch (iIntValue) {
                case 29:
                    processBaseAction(uIHandler, i);
                    break;
                case 30:
                    processAttributeAction(uIHandler, i);
                    break;
                case 31:
                    processSkillListAction(uIHandler, i);
                    break;
                case 32:
                    processSocietyAction(uIHandler, i);
                    break;
            }
            return;
        }
        processTalentListAction(uIHandler, i);
    }

    private final void doPlayerInfoAttrChange(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        GWidget gWidget;
        if (this.opePlayer == GameWorld.myPlayer && SafeLock.doSafeLockVerify() && (gWindowByEventType = uIHandler.getGWindowByEventType(4)) != null) {
            boolean zIsStatusFlag = uIHandler.isStatusFlag(128);
            if ((i <= 0 || this.opePlayer.get(4) > 0) && (gWidget = gWindowByEventType.focusWidget) != null && gWidget.getObj() != null && isVaileAttBuff(((Integer) gWidget.getObj()).intValue(), i, zIsStatusFlag)) {
                try {
                    updatePlayerBaseUI(uIHandler, this.opePlayer, false, false, false);
                } catch (Exception unused) {
                }
            }
        }
    }

    private final void processBaseAction(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        if (i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 18) {
            doPlayerInfoAttrChange(uIHandler, 1);
        } else if (eventType == 19) {
            doPlayerInfoAttrChange(uIHandler, -1);
        } else {
            if (eventType != 44) {
                return;
            }
            doChangeAttAction(uIHandler, uIHandler.isStatusFlag(128));
        }
    }

    private final void processAttributeAction(UIHandler uIHandler, int i) {
        GWidget gWidget;
        GWidget actionGWidget;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(35);
        if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null) {
            return;
        }
        Object obj = gWidget.getObj();
        if (i != 0 || ((actionGWidget = uIHandler.getActionGWidget()) != null && actionGWidget.getEventType() == 3104)) {
            UIHandler.alertMessage(GameText.STR_ATTRIBUTE_INFO, getPlayerAttributeText(((Integer) obj).intValue()), 20, true);
        }
    }

    private final void processSocietyAction(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(35);
        if (gWindow == null || gWindow.focusWidget == null) {
            return;
        }
        int focusIndex = gWindow.getFocusIndex();
        if (i != 0 || ((actionGWidget = uIHandler.getActionGWidget()) != null && actionGWidget.getEventType() == 3104)) {
            if (127 == uIHandler.getType()) {
                focusIndex += 3;
            }
            UIHandler.alertMessage(GameText.getText(15), getSocietyExplain(focusIndex), 6, true);
        }
    }

    private final void processPhotoAction(UIHandler uIHandler, int i) {
        GWindow gWindowByEventType;
        UIObject uIObject = uIHandler.getUIObject();
        if (uIObject == null) {
            return;
        }
        PlayerCard playerCard = uIObject.getPlayerCard();
        if (i == 50) {
            updatePlayerPhotoUI(uIHandler, this.opePlayer, false);
            return;
        }
        if (i != 0 || (gWindowByEventType = uIHandler.getGWindowByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_LIST_WINDOW)) == null) {
            return;
        }
        Photo photo = gWindowByEventType.focusWidget != null ? (Photo) gWindowByEventType.focusWidget.getObj() : null;
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget == null) {
            return;
        }
        GWindow parentWindow = actionGWidget.getParentWindow();
        if (parentWindow != null && parentWindow.getEventType() == 3311) {
            playerCard.style = (byte) (parentWindow.focusIndex + 1);
            return;
        }
        int eventType = actionGWidget.getEventType();
        if (eventType == 3303) {
            if (photo == null) {
                UIHandler.closeAllUI();
                Photo.enterCamera((byte) 0);
                return;
            }
            return;
        }
        if (eventType == 3307) {
            playerCard.doChangeTitle(uIHandler);
            return;
        }
        if (eventType == 11037) {
            PlayerCard.doPlayerCardSeeOrCreate(this.opePlayer, playerCard, uIHandler);
            return;
        }
        if (eventType == 3309) {
            playerCard.doChangeBG(uIHandler);
            return;
        }
        if (eventType == 3310) {
            playerCard.doEnterSignModify(uIHandler);
            return;
        }
        if (eventType == 11029 || eventType == 11030) {
            Photo.doMenuButton(uIHandler, eventType, photo, this.opePlayer);
        } else if (eventType == 11221 || eventType == 11222) {
            UIAction.doMenuButton(uIHandler, eventType, this.opePlayer);
        }
    }

    private final void processSkillListAction(UIHandler uIHandler, int i) {
        GWidget gWidget;
        Skill skill;
        GWidget actionGWidget;
        if (i == 109) {
            updatePlayerSkillUI(uIHandler, this.opePlayer, false);
            return;
        }
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(38);
        if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null || (skill = (Skill) gWidget.getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        Skill.doMenuButton(uIHandler, this.opePlayer, skill, actionGWidget.getEventType());
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
        if (this.opePlayer == null) {
            return;
        }
        int type = uIHandler.getType();
        if (type == 3) {
            processPlayerInfoAction(uIHandler, i);
        } else if (type == 14) {
            processTwiceSureAction(uIHandler, i);
        } else if (type == 52 || type == 62) {
            processPetMerInfoAction(uIHandler, i);
        } else if (type == 127) {
            processRaidersPlayerInfoAction(uIHandler, i);
        }
        SpriteGuide.clearSriteGuide(uIHandler);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        uIHandler.close();
    }

    public static void updateMerOpeMenu(UIHandler uIHandler, Mercenary mercenary) {
        GWindow gWindow;
        if (uIHandler == null || mercenary == null || (gWindow = (GWindow) uIHandler.getGWidgetByEventType(59)) == null) {
            return;
        }
        gWindow.clear();
        GWidget libGWidget = uIHandler.getLibGWidget(1);
        if (libGWidget == null) {
            return;
        }
        short subType = uIHandler.getSubType();
        if (subType != 3) {
            if (subType == 0) {
                GLabel gLabel = (GLabel) libGWidget.getClone();
                gLabel.setText(GameText.STR_EMPLOY);
                gLabel.setEventType(UIHandler.EVENT_ALL_MER_PET_BUY);
                gWindow.add(gLabel);
            } else {
                Player player = GameWorld.myPlayer;
                if (player != null) {
                    GLabel gLabel2 = (GLabel) libGWidget.getClone();
                    boolean z = player.getMercenaryById(mercenary.groupId) != null;
                    gLabel2.setText(z ? "Nghỉ" : "Chiến");
                    gLabel2.setEventType(z ? UIHandler.EVENT_ALL_MER_PET_NOT_FIGHT : UIHandler.EVENT_ALL_MER_PET_FIGHT);
                    gWindow.add(gLabel2);
                }
                GLabel gLabel3 = (GLabel) libGWidget.getClone();
                gLabel3.setText(GameText.STR_KICK_OUT);
                gLabel3.setEventType(UIHandler.EVENT_ALL_MER_PET_DROP);
                gWindow.add(gLabel3);
            }
        }
        uIHandler.show();
    }

    public static void updatePetOpeMenuNew(UIHandler uIHandler, MyPet myPet) {
        GWindow gWindow;
        boolean z = uIHandler.getSubType() == 4;
        boolean z2 = uIHandler.getSubType() == 5;
        boolean z3 = uIHandler.getSubType() == 6;
        boolean z4 = uIHandler.getSubType() == 7;
        if (uIHandler == null || myPet == null) {
            return;
        }
        if ((myPet.petItem != null || z || z2 || z3 || z4) && (gWindow = (GWindow) uIHandler.getGWidgetByEventType(59)) != null) {
            gWindow.clear();
            GLabel gLabel = (GLabel) uIHandler.getLibGWidget(4);
            if (gLabel == null) {
                return;
            }
            if (uIHandler.getParent() != null) {
                uIHandler.getParent().getType();
            }
            if (myPet.owner == null || myPet.owner != GameWorld.myPlayer) {
                GLabel gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_MER_PET_CHANGE_NAME);
                if (gLabel2 != null) {
                    gLabel2.setShow(false);
                }
                GLabel gLabel3 = (GLabel) gLabel.getClone();
                gLabel3.setText(GameText.getText(4));
                gLabel3.setEventType(998);
                gWindow.add(gLabel3);
                if (z) {
                    GLabel gLabel4 = (GLabel) gLabel.getClone();
                    gLabel4.setText(GameText.STR_PETCOMPOSITE_IMMEDIATELY);
                    gLabel4.setEventType(UIHandler.EVENT_ALL_PETCOMPOSITE_IMMEDIATELY);
                    gWindow.add(gLabel4);
                    GLabel gLabel5 = (GLabel) gLabel.getClone();
                    gLabel5.setText(GameText.STR_PETCOMPOSITE_SELECT_DATA);
                    gLabel5.setEventType(UIHandler.EVENT_ALL_PETCOMPOSITE_SELECT_DATA);
                    gWindow.add(gLabel5);
                }
                if (z2) {
                    GLabel gLabel6 = (GLabel) gLabel.getClone();
                    gLabel6.setText(GameText.STR_RAIDERS);
                    gLabel6.setEventType(UIDefine.EVENT_ALL_PETRAIDERS_RAIDERS);
                    gWindow.add(gLabel6);
                }
            } else {
                if (z) {
                    GLabel gLabel7 = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_ALL_MER_PET_CHANGE_NAME);
                    if (gLabel7 != null) {
                        gLabel7.setShow(false);
                    }
                    GLabel gLabel8 = (GLabel) gLabel.getClone();
                    gLabel8.setText(GameText.getText(4));
                    gLabel8.setEventType(998);
                    gWindow.add(gLabel8);
                    uIHandler.show();
                    return;
                }
                if (myPet == GameWorld.myPlayer.getPet()) {
                    GLabel gLabel9 = (GLabel) gLabel.getClone();
                    gLabel9.setText("Nghỉ");
                    gLabel9.setEventType(UIHandler.EVENT_ALL_MER_PET_NOT_FIGHT);
                    gWindow.add(gLabel9);
                } else {
                    GLabel gLabel10 = (GLabel) gLabel.getClone();
                    gLabel10.setText("Chiến");
                    gLabel10.setEventType(UIHandler.EVENT_ALL_MER_PET_FIGHT);
                    gWindow.add(gLabel10);
                }
                GLabel gLabel11 = (GLabel) gLabel.getClone();
                gLabel11.setText(GameText.STR_FREE_PET);
                gLabel11.setEventType(UIHandler.EVENT_ALL_MER_PET_DROP);
                gWindow.add(gLabel11);
                GLabel gLabel12 = (GLabel) gLabel.getClone();
                gLabel12.setText(GameText.STR_PROP);
                gLabel12.setEventType(UIHandler.EVENT_ALL_MER_PET_ITEM);
                gWindow.add(gLabel12);
                GLabel gLabel13 = (GLabel) gLabel.getClone();
                gLabel13.setText(GameText.STR_PET_RESET2);
                gLabel13.setEventType(UIHandler.EVENT_ALL_MER_PET_ITEM_RESET2);
                gWindow.add(gLabel13);
                GLabel gLabel14 = (GLabel) gLabel.getClone();
                gLabel14.setText(GameText.STR_PET_RESET);
                gLabel14.setEventType(UIHandler.EVENT_ALL_MER_PET_ITEM_RESET);
                gWindow.add(gLabel14);
                GLabel gLabel15 = (GLabel) gLabel.getClone();
                gLabel15.setText(GameText.STR_PET_ADD_SKILL);
                gLabel15.setEventType(UIHandler.EVENT_ALL_MER_PET_ADD_SKILL);
                gWindow.add(gLabel15);
            }
            uIHandler.show();
        }
    }

    public static void updateDataToPlayerInfoUI(UIHandler uIHandler, Object obj, int i, boolean z) {
        updateDataToPlayerPetMerInfoUI(uIHandler, obj, i, z, false);
    }

    public static void updateDataToPetMerInfoUI(UIHandler uIHandler, Object obj, int i, boolean z) {
        updateDataToPlayerPetMerInfoUI(uIHandler, obj, i, z, true);
    }

    private static final void updateDataToPlayerPetMerInfoUI(UIHandler uIHandler, Object obj, int i, boolean z, boolean z2) {
        if (uIHandler == null) {
            return;
        }
        try {
            if (obj == null) {
                Tool.debug("UIHandler.updateDataToPlayerPetMerInfoUI() objPlayer == null");
                return;
            }
            if (!z2) {
                Vector vector = new Vector();
                Vector vector2 = new Vector();
                if (uIHandler.getUIObject().intValue1 == -2) {
                    Player.getPlayTabStr2(vector, vector2);
                } else {
                    Player.getPlayTabStr(vector, vector2);
                }
                if (vector.size() > 0 && vector2.size() > 0 && vector.size() == vector2.size()) {
                    GWindow gWindowByEventType = uIHandler.getGWindowByEventType(2);
                    if (gWindowByEventType == null) {
                        Tool.debug("UIHandler.updateDataToPlayerPetMerInfoUI() tabWindow == null");
                        return;
                    }
                    gWindowByEventType.setLRContent(Tool.getStringArrayByVector(vector), vector2, -1);
                    gWindowByEventType.setLRShowArrow(uIHandler);
                    boolean z3 = false;
                    for (int i2 = 0; i2 < gWindowByEventType.getChildNum(); i2++) {
                        GWidget javaChild = gWindowByEventType.getJavaChild(i2);
                        if (javaChild.getObj() != null && ((Integer) javaChild.getObj()).intValue() == i) {
                            z3 = true;
                        }
                    }
                    if (!z3) {
                        GWidget javaChild2 = gWindowByEventType.getJavaChild(0);
                        if (javaChild2.getObj() != null) {
                            i = ((Integer) javaChild2.getObj()).intValue();
                        }
                    }
                }
                Tool.debug("UIHandler.updateDataToPlayerPetMerInfoUI() tabStr == null");
                return;
            }
            Player player = (Player) obj;
            uIHandler.getFrameContainer().setObj(player);
            if (i == -1) {
                i = z2 ? 60 : 29;
            }
            if (i == 34) {
                UIObject uIObject = (UIObject) uIHandler.getObj();
                if (z && uIObject.getPlayerCard() == null) {
                    uIObject.setPlayerCard(PlayerCard.doGetPlayerCard(player));
                    uIObject.object = Photo.doViewMyPhotoList();
                }
            }
            if (z) {
                cleanPlayerInfoTabGWidget(uIHandler, z2);
            }
            if (i == 34) {
                if (z) {
                    GContainer gContainer = (GContainer) uIHandler.getGWidgetByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_PANEL);
                    if (gContainer == null) {
                        uIHandler.addEventGWidget(UIHandler.createUIFromXML(33));
                        gContainer = (GContainer) uIHandler.getGWidgetByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_PANEL);
                    }
                    uIHandler.getFrameContainer().add(gContainer);
                    gContainer.show();
                }
                updatePlayerPhotoUI(uIHandler, player, z);
            } else if (i == 60) {
                updatePlayerBaseUI(uIHandler, player, z, true, true);
            } else if (i != 93) {
                switch (i) {
                    case 29:
                        updatePlayerBaseUI(uIHandler, player, z, false, true);
                        break;
                    case 30:
                        updatePlayerAttributeUI(uIHandler, player, z);
                        break;
                    case 31:
                        addSkillPanelTab(uIHandler);
                        updatePlayerSkillUI(uIHandler, player, true);
                        break;
                    case 32:
                        updatePlayerSocietyUI(uIHandler, player, z);
                        break;
                }
            } else {
                addTalentPanelTab(uIHandler);
                updatePlayerTalentUI(uIHandler, player, true);
            }
            if (z) {
                addPlayerInfoTabGWidget(uIHandler, i, z2);
            }
        } catch (Exception unused) {
        }
    }

    private static final void cleanPlayerInfoTabGWidget(UIHandler uIHandler, boolean z) throws Exception {
        GContainer frameContainer = uIHandler.getFrameContainer();
        if (z) {
            frameContainer.remove(uIHandler.getGWidgetByEventType(55), false);
            frameContainer.remove(uIHandler.getGWidgetByEventType(58), false);
            frameContainer.remove(uIHandler.getGWidgetByEventType(59), false);
        } else {
            frameContainer.remove(uIHandler.getGWidgetByEventType(3), false);
            frameContainer.remove(uIHandler.getGWidgetByEventType(5), false);
            frameContainer.remove(uIHandler.getGWidgetByEventType(4), false);
            frameContainer.remove(uIHandler.getGWidgetByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_PANEL), false);
        }
        frameContainer.remove(uIHandler.getGWidgetByEventType(37), false);
        frameContainer.remove(uIHandler.getGWidgetByEventType(3105), false);
        frameContainer.remove(uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_LIST_PANEL), false);
        frameContainer.remove((GLinePanel) uIHandler.getGWidgetByEventType(54), false);
        frameContainer.remove((GWindow) uIHandler.getGWidgetByEventType(2), false);
    }

    private static final void addPlayerInfoTabGWidget(UIHandler uIHandler, int i, boolean z) throws Exception {
        GLinePanel gLinePanel = (GLinePanel) uIHandler.getGWidgetByEventType(54);
        if (gLinePanel != null) {
            uIHandler.getFrameContainer().add(gLinePanel);
        }
        if (z) {
            GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(2);
            if (gWindow != null) {
                GWidget javaChildByEvent = gWindow.getJavaChildByEvent(i);
                gWindow.setFocus(javaChildByEvent);
                if (javaChildByEvent instanceof GLabel) {
                    ((GLabel) javaChildByEvent).setIsFocusLabelOffset(new int[]{0, 3});
                }
                uIHandler.getFrameContainer().add(gWindow);
                return;
            }
            return;
        }
        GWindow gWindow2 = (GWindow) uIHandler.getGWidgetByEventType(2);
        if (gWindow2 != null) {
            for (int i2 = 0; i2 < gWindow2.getChildNum(); i2++) {
                GWidget javaChild = gWindow2.getJavaChild(i2);
                if (((Integer) javaChild.getObj()).intValue() == i) {
                    gWindow2.setFocus(javaChild);
                    gWindow2.setObj(new Integer(i));
                    if (javaChild instanceof GLabel) {
                        ((GLabel) javaChild).setIsFocusLabelOffset(new int[]{0, 3});
                    }
                }
            }
            uIHandler.getFrameContainer().add(gWindow2);
        }
    }

    public static final void updatePlayerPhotoUI(UIHandler uIHandler, Player player, boolean z) {
        try {
            UIObject uIObject = (UIObject) uIHandler.getObj();
            PlayerCard playerCard = uIObject.getPlayerCard();
            Vector vector = (Vector) uIObject.object;
            GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_LIST_WINDOW);
            if (gWindow != null) {
                int i = 0;
                while (i < gWindow.getChildNum()) {
                    GContainer gContainer = (GContainer) gWindow.getJavaChild(i);
                    if (gContainer != null) {
                        Photo photo = (vector == null || i >= vector.size()) ? null : (Photo) vector.elementAt(i);
                        gContainer.setObj(photo);
                        GLabel gLabel = (GLabel) gContainer.getJavaChildByEvent(UIHandler.EVENT_PLAYER_INFO_PHOTO_LABEL_NAME);
                        GLabel gLabel2 = (GLabel) gContainer.getJavaChildByEvent(UIHandler.EVENT_PLAYER_INFO_PHOTO_LABEL_TAKE);
                        GLabel gLabel3 = (GLabel) gContainer.getJavaChildByEvent(11030);
                        GLabel gLabel4 = (GLabel) gContainer.getJavaChildByEvent(11029);
                        if (photo != null) {
                            if (gLabel2 != null) {
                                gLabel2.setShow(false);
                            }
                            if (gLabel != null) {
                                gLabel.setText((i + 1) + "  " + Photo.getListInfo(photo));
                                gLabel.setShow(true);
                            }
                            boolean zIsUnCheck = photo.isUnCheck();
                            if (gLabel3 != null) {
                                gLabel3.setShow(!zIsUnCheck);
                            }
                            if (gLabel4 != null) {
                                gLabel4.setShow(!zIsUnCheck);
                            }
                        } else {
                            if (gLabel2 != null) {
                                gLabel2.setShow(true);
                            }
                            if (gLabel != null) {
                                gLabel.setShow(false);
                            }
                            if (gLabel3 != null) {
                                gLabel3.setShow(false);
                            }
                            if (gLabel4 != null) {
                                gLabel4.setShow(false);
                            }
                        }
                    }
                    i++;
                }
                if (gWindow.focusWidget == null) {
                    gWindow.setFirstFocus();
                }
            }
            GTextArea gTextArea = (GTextArea) uIHandler.getGWidgetByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_CARD_SIGN);
            if (gTextArea != null && !Tool.isNullText(playerCard.signature)) {
                gTextArea.setText(playerCard.signature);
            }
            GWindow gWindow2 = (GWindow) uIHandler.getGWidgetByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_CARD_STYLE_WINDOW);
            if (gWindow2 != null) {
                if (playerCard.style > 0) {
                    gWindow2.setFocus(playerCard.style - 1);
                } else {
                    gWindow2.setFirstFocus();
                }
            }
            GLabel gLabel5 = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_TITLE_NAME);
            if (gLabel5 != null) {
                gLabel5.setText(playerCard.title);
            }
            GLabel gLabel6 = (GLabel) uIHandler.getGWidgetByEventType(UIHandler.EVENT_PLAYER_INFO_PHOTO_BG_NAME);
            if (gLabel6 != null) {
                gLabel6.setText(PlayerCard.getBgText(playerCard.background));
            }
        } catch (Exception unused) {
        }
    }

    private static final void updatePlayerSocietyUI(UIHandler uIHandler, Player player, boolean z) throws Exception {
        String string;
        String strManageString;
        UIHandler uIHandlerCreateUIFromXML;
        GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(3105);
        if (gWidgetByEventType == null && (uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(31)) != null) {
            GWidget gWidgetByEventType2 = uIHandlerCreateUIFromXML.getGWidgetByEventType(3105);
            uIHandler.addEventGWidget(gWidgetByEventType2);
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(35));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(36));
            gWidgetByEventType = gWidgetByEventType2;
        }
        uIHandler.getFrameContainer().add(gWidgetByEventType);
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(35);
        gWindow.clear();
        boolean z2 = 127 == uIHandler.getType();
        GContainer gContainer = (GContainer) uIHandler.getGWidgetByEventType(36);
        if (!z2) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(32), Player.getMoneyText(11), player.get(11) + "");
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(33), Player.getMoneyText(12), player.get(12) + "");
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(34), Player.getMoneyText(13), player.get(13) + "");
        }
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(35), GameText.STR_ATTR_INTEGRAL, player.get(68) + "");
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(36), GameText.STR_ATTR_ARENA, player.arenaPoint + "");
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(37), "Khiêu chiến", player.skyarenaPoint + "");
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(38), GameText2.STR_COMBATPOINT, player.combatPoint + "");
        player.getLevel();
        addPlayerAttributeToWindow(gWindow, gContainer, GameText2.STR_ENCHANT_VALUE, player.getEnchantValue() + "/10000");
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_PLAYER_LEVEL2, Tool.getMoneyText(player.exp2, 1) + "/" + Tool.getMoneyText(player.expMax2, 1));
        if (GameWorld.isVip(player)) {
            if (player.getVipLevel() <= 1) {
                strManageString = "";
            } else {
                strManageString = Utilities.manageString(GameText.getText(177), ((int) player.getVipLevel()) + "");
            }
            string = (GameWorld.isQQVip ? GameText.STR_QQ_DIAMOND : "VIP") + strManageString;
        } else if (GameWorld.isQQVip && player.getSuperQqLevel() > 0) {
            if (player.getSuperQqLevel() > 1) {
                StringBuilder sb = new StringBuilder(GameText.STR_SUPER_QQ);
                sb.append(Utilities.manageString(GameText.getText(177), ((int) player.getSuperQqLevel()) + ""));
                string = sb.toString();
            } else {
                string = GameText.STR_SUPER_QQ;
            }
        } else {
            string = GameText.STR_COMMON;
        }
        if (GameWorld.myPlayer.getVipLevel2() > 0 && GameWorld.isVip(GameWorld.myPlayer)) {
            string = "VIP" + ((int) GameWorld.myPlayer.getVipLevel2());
        }
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_ATTR_POSITION, "" + string);
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_STORE_NUM, "" + player.get(15) + "/60");
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(player.get(18));
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_KILL_COUNT, sb2.toString());
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_PK_WIN_COUNT, "" + player.get(19));
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_PK_WIN_RATE, "" + player.getPKWin());
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_LIST_DESC_PARTNER, Tool.isNullText(player.partnerName) ? "Không" : player.partnerName);
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_MASTER_AND_APPRENTICE, player.getMasterFlag());
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_ATTR_TITLE, Tool.isNullText(player.getTitle()) ? "Không" : player.getTitle());
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_ATTR_REINFORCEMENTS, Tool.isNullText(player.helpCountry) ? "Không" : player.helpCountry);
        addPlayerAttributeToWindow(gWindow, gContainer, GameText.STR_HIDDEN_LOVE, Tool.isNullText(player.lovePlayer) ? "Không" : player.lovePlayer);
        gWindow.setFirstFocus();
        uIHandler.show();
    }

    private static final void addSkillPanelTab(UIHandler uIHandler) throws Exception {
        UIHandler uIHandlerCreateUIFromXML;
        if (uIHandler == null) {
            return;
        }
        GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(37);
        if (gWidgetByEventType == null && (uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(32)) != null) {
            GWidget gWidgetByEventType2 = uIHandlerCreateUIFromXML.getGWidgetByEventType(37);
            uIHandler.addEventGWidget(gWidgetByEventType2);
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(38));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(39));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(40));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(21));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_SKILL_LEARN));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_LEARN_NUM));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_SKILL_RESIDUE));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_SKILL_GRASP));
            gWidgetByEventType = gWidgetByEventType2;
        }
        uIHandler.getFrameContainer().add(gWidgetByEventType);
    }

    public static void updatePlayerSkillUI(UIHandler uIHandler, Player player, boolean z) {
        if (uIHandler == null) {
            return;
        }
        try {
            GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(38);
            int i = gWindow.focusIndex;
            int i2 = 0;
            int scrollPos = gWindow.getScrollBar() != null ? gWindow.getScrollBar().getScrollPos() : 0;
            gWindow.clear();
            gWindow.setMinHeight(1);
            if (player == null) {
                return;
            }
            boolean z2 = (player instanceof MyPet) && uIHandler.getSubType() == 5;
            GLabel gLabel = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_SKILL_RESIDUE);
            if (gLabel != null) {
                gLabel.setText(GameText2.STR_PLAYER_SKILLPOINT_SKILL);
                gLabel.setShow(!z2);
            }
            GLabel gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(21);
            if (gLabel2 != null) {
                gLabel2.setShow(!z2);
            }
            GLabel gLabel3 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_SKILL_LEARN);
            if (gLabel3 != null) {
                gLabel3.setShow(!z2);
            }
            GLabel gLabel4 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_LEARN_NUM);
            if (gLabel4 != null) {
                gLabel4.setShow(!z2);
            }
            GLabel gLabel5 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_SKILL_GRASP);
            if (gLabel5 != null) {
                if (z2) {
                    gLabel5.setShow(true);
                    gLabel5.setText(GameText.STR_PET_RAIDERS_GRASP);
                } else {
                    gLabel5.setShow(false);
                }
            }
            UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(32);
            GLabel gLabel6 = (GLabel) uIHandlerCreateUIFromXML.getLibGWidget(1);
            GLabel gLabel7 = (GLabel) uIHandlerCreateUIFromXML.getLibGWidget(2);
            GLabel gLabel8 = (GLabel) uIHandlerCreateUIFromXML.getLibGWidget(3);
            GLabel gLabel9 = (GLabel) uIHandlerCreateUIFromXML.getLibGWidget(4);
            GContainer gContainer = (GContainer) uIHandler.getGWidgetByEventType(39);
            updateSkillList(gLabel7, gContainer, gWindow, player, GameText.STR_PASSIVE_SKILL, (byte) 1);
            updateSkillList(gLabel6, gContainer, gWindow, player, GameText.STR_ACTIVE_SKILL, (byte) 3);
            updateSkillList(gLabel8, gContainer, gWindow, player, GameText.STR_ROUND_SKILL, (byte) 2);
            updateSkillList(gLabel9, gContainer, gWindow, player, GameText2.STR_FORMATION, (byte) 4);
            uIHandler.show();
            if (z || player.skillList.size() == 1) {
                gWindow.setFirstFocus();
            } else {
                gWindow.setPrevFocus(i);
                gWindow.setChildrenOffset(0, -scrollPos);
            }
            ((GLabel) uIHandler.getGWidgetByEventType(21)).setText("" + player.get(5));
            GLabel gLabel10 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_LEARN_NUM);
            if (player.skillList != null && player.skillList.size() > 0) {
                int i3 = 0;
                while (i2 < player.skillList.size()) {
                    Skill skill = (Skill) player.skillList.elementAt(i2);
                    if (skill != null && !skill.isAddSkill() && !Define.isPetTalentSkill((short) skill.id)) {
                        i3++;
                    }
                    i2++;
                }
                i2 = i3;
            } else {
                gWindow.setShow(false);
                uIHandler.show();
            }
            gLabel10.setText("" + i2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static final void updateSkillList(GLabel gLabel, GContainer gContainer, GWindow gWindow, Player player, String str, byte b) throws Exception {
        char c;
        if (gLabel == null || gContainer == null || gWindow == null || player == null) {
            return;
        }
        char c2 = 4;
        boolean z = player.getType() == 4 && player != GameWorld.myPlayer.getPet();
        boolean z2 = player.getType() == 3 && player != GameWorld.myPlayer;
        Vector skillListByType = Player.getSkillListByType(player.skillList, b);
        if (4 == b) {
            skillListByType = player.formationList;
        }
        if (skillListByType == null || skillListByType.size() <= 0) {
            return;
        }
        GLabel gLabel2 = (GLabel) gLabel.getClone();
        gLabel2.setText(str);
        gWindow.add(gLabel2);
        int i = 0;
        while (i < skillListByType.size()) {
            Skill skill = (Skill) skillListByType.elementAt(i);
            if (skill == null || Talent.getInstance().CheakIsTalentSkill(skill.id)) {
                c = c2;
            } else {
                GContainer gContainer2 = (GContainer) gContainer.getClone();
                gContainer2.setObj(skill);
                int iIsAutoSkill = player.isAutoSkill(skill.id);
                GLabel gLabel3 = (GLabel) gContainer2.getJavaChildByEvent(UIHandler.EVENT_PLAYER_INFO_ATTR_LIST_NAME);
                if (gLabel3 != null) {
                    if (player.autoSkillID_Initiative == skill.id) {
                        GameText.getText(GameText.TI_AUTO_FIGHT);
                    }
                    String str2 = skill.name + "(" + skill.getRealLevelInfo() + ")";
                    if (skill.isLearnByBook) {
                        str2 = "★" + str2;
                    }
                    gLabel3.setText(str2);
                }
                GIcon gIcon = (GIcon) gContainer2.getJavaChildByEvent(UIHandler.EVENT_ALL_SKILL_AUTO_SET);
                if (gIcon != null) {
                    gIcon.setShow(!z && b == 2);
                    gIcon.setFocus(iIsAutoSkill >= 0);
                    gIcon.setNumber(iIsAutoSkill + 1);
                    gIcon.isClear = true;
                    if (z2) {
                        gIcon.setShow(false);
                    }
                }
                GIcon gIcon2 = (GIcon) gContainer2.getJavaChildByEvent(UIHandler.EVENT_ALL_SKILL_AUTO_INITIATIVE);
                if (gIcon2 != null) {
                    if (b == 4) {
                        gIcon2.setShow(true);
                        gIcon2.setFocus(skill.isDefault);
                    } else {
                        gIcon2.setShow(!z && b == 3);
                        gIcon2.setFocus(player.autoSkillID_Initiative == skill.id);
                    }
                    if (z2) {
                        gIcon2.setShow(false);
                    }
                }
                GLabel gLabel4 = (GLabel) gContainer2.getJavaChildByEvent(UIHandler.EVENT_ALL_SKILL_DROP);
                if (gLabel4 != null) {
                    gLabel4.setShow(!z);
                    if (z2) {
                        gLabel4.setShow(false);
                    }
                    c = 4;
                    if (b == 4) {
                        gLabel4.setText(GameText2.STR_FORGET_FORMATION);
                    }
                } else {
                    c = 4;
                }
                gWindow.add(gContainer2);
            }
            i++;
            c2 = c;
        }
    }

    private static final void updatePlayerAttributeUI(UIHandler uIHandler, Player player, boolean z) throws Exception {
        UIHandler uIHandlerCreateUIFromXML;
        GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(3105);
        if (gWidgetByEventType == null && (uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(31)) != null) {
            GWidget gWidgetByEventType2 = uIHandlerCreateUIFromXML.getGWidgetByEventType(3105);
            uIHandler.addEventGWidget(gWidgetByEventType2);
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(35));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(36));
            gWidgetByEventType = gWidgetByEventType2;
        }
        uIHandler.getFrameContainer().add(gWidgetByEventType);
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(35);
        gWindow.clear();
        GContainer gContainer = (GContainer) uIHandler.getGWidgetByEventType(36);
        if (uIHandler.getType() == 127) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(0), "HP Tối Đa", "" + player.get(29));
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(1), "MP Tối Đa", "" + player.get(30));
        }
        if (player.getType() == 3) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(2), GameText.STR_ATTR_LEVEL2, Utilities.manageString(GameText.getText(177), "" + player.get(118)));
        }
        if (player.getType() == 4 || player.getType() == 7) {
            String petBornStatusInfo = ((MyPet) player).getPetBornStatusInfo(true, 3, false);
            if (Tool.isNullText(petBornStatusInfo)) {
                petBornStatusInfo = "Không";
            }
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(3), GameText.STR_ATTR_BORNSTATUS, petBornStatusInfo);
        }
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(4), GameText.STR_ATTR_SPEED, "" + player.get(31));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(5), player.isPlayerType() ? GameText.STR_ATTR_EQUIP_ATK : GameText.STR_ATTR_ATK, player.get(33) + "~" + player.get(34));
        Integer num = new Integer(6);
        StringBuilder sb = new StringBuilder("");
        sb.append(player.get(35));
        addPlayerAttributeToWindow(gWindow, gContainer, num, GameText.STR_ATTR_ATK_TIME, sb.toString());
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(7), GameText.STR_CHANGE_ATT_DESC_ATK_STR, "" + player.get(36));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(8), GameText.STR_CHANGE_ATT_DESC_ATK_AGI, "" + player.get(37));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(9), GameText.STR_CHANGE_ATT_DESC_ATK_MAGIC, "" + player.get(38));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(10), GameText.STR_CHANGE_ATT_DESC_DEF_STR, "" + player.get(39));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(11), GameText.STR_CHANGE_ATT_DESC_DEF_AGI, "" + player.get(40));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(12), GameText.STR_CHANGE_ATT_DESC_DEF_MAGIC, "" + player.get(41));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(13), GameText.STR_CHANGE_ATT_DESC_DODGE, "" + player.get(42));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(14), GameText.STR_ATTR_HIT_RATE, "" + player.get(43));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(15), GameText.STR_ATTR_HIT_MAGIC, "" + player.get(44));
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(16), GameText.STR_ATTR_CRITICAL, "" + player.get(45));
        boolean z2 = player.get(106) > 10;
        int i = player.get(48);
        if (z2 || i > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(17), "Kháng Trạng Thái", i + "");
        }
        int i2 = player.get(49);
        if (z2 || i2 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(18), "Miễn Sát Thương", i2 + "");
        }
        int i3 = player.get(51);
        if (z2 || i3 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(19), GameText.STR_ATTR_BLOCK, i3 + "");
        }
        int i4 = player.get(52);
        if (z2 || i4 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(20), GameText.STR_ATTR_BRK, i4 + "");
        }
        int i5 = player.get(53);
        if (z2 || i5 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(30), "Thấu Rõ", "" + i5);
        }
        int i6 = player.get(54);
        if (z2 || i6 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(25), GameText.STR_ATTR_DEF_FIELD, "" + i6);
        }
        int i7 = player.get(55);
        if (z2 || i7 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(26), GameText.STR_ATTR_BACK, "" + i7);
        }
        int i8 = player.get(56);
        if (z2 || i8 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(27), GameText.STR_ATTR_MAGIC_BACK, "" + i8);
        }
        int i9 = player.get(57);
        if (z2 || i9 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(28), GameText.STR_ATTR_GET_HP, "" + i9);
        }
        int i10 = player.get(58);
        if (z2 || i10 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(29), GameText.STR_ATTR_GET_MP, "" + i10);
        }
        int i11 = player.get(59);
        if (z2 || i11 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(21), GameText.STR_ATTR_MAGIC_PEN, "" + i11);
        }
        int i12 = player.get(46);
        if (z2 || i12 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(22), GameText.STR_ATTR_FORCE_HIT, i12 + "%");
        }
        int i13 = player.get(60);
        if (z2 || i13 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(23), GameText.STR_ATTR_AUTO_HP, "" + i13);
        }
        int i14 = player.get(61);
        if (z2 || i14 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(24), GameText.STR_ATTR_AUTO_MP, "" + i14);
        }
        int i15 = player.get(250);
        addPlayerAttributeToWindow(gWindow, gContainer, new Integer(31), GameText.STR_ATTR_KEEPOUT_ATK_TIME, i15 + "");
        int i16 = player.get(200);
        if (z2 || i16 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(39), GameText2.STR_ATTR_IGNORE_BACK, "" + i16);
        }
        int i17 = player.get(201);
        if (z2 || i17 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(40), GameText2.STR_ATTR_IGNORE_MAGIC_BACK, "" + i17);
        }
        int i18 = player.get(202);
        if (z2 || i18 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(41), GameText2.STR_ATTR_IGNORE_BLOCK, "" + i18);
        }
        int i19 = player.get(203);
        if (z2 || i19 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(42), GameText2.STR_ATTR_IGNORE_INSIGHT, "" + i19);
        }
        int i20 = player.get(204);
        if (z2 || i20 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(43), GameText2.STR_ATTR_IGNORE_WIL, "" + i20);
        }
        int i21 = player.get(205);
        if (z2 || i21 > 0) {
            addPlayerAttributeToWindow(gWindow, gContainer, new Integer(44), GameText2.STR_ATTR_IGNORE_TOUCH, "" + i21);
        }
        gWindow.setFirstFocus();
        uIHandler.show();
    }

    private static final void addPlayerAttributeToWindow(GWindow gWindow, GContainer gContainer, String str, String str2) throws Exception {
        addPlayerAttributeToWindow(gWindow, gContainer, null, str, str2);
    }

    private static final void addPlayerAttributeToWindow(GWindow gWindow, GContainer gContainer, Object obj, String str, String str2) throws Exception {
        int iIntValue;
        if (gContainer == null) {
            return;
        }
        GContainer gContainer2 = (GContainer) gContainer.getClone();
        GLabel gLabel = (GLabel) gContainer2.getJavaChildByEvent(UIHandler.EVENT_PLAYER_INFO_ATTR_LIST_NAME);
        if (gLabel != null) {
            gLabel.setText(str);
            if (obj != null && (obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - 32) >= 0 && iIntValue <= 5) {
                gLabel.setIconValue((byte) iIntValue, 4096);
            }
        }
        GLabel gLabel2 = (GLabel) gContainer2.getJavaChildByEvent(UIHandler.EVENT_PLAYER_INFO_ATTR_LIST_VALUE);
        if (gLabel2 != null) {
            gLabel2.setText(str2);
        }
        gContainer2.setObj(obj);
        gWindow.add(gContainer2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f9 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0308 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x031e A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x032c A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0342 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0347  */
    /* JADX WARN: Code duplicated, block: B:119:0x0352 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0358 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0362 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0369  */
    /* JADX WARN: Code duplicated, block: B:125:0x036c A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0376 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0387 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0398 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x03ab A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x03c8 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:146:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:147:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:155:0x03f4 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:164:0x040e A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0419 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x042e A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x043f A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0447  */
    /* JADX WARN: Code duplicated, block: B:179:0x0468 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0472 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0488 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x048e  */
    /* JADX WARN: Code duplicated, block: B:193:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:194:0x04a4 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x04b3 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x04c6 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x04d9 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0037 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x04ef A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0516 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0520 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x052d A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0542 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0563 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x056d A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003d A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0585 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x059d A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x05b6 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x05cf A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009e A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00af A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0100 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x013f A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0167 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x017d A[Catch: Exception -> 0x05fe, TRY_ENTER, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01a4 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01bb A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01e3 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01f1 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01fb A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0223 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0232 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x023c A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x024a  */
    /* JADX WARN: Code duplicated, block: B:74:0x024e A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0255  */
    /* JADX WARN: Code duplicated, block: B:77:0x0257  */
    /* JADX WARN: Code duplicated, block: B:80:0x0264 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0283 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0298  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b9 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02d7 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02e8 A[Catch: Exception -> 0x05fe, TryCatch #0 {Exception -> 0x05fe, blocks: (B:3:0x0008, B:5:0x000e, B:7:0x0012, B:9:0x001e, B:11:0x0022, B:19:0x0037, B:21:0x003d, B:23:0x006f, B:22:0x0059, B:27:0x0079, B:29:0x0081, B:30:0x0094, B:32:0x009e, B:33:0x00a5, B:35:0x00af, B:36:0x00f6, B:38:0x0100, B:39:0x0135, B:41:0x013f, B:42:0x015d, B:44:0x0167, B:45:0x016e, B:48:0x017d, B:49:0x019a, B:51:0x01a4, B:52:0x01af, B:54:0x01bb, B:55:0x01d9, B:57:0x01e3, B:59:0x01f1, B:61:0x01fb, B:62:0x0219, B:64:0x0223, B:67:0x0232, B:69:0x023c, B:74:0x024e, B:78:0x0258, B:80:0x0264, B:81:0x0277, B:83:0x0283, B:84:0x0290, B:87:0x029a, B:89:0x029e, B:91:0x02a4, B:92:0x02b9, B:93:0x02cf, B:95:0x02d7, B:96:0x02de, B:98:0x02e8, B:99:0x02ef, B:101:0x02f9, B:102:0x0300, B:104:0x0308, B:107:0x030f, B:108:0x031e, B:109:0x0322, B:111:0x032c, B:114:0x0333, B:117:0x0348, B:119:0x0352, B:121:0x0358, B:122:0x0362, B:125:0x036c, B:127:0x0376, B:128:0x037d, B:130:0x0387, B:131:0x038e, B:133:0x0398, B:134:0x03a1, B:136:0x03ab, B:137:0x03b4, B:139:0x03bc, B:141:0x03c2, B:143:0x03c8, B:148:0x03d7, B:149:0x03de, B:151:0x03e8, B:153:0x03ee, B:155:0x03f4, B:157:0x03fb, B:159:0x0400, B:161:0x0406, B:163:0x040a, B:175:0x044a, B:177:0x0452, B:179:0x0468, B:181:0x0472, B:182:0x0479, B:183:0x0482, B:185:0x0488, B:215:0x055b, B:188:0x0494, B:191:0x0499, B:192:0x04a0, B:194:0x04a4, B:201:0x0502, B:203:0x0516, B:205:0x0520, B:206:0x0523, B:208:0x052d, B:209:0x0538, B:211:0x0542, B:213:0x054c, B:214:0x0550, B:195:0x04b3, B:197:0x04c6, B:198:0x04d9, B:200:0x04ef, B:233:0x05e1, B:236:0x05ec, B:239:0x05f3, B:217:0x0563, B:219:0x056d, B:220:0x057b, B:222:0x0585, B:223:0x0593, B:225:0x059d, B:226:0x05ac, B:228:0x05b6, B:229:0x05c5, B:231:0x05cf, B:115:0x0342, B:164:0x040e, B:166:0x0419, B:167:0x0424, B:169:0x042e, B:170:0x0435, B:172:0x043f, B:12:0x0026, B:14:0x002a), top: B:242:0x0008 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:192:0x04a0. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0081, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00af, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x0100, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x013f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x017d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x01bb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x01fb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0264, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x02b9, please report this as an issue */
    public static final void updatePlayerBaseUI(UIHandler uIHandler, Player player, boolean z, boolean z2, boolean z3) {
        short[] sArr;
        int[] iArr;
        MyPet myPet;
        Mercenary mercenary;
        GLabel gLabel;
        GLabel gLabel2;
        GGameBar gGameBar;
        GLabel gLabel3;
        GGameBar gGameBar2;
        int i;
        short s;
        GLabel gLabel4;
        GLabel gLabel5;
        GLabel gLabel6;
        GLabel gLabel7;
        GLabel gLabel8;
        GGameIcon gGameIcon;
        GLabel gLabel9;
        GWindow gWindow;
        int labelColor;
        int i2;
        GWidget javaChild;
        GLinePanel gLinePanel;
        String str;
        short s2;
        int i3;
        short s3;
        int i4;
        String str2;
        GLabel gLabel10;
        GLabel gLabel11;
        GLabel gLabel12;
        GLabel gLabel13;
        GLabel gLabel14;
        GLabel gLabel15;
        GLabel gLabel16;
        GLabel gLabel17;
        GTextArea gTextArea;
        GGameBar gGameBar3;
        GLabel gLabel18;
        GLabel gLabel19;
        GLabel gLabel20;
        GGameIcon gGameIcon2;
        GWindow parentWindow;
        Model pet;
        GameSprite gameSpriteCreateSprite;
        short subType;
        boolean z4;
        boolean z5;
        GLabel gLabel21;
        GLabel gLabel22;
        GLabel gLabel23;
        GGameBar gGameBar4;
        GGameBar gGameBar5;
        GGameBar gGameBar6;
        GLabel gLabel24;
        GLabel gLabel25;
        GLabel gLabel26;
        GLabel gLabel27;
        GGameBar gGameBar7;
        GLabel gLabel28;
        GLabel gLabel29;
        GLabel gLabel30;
        GLabel gLabel31;
        GLabel gLabel32;
        GContainer frameContainer;
        try {
            UIListener listener = uIHandler.getListener();
            if (listener == null || !(listener instanceof PlayerInfoUIAction)) {
                sArr = null;
                iArr = null;
            } else {
                iArr = ((PlayerInfoUIAction) listener).buffAtt;
                sArr = ((PlayerInfoUIAction) listener).baseAtt;
            }
            if (player instanceof MyPet) {
                myPet = (MyPet) player;
            } else {
                if (player instanceof Mercenary) {
                    mercenary = (Mercenary) player;
                    myPet = null;
                } else {
                    myPet = null;
                }
                if (z3) {
                    frameContainer = uIHandler.getFrameContainer();
                    if (z2) {
                        frameContainer.add(uIHandler.getGWidgetByEventType(55));
                        frameContainer.add(uIHandler.getGWidgetByEventType(58));
                        frameContainer.add(uIHandler.getGWidgetByEventType(59));
                    } else {
                        frameContainer.add(uIHandler.getGWidgetByEventType(3));
                        frameContainer.add(uIHandler.getGWidgetByEventType(4));
                        frameContainer.add(uIHandler.getGWidgetByEventType(5));
                    }
                    uIHandler.show();
                }
                if (z) {
                    gLabel28 = (GLabel) uIHandler.getGWidgetByEventType(50);
                    if (gLabel28 != null) {
                        gLabel28.setText("" + ((int) player.getLevel()));
                    }
                    gLabel29 = (GLabel) uIHandler.getGWidgetByEventType(51);
                    if (gLabel29 != null) {
                        gLabel29.setText(player.getClientUid(false));
                    }
                    gLabel30 = (GLabel) uIHandler.getGWidgetByEventType(1);
                    if (gLabel30 != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(player.getName());
                        sb.append(" ");
                        sb.append(Utilities.manageString(GameText.getText(177), ((int) player.getLevel()) + ""));
                        sb.append("(ID:");
                        sb.append(player.getClientUid(false));
                        sb.append(")");
                        gLabel30.setText(sb.toString());
                    }
                    gLabel31 = (GLabel) uIHandler.getGWidgetByEventType(91);
                    if (gLabel31 != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(Utilities.manageString(GameText.getText(177), ((int) player.getLevel()) + ""));
                        sb2.append(Define.getJobString(player.getJob()));
                        gLabel31.setText(sb2.toString());
                    }
                    gLabel32 = (GLabel) uIHandler.getGWidgetByEventType(92);
                    if (gLabel32 != null) {
                        gLabel32.setText(Utilities.manageString(GameText.getText(177), ((int) player.getLevel2()) + ""));
                    }
                }
                gLabel = (GLabel) uIHandler.getGWidgetByEventType(52);
                if (gLabel != null) {
                    gLabel.setText(player.getName());
                }
                gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(9);
                if (gLabel2 != null) {
                    gLabel2.setText(player.get(2) + "/" + player.get(29));
                }
                gGameBar = (GGameBar) uIHandler.getGWidgetByEventType(8);
                if (gGameBar != null) {
                    gGameBar.setValue(player.get(29), player.get(2));
                }
                gLabel3 = (GLabel) uIHandler.getGWidgetByEventType(11);
                if (gLabel3 != null) {
                    gLabel3.setText(player.get(3) + "/" + player.get(30));
                }
                gGameBar2 = (GGameBar) uIHandler.getGWidgetByEventType(10);
                if (gGameBar2 != null) {
                    gGameBar2.setValue(player.get(30), player.get(3));
                }
                if (z) {
                    gLabel27 = (GLabel) uIHandler.getGWidgetByEventType(13);
                    if (gLabel27 != null) {
                        gLabel27.setText(player.get(0) + "/" + player.get(1));
                    }
                    gGameBar7 = (GGameBar) uIHandler.getGWidgetByEventType(12);
                    if (gGameBar7 != null) {
                        gGameBar7.setValue(player.get(1), player.get(0));
                    }
                }
                i = 6;
                if (z) {
                    gLabel14 = (GLabel) uIHandler.getGWidgetByEventType(15);
                    if (gLabel14 != null) {
                        gLabel14.setText(Define.getJobString(player.getJob()));
                    }
                    if (z2) {
                        if (myPet != null) {
                            if (uIHandler.getSubType() == 4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            gLabel21 = (GLabel) uIHandler.getGWidgetByEventType(62);
                            if (gLabel21 != null) {
                                gLabel21.setText("" + myPet.get(83));
                            }
                            gLabel22 = (GLabel) uIHandler.getGWidgetByEventType(64);
                            if (gLabel22 != null) {
                                gLabel22.setText(Define.getGradeString((byte) myPet.get(82), true));
                            }
                            gLabel23 = (GLabel) uIHandler.getGWidgetByEventType(66);
                            if (gLabel23 != null) {
                                if (!z5 && (myPet.owner == null || myPet.owner != GameWorld.myPlayer)) {
                                    gLabel23.setText(((int) myPet.petmaxage) + "");
                                } else {
                                    gLabel23.setText(myPet.getPetAge() + "");
                                }
                            }
                            gGameBar4 = (GGameBar) uIHandler.getGWidgetByEventType(6);
                            if (gGameBar4 != null) {
                                gGameBar4.setValue(10, myPet.cp);
                            }
                            gGameBar5 = (GGameBar) uIHandler.getGWidgetByEventType(80);
                            if (gGameBar5 != null) {
                                gGameBar5.setValue(100, myPet.grow);
                            }
                            gGameBar6 = (GGameBar) uIHandler.getGWidgetByEventType(81);
                            if (gGameBar6 != null) {
                                gGameBar6.setValue(100, myPet.compre);
                            }
                            gLabel24 = (GLabel) uIHandler.getGWidgetByEventType(83);
                            if (gLabel24 != null) {
                                if (myPet.grow != -1 && z5) {
                                    gLabel24.setShow(true);
                                    gLabel24.setText(GameText.STR_RAMDOM);
                                    gLabel24.setOffsetXY(-8, 0);
                                } else {
                                    gLabel24.setShow(false);
                                }
                            }
                            gLabel25 = (GLabel) uIHandler.getGWidgetByEventType(84);
                            if (gLabel25 != null) {
                                s = -1;
                                if (myPet.compre != -1 && z5) {
                                    gLabel25.setShow(true);
                                    gLabel25.setText(GameText.STR_RAMDOM);
                                    gLabel25.setOffsetXY(-8, 0);
                                } else {
                                    gLabel25.setShow(false);
                                }
                            } else {
                                s = -1;
                            }
                            gLabel26 = (GLabel) uIHandler.getGWidgetByEventType(82);
                            if (gLabel26 != null) {
                                if (myPet.getVipLevel() > 0) {
                                    gLabel26.setIconValue(myPet.getVipLevel2(), 16384);
                                } else {
                                    gLabel26.setSetting(16384, false);
                                }
                            }
                        } else {
                            s = -1;
                        }
                        if (mercenary != null) {
                            gTextArea = (GTextArea) uIHandler.getGWidgetByEventType(71);
                            if (gTextArea != null) {
                                gTextArea.setText(mercenary.getInfo());
                            }
                            gGameBar3 = (GGameBar) uIHandler.getGWidgetByEventType(74);
                            if (gGameBar3 != null) {
                                gGameBar3.setValue(100, mercenary.strength);
                            }
                            gLabel18 = (GLabel) uIHandler.getGWidgetByEventType(70);
                            if (gLabel18 != null) {
                                gLabel18.setText(Define.getMercenaryFightString(mercenary.monstertype));
                            }
                            gLabel19 = (GLabel) uIHandler.getGWidgetByEventType(65);
                            if (gLabel19 != null) {
                                gLabel19.setText(Define.getAtkTypeString(mercenary.atkType));
                            }
                            gLabel20 = (GLabel) uIHandler.getGWidgetByEventType(66);
                            if (gLabel20 != null && !mercenary.isFollower()) {
                                if (uIHandler.getParent() != null) {
                                    subType = uIHandler.getParent().getSubType();
                                } else {
                                    subType = s;
                                }
                                if (subType == 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                gLabel20.setText(mercenary.getCoolDownTime(z4));
                            }
                            gGameIcon2 = (GGameIcon) uIHandler.getGWidgetByEventType(73);
                            if (gGameIcon2 != null && !mercenary.isFollower()) {
                                pet = mercenary.getPet();
                                if (pet != null) {
                                    gameSpriteCreateSprite = pet.createSprite(false);
                                } else {
                                    gameSpriteCreateSprite = null;
                                }
                                gGameIcon2.setSprite(gameSpriteCreateSprite);
                            }
                            if (gGameIcon2 != null && (parentWindow = gGameIcon2.getParentWindow()) != null && parentWindow.focusWidget == null) {
                                parentWindow.setFirstFocus();
                            }
                        }
                    } else {
                        s = -1;
                        gLabel15 = (GLabel) uIHandler.getGWidgetByEventType(14);
                        if (gLabel15 != null) {
                            gLabel15.setText(Define.getRaceString(player.getRace()));
                        }
                        gLabel16 = (GLabel) uIHandler.getGWidgetByEventType(16);
                        if (gLabel16 != null) {
                            gLabel16.setText(player.getCountryRankStr());
                        }
                        gLabel17 = (GLabel) uIHandler.getGWidgetByEventType(17);
                        if (gLabel17 != null) {
                            gLabel17.setText(player.getCountryName());
                        }
                    }
                } else {
                    s = -1;
                }
                if (!z2 && (gLabel13 = (GLabel) uIHandler.getGWidgetByEventType(6)) != null) {
                    gLabel13.setText("" + player.get(4));
                }
                if (!z2) {
                    gLabel9 = (GLabel) uIHandler.getGWidgetByEventType(44);
                    if (gLabel9 != null) {
                        gLabel9.setShow(isChangeAttValue(iArr, sArr));
                    }
                    gWindow = (GWindow) uIHandler.getGWidgetByEventType(4);
                    labelColor = s;
                    i2 = 0;
                    while (i2 < gWindow.getChildNum()) {
                        javaChild = gWindow.getJavaChild(i2);
                        if (javaChild != null && (javaChild instanceof GLinePanel)) {
                            gLinePanel = (GLinePanel) javaChild;
                            switch (javaChild.getEventType()) {
                                case 24:
                                    str = GameText.STR_ATTR_STR;
                                    s2 = player.str;
                                    i3 = i;
                                    s3 = sArr[0];
                                    i4 = iArr[0];
                                    str2 = str + ":";
                                    if (z) {
                                        gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                        if (gLabel11 != null) {
                                            gLabel11.setText(str2);
                                        }
                                        gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                        if (gLabel12 != null) {
                                            gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                        }
                                        gLinePanel.setObj(new Integer(i3));
                                    }
                                    if (i2 == 0 && (gLabel10 = (GLabel) gLinePanel.getJavaChildByEvent(41)) != null) {
                                        labelColor = gLabel10.getLabelColor();
                                    }
                                    setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                    break;
                                case 25:
                                    str = GameText.STR_ATTR_CON;
                                    s2 = player.con;
                                    s3 = sArr[1];
                                    i4 = iArr[1];
                                    i3 = 7;
                                    str2 = str + ":";
                                    if (z) {
                                        gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                        if (gLabel11 != null) {
                                            gLabel11.setText(str2);
                                        }
                                        gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                        if (gLabel12 != null) {
                                            gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                        }
                                        gLinePanel.setObj(new Integer(i3));
                                    }
                                    if (i2 == 0) {
                                        labelColor = gLabel10.getLabelColor();
                                    }
                                    setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                    break;
                                case 26:
                                    str = GameText.STR_ATTR_AGI;
                                    s2 = player.agi;
                                    s3 = sArr[2];
                                    i4 = iArr[2];
                                    i3 = 8;
                                    str2 = str + ":";
                                    if (z) {
                                        gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                        if (gLabel11 != null) {
                                            gLabel11.setText(str2);
                                        }
                                        gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                        if (gLabel12 != null) {
                                            gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                        }
                                        gLinePanel.setObj(new Integer(i3));
                                    }
                                    if (i2 == 0) {
                                        labelColor = gLabel10.getLabelColor();
                                    }
                                    setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                    break;
                                case 27:
                                    str = GameText.STR_ATTR_ILT;
                                    s2 = player.ilt;
                                    s3 = sArr[3];
                                    i4 = iArr[3];
                                    i3 = 9;
                                    str2 = str + ":";
                                    if (z) {
                                        gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                        if (gLabel11 != null) {
                                            gLabel11.setText(str2);
                                        }
                                        gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                        if (gLabel12 != null) {
                                            gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                        }
                                        gLinePanel.setObj(new Integer(i3));
                                    }
                                    if (i2 == 0) {
                                        labelColor = gLabel10.getLabelColor();
                                    }
                                    setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                    break;
                                case 28:
                                    str = GameText.STR_ATTR_WIS;
                                    s2 = player.wis;
                                    s3 = sArr[4];
                                    i4 = iArr[4];
                                    i3 = 10;
                                    str2 = str + ":";
                                    if (z) {
                                        gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                        if (gLabel11 != null) {
                                            gLabel11.setText(str2);
                                        }
                                        gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                        if (gLabel12 != null) {
                                            gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                        }
                                        gLinePanel.setObj(new Integer(i3));
                                    }
                                    if (i2 == 0) {
                                        labelColor = gLabel10.getLabelColor();
                                    }
                                    setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                    break;
                                default:
                                    break;
                            }
                        }
                        i2++;
                        i = 6;
                    }
                } else {
                    gLabel4 = (GLabel) uIHandler.getGWidgetByEventType(24);
                    if (gLabel4 != null) {
                        gLabel4.setText(Player.getAttDesc(player.str, player.get(6)));
                    }
                    gLabel5 = (GLabel) uIHandler.getGWidgetByEventType(25);
                    if (gLabel5 != null) {
                        gLabel5.setText(Player.getAttDesc(player.con, player.get(7)));
                    }
                    gLabel6 = (GLabel) uIHandler.getGWidgetByEventType(26);
                    if (gLabel6 != null) {
                        gLabel6.setText(Player.getAttDesc(player.agi, player.get(8)));
                    }
                    gLabel7 = (GLabel) uIHandler.getGWidgetByEventType(27);
                    if (gLabel7 != null) {
                        gLabel7.setText(Player.getAttDesc(player.ilt, player.get(9)));
                    }
                    gLabel8 = (GLabel) uIHandler.getGWidgetByEventType(28);
                    if (gLabel8 != null) {
                        gLabel8.setText(Player.getAttDesc(player.wis, player.get(10)));
                    }
                }
                if (z || (gGameIcon = (GGameIcon) uIHandler.getGWidgetByEventType(7)) == null) {
                }
                if (mercenary == null || !mercenary.isFollower()) {
                    gGameIcon.setSprite(GameSprite.cloneSprite(player.getPlayerSprite()));
                    return;
                }
                return;
            }
            mercenary = null;
            if (z3) {
                frameContainer = uIHandler.getFrameContainer();
                if (z2) {
                    frameContainer.add(uIHandler.getGWidgetByEventType(55));
                    frameContainer.add(uIHandler.getGWidgetByEventType(58));
                    frameContainer.add(uIHandler.getGWidgetByEventType(59));
                } else {
                    frameContainer.add(uIHandler.getGWidgetByEventType(3));
                    frameContainer.add(uIHandler.getGWidgetByEventType(4));
                    frameContainer.add(uIHandler.getGWidgetByEventType(5));
                }
                uIHandler.show();
            }
            if (z) {
                gLabel28 = (GLabel) uIHandler.getGWidgetByEventType(50);
                if (gLabel28 != null) {
                    gLabel28.setText("" + ((int) player.getLevel()));
                }
                gLabel29 = (GLabel) uIHandler.getGWidgetByEventType(51);
                if (gLabel29 != null) {
                    gLabel29.setText(player.getClientUid(false));
                }
                gLabel30 = (GLabel) uIHandler.getGWidgetByEventType(1);
                if (gLabel30 != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(player.getName());
                    sb3.append(" ");
                    sb3.append(Utilities.manageString(GameText.getText(177), ((int) player.getLevel()) + ""));
                    sb3.append("(ID:");
                    sb3.append(player.getClientUid(false));
                    sb3.append(")");
                    gLabel30.setText(sb3.toString());
                }
                gLabel31 = (GLabel) uIHandler.getGWidgetByEventType(91);
                if (gLabel31 != null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(Utilities.manageString(GameText.getText(177), ((int) player.getLevel()) + ""));
                    sb4.append(Define.getJobString(player.getJob()));
                    gLabel31.setText(sb4.toString());
                }
                gLabel32 = (GLabel) uIHandler.getGWidgetByEventType(92);
                if (gLabel32 != null) {
                    gLabel32.setText(Utilities.manageString(GameText.getText(177), ((int) player.getLevel2()) + ""));
                }
            }
            gLabel = (GLabel) uIHandler.getGWidgetByEventType(52);
            if (gLabel != null) {
                gLabel.setText(player.getName());
            }
            gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(9);
            if (gLabel2 != null) {
                gLabel2.setText(player.get(2) + "/" + player.get(29));
            }
            gGameBar = (GGameBar) uIHandler.getGWidgetByEventType(8);
            if (gGameBar != null) {
                gGameBar.setValue(player.get(29), player.get(2));
            }
            gLabel3 = (GLabel) uIHandler.getGWidgetByEventType(11);
            if (gLabel3 != null) {
                gLabel3.setText(player.get(3) + "/" + player.get(30));
            }
            gGameBar2 = (GGameBar) uIHandler.getGWidgetByEventType(10);
            if (gGameBar2 != null) {
                gGameBar2.setValue(player.get(30), player.get(3));
            }
            if (z) {
                gLabel27 = (GLabel) uIHandler.getGWidgetByEventType(13);
                if (gLabel27 != null) {
                    gLabel27.setText(player.get(0) + "/" + player.get(1));
                }
                gGameBar7 = (GGameBar) uIHandler.getGWidgetByEventType(12);
                if (gGameBar7 != null) {
                    gGameBar7.setValue(player.get(1), player.get(0));
                }
            }
            i = 6;
            if (z) {
                gLabel14 = (GLabel) uIHandler.getGWidgetByEventType(15);
                if (gLabel14 != null) {
                    gLabel14.setText(Define.getJobString(player.getJob()));
                }
                if (z2) {
                    if (myPet != null) {
                        if (uIHandler.getSubType() == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        gLabel21 = (GLabel) uIHandler.getGWidgetByEventType(62);
                        if (gLabel21 != null) {
                            gLabel21.setText("" + myPet.get(83));
                        }
                        gLabel22 = (GLabel) uIHandler.getGWidgetByEventType(64);
                        if (gLabel22 != null) {
                            gLabel22.setText(Define.getGradeString((byte) myPet.get(82), true));
                        }
                        gLabel23 = (GLabel) uIHandler.getGWidgetByEventType(66);
                        if (gLabel23 != null) {
                            if (!z5) {
                                gLabel23.setText(myPet.getPetAge() + "");
                            } else {
                                gLabel23.setText(myPet.getPetAge() + "");
                            }
                        }
                        gGameBar4 = (GGameBar) uIHandler.getGWidgetByEventType(6);
                        if (gGameBar4 != null) {
                            gGameBar4.setValue(10, myPet.cp);
                        }
                        gGameBar5 = (GGameBar) uIHandler.getGWidgetByEventType(80);
                        if (gGameBar5 != null) {
                            gGameBar5.setValue(100, myPet.grow);
                        }
                        gGameBar6 = (GGameBar) uIHandler.getGWidgetByEventType(81);
                        if (gGameBar6 != null) {
                            gGameBar6.setValue(100, myPet.compre);
                        }
                        gLabel24 = (GLabel) uIHandler.getGWidgetByEventType(83);
                        if (gLabel24 != null) {
                            if (myPet.grow != -1) {
                                gLabel24.setShow(false);
                            } else {
                                gLabel24.setShow(false);
                            }
                        }
                        gLabel25 = (GLabel) uIHandler.getGWidgetByEventType(84);
                        if (gLabel25 != null) {
                            s = -1;
                            if (myPet.compre != -1) {
                                gLabel25.setShow(false);
                            } else {
                                gLabel25.setShow(false);
                            }
                        } else {
                            s = -1;
                        }
                        gLabel26 = (GLabel) uIHandler.getGWidgetByEventType(82);
                        if (gLabel26 != null) {
                            if (myPet.getVipLevel() > 0) {
                                gLabel26.setIconValue(myPet.getVipLevel2(), 16384);
                            } else {
                                gLabel26.setSetting(16384, false);
                            }
                        }
                    } else {
                        s = -1;
                    }
                    if (mercenary != null) {
                        gTextArea = (GTextArea) uIHandler.getGWidgetByEventType(71);
                        if (gTextArea != null) {
                            gTextArea.setText(mercenary.getInfo());
                        }
                        gGameBar3 = (GGameBar) uIHandler.getGWidgetByEventType(74);
                        if (gGameBar3 != null) {
                            gGameBar3.setValue(100, mercenary.strength);
                        }
                        gLabel18 = (GLabel) uIHandler.getGWidgetByEventType(70);
                        if (gLabel18 != null) {
                            gLabel18.setText(Define.getMercenaryFightString(mercenary.monstertype));
                        }
                        gLabel19 = (GLabel) uIHandler.getGWidgetByEventType(65);
                        if (gLabel19 != null) {
                            gLabel19.setText(Define.getAtkTypeString(mercenary.atkType));
                        }
                        gLabel20 = (GLabel) uIHandler.getGWidgetByEventType(66);
                        if (gLabel20 != null) {
                            if (uIHandler.getParent() != null) {
                                subType = uIHandler.getParent().getSubType();
                            } else {
                                subType = s;
                            }
                            if (subType == 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            gLabel20.setText(mercenary.getCoolDownTime(z4));
                        }
                        gGameIcon2 = (GGameIcon) uIHandler.getGWidgetByEventType(73);
                        if (gGameIcon2 != null) {
                            pet = mercenary.getPet();
                            if (pet != null) {
                                gameSpriteCreateSprite = pet.createSprite(false);
                            } else {
                                gameSpriteCreateSprite = null;
                            }
                            gGameIcon2.setSprite(gameSpriteCreateSprite);
                        }
                        if (gGameIcon2 != null) {
                            parentWindow.setFirstFocus();
                        }
                    }
                } else {
                    s = -1;
                    gLabel15 = (GLabel) uIHandler.getGWidgetByEventType(14);
                    if (gLabel15 != null) {
                        gLabel15.setText(Define.getRaceString(player.getRace()));
                    }
                    gLabel16 = (GLabel) uIHandler.getGWidgetByEventType(16);
                    if (gLabel16 != null) {
                        gLabel16.setText(player.getCountryRankStr());
                    }
                    gLabel17 = (GLabel) uIHandler.getGWidgetByEventType(17);
                    if (gLabel17 != null) {
                        gLabel17.setText(player.getCountryName());
                    }
                }
            } else {
                s = -1;
            }
            if (!z2) {
                gLabel13.setText("" + player.get(4));
            }
            if (!z2) {
                gLabel9 = (GLabel) uIHandler.getGWidgetByEventType(44);
                if (gLabel9 != null) {
                    gLabel9.setShow(isChangeAttValue(iArr, sArr));
                }
                gWindow = (GWindow) uIHandler.getGWidgetByEventType(4);
                labelColor = s;
                i2 = 0;
                while (i2 < gWindow.getChildNum()) {
                    javaChild = gWindow.getJavaChild(i2);
                    if (javaChild != null) {
                        gLinePanel = (GLinePanel) javaChild;
                        switch (javaChild.getEventType()) {
                            case 24:
                                str = GameText.STR_ATTR_STR;
                                s2 = player.str;
                                i3 = i;
                                s3 = sArr[0];
                                i4 = iArr[0];
                                str2 = str + ":";
                                if (z) {
                                    gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                    if (gLabel11 != null) {
                                        gLabel11.setText(str2);
                                    }
                                    gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                    if (gLabel12 != null) {
                                        gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                    }
                                    gLinePanel.setObj(new Integer(i3));
                                }
                                if (i2 == 0) {
                                    labelColor = gLabel10.getLabelColor();
                                }
                                setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                break;
                            case 25:
                                str = GameText.STR_ATTR_CON;
                                s2 = player.con;
                                s3 = sArr[1];
                                i4 = iArr[1];
                                i3 = 7;
                                str2 = str + ":";
                                if (z) {
                                    gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                    if (gLabel11 != null) {
                                        gLabel11.setText(str2);
                                    }
                                    gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                    if (gLabel12 != null) {
                                        gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                    }
                                    gLinePanel.setObj(new Integer(i3));
                                }
                                if (i2 == 0) {
                                    labelColor = gLabel10.getLabelColor();
                                }
                                setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                break;
                            case 26:
                                str = GameText.STR_ATTR_AGI;
                                s2 = player.agi;
                                s3 = sArr[2];
                                i4 = iArr[2];
                                i3 = 8;
                                str2 = str + ":";
                                if (z) {
                                    gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                    if (gLabel11 != null) {
                                        gLabel11.setText(str2);
                                    }
                                    gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                    if (gLabel12 != null) {
                                        gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                    }
                                    gLinePanel.setObj(new Integer(i3));
                                }
                                if (i2 == 0) {
                                    labelColor = gLabel10.getLabelColor();
                                }
                                setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                break;
                            case 27:
                                str = GameText.STR_ATTR_ILT;
                                s2 = player.ilt;
                                s3 = sArr[3];
                                i4 = iArr[3];
                                i3 = 9;
                                str2 = str + ":";
                                if (z) {
                                    gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                    if (gLabel11 != null) {
                                        gLabel11.setText(str2);
                                    }
                                    gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                    if (gLabel12 != null) {
                                        gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                    }
                                    gLinePanel.setObj(new Integer(i3));
                                }
                                if (i2 == 0) {
                                    labelColor = gLabel10.getLabelColor();
                                }
                                setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                break;
                            case 28:
                                str = GameText.STR_ATTR_WIS;
                                s2 = player.wis;
                                s3 = sArr[4];
                                i4 = iArr[4];
                                i3 = 10;
                                str2 = str + ":";
                                if (z) {
                                    gLabel11 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                                    if (gLabel11 != null) {
                                        gLabel11.setText(str2);
                                    }
                                    gLabel12 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                                    if (gLabel12 != null) {
                                        gLabel12.setText(Player.getAttDesc(s2, player.get(i3)));
                                    }
                                    gLinePanel.setObj(new Integer(i3));
                                }
                                if (i2 == 0) {
                                    labelColor = gLabel10.getLabelColor();
                                }
                                setText((GLabel) gLinePanel.getJavaChildByEvent(42), i4, s3, labelColor);
                                break;
                            default:
                                break;
                        }
                    }
                    i2++;
                    i = 6;
                }
            } else {
                gLabel4 = (GLabel) uIHandler.getGWidgetByEventType(24);
                if (gLabel4 != null) {
                    gLabel4.setText(Player.getAttDesc(player.str, player.get(6)));
                }
                gLabel5 = (GLabel) uIHandler.getGWidgetByEventType(25);
                if (gLabel5 != null) {
                    gLabel5.setText(Player.getAttDesc(player.con, player.get(7)));
                }
                gLabel6 = (GLabel) uIHandler.getGWidgetByEventType(26);
                if (gLabel6 != null) {
                    gLabel6.setText(Player.getAttDesc(player.agi, player.get(8)));
                }
                gLabel7 = (GLabel) uIHandler.getGWidgetByEventType(27);
                if (gLabel7 != null) {
                    gLabel7.setText(Player.getAttDesc(player.ilt, player.get(9)));
                }
                gLabel8 = (GLabel) uIHandler.getGWidgetByEventType(28);
                if (gLabel8 != null) {
                    gLabel8.setText(Player.getAttDesc(player.wis, player.get(10)));
                }
            }
            if (z) {
            }
        } catch (Exception unused) {
        }
    }

    public static void doDropSkill(Player player, Skill skill) {
        if (MsgHandler.waitForRequest(MsgHandler.createDropSkill(skill.id, player.getType() == 4 ? (byte) 1 : (byte) 0))) {
            Message receiveMsg = MsgHandler.getReceiveMsg();
            int i = receiveMsg.getInt();
            int i2 = receiveMsg.getInt();
            byte b = receiveMsg.getByte();
            int i3 = receiveMsg.getInt();
            Skill skillByID = player.getSkillByID(i);
            if (skillByID == null) {
                return;
            }
            player.removeSkill(skillByID);
            player.sp = i2;
            GameWorld.myPlayer.setMoneyByType(b, i3);
        }
    }

    public static String getAttributeText(int i) {
        if (i >= 39 && i <= 44) {
            i -= 7;
        }
        if (i >= 0) {
            String[] strArr = ATTRIBUTE_TEXT;
            if (i >= strArr.length) {
                return "";
            }
            return strArr[i];
        }
        return "";
    }

    private void initAttributeText(Player player) {
        StringBuilder sb;
        StringBuilder sb2;
        String str;
        Player player2 = new Player();
        player2.setLevel(player.getLevel());
        Battle battle = new Battle();
        String str2 = ((int) player.getLevel()) + "";
        String str3 = player.get(33) + "";
        String str4 = player.get(34) + "";
        String str5 = player.get(35) + "";
        String str6 = battle.calc(8, player, player2, null) + "";
        String str7 = battle.calc(9, player, player2, null) + "";
        String str8 = battle.calc(10, player, player2, null) + "";
        int iCalc = battle.calc(3, player, player2, null);
        if (iCalc > 100) {
            iCalc = 100;
        }
        String str9 = iCalc + "";
        String pointValue = Tool.getPointValue(player.get(44), 1);
        String str10 = battle.calc(14, player, player2, null) + "";
        int i = player.get(48);
        if (i > 700) {
            i = 700;
        }
        String pointValue2 = Tool.getPointValue(i, 1);
        String pointValue3 = Tool.getPointValue(player.get(49), 1);
        String str11 = battle.calc(21, player, player2, null) + "";
        String str12 = player.get(52) + "";
        String str13 = player.get(59) + "";
        String str14 = player.get(46) + "";
        String str15 = player.get(60) + "";
        String str16 = player.get(61) + "";
        String str17 = battle.calc(23, player, player2, null) + "";
        String str18 = battle.calc(24, player, player2, null) + "";
        String str19 = Tool.getPointValue(player.get(57), 1) + "";
        String str20 = Tool.getPointValue(player.get(58), 1) + "";
        String str21 = battle.calc(22, player, player2, null) + "";
        Utilities.manageString(GameText.getText(177), ((int) player.getLevel2()) + "");
        int old = player.get(29) - player.getOld(29);
        if (old > 0) {
            sb = new StringBuilder("+");
            sb.append(old);
        } else {
            sb = new StringBuilder();
            sb.append(old);
            sb.append("");
        }
        String string = sb.toString();
        int old2 = player.get(30) - player.getOld(30);
        if (old2 > 0) {
            sb2 = new StringBuilder("+");
            sb2.append(old2);
        } else {
            sb2 = new StringBuilder();
            sb2.append(old2);
            sb2.append("");
        }
        String string2 = sb2.toString();
        String str22 = player.get(2) + "/" + player.get(29);
        String str23 = player.get(3) + "/" + player.get(30);
        if (player.getType() == 4 || player.getType() == 7) {
            String petBornStatusInfo = ((MyPet) player).getPetBornStatusInfo(false, 0, true);
            if (Tool.isNullText(petBornStatusInfo)) {
                str = GameText.STR_BORNSTATUS_INFO_NO;
            } else {
                str = GameText.STR_BORNSTATUS_INFO_HAVE + petBornStatusInfo;
            }
        } else {
            str = "";
        }
        this.CHANGE_TEXT = new String[][]{new String[]{str22}, new String[]{str23}, new String[]{string, string2}, new String[]{str}, new String[0], new String[]{str3 + "~" + str4}, new String[]{str5}, new String[0], new String[0], new String[0], new String[]{str2, str6}, new String[]{str2, str7}, new String[]{str2, str8}, new String[0], new String[0], new String[]{str2, str9, pointValue}, new String[]{str2, str10}, new String[]{pointValue2, pointValue2}, new String[]{pointValue3, pointValue3}, new String[]{str2, str11}, new String[]{str12}, new String[]{str13}, new String[]{str14, "70"}, new String[]{str15}, new String[]{str16}, new String[0], new String[]{str17, str17}, new String[]{str18, str18}, new String[]{str19}, new String[]{str20}, new String[]{str21}, new String[]{player.get(250) + ""}, new String[]{player.get(200) + ""}, new String[]{player.get(201) + ""}, new String[]{player.get(202) + ""}, new String[]{player.get(203) + ""}, new String[]{player.get(204) + ""}, new String[]{player.get(205) + ""}};
    }

    public String getPlayerAttributeText(int i) {
        initAttributeText(this.opePlayer);
        if (i >= 39 && i <= 44) {
            i -= 7;
        }
        if (i < 0 || i >= this.CHANGE_TEXT.length) {
            return GameText.STR_NO_DESC;
        }
        return Utilities.manageString(getAttributeText(i), this.CHANGE_TEXT[i]);
    }

    private void initSocietyText(Player player) {
        String str;
        String str2;
        Item item;
        if (player == null) {
            return;
        }
        String str3 = player.get(11) + "";
        String str4 = player.get(12) + "";
        String str5 = player.get(13) + "";
        if (player.titleInfos.size() > 0) {
            str = "";
            for (TitleInfo titleInfo : player.titleInfos) {
                if (titleInfo.getPower().shortValue() > 0) {
                    str = str + Define.getPowerDesc(titleInfo.getPower().shortValue(), titleInfo.getPowervalue().shortValue()) + "\n";
                }
            }
        } else {
            str = "";
        }
        if (Tool.isNullText(str)) {
            str = GameText.STR_NEW_TITLE_INFO;
        }
        if (!GameWorld.isQQVip) {
            str2 = "VIP";
        } else if (!GameWorld.isVip(player) && player.getSuperQqLevel() > 0) {
            str2 = GameText.STR_SUPER_QQ;
        } else {
            str2 = GameText.STR_QQ_DIAMOND;
        }
        String str6 = new String[]{GameText.STR_NO_VIP_INFO, GameText2.STR_NO_VIP_INFO1, GameText2.STR_NO_VIP_INFO2, GameText2.STR_NO_VIP_INFO3, GameText2.STR_NO_VIP_INFO4, GameText2.STR_NO_VIP_INFO5, GameText2.STR_NO_VIP_INFO6, GameText2.STR_NO_VIP_INFO7, GameText2.STR_NO_VIP_INFO8, GameText2.STR_NO_VIP_INFO9}[GameWorld.myPlayer.getVipLevel2()];
        String strManageString = Utilities.manageString(GameText.STR_OPEN_VIP, str2) + str6;
        if (player == GameWorld.myPlayer && GameWorld.isVip(player)) {
            strManageString = Utilities.manageString(GameText.STR_VIP_TIME, new String[]{str2, ListPlayer.getTime((player.bag == null || (item = player.bag.getItem(17)) == null) ? 0L : item.expireTime - System.currentTimeMillis()) + "\n" + str6});
            if (GameWorld.isQQVip) {
                strManageString = "\n" + str6;
            }
        }
        this.SOCIETY_CHANGE_TEXT = new String[][]{new String[]{str3}, new String[]{str4}, new String[]{str5}, new String[0], new String[0], new String[0], new String[]{player.combatPoint + ""}, new String[]{player.getEnchantValue() + ""}, new String[]{player.exp2 + "", player.expMax2 + ""}, new String[]{strManageString}, new String[0], new String[0], new String[0], new String[0], new String[0], new String[0], new String[]{str}, new String[0], new String[0]};
    }

    public String getSocietyExplain(int i) {
        initSocietyText(this.opePlayer);
        if (i >= 0) {
            String[] strArr = SOCIETY_EXPLAIN;
            if (i >= strArr.length) {
                return GameText.STR_NO_DESC;
            }
            return Utilities.manageString(strArr[i], this.SOCIETY_CHANGE_TEXT[i]);
        }
        return GameText.STR_NO_DESC;
    }

    public static final void updateDataToRadiersPlayerInfoUI(UIHandler uIHandler, Object obj, int i, boolean z) {
        if (uIHandler == null || obj == null) {
            return;
        }
        try {
            Player player = (Player) obj;
            uIHandler.getFrameContainer().setObj(player);
            if (i == -1) {
                i = UIDefine.EVENT_RAIDERS_PLAYER_TAB_BASE;
            }
            if (z) {
                cleanRadiersPlayerInfoTabGWidget(uIHandler);
            }
            switch (i) {
                case UIDefine.EVENT_RAIDERS_PLAYER_TAB_BASE /* 12702 */:
                    GGameIcon gGameIcon = (GGameIcon) uIHandler.getGWidgetByEventType(33);
                    if (gGameIcon != null) {
                        gGameIcon.setSprite(GameSprite.cloneSprite(player.getPlayerSprite()));
                    }
                    UIHandler.updateBagEquipItemToGIcon(uIHandler, player.bag);
                    updateRaidersPlayerBaseUI(uIHandler, player, z, true);
                    break;
                case UIDefine.EVENT_RAIDERS_PLAYER_TAB_ATTR /* 12703 */:
                    updatePlayerAttributeUI(uIHandler, player, z);
                    break;
                case UIDefine.EVENT_RAIDERS_PLAYER_TAB_SKILL /* 12704 */:
                    addSkillPanelTab(uIHandler);
                    updatePlayerSkillUI(uIHandler, player, true);
                    break;
                case UIDefine.EVENT_RAIDERS_PLAYER_TAB_SOCIETY /* 12705 */:
                    updatePlayerSocietyUI(uIHandler, player, z);
                    break;
            }
            addRaidersPlayerInfoTabGWidget(uIHandler, i);
        } catch (Exception unused) {
        }
    }

    private static final void cleanRadiersPlayerInfoTabGWidget(UIHandler uIHandler) throws Exception {
        GContainer frameContainer = uIHandler.getFrameContainer();
        frameContainer.remove(uIHandler.getGWidgetByEventType(UIDefine.EVENT_RAIDERS_PLAYER_FRAME), false);
        frameContainer.remove(uIHandler.getGWidgetByEventType(3105), false);
        frameContainer.remove(uIHandler.getGWidgetByEventType(37), false);
    }

    public static final void updateRaidersPlayerBaseUI(UIHandler uIHandler, Player player, boolean z, boolean z2) {
        short[] sArr;
        int[] iArr;
        String str;
        short s;
        short s2;
        int i;
        int i2;
        GLabel gLabel;
        String str2;
        try {
            GLabel gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_RAIDERS_PLAYER_NAME);
            char c = 1;
            if (gLabel2 != null) {
                if (player != null) {
                    str2 = player.getName() + player.getClientUid(true);
                } else {
                    str2 = "";
                }
                gLabel2.setText(str2);
            }
            UIListener listener = uIHandler.getListener();
            if (listener == null || !(listener instanceof PlayerInfoUIAction)) {
                sArr = null;
                iArr = null;
            } else {
                iArr = ((PlayerInfoUIAction) listener).buffAtt;
                sArr = ((PlayerInfoUIAction) listener).baseAtt;
            }
            GLabel gLabel3 = (GLabel) uIHandler.getGWidgetByEventType(44);
            if (gLabel3 != null) {
                gLabel3.setShow(isChangeAttValue(iArr, sArr));
            }
            GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIDefine.EVENT_RAIDERS_PLAYER_ATTR_WINDOW);
            char c2 = 0;
            int labelColor = -1;
            int i3 = 0;
            while (i3 < gWindow.getChildNum()) {
                GWidget javaChild = gWindow.getJavaChild(i3);
                if (javaChild != null && (javaChild instanceof GLinePanel)) {
                    GLinePanel gLinePanel = (GLinePanel) javaChild;
                    switch (javaChild.getEventType()) {
                        case 24:
                            str = GameText.STR_ATTR_STR;
                            s = player.str;
                            s2 = sArr[c2];
                            i = iArr[c2];
                            i2 = 6;
                            break;
                        case 25:
                            str = GameText.STR_ATTR_CON;
                            s = player.con;
                            s2 = sArr[c];
                            i = iArr[c];
                            i2 = 7;
                            break;
                        case 26:
                            short s3 = player.agi;
                            s2 = sArr[2];
                            int i4 = iArr[2];
                            i2 = 8;
                            str = GameText.STR_ATTR_AGI;
                            s = s3;
                            i = i4;
                            break;
                        case 27:
                            str = GameText.STR_ATTR_ILT;
                            s = player.ilt;
                            short s4 = sArr[3];
                            i2 = 9;
                            i = iArr[3];
                            s2 = s4;
                            break;
                        case 28:
                            str = GameText.STR_ATTR_WIS;
                            s = player.wis;
                            s2 = sArr[4];
                            i = iArr[4];
                            i2 = 10;
                            break;
                        default:
                            continue;
                    }
                    if (z == c) {
                        GLabel gLabel4 = (GLabel) gLinePanel.getJavaChildByEvent(43);
                        if (gLabel4 != null) {
                            gLabel4.setText(str);
                        }
                        GLabel gLabel5 = (GLabel) gLinePanel.getJavaChildByEvent(41);
                        if (gLabel5 != null) {
                            gLabel5.setText(Player.getAttDesc(s, player.get(i2)));
                        }
                        gLinePanel.setObj(new Integer(i2));
                    }
                    if (i3 == 0 && (gLabel = (GLabel) gLinePanel.getJavaChildByEvent(41)) != null) {
                        labelColor = gLabel.getLabelColor();
                    }
                    setText((GLabel) gLinePanel.getJavaChildByEvent(42), i, s2, labelColor);
                }
                i3++;
                c = 1;
                c2 = 0;
            }
            GWindow gWindowByEventType = uIHandler.getGWindowByEventType(30);
            if (gWindowByEventType == null || z) {
                return;
            }
            Object javaTopDraw = uIHandler.getFrameContainer().getJavaTopDraw(0);
            if (javaTopDraw instanceof MessageFrame) {
                MessageFrame messageFrame = (MessageFrame) javaTopDraw;
                GWidget gWidget = gWindowByEventType.focusWidget;
                if (gWidget == null) {
                    return;
                }
                Item item = (Item) gWidget.getObj();
                int i5 = gWindowByEventType.focusIndex;
                boolean z3 = (i5 == 3 || i5 == 8 || i5 == 9 || i5 == 10 || i5 == 17) ? false : true;
                String desc = item == null ? null : item.getDesc(player, messageFrame.getAttribute(8), true);
                messageFrame.doUpdate(desc, gWidget, z3, 2);
                messageFrame.setDrawCount(MessageFrame.getTimeByStr(desc));
            }
        } catch (Exception unused) {
        }
    }

    private static final void addRaidersPlayerInfoTabGWidget(UIHandler uIHandler, int i) throws Exception {
        if (uIHandler == null) {
            return;
        }
        try {
            GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIDefine.EVENT_RAIDERS_PLAYER_TOP_WINDOW);
            if (gWindow == null) {
                return;
            }
            if (gWindow.focusWidget == null) {
                gWindow.setFirstFocus();
            }
            GContainer frameContainer = uIHandler.getFrameContainer();
            if (i == 12702) {
                GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(UIDefine.EVENT_RAIDERS_PLAYER_FRAME);
                if (gWidgetByEventType == null) {
                    uIHandler.addEventGWidget(UIHandler.createUIFromXML(127));
                    gWidgetByEventType = uIHandler.getGWidgetByEventType(UIDefine.EVENT_RAIDERS_PLAYER_FRAME);
                }
                frameContainer.remove(gWidgetByEventType, false);
                frameContainer.add(gWidgetByEventType);
            }
            frameContainer.remove(gWindow, false);
            frameContainer.add(gWindow);
            frameContainer.show();
        } catch (Exception unused) {
        }
    }

    private void processRaidersPlayerInfoAction(UIHandler uIHandler, int i) {
        GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIDefine.EVENT_RAIDERS_PLAYER_TOP_WINDOW);
        if (gWindow == null) {
        }
        if (gWindow.focusWidget == null) {
            gWindow.setFirstFocus();
        }
        GWidget gWidget = gWindow.focusWidget;
        int eventType = gWidget != null ? gWidget.getEventType() : UIDefine.EVENT_RAIDERS_PLAYER_TAB_BASE;
        if (gWidget instanceof GLabel) {
            ((GLabel) gWidget).setIsFocusLabelOffset(new int[]{0, 3});
        }
        switch (eventType) {
            case UIDefine.EVENT_RAIDERS_PLAYER_TAB_BASE /* 12702 */:
                processRaidersBaseAction(uIHandler, i);
                break;
            case UIDefine.EVENT_RAIDERS_PLAYER_TAB_ATTR /* 12703 */:
                processAttributeAction(uIHandler, i);
                break;
            case UIDefine.EVENT_RAIDERS_PLAYER_TAB_SKILL /* 12704 */:
                processSkillListAction(uIHandler, i);
                break;
            case UIDefine.EVENT_RAIDERS_PLAYER_TAB_SOCIETY /* 12705 */:
                processSocietyAction(uIHandler, i);
                break;
        }
        GWidget actionGWidget = uIHandler.getActionGWidget();
        if (actionGWidget == null) {
            return;
        }
        switch (actionGWidget.getEventType()) {
            case UIDefine.EVENT_RAIDERS_PLAYER_TAB_BASE /* 12702 */:
            case UIDefine.EVENT_RAIDERS_PLAYER_TAB_ATTR /* 12703 */:
            case UIDefine.EVENT_RAIDERS_PLAYER_TAB_SKILL /* 12704 */:
            case UIDefine.EVENT_RAIDERS_PLAYER_TAB_SOCIETY /* 12705 */:
                updateDataToRadiersPlayerInfoUI(uIHandler, this.opePlayer, eventType, true);
                MessageFrame.clearUIMsgFrame(uIHandler.getFrameContainer());
                break;
        }
    }

    private final void processRaidersBaseAction(UIHandler uIHandler, int i) {
        GWidget actionGWidget;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(30);
        if (gWindowByEventType == null || gWindowByEventType.focusWidget == null) {
            return;
        }
        Item item = (Item) gWindowByEventType.focusWidget.getObj();
        if (((Player) uIHandler.getFrameContainer().getObj()) == null || i != 0 || (actionGWidget = uIHandler.getActionGWidget()) == null) {
            return;
        }
        if (actionGWidget.getEventType() == 11316) {
            if (uIHandler.isStatusFlag(8192)) {
                uIHandler.setStatusFlag(false, 8192);
            } else {
                uIHandler.setStatusFlag(true, 8192);
            }
            UIHandler.updateDataToSeePlayerEquipItemUI(uIHandler);
        }
        if (actionGWidget.getEventType() >= 0 && actionGWidget.getEventType() < 30) {
            if (item != null && item.isPetType()) {
                PlayerRaiders.doSeePlayerRaidersPet(this.opePlayer, uIHandler);
                return;
            } else {
                updateDataToRadiersPlayerInfoUI(uIHandler, this.opePlayer, -1, false);
                return;
            }
        }
        GWindow parentWindow = actionGWidget.getParentWindow();
        if (parentWindow != null && parentWindow.getEventType() == 7210) {
            UIAction.doMenuButton(uIHandler, ((Integer) parentWindow.focusWidget.getObj()).intValue(), this.opePlayer);
        }
    }

    private static final void addTalentPanelTab(UIHandler uIHandler) throws Exception {
        UIHandler uIHandlerCreateUIFromXML;
        if (uIHandler == null) {
            return;
        }
        GWidget gWidgetByEventType = uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_LIST_PANEL);
        if (gWidgetByEventType == null && (uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(UIDefine.TYPE_PLAYER_INFO_TAB_TALENT_LIST)) != null) {
            GWidget gWidgetByEventType2 = uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_LIST_PANEL);
            uIHandler.addEventGWidget(gWidgetByEventType2);
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_LIST_WINDOW));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_LIST_CHOICE));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_ATTACK_TALENT_LIST_TITLE));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_TALENT_NUM_INFO));
            uIHandler.addEventGWidget(uIHandlerCreateUIFromXML.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_RESIDUE));
            gWidgetByEventType = gWidgetByEventType2;
        }
        uIHandler.getFrameContainer().add(gWidgetByEventType);
    }

    public static void updatePlayerTalentUI(UIHandler uIHandler, Player player, boolean z) {
        if (uIHandler == null) {
            return;
        }
        try {
            GWindow gWindow = (GWindow) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_LIST_WINDOW);
            int i = gWindow.focusIndex;
            int scrollPos = gWindow.getScrollBar() != null ? gWindow.getScrollBar().getScrollPos() : 0;
            gWindow.clear();
            if (player == null) {
                return;
            }
            gWindow.setObj(player);
            GLabel gLabel = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_RESIDUE);
            if (gLabel != null) {
                gLabel.setShow(true);
                gLabel.setText(GameText2.STR_PLAYER_TALENT_LEARN);
            }
            GLabel gLabel2 = (GLabel) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_TALENT_NUM_INFO);
            if (gLabel2 != null) {
                gLabel2.setShow(true);
                gLabel2.setText(player.talentList.size() + "");
            }
            if (player.talentList.size() > 0) {
                UIHandler uIHandlerCreateUIFromXML = UIHandler.createUIFromXML(UIDefine.TYPE_PLAYER_INFO_TAB_TALENT_LIST);
                GLabel gLabel3 = (GLabel) uIHandlerCreateUIFromXML.getLibGWidget(1);
                GLabel gLabel4 = (GLabel) uIHandlerCreateUIFromXML.getLibGWidget(2);
                GLabel gLabel5 = (GLabel) uIHandlerCreateUIFromXML.getLibGWidget(3);
                GContainer gContainer = (GContainer) uIHandler.getGWidgetByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_LIST_CHOICE);
                updateTalentList(gLabel3, gContainer, gWindow, player, GameText2.STR_PLAYER_TALENT_ATTACK, (byte) 0);
                updateTalentList(gLabel4, gContainer, gWindow, player, GameText2.STR_PLAYER_TALENT_DEFENSE, (byte) 1);
                updateTalentList(gLabel5, gContainer, gWindow, player, GameText2.STR_PLAYER_TALENT_COMMON, (byte) 2);
                if (z || player.talentList.size() == 1) {
                    gWindow.setFirstFocus();
                } else {
                    gWindow.setPrevFocus(i);
                    gWindow.setChildrenOffset(0, -scrollPos);
                }
            } else {
                gWindow.setShow(false);
            }
            uIHandler.show();
        } catch (Exception unused) {
        }
    }

    private static final void updateTalentList(GLabel gLabel, GContainer gContainer, GWindow gWindow, Player player, String str, byte b) throws Exception {
        if (gLabel == null || gContainer == null || gWindow == null || player == null) {
            return;
        }
        Vector talentListByType = Player.getTalentListByType(player.talentList, b);
        Talent.sortTalentlist(talentListByType);
        if (talentListByType == null || talentListByType.size() <= 0) {
            return;
        }
        GLabel gLabel2 = (GLabel) gLabel.getClone();
        gLabel2.setText(str);
        gWindow.add(gLabel2);
        for (int i = 0; i < talentListByType.size(); i++) {
            Talent talent = (Talent) talentListByType.elementAt(i);
            if (talent != null) {
                GContainer gContainer2 = (GContainer) gContainer.getClone();
                gContainer2.setObj(talent);
                GLabel gLabel3 = (GLabel) gContainer2.getJavaChildByEvent(UIDefine.EVENT_PLAYER_TALENT_NAME);
                if (gLabel3 != null) {
                    gLabel3.setText(talent.name + "(" + ((int) talent.ranklevel) + ")");
                }
                gWindow.add(gContainer2);
            }
        }
    }

    private final void processTalentListAction(UIHandler uIHandler, int i) {
        GWidget gWidget;
        Talent talent;
        GWidget actionGWidget;
        GWindow gWindowByEventType = uIHandler.getGWindowByEventType(UIDefine.EVENT_PLAYER_INFO_TALENT_LIST_WINDOW);
        if (gWindowByEventType == null || (gWidget = gWindowByEventType.focusWidget) == null || (talent = (Talent) gWidget.getObj()) == null) {
            return;
        }
        Player player = (Player) gWindowByEventType.getObj();
        if (i == 0 && (actionGWidget = uIHandler.getActionGWidget()) != null && actionGWidget.getEventType() == 31507) {
            UIHandler.alertMessage(GameText.STR_SKILL_INFO, talent.getDesc(player, false, MessageFrame.WIDTH_MAX), 6, true);
        }
    }
}
