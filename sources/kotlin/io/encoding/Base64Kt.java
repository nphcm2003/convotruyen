package kotlin.io.encoding;

import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Base64.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"base64EncodeMap", "", "base64DecodeMap", "", "base64UrlEncodeMap", "base64UrlDecodeMap", "isInMimeAlphabet", "", "symbol", "", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class Base64Kt {
    private static final int[] base64DecodeMap;
    private static final byte[] base64EncodeMap;
    private static final int[] base64UrlDecodeMap;
    private static final byte[] base64UrlEncodeMap;

    static {
        byte[] bArr = {65, 66, 67, 68, 69, 70, UIDefine.SUB_TYPE_PLAYER_TURNMONSTER, UIDefine.SUB_TYPE_IDENTIFY_SELECT, UIDefine.SUB_PET_SEAL_MENU_SELECT, UIDefine.SUB_TYPE_ITEM_UPGRADESTAR, UIDefine.SUB_TYPE_ITEM_STAR2, UIDefine.SUB_TYPE_PETCOMPOSITE_TOWER, UIDefine.SUB_TYPE_BATTLEGROUND_ENTRY, UIDefine.SUB_TYPE_LOTTERY_ITEM, UIDefine.SUB_TYPE_VIP_LEVELUP_LIST, 80, UIHandler.SUB_TYPE_COUNTRY_INFO_BULID, UIHandler.SUB_TYPE_COUNTRY_INFO_MEMBER, UIHandler.SUB_TYPE_COUNTRY_INFO_MISSION, UIHandler.SUB_TYPE_COUNTRY_INFO_POWER, UIHandler.SUB_TYPE_COUNTRY_MISSION_MENU, UIHandler.SUB_TYPE_COUNTRY_ASSIGN_MENU, UIHandler.SUB_TYPE_NEAR_MENU, UIHandler.SUB_TYPE_PHOTO_COMMENT_MENU, UIHandler.SUB_TYPE_CREATE_CARD_MENU, 90, UIHandler.SUB_TYPE_UNION_LIST_MENU, UIHandler.SUB_TYPE_TEAMBOSS_MENU, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, UIHandler.SUB_TYPE_SERVICE_EMAIL_KEY_MENU, UIHandler.SUB_TYPE_SKYARENA_MENU, UIHandler.SUB_TYPE_SKYARENA_SHORT_CUT_MENU, 118, 119, UIHandler.SUB_TYPE_CHOICE_PETCOMPOSITE_MENU, 121, UIDefine.SUB_TYPE_RAIDERS_MENU, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        base64EncodeMap = bArr;
        int[] iArr = new int[256];
        ArraysKt.fill$default(iArr, -1, 0, 0, 6, (Object) null);
        iArr[61] = -2;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            iArr[bArr[i2]] = i3;
            i2++;
            i3++;
        }
        base64DecodeMap = iArr;
        byte[] bArr2 = {65, 66, 67, 68, 69, 70, UIDefine.SUB_TYPE_PLAYER_TURNMONSTER, UIDefine.SUB_TYPE_IDENTIFY_SELECT, UIDefine.SUB_PET_SEAL_MENU_SELECT, UIDefine.SUB_TYPE_ITEM_UPGRADESTAR, UIDefine.SUB_TYPE_ITEM_STAR2, UIDefine.SUB_TYPE_PETCOMPOSITE_TOWER, UIDefine.SUB_TYPE_BATTLEGROUND_ENTRY, UIDefine.SUB_TYPE_LOTTERY_ITEM, UIDefine.SUB_TYPE_VIP_LEVELUP_LIST, 80, UIHandler.SUB_TYPE_COUNTRY_INFO_BULID, UIHandler.SUB_TYPE_COUNTRY_INFO_MEMBER, UIHandler.SUB_TYPE_COUNTRY_INFO_MISSION, UIHandler.SUB_TYPE_COUNTRY_INFO_POWER, UIHandler.SUB_TYPE_COUNTRY_MISSION_MENU, UIHandler.SUB_TYPE_COUNTRY_ASSIGN_MENU, UIHandler.SUB_TYPE_NEAR_MENU, UIHandler.SUB_TYPE_PHOTO_COMMENT_MENU, UIHandler.SUB_TYPE_CREATE_CARD_MENU, 90, UIHandler.SUB_TYPE_UNION_LIST_MENU, UIHandler.SUB_TYPE_TEAMBOSS_MENU, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, UIHandler.SUB_TYPE_SERVICE_EMAIL_KEY_MENU, UIHandler.SUB_TYPE_SKYARENA_MENU, UIHandler.SUB_TYPE_SKYARENA_SHORT_CUT_MENU, 118, 119, UIHandler.SUB_TYPE_CHOICE_PETCOMPOSITE_MENU, 121, UIDefine.SUB_TYPE_RAIDERS_MENU, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, UIHandler.SUB_TYPE_ARMYUI_SOLDIER_MENU};
        base64UrlEncodeMap = bArr2;
        int[] iArr2 = new int[256];
        ArraysKt.fill$default(iArr2, -1, 0, 0, 6, (Object) null);
        iArr2[61] = -2;
        int length2 = bArr2.length;
        int i4 = 0;
        while (i < length2) {
            iArr2[bArr2[i]] = i4;
            i++;
            i4++;
        }
        base64UrlDecodeMap = iArr2;
    }

    public static final boolean isInMimeAlphabet(int i) {
        if (i >= 0) {
            int[] iArr = base64DecodeMap;
            if (i < iArr.length && iArr[i] != -1) {
                return true;
            }
        }
        return false;
    }
}
