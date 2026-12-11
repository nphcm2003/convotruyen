package com.google.zxing.pdf417.encoder;

import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.material.internal.ViewUtils;
import com.google.zxing.WriterException;
import com.hz.core.PlayerBag;
import com.hz.main.GameText;
import com.hz.ui.UIDefine;
import com.hz.ui.UIHandler;
import com.lori.common.Tool;
import com.wdullaer.materialdatetimepicker.Utils;
import javax.microedition.pim.PIMItem;
import okhttp3.internal.http.StatusLine;
import org.apache.http.HttpStatus;

/* JADX INFO: loaded from: classes2.dex */
final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS = {new int[]{27, UIHandler.EVENT_ALL_ITEM_ICON}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, 232, 755, 599, 524, Tool.JIFENG_CHARGE, 132, 295, 116, 442, 428, 295, 42, 176, 65}, new int[]{361, 575, UIHandler.EVENT_ALL_INFO_PLAYER_ICON, 525, 176, 586, 640, 321, 536, 742, 677, 742, 687, 284, GameText.TI_SYSTEM_CHAT_SET, 517, 273, 494, 263, GameText.TI_QUIT, 593, Tool.JIFENG_PAY, 571, 320, 803, 133, 231, 390, 685, 330, 63, 410}, new int[]{539, HttpStatus.SC_UNPROCESSABLE_ENTITY, 6, 93, 862, 771, 453, 106, 610, 287, 107, 505, 733, 877, 381, 612, 723, 476, 462, GameText.TI_ACCEPT, 430, 609, 858, 822, 543, PlayerBag.HIGHT_VIP_9_STORE_END, 511, 400, 672, 762, 283, 184, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, Tool.SELECT_PICTURE_FROM_FILE, GameText.TI_AUTO_FIGHT, 651, 201, 488, 502, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, 381, 843, 623, PlayerBag.VIP8STORE_END, 543}, new int[]{521, UIDefine.TYPE_VIP_UPGRADE, 864, 547, 858, 580, PlayerBag.HIGHT_VIP_5_STORE_END, 379, 53, 779, 897, 444, 400, UIHandler.EVENT_ALL_INFO_PLAYER_MP, 749, 415, 822, 93, 217, 208, 928, 244, 583, 620, 246, GameText.TI_PET_HAND, 447, 631, 292, UIHandler.EVENT_ALL_MONEY2, 490, Tool.QQ_PAY_SMS, UIHandler.EVENT_LOGIN_UI, 258, 457, UIHandler.EVENT_ALL_MONEY1, 594, 723, 674, 292, 272, 96, 684, 432, 686, 606, 860, 569, GameText.TI_SYSTEM_CHAT_SET, 219, 129, GameText.TI_SEE_MISSION, 236, 287, GameText.TI_CHAT_SAME_CHANNEL, 775, 278, 173, 40, 379, 712, 463, 646, 776, 171, 491, 297, 763, GameText.TI_DELETE_ARMY, 732, 95, PlayerBag.MAX_MOBILE_WAREHOUSE_SIZE, 447, 90, 507, 48, 228, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, 602, 754, PlayerBag.HIGHT_VIP_7_STORE_END, 89, 614, 87, 432, 670, 616, GameText.TI_ENTER, 374, 242, 726, Tool.SELECT_PICTURE_FROM_CAMERA, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, 211, 330, 539, 297, 827, 865, 37, 517, 834, UIDefine.TYPE_PLAYER_INFO_TAB_TALENT_LIST, 550, 86, Tool.JIFENG_CHARGE, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, 250, UIHandler.EVENT_TAB_WINDOW_LEFT, 786, 138, 720, 858, GameText.TI_DELETE_FRIEND, UIDefine.TYPE_RED_PACKET, UIHandler.EVENT_ALL_ITEM_MONEY3, 275, 190, 375, 850, 438, 733, GameText.TI_DELETE_FRIEND, 280, 201, 280, 828, 757, 710, 814, UIHandler.EVENT_ALL_ITEM_TIME, 89, 68, 569, 11, 204, 796, Tool.SELECT_PICTURE_FROM_FILE, 540, UIHandler.EVENT_ALL_ITEM_MONEY3, Tool.JIFENG_CHARGE, 700, 799, GameText.TI_SEE_PLAYER_SHOP, 439, 418, 592, 668, 353, 859, 370, 694, 325, 240, 216, 257, 284, 549, 209, 884, UIDefine.TYPE_PLAYER_INFO_TAB_TALENT_LIST, 70, 329, 793, 490, 274, 877, 162, 749, 812, 684, 461, 334, PlayerBag.HIGHT_VIP_9_STORE_END, 849, 521, 307, 291, 803, 712, 19, 358, 399, UIHandler.EVENT_ALL_MONEY2, 103, 511, 51, 8, 517, 225, 289, 470, 637, 731, 66, 255, UIHandler.EVENT_ALL_ITEM_ICON, 269, 463, 830, 730, 433, 848, 585, 136, 538, UIHandler.EVENT_TAB_WINDOW_RIGHT, 90, 2, 290, 743, GameText.TI_BECOME_KING, 655, UIHandler.EVENT_ALL_DOWNPAGE, 329, 49, 802, 580, 355, 588, GameText.TI_BIND_PHONE, 462, 10, 134, 628, 320, 479, 130, 739, 71, 263, 318, 374, 601, GameText.TI_CHAT_SAME_CHANNEL, Tool.SELECT_PICTURE_FROM_FILE, 142, 673, 687, 234, 722, 384, 177, 752, 607, 640, 455, GameText.TI_SYSTEM_CHAT_SET, 689, 707, 805, 641, 48, 60, 732, 621, 895, Utils.PULSE_ANIMATOR_DURATION, 261, 852, 655, UIDefine.TYPE_DISCOUNT_SHOPITEM, 697, 755, 756, 60, 231, 773, 434, StatusLine.HTTP_MISDIRECTED_REQUEST, 726, 528, 503, 118, 49, 795, 32, GameText.TI_VICE_GENERAL, 500, 238, 836, 394, 280, 566, 319, 9, 647, 550, 73, UIHandler.EVENT_ALL_ITEM_ICON_MONEY1, 342, 126, 32, 681, 331, 792, 620, 60, 609, 441, 180, 791, 893, 754, Tool.SELECT_PICTURE_FROM_FILE, 383, 228, 749, 760, 213, 54, 297, 134, 54, 834, 299, UIHandler.EVENT_ALL_INFO_PLAYER_ICON, GameText.TI_VIP_ACTIVATE, UIHandler.EVENT_NOTE, 532, 609, 829, GameText.TI_BIND_EMAIL, 20, 167, 29, 872, 449, 83, 402, 41, 656, 505, 579, 481, 173, 404, 251, 688, 95, 497, 555, 642, 543, 307, 159, UIHandler.EVENT_ALL_INFO_PLAYER_HP, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, 599, 428, 207, 409, 574, 118, 498, 285, 380, 350, 492, GameText.TI_LEAVE_COUNTRY, 265, UIHandler.EVENT_ALL_ITEM_ORDER, 155, UIHandler.EVENT_ALL_ITEM_ICON_MONEY1, 299, 229, 643, 294, 871, UIDefine.TYPE_NOCITE, 88, 87, GameText.TI_SYSTEM_CHAT_SET, 352, 781, 846, 75, 327, 520, 435, 543, 203, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, 408, 390, 644, 102, 476, 499, 290, 632, 545, 37, 858, UIHandler.EVENT_ALL_ITEM_ICON_MONEY3, 552, 41, 542, 289, 122, 272, 383, Tool.JIFENG_PAY, 485, 98, 752, 472, 761, 107, 784, 860, 658, 741, 290, 204, 681, 407, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, UIHandler.EVENT_ALL_ITEM_MONEY3, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, 513, GameText.TI_CHAT_SAME_CHANNEL, UIHandler.EVENT_LOGIN_UI, 258, 240, 518, 794, 395, ViewUtils.EDGE_TO_EDGE_FLAGS, 848, 51, 610, 384, 168, 190, 826, 328, 596, 786, 303, 570, 381, 415, 641, GameText.TI_DELETE_ARMY, 237, 151, 429, 531, 207, 676, 710, 89, 168, 304, 402, 40, 708, 575, 162, 864, 229, 65, 861, 841, 512, 164, 477, 221, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, 152, 729, 771, 95, PIMItem.STRING_ARRAY, 361, 578, 323, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, UIHandler.EVENT_ALL_UPPAGE, 452, 167, 342, 244, 173, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, 332, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, UIHandler.EVENT_ALL_ITEM_MONEY1, 283, 711, 472, HttpStatus.SC_METHOD_FAILURE, 245, 288, 594, 394, 511, 327, 589, 777, 699, 688, 43, 408, 842, 383, 721, 521, 560, 644, 714, 559, 62, GameText.TI_TEMP_TALK, 873, 663, 713, 159, 672, 729, PlayerBag.RESERVE_STORE_SIZE, 59, GameText.TI_SYSTEM_CHAT_SET, 417, GameText.TI_AUTO_FIGHT, 209, 563, 564, 343, 693, 109, 608, 563, 365, 181, 772, 677, UIDefine.TYPE_VIP_UPGRADE, PIMItem.STRING_ARRAY, 353, 708, 410, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, HttpStatus.SC_FAILED_DEPENDENCY, 833, 77, 597, 346, 269, 757, 632, 695, 751, 331, 247, 184, 45, 787, 680, 18, 66, 407, 369, 54, 492, 228, 613, 830, UIHandler.EVENT_ALL_INFO_PLAYER_ICON, 437, 519, 644, UIHandler.EVENT_TAB_WINDOW_LEFT, 789, HttpStatus.SC_METHOD_FAILURE, 305, 441, 207, 300, 892, 827, 141, 537, 381, 662, 513, 56, 252, FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, UIDefine.TYPE_VIP_UPGRADE, 756, 665, 397, 808, 851, UIDefine.TYPE_DISCOUNT_SHOPITEM, 473, 795, 378, 31, 647, UIHandler.EVENT_ALL_ITEM_ICON_MONEY2, 459, 806, 590, 731, 425, 216, 548, 249, 321, 881, 699, 535, 673, 782, 210, 815, UIHandler.EVENT_TAB_WINDOW_LEFT, 303, 843, UIHandler.EVENT_ALL_INFO_PLAYER_ICON, 281, 73, 469, 791, 660, 162, 498, 308, 155, HttpStatus.SC_UNPROCESSABLE_ENTITY, UIHandler.EVENT_ALL_MONEY1, 817, 187, 62, 16, 425, 535, PlayerBag.HIGHT_VIP_7_STORE_END, 286, 437, 375, 273, 610, PlayerBag.HIGHT_VIP_5_STORE_END, 183, UIHandler.EVENT_ALL_INFO_PLAYER_LEVEL, 116, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, UIHandler.EVENT_ALL_INFO_PLAYER_LEVEL, UIDefine.TYPE_RED_PACKET, HttpStatus.SC_FAILED_DEPENDENCY, 242, 749, 321, 54, 669, 316, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, 316, 486, 721, 610, 46, 656, 447, 171, 616, 464, 190, 531, 297, 321, 762, 752, 533, 175, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, 411, 877, 669, 141, UIHandler.EVENT_ALL_ITEM_TIME, 45, 780, 407, 164, 332, 899, 165, 726, Tool.SELECT_PICTURE_FROM_CAMERA, 325, 498, 655, 357, 752, ViewUtils.EDGE_TO_EDGE_FLAGS, UIDefine.TYPE_WISH_LIST, 849, 647, 63, UIDefine.TYPE_VIP_UPGRADE, 863, 251, 366, 304, 282, 738, 675, 410, 389, 244, 31, 121, 303, 263}};

    private PDF417ErrorCorrection() {
    }

    static int getErrorCorrectionCodewordCount(int i) {
        if (i < 0 || i > 8) {
            throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
        }
        return 1 << (i + 1);
    }

    static int getRecommendedMinimumErrorCorrectionLevel(int i) throws WriterException {
        if (i <= 0) {
            throw new IllegalArgumentException("n must be > 0");
        }
        if (i <= 40) {
            return 2;
        }
        if (i <= 160) {
            return 3;
        }
        if (i <= 320) {
            return 4;
        }
        if (i <= 863) {
            return 5;
        }
        throw new WriterException("No recommendation possible");
    }

    static String generateErrorCorrection(CharSequence charSequence, int i) {
        int errorCorrectionCodewordCount = getErrorCorrectionCodewordCount(i);
        char[] cArr = new char[errorCorrectionCodewordCount];
        int length = charSequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = errorCorrectionCodewordCount - 1;
            int iCharAt = (charSequence.charAt(i2) + cArr[i3]) % 929;
            while (i3 > 0) {
                cArr[i3] = (char) ((cArr[i3 - 1] + (929 - ((EC_COEFFICIENTS[i][i3] * iCharAt) % 929))) % 929);
                i3--;
            }
            cArr[0] = (char) ((929 - ((iCharAt * EC_COEFFICIENTS[i][0]) % 929)) % 929);
        }
        StringBuilder sb = new StringBuilder(errorCorrectionCodewordCount);
        for (int i4 = errorCorrectionCodewordCount - 1; i4 >= 0; i4--) {
            char c = cArr[i4];
            if (c != 0) {
                cArr[i4] = (char) (929 - c);
            }
            sb.append(cArr[i4]);
        }
        return sb.toString();
    }
}
