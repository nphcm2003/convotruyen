package com.hz.test.core;

import com.hz.actor.Model;
import com.hz.actor.Monster;
import com.hz.actor.Player;
import com.hz.battle.MonsterAI;
import com.hz.common.Utilities;
import com.hz.core.Define;
import com.hz.core.Item;
import com.hz.core.MonsterGroup;
import com.hz.core.Skill;
import com.hz.gui.GScrollBar;
import com.hz.gui.GTextArea;
import com.hz.image.ImageSet;
import com.hz.main.GameCanvas;
import com.hz.main.GameWorld;
import com.hz.string.PowerString;
import com.hz.ui.UIHandler;
import com.hz.ui.UIListener;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class TestElxDataList extends GTextArea implements UIListener {
    public static final byte TYPE_ITEM_DATA = 1;
    public static final byte TYPE_MONSTERAI_DATA = 4;
    public static final byte TYPE_MONSTERGROUP_DATA = 5;
    public static final byte TYPE_MONSTER_DATA = 3;
    public static final byte TYPE_PLAYER_DATA = 6;
    public static final byte TYPE_SKILL_DATA = 2;
    private Vector dataList;
    private int selectIndex;
    private byte type;

    public static int[] getData() {
        return new int[21];
    }

    public TestElxDataList(byte b) {
        super(getData());
        this.type = (byte) -1;
        this.dataList = new Vector();
        this.selectIndex = 0;
        setBounds(0, 0, GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        setMinSize(GameCanvas.SCREEN_WIDTH, GameCanvas.SCREEN_HEIGHT);
        setBorder(5, 5, 8, 17);
        addScrollBar(GScrollBar.getScrollBar(0, 2, 0, 1));
        setLineColor(11842740);
        setBack(new int[]{15267575, 743564, 3910094, 743564}, ImageSet.createImageSet(Utilities.PATH_COMMON, (short) 100), 4);
        layout();
        setAbs();
        this.type = b;
        if (b == 3) {
            loadMonster();
        } else if (b == 6) {
            loadPlayer();
        }
        setSelect(0);
    }

    public void loadPlayer() {
        this.dataList.addElement(GameWorld.myPlayer);
        Enumeration enumerationElements = GameWorld.otherModels.elements();
        while (enumerationElements.hasMoreElements()) {
            Model model = (Model) enumerationElements.nextElement();
            if (model != null && (model instanceof Player)) {
                this.dataList.addElement(model);
            }
        }
    }

    public void loadMonster() {
        Enumeration enumerationKeys = GameWorld.monsterList.keys();
        while (enumerationKeys.hasMoreElements()) {
            this.dataList.addElement(GameWorld.getMonster(((Integer) enumerationKeys.nextElement()).shortValue()));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    public void setSelect(int i) {
        String itemDesc;
        this.selectIndex = i;
        Vector vector = this.dataList;
        if (vector == null || i < 0 || i >= vector.size()) {
            return;
        }
        switch (this.type) {
            case 1:
                Item item = (Item) this.dataList.elementAt(i);
                if (item == null) {
                    itemDesc = null;
                } else {
                    itemDesc = getItemDesc(item);
                }
                break;
            case 2:
                Skill skill = (Skill) this.dataList.elementAt(i);
                if (skill == null) {
                    itemDesc = null;
                } else {
                    itemDesc = skill.getDesc(true);
                }
                break;
            case 3:
                Monster monster = (Monster) this.dataList.elementAt(i);
                if (monster == null) {
                    itemDesc = null;
                } else {
                    itemDesc = monster.getDesc();
                }
                break;
            case 4:
                MonsterAI monsterAI = (MonsterAI) this.dataList.elementAt(i);
                if (monsterAI == null) {
                    itemDesc = null;
                } else {
                    itemDesc = monsterAI.getInfo();
                }
                break;
            case 5:
                MonsterGroup monsterGroup = (MonsterGroup) this.dataList.elementAt(i);
                if (monsterGroup == null) {
                    itemDesc = null;
                } else {
                    itemDesc = monsterGroup.getInfo();
                }
                break;
            case 6:
                Player player = (Player) this.dataList.elementAt(i);
                if (player == null) {
                    itemDesc = null;
                } else {
                    itemDesc = getPlayerDesc(player);
                }
                break;
            default:
                itemDesc = null;
                break;
        }
        if (itemDesc == null) {
            return;
        }
        setData(itemDesc, 2180464);
    }

    @Override // com.hz.gui.GTextArea, com.hz.gui.GContainer
    public void keyPressLeft() {
        Vector vector = this.dataList;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        int i = this.selectIndex - 1;
        this.selectIndex = i;
        if (i < 0) {
            this.selectIndex = this.dataList.size() - 1;
        }
        setSelect(this.selectIndex);
    }

    @Override // com.hz.gui.GTextArea, com.hz.gui.GContainer
    public void keyPressRight() {
        Vector vector = this.dataList;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        int i = this.selectIndex + 1;
        this.selectIndex = i;
        if (i >= this.dataList.size()) {
            this.selectIndex = 0;
        }
        setSelect(this.selectIndex);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerAction(UIHandler uIHandler, int i) {
        Skill skill;
        if (uIHandler == null) {
            return;
        }
        byte b = this.type;
        if (b != 1) {
            if (b == 2 && (skill = (Skill) this.dataList.elementAt(this.selectIndex)) != null) {
                GameWorld.myPlayer.learnSkill(skill);
                return;
            }
            return;
        }
        Item item = (Item) this.dataList.elementAt(this.selectIndex);
        if (item == null) {
            return;
        }
        GameWorld.myPlayer.bag.equipItem(item.slotPos);
    }

    @Override // com.hz.ui.UIListener
    public void processLayerClose(UIHandler uIHandler) {
        if (uIHandler == null) {
            return;
        }
        uIHandler.close();
    }

    public static String getPlayerDesc(Player player) {
        StringBuffer stringBuffer = new StringBuffer();
        if (player == null) {
            return stringBuffer.toString();
        }
        stringBuffer.append(player.getName());
        stringBuffer.append("(" + player.get(102) + ")");
        StringBuilder sb = new StringBuilder(" 等级");
        sb.append(player.get(106));
        stringBuffer.append(sb.toString());
        stringBuffer.append("\n");
        if (player.getIcon1() != 0) {
            stringBuffer.append("icon:" + player.getIcon1() + "\n");
        }
        if (player.get(0) > 0) {
            stringBuffer.append("当前经验:" + player.get(0) + "\n");
        }
        if (player.get(1) > 0) {
            stringBuffer.append("升级经验:" + player.get(1) + "\n");
        }
        stringBuffer.append("hp:" + player.get(2) + "\n");
        stringBuffer.append("mp:" + player.get(3) + "\n");
        if (player.get(4) > 0) {
            stringBuffer.append("cp:" + player.get(4) + "\n");
        }
        if (player.get(5) > 0) {
            stringBuffer.append("sp:" + player.get(5) + "\n");
        }
        stringBuffer.append("力量:" + Player.getAttDesc(player.str, player.get(6)) + "\n");
        stringBuffer.append("体质:" + Player.getAttDesc(player.con, player.get(7)) + "\n");
        stringBuffer.append("敏捷:" + Player.getAttDesc(player.agi, player.get(8)) + "\n");
        stringBuffer.append("智力:" + Player.getAttDesc(player.ilt, player.get(9)) + "\n");
        stringBuffer.append("感知:" + Player.getAttDesc(player.wis, player.get(10)) + "\n");
        if (player.money1 != 0) {
            stringBuffer.append("金币:" + player.get(11) + "\n");
        }
        if (player.money2 != 0) {
            stringBuffer.append("银币:" + player.get(12) + "\n");
        }
        if (player.money3 != 0) {
            stringBuffer.append("铜币:" + player.get(13) + "\n");
        }
        stringBuffer.append("生命上限:" + player.get(29) + "\n");
        stringBuffer.append("法力上限:" + player.get(30) + "\n");
        stringBuffer.append("出手速度:" + player.get(31) + "\n");
        stringBuffer.append("攻击类型:" + Define.getAtkTypeString((byte) player.get(32)) + "\n");
        stringBuffer.append("最低武器伤害:" + player.get(33) + "\n");
        stringBuffer.append("最大武器伤害:" + player.get(34) + "\n");
        stringBuffer.append("攻击次数:" + player.get(35) + "\n");
        stringBuffer.append("劈砍攻击力:" + player.get(36) + "\n");
        stringBuffer.append("穿刺攻击力:" + player.get(37) + "\n");
        stringBuffer.append("魔法攻击力:" + player.get(38) + "\n");
        stringBuffer.append("劈砍防御力:" + player.get(39) + "\n");
        stringBuffer.append("穿刺防御力:" + player.get(40) + "\n");
        stringBuffer.append("魔法防御力:" + player.get(41) + "\n");
        stringBuffer.append("闪躲:" + player.get(42) + "\n");
        stringBuffer.append("物理命中率:" + player.get(43) + "%\n");
        stringBuffer.append("魔法命中率:" + player.get(44) + "%\n");
        stringBuffer.append("致命率:" + player.get(45) + "%\n");
        stringBuffer.append("物理强制命中率:" + player.get(46) + "%\n");
        stringBuffer.append("意志:" + player.get(48) + "\n");
        stringBuffer.append("强韧:" + player.get(49) + "\n");
        stringBuffer.append("格挡:" + player.get(51) + "\n");
        stringBuffer.append("破甲:" + player.get(52) + "\n");
        int i = player.get(53);
        if (i > 0) {
            stringBuffer.append("洞察:" + i + "\n");
        }
        int i2 = player.get(54);
        if (i2 > 0) {
            stringBuffer.append("防御力场:" + i2 + "\n");
        }
        int i3 = player.get(55);
        if (i3 > 0) {
            stringBuffer.append("反击:" + i3 + "\n");
        }
        int i4 = player.get(56);
        if (i4 > 0) {
            stringBuffer.append("法术反馈:" + i4 + "\n");
        }
        int i5 = player.get(57);
        if (i5 > 0) {
            stringBuffer.append("生命吸收:" + i5 + "\n");
        }
        int i6 = player.get(58);
        if (i6 > 0) {
            stringBuffer.append("法力吸收:" + i6 + "\n");
        }
        int i7 = player.get(59);
        if (i7 > 0) {
            stringBuffer.append("法术穿透" + i7 + "\n");
        }
        int i8 = player.get(60);
        if (i8 > 0) {
            stringBuffer.append("每回合自动回复生命:" + i8 + "\n");
        }
        int i9 = player.get(61);
        if (i9 > 0) {
            stringBuffer.append("每回合自动回复法力:" + i9 + "\n");
        }
        stringBuffer.append("国家ID:" + player.get(110) + "\n");
        stringBuffer.append("国家官阶:" + Define.getRankString((byte) player.get(111)) + "\n");
        stringBuffer.append("国家名称:" + player.getCountryName() + "\n");
        stringBuffer.append("种族:" + Define.getRaceString((byte) player.get(104)) + "\n");
        stringBuffer.append("职业:" + Define.getJobString((byte) player.get(105)) + "\n");
        stringBuffer.append("");
        if (player.skillList != null && player.skillList.size() > 0) {
            stringBuffer.append("\n");
            for (int i10 = 0; i10 < player.skillList.size(); i10++) {
                Skill skill = (Skill) player.skillList.elementAt(i10);
                if (skill != null) {
                    stringBuffer.append(skill.name + "\n");
                    if (skill.power1 != 0 && skill.powerValue1 != 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(PowerString.makeColorString("效果1:" + Define.getPowerDesc(skill.power1, skill.powerValue1), 16711680));
                        sb2.append("\n");
                        stringBuffer.append(sb2.toString());
                    }
                    if (skill.power2 != 0 && skill.powerValue2 != 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(PowerString.makeColorString("效果2:" + Define.getPowerDesc(skill.power2, skill.powerValue2), 16711680));
                        sb3.append("\n");
                        stringBuffer.append(sb3.toString());
                    }
                    if (skill.power3 != 0 && skill.powerValue3 != 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(PowerString.makeColorString("效果3:" + Define.getPowerDesc(skill.power3, skill.powerValue3), 16711680));
                        sb4.append("\n");
                        stringBuffer.append(sb4.toString());
                    }
                }
            }
        }
        if (player.bag != null && player.bag.store != null && player.bag.store.length > 0) {
            stringBuffer.append("\n");
            for (int i11 = 0; i11 < 30; i11++) {
                Item item = player.bag.store[i11];
                if (item != null) {
                    stringBuffer.append(item.name + " 位置:" + ((int) item.slotPos) + "\n");
                    if (item.power1 != 0 && item.powerValue1 != 0) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(PowerString.makeColorString("效果1:" + Define.getPowerDesc(item.power1, item.powerValue1), 16711680));
                        sb5.append("\n");
                        stringBuffer.append(sb5.toString());
                    }
                    if (item.power2 != 0 && item.powerValue2 != 0) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(PowerString.makeColorString("效果2:" + Define.getPowerDesc(item.power2, item.powerValue2), 16711680));
                        sb6.append("\n");
                        stringBuffer.append(sb6.toString());
                    }
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String getItemDesc(Item item) {
        StringBuffer stringBuffer = new StringBuffer();
        if (item == null) {
            return stringBuffer.toString();
        }
        stringBuffer.append(item.getNameInfo());
        stringBuffer.append("(" + item.id + ")");
        stringBuffer.append("\n");
        stringBuffer.append("描述:" + item.getInfo() + "\n");
        stringBuffer.append("品质:" + Define.getGradeString(item.grade, false) + "\n");
        if (item.icon != 0) {
            stringBuffer.append("样式:" + ((int) item.icon) + "\n");
        }
        stringBuffer.append("物品类型:" + Define.getItemTypeString(item.type) + "\n");
        if (item.price != 0) {
            stringBuffer.append("价格:" + item.price + "\n");
        }
        if (item.reqLv != 0) {
            stringBuffer.append("需求等级:" + ((int) item.reqLv) + "\n");
        }
        if (item.reqStr != 0) {
            stringBuffer.append("需求力量:" + ((int) item.reqStr) + "\n");
        }
        if (item.reqCon != 0) {
            stringBuffer.append("需求体质:" + ((int) item.reqCon) + "\n");
        }
        if (item.reqAgi != 0) {
            stringBuffer.append("需求敏捷:" + ((int) item.reqAgi) + "\n");
        }
        if (item.reqIlt != 0) {
            stringBuffer.append("需求智力:" + ((int) item.reqIlt) + "\n");
        }
        if (item.reqWis != 0) {
            stringBuffer.append("需求感知:" + ((int) item.reqWis) + "\n");
        }
        if (item.atkType != 0) {
            stringBuffer.append("攻击类型:" + Define.getAtkTypeString(item.atkType) + "\n");
        }
        if (item.atk_time != 0) {
            stringBuffer.append("攻击次数:" + ((int) item.atk_time) + "\n");
        }
        if (item.atkMin != 0) {
            stringBuffer.append("最小伤害:" + ((int) item.atkMin) + "\n");
        }
        if (item.atkMax != 0) {
            stringBuffer.append("最高伤害:" + ((int) item.atkMax) + "\n");
        }
        if (item.def_str != 0) {
            stringBuffer.append("劈砍护甲:" + ((int) item.def_str) + "\n");
        }
        if (item.def_agi != 0) {
            stringBuffer.append("穿刺护甲:" + ((int) item.def_agi) + "\n");
        }
        if (item.def_mag != 0) {
            stringBuffer.append("魔法护甲:" + ((int) item.def_mag) + "\n");
        }
        if (item.getItemHitRate() != 0) {
            stringBuffer.append("武器命中率:" + item.getItemHitRate() + "\n");
        }
        if (item.round != 0) {
            stringBuffer.append("持续回合:" + ((int) item.round) + "\n");
        }
        if (item.area != 0) {
            stringBuffer.append("攻击范围:" + ((int) item.area) + "\n");
        }
        if (item.power1 != 0 && item.powerValue1 != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(PowerString.makeColorString("效果1:" + Define.getPowerDesc(item.power1, item.powerValue1), 16711680));
            sb.append("\n");
            stringBuffer.append(sb.toString());
        }
        if (item.power2 != 0 && item.powerValue2 != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PowerString.makeColorString("效果2:" + Define.getPowerDesc(item.power2, item.powerValue2), 16711680));
            sb2.append("\n");
            stringBuffer.append(sb2.toString());
        }
        if (item.bindPower1 != 0 && item.bindPowerValue1 != 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(PowerString.makeColorString("绑定效果1:" + Define.getPowerDesc(item.bindPower1, item.bindPowerValue1), 16711680));
            sb3.append("\n");
            stringBuffer.append(sb3.toString());
        }
        if (item.bindPower2 != 0 && item.bindPowerValue2 != 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(PowerString.makeColorString("绑定效果2:" + Define.getPowerDesc(item.bindPower2, item.bindPowerValue2), 16711680));
            sb4.append("\n");
            stringBuffer.append(sb4.toString());
        }
        if (item.ownTime != 0) {
            stringBuffer.append("限制时间:" + item.ownTime + "\n");
        }
        short durMax = item.getDurMax();
        if (durMax != 0) {
            stringBuffer.append("耐久性:" + ((int) durMax) + "\n");
        }
        if (item.isAutoBinding()) {
            stringBuffer.append("自动绑定:\n");
        }
        if (item.attachCount != 0) {
            stringBuffer.append("是否可镶嵌:" + item.attachCount + "\n");
        }
        if (item.quantity > 0) {
            stringBuffer.append("数量:" + ((int) item.quantity) + "\n");
        }
        return stringBuffer.toString();
    }
}
