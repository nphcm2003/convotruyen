package com.hz.main;

import com.hz.actor.Model;
import com.hz.actor.NPC;
import com.hz.battle.Battle;
import com.hz.common.Tool;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
public class Control {
    public static final int AUTO_MOVE_END_STEP = 1;
    public static final byte BCONTROL_HAS_ANIME2 = 4;
    public static final byte BCONTROL_HAS_AREA_LIST = 1;
    public static final byte BCONTROL_HAS_NAME = 2;
    public static final byte DEFAULT_MOVE_SPEED = 6;
    public static final int FLAG_FINISH = 2;
    public static final int FLAG_INIT = 4;
    public static final short TYPE_BATTLE_ESCAPE = 32;
    public static final short TYPE_BATTLE_SELF_EFFECT = 34;
    public static final short TYPE_BATTLE_SKILL = 31;
    public static final short TYPE_BATTLE_TARGET_EFFECT = 33;
    public static final short TYPE_CHANGE_STAGE = 81;
    public static final short TYPE_JUMP_MAP = 1;
    public static final short TYPE_MOVE = 15;
    public static final short TYPE_MOVE_TO = 14;
    public static final short TYPE_NONE = 0;
    public static final short TYPE_PIXEL_MOVE = 80;
    private static final byte[] noneControlData = {0};
    public byte byte0;
    public byte byte1;
    byte byte2;
    public int controlStage = 0;
    public int counter;
    public byte[] datas;
    public int int0;
    public int int1;
    int maxCounter;
    Model model;
    private int spriteStatusFlag;
    int subControlIndex;
    public Control[] subControls;
    public int type;

    public void setStatus(int i, boolean z) {
        int i2 = this.spriteStatusFlag & (~i);
        this.spriteStatusFlag = i2;
        if (z) {
            this.spriteStatusFlag = i | i2;
        }
    }

    public boolean isStatus(int i) {
        return (i & this.spriteStatusFlag) != 0;
    }

    public void setSubControlList(Control[] controlArr) {
        this.subControls = controlArr;
    }

    public Control(int i) {
        this.type = i;
    }

    public void execute() {
        int i = this.type;
        if (i == 1) {
            executeJumpMap();
            return;
        }
        if (i == 14) {
            executeMoveTo();
            return;
        }
        if (i == 15) {
            executeMove();
        } else if (i == 80) {
            executePixelMove();
        } else {
            if (i != 81) {
                return;
            }
            executeChangeStage();
        }
    }

    private void executeChangeStage() {
        setStatus(2, true);
        this.controlStage = this.int0;
    }

    private void executeJumpMap() {
        int i = this.int0;
        byte b = this.byte0;
        byte b2 = this.byte1;
        setStatus(2, true);
        GameWorld.doJumpMap(i, b, b2);
    }

    private void executePixelMove() {
        byte b = this.byte0;
        byte b2 = this.byte1;
        byte b3 = this.byte2;
        int i = this.int0;
        int i2 = this.int1;
        setStatus(2, true);
        Model moveModel = getMoveModel(i, i2, b3);
        this.model = moveModel;
        if (moveModel == null) {
            return;
        }
        byte dirByMovePixels = WorldPanel.getDirByMovePixels(b, b2, false);
        if (this.model.getDir() != dirByMovePixels) {
            this.model.setDir(dirByMovePixels);
        }
        this.model.setAnimationByDir(true);
        this.model.move((int) b, (int) b2);
        this.model.setTabStatus(true, 1);
    }

    private void executeMoveTo() {
        NPC npc;
        byte b = this.byte0;
        byte b2 = this.byte1;
        int i = this.int0;
        if (this.counter == 0) {
            Model moveModel = getMoveModel(i, (byte) 3);
            this.model = moveModel;
            if (moveModel == null) {
                return;
            }
            if (moveModel.isMember()) {
                setStatus(2, true);
                return;
            }
            if (GameCanvas.gStage == 31) {
                this.model.setTabStatus(true, 1);
                this.model.setPosition(b, b2);
                setStatus(2, true);
                return;
            }
            Vector vectorSearchPath = GameWorld.searchPath(this.model.getGx(), this.model.getGy(), b, b2, false);
            int size = vectorSearchPath.size();
            if (isAutoMoveEndStep()) {
                size--;
            }
            if (size <= 0) {
                this.model.setTabStatus(true, 1);
                if (isAutoMoveEndStep()) {
                    NPC npc2 = GameWorld.getNPC(b, b2);
                    if (npc2 != null) {
                        NPC.doNpc(npc2);
                    }
                } else {
                    this.model.setPosition(b, b2);
                }
                setStatus(2, true);
                return;
            }
            this.subControls = new Control[size];
            for (int i2 = 0; i2 < size; i2++) {
                this.subControls[i2] = createMove(i, ((Byte) vectorSearchPath.elementAt(i2)).byteValue(), (byte) 6, this.model.getType());
            }
            this.counter = 1;
        }
        if (executeSubControls()) {
            setStatus(2, true);
            if (!isAutoMoveEndStep() || (npc = GameWorld.getNPC(b, b2)) == null) {
                return;
            }
            NPC.doNpc(npc);
        }
    }

    private void executeMove() {
        byte b = this.byte0;
        byte b2 = this.byte1;
        byte b3 = this.byte2;
        int i = this.int0;
        if (!isStatus(4)) {
            Model moveModel = getMoveModel(i, b3);
            this.model = moveModel;
            if (moveModel == null) {
                setStatus(2, true);
                return;
            }
            this.maxCounter = 24 / b2;
            if (moveModel.getDir() != b) {
                this.model.setDir(b);
            }
            this.model.setAnimationByDir(true);
            setStatus(4, true);
        }
        this.model.move(b, b2);
        int i2 = this.counter + 1;
        this.counter = i2;
        if (i2 >= this.maxCounter) {
            this.model.setTabStatus(true, 1);
            setStatus(2, true);
        }
    }

    public boolean executeSubControls() {
        int i;
        Control[] controlArr = this.subControls;
        if (controlArr == null || (i = this.subControlIndex) < 0 || i >= controlArr.length) {
            return true;
        }
        Control control = controlArr[i];
        if (control == null) {
            this.subControlIndex = i + 1;
            return false;
        }
        control.execute();
        if (!this.subControls[this.subControlIndex].isStatus(2)) {
            return false;
        }
        this.subControlIndex++;
        return false;
    }

    private Model getMoveModel(int i, byte b) {
        return getMoveModel(i, 0, b);
    }

    private Model getMoveModel(int i, int i2, byte b) {
        Model model;
        if (b == 1) {
            return GameWorld.getNpcByID(i, false);
        }
        if (b == 3) {
            return GameWorld.getModel(i);
        }
        if (b == 4) {
            Model model2 = GameWorld.getModel(i);
            if (model2 != null) {
                return model2.getPet();
            }
        } else if (b == 5 && (model = GameWorld.getModel(i)) != null) {
            return model.getMercenaryById(i2);
        }
        return null;
    }

    public static Control createChangeStage(int i) {
        Control control = new Control(81);
        control.int0 = i;
        return control;
    }

    public static Control createJumpMap(int i, int i2, int i3) {
        Control control = new Control(1);
        control.int0 = i;
        control.byte0 = (byte) i2;
        control.byte1 = (byte) i3;
        return control;
    }

    public static Control createMove(int i, byte b, byte b2, byte b3) {
        Control control = new Control(15);
        control.byte1 = b2;
        control.byte0 = b;
        control.byte2 = b3;
        control.int0 = i;
        return control;
    }

    public static Control createPixelMove(int i, int i2, int i3, byte b) {
        return createPixelMove(i, i2, i3, b, 0);
    }

    public static Control createPixelMove(int i, int i2, int i3, byte b, int i4) {
        Control control = new Control(80);
        control.byte0 = (byte) i2;
        control.byte1 = (byte) i3;
        control.byte2 = b;
        control.int0 = i;
        control.int1 = i4;
        return control;
    }

    public static Control createMoveTo(int i, int i2, int i3) {
        Control control = new Control(14);
        control.byte0 = (byte) i2;
        control.byte1 = (byte) i3;
        control.int0 = i;
        return control;
    }

    public void setAutoMoveEndStep() {
        this.int1 = 1;
    }

    public boolean isAutoMoveEndStep() {
        return this.int1 == 1;
    }

    public static Control createBattleUseSkillControl(int i, int i2, byte b, byte b2, int i3, int i4, int i5, String str) {
        Control control = new Control(31);
        control.byte0 = (byte) i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(i2);
            int bit = b >= 0 ? Tool.setBit(true, 1, 0) : 0;
            if (i5 > 0) {
                bit = Tool.setBit(true, 4, bit);
            }
            if (str != null) {
                bit = Tool.setBit(true, 2, bit);
            }
            dataOutputStream.writeByte(bit);
            if (Tool.isBit(1, bit)) {
                dataOutputStream.writeByte(b);
            }
            dataOutputStream.writeByte(b2);
            dataOutputStream.writeByte(i3);
            dataOutputStream.writeShort(i4);
            if (Tool.isBit(4, bit)) {
                dataOutputStream.writeShort(i5);
            }
            if (Tool.isBit(2, bit)) {
                dataOutputStream.writeUTF(str);
            }
            control.datas = byteArrayOutputStream.toByteArray();
            return control;
        } catch (Exception unused) {
            return null;
        } finally {
            Tool.safeCloseOutputStream(byteArrayOutputStream);
            Tool.safeCloseOutputStream(dataOutputStream);
        }
    }

    public static Control createBattleEscape(int i, byte b) {
        Control control = new Control(32);
        control.byte0 = (byte) i;
        control.byte1 = b;
        return control;
    }

    public static Control createBattleTargetEffect(int i, int i2, int i3, int i4) {
        return createBattleTargetEffect(false, i, i2, i3, i4);
    }

    public static Control createBattleTargetEffect(boolean z, int i, int i2, int i3, int i4) {
        Control control = new Control(33);
        if (z) {
            control.type = 34;
        }
        control.byte0 = (byte) i;
        control.counter = i3;
        control.int0 = i2;
        control.int1 = i4;
        return control;
    }

    private final void toBytesBattleEffect(DataOutputStream dataOutputStream) throws Exception {
        int i = this.int0;
        if (i > 30000 || i < -30000) {
            this.counter |= 8192;
        } else if (i > 120 || i < -120) {
            this.counter |= 4096;
        } else {
            this.counter |= 2048;
        }
        if (this.int1 != 0) {
            this.counter |= 1024;
        }
        dataOutputStream.writeByte(this.byte0);
        dataOutputStream.writeShort(this.counter);
        if (Battle.isEffectStatus(this.counter, 8192)) {
            dataOutputStream.writeInt(this.int0);
        } else if (Battle.isEffectStatus(this.counter, 4096)) {
            dataOutputStream.writeShort(this.int0);
        } else if (Battle.isEffectStatus(this.counter, 2048)) {
            dataOutputStream.writeByte(this.int0);
        }
        if (Battle.isEffectStatus(this.counter, 1024)) {
            dataOutputStream.writeShort(this.int1);
        }
    }

    private final void fromBytesBattleEffect(DataInputStream dataInputStream) throws Exception {
        this.byte0 = dataInputStream.readByte();
        short s = dataInputStream.readShort();
        this.counter = s;
        if (Battle.isEffectStatus(s, 8192)) {
            this.int0 = dataInputStream.readInt();
        } else if (Battle.isEffectStatus(this.counter, 4096)) {
            this.int0 = dataInputStream.readShort();
        } else if (Battle.isEffectStatus(this.counter, 2048)) {
            this.int0 = dataInputStream.readByte();
        }
        if (Battle.isEffectStatus(this.counter, 1024)) {
            this.int1 = dataInputStream.readShort() & UShort.MAX_VALUE;
        }
    }

    private final void toBytesBattleEscape(DataOutputStream dataOutputStream) throws Exception {
        dataOutputStream.writeByte(this.byte0);
        dataOutputStream.writeByte(this.byte1);
    }

    private final void fromBytesBattleEscape(DataInputStream dataInputStream) throws Exception {
        this.byte0 = dataInputStream.readByte();
        this.byte1 = dataInputStream.readByte();
    }

    private final void toBytesBattleSkill(DataOutputStream dataOutputStream) throws Exception {
        dataOutputStream.writeByte(this.byte0);
        byte[] bArr = this.datas;
        int i = 0;
        dataOutputStream.writeShort(bArr == null ? 0 : bArr.length);
        byte[] bArr2 = this.datas;
        if (bArr2 != null) {
            dataOutputStream.write(bArr2);
        }
        Control[] controlArr = this.subControls;
        dataOutputStream.writeByte(controlArr == null ? 0 : controlArr.length);
        if (this.subControls == null) {
            return;
        }
        while (true) {
            Control[] controlArr2 = this.subControls;
            if (i >= controlArr2.length) {
                return;
            }
            Control control = controlArr2[i];
            if (control == null) {
                dataOutputStream.write(noneControlData);
            } else {
                dataOutputStream.write(control.toBytes());
            }
            i++;
        }
    }

    private final void fromBytesBattleSkill(DataInputStream dataInputStream) throws Exception {
        this.byte0 = dataInputStream.readByte();
        int i = dataInputStream.readShort();
        if (i > 0) {
            byte[] bArr = new byte[i];
            this.datas = bArr;
            dataInputStream.readFully(bArr);
        }
        int i2 = dataInputStream.readByte();
        if (i2 > 0) {
            this.subControls = new Control[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                Control control = new Control(dataInputStream.readByte());
                control.fromBytes(dataInputStream);
                this.subControls[i3] = control;
            }
        }
    }

    private void fromBytes(DataInputStream dataInputStream) throws Exception {
        switch (this.type) {
            case 31:
                fromBytesBattleSkill(dataInputStream);
                break;
            case 32:
                fromBytesBattleEscape(dataInputStream);
                break;
            case 33:
            case 34:
                fromBytesBattleEffect(dataInputStream);
                break;
        }
    }

    public static Control fromBytes(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            Control control = new Control(dataInputStream.readByte());
            control.fromBytes(dataInputStream);
            return control;
        } catch (Exception unused) {
            return null;
        } finally {
            Tool.safeCloseInputStream(byteArrayInputStream);
            Tool.safeCloseInputStream(dataInputStream);
        }
    }

    public byte[] toBytes() {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            try {
                dataOutputStream.writeByte((byte) this.type);
                switch (this.type) {
                    case 31:
                        toBytesBattleSkill(dataOutputStream);
                        break;
                    case 32:
                        toBytesBattleEscape(dataOutputStream);
                        break;
                    case 33:
                    case 34:
                        toBytesBattleEffect(dataOutputStream);
                        break;
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (Exception unused) {
                byteArray = noneControlData;
            }
            return byteArray;
        } finally {
            Tool.safeCloseOutputStream(byteArrayOutputStream);
            Tool.safeCloseOutputStream(dataOutputStream);
        }
    }

    public static void removeControlByType(Vector vector, int i) {
        int size;
        if (vector == null || (size = vector.size()) == 0) {
            return;
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Control control = (Control) vector.elementAt(i2);
            if (control != null && control.type == i) {
                vector.removeElement(control);
            }
        }
    }
}
