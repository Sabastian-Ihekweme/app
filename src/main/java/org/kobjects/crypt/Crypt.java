package org.kobjects.crypt;

import android.R;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.content.IntentCompat;
import android.support.v4.view.MotionEventCompat;
import android.support.v4.view.accessibility.AccessibilityEventCompat;
import com.actionbarsherlock.view.Menu;
import com.flurry.android.Constants;
import java.io.IOException;
import java.util.Random;
import org.ksoap2.SoapEnvelope;
import org.kxml2.wap.Wbxml;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class Crypt {
    private static final int ITERATIONS = 16;
    private static final int[] con_salt = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 0, 0, 0, 0};
    private static final boolean[] shifts2 = {false, false, true, true, true, true, true, true, false, true, true, true, true, true, true, false};
    private static final int[][] skb = {new int[]{0, 16, 536870912, 536870928, Menu.CATEGORY_CONTAINER, 65552, 536936448, 536936464, AccessibilityEventCompat.TYPE_WINDOW_CONTENT_CHANGED, 2064, 536872960, 536872976, 67584, 67600, 536938496, 536938512, 32, 48, 536870944, 536870960, 65568, 65584, 536936480, 536936496, 2080, 2096, 536872992, 536873008, 67616, 67632, 536938528, 536938544, 524288, 524304, 537395200, 537395216, 589824, 589840, 537460736, 537460752, 526336, 526352, 537397248, 537397264, 591872, 591888, 537462784, 537462800, 524320, 524336, 537395232, 537395248, 589856, 589872, 537460768, 537460784, 526368, 526384, 537397280, 537397296, 591904, 591920, 537462816, 537462832}, new int[]{0, 33554432, 8192, 33562624, 2097152, 35651584, 2105344, 35659776, 4, 33554436, 8196, 33562628, 2097156, 35651588, 2105348, 35659780, AccessibilityEventCompat.TYPE_TOUCH_EXPLORATION_GESTURE_END, 33555456, 9216, 33563648, 2098176, 35652608, 2106368, 35660800, 1028, 33555460, 9220, 33563652, 2098180, 35652612, 2106372, 35660804, 268435456, 301989888, 268443648, 301998080, 270532608, 304087040, 270540800, 304095232, 268435460, 301989892, 268443652, 301998084, 270532612, 304087044, 270540804, 304095236, 268436480, 301990912, 268444672, 301999104, 270533632, 304088064, 270541824, 304096256, 268436484, 301990916, 268444676, 301999108, 270533636, 304088068, 270541828, 304096260}, new int[]{0, 1, Menu.CATEGORY_ALTERNATIVE, 262145, 16777216, 16777217, R.string.cancel, R.string.copy, 2, 3, 262146, 262147, 16777218, 16777219, R.string.copyUrl, R.string.cut, 512, 513, 262656, 262657, 16777728, 16777729, R.string.config_chooseTypeAndAccountActivity, R.string.config_chooserActivity, 514, 515, 262658, 262659, 16777730, 16777731, R.string.config_clockFontFamily, R.string.config_companionDeviceManagerPackage, 134217728, 134217729, 134479872, 134479873, 150994944, 150994945, 151257088, 151257089, 134217730, 134217731, 134479874, 134479875, 150994946, 150994947, 151257090, 151257091, 134218240, 134218241, 134480384, 134480385, 150995456, 150995457, 151257600, 151257601, 134218242, 134218243, 134480386, 134480387, 150995458, 150995459, 151257602, 151257603}, new int[]{0, 1048576, AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT, 1048832, 8, 1048584, 264, 1048840, 4096, 1052672, 4352, 1052928, 4104, 1052680, 4360, 1052936, 67108864, 68157440, 67109120, 68157696, 67108872, 68157448, 67109128, 68157704, 67112960, 68161536, 67113216, 68161792, 67112968, 68161544, 67113224, 68161800, Menu.CATEGORY_SYSTEM, 1179648, 131328, 1179904, 131080, 1179656, 131336, 1179912, 135168, 1183744, 135424, 1184000, 135176, 1183752, 135432, 1184008, 67239936, 68288512, 67240192, 68288768, 67239944, 68288520, 67240200, 68288776, 67244032, 68292608, 67244288, 68292864, 67244040, 68292616, 67244296, 68292872}, new int[]{0, 268435456, Menu.CATEGORY_CONTAINER, 268500992, 4, 268435460, 65540, 268500996, 536870912, 805306368, 536936448, 805371904, 536870916, 805306372, 536936452, 805371908, 1048576, 269484032, 1114112, 269549568, 1048580, 269484036, 1114116, 269549572, 537919488, 806354944, 537985024, 806420480, 537919492, 806354948, 537985028, 806420484, 4096, 268439552, 69632, 268505088, 4100, 268439556, 69636, 268505092, 536875008, 805310464, 536940544, 805376000, 536875012, 805310468, 536940548, 805376004, 1052672, 269488128, 1118208, 269553664, 1052676, 269488132, 1118212, 269553668, 537923584, 806359040, 537989120, 806424576, 537923588, 806359044, 537989124, 806424580}, new int[]{0, 134217728, 8, 134217736, AccessibilityEventCompat.TYPE_TOUCH_EXPLORATION_GESTURE_END, 134218752, 1032, 134218760, Menu.CATEGORY_SYSTEM, 134348800, 131080, 134348808, 132096, 134349824, 132104, 134349832, 1, 134217729, 9, 134217737, 1025, 134218753, 1033, 134218761, 131073, 134348801, 131081, 134348809, 132097, 134349825, 132105, 134349833, 33554432, 167772160, 33554440, 167772168, 33555456, 167773184, 33555464, 167773192, 33685504, 167903232, 33685512, 167903240, 33686528, 167904256, 33686536, 167904264, 33554433, 167772161, 33554441, 167772169, 33555457, 167773185, 33555465, 167773193, 33685505, 167903233, 33685513, 167903241, 33686529, 167904257, 33686537, 167904265}, new int[]{0, AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT, 524288, 524544, 16777216, 16777472, R.drawable.alert_dark_frame, R.drawable.ab_solid_shadow_holo, 16, 272, 524304, 524560, 16777232, 16777488, R.drawable.checkbox_on_background, R.drawable.activated_background, 2097152, 2097408, 2621440, 2621696, 18874368, 18874624, 19398656, 19398912, 2097168, 2097424, 2621456, 2621712, 18874384, 18874640, 19398672, 19398928, 512, 768, 524800, 525056, 16777728, 16777984, R.drawable.btn_radio_on_pressed_holo_light, R.drawable.dropdown_normal_holo_light, 528, 784, 524816, 525072, 16777744, 16778000, R.drawable.btn_rating_star_off_pressed_holo_light, R.drawable.emo_im_cool, 2097664, 2097920, 2621952, 2622208, 18874880, 18875136, 19399168, 19399424, 2097680, 2097936, 2621968, 2622224, 18874896, 18875152, 19399184, 19399440}, new int[]{0, 67108864, Menu.CATEGORY_ALTERNATIVE, 67371008, 2, 67108866, 262146, 67371010, 8192, 67117056, 270336, 67379200, FragmentTransaction.TRANSIT_FRAGMENT_CLOSE, 67117058, 270338, 67379202, 32, 67108896, 262176, 67371040, 34, 67108898, 262178, 67371042, 8224, 67117088, 270368, 67379232, 8226, 67117090, 270370, 67379234, AccessibilityEventCompat.TYPE_WINDOW_CONTENT_CHANGED, 67110912, 264192, 67373056, 2050, 67110914, 264194, 67373058, 10240, 67119104, 272384, 67381248, 10242, 67119106, 272386, 67381250, 2080, 67110944, 264224, 67373088, 2082, 67110946, 264226, 67373090, 10272, 67119136, 272416, 67381280, 10274, 67119138, 272418, 67381282}};
    private static final int[][] SPtrans = {new int[]{8520192, Menu.CATEGORY_SYSTEM, -2139095040, -2138963456, 8388608, -2147352064, -2147352576, -2139095040, -2147352064, 8520192, 8519680, -2147483136, -2139094528, 8388608, 0, -2147352576, Menu.CATEGORY_SYSTEM, Integer.MIN_VALUE, 8389120, 131584, -2138963456, 8519680, -2147483136, 8389120, Integer.MIN_VALUE, 512, 131584, -2138963968, 512, -2139094528, -2138963968, 0, 0, -2138963456, 8389120, -2147352576, 8520192, Menu.CATEGORY_SYSTEM, -2147483136, 8389120, -2138963968, 512, 131584, -2139095040, -2147352064, Integer.MIN_VALUE, -2139095040, 8519680, -2138963456, 131584, 8519680, -2139094528, 8388608, -2147483136, -2147352576, 0, Menu.CATEGORY_SYSTEM, 8388608, -2139094528, 8520192, Integer.MIN_VALUE, -2138963968, 512, -2147352064}, new int[]{268705796, 0, 270336, 268697600, 268435460, 8196, 268443648, 270336, 8192, 268697604, 4, 268443648, 262148, 268705792, 268697600, 4, Menu.CATEGORY_ALTERNATIVE, 268443652, 268697604, 8192, 270340, 268435456, 0, 262148, 268443652, 270340, 268705792, 268435460, 268435456, Menu.CATEGORY_ALTERNATIVE, 8196, 268705796, 262148, 268705792, 268443648, 270340, 268705796, 262148, 268435460, 0, 268435456, 8196, Menu.CATEGORY_ALTERNATIVE, 268697604, 8192, 268435456, 270340, 268443652, 268705792, 8192, 0, 268435460, 4, 268705796, 270336, 268697600, 268697604, Menu.CATEGORY_ALTERNATIVE, 8196, 268443648, 268443652, 4, 268697600, 270336}, new int[]{1090519040, R.attr.textAppearanceLarge, 64, 1090519104, 1073807360, 16777216, 1090519104, 65600, 16777280, Menu.CATEGORY_CONTAINER, R.attr.theme, 1073741824, 1090584640, 1073741888, 1073741824, 1090584576, 0, 1073807360, R.attr.textAppearanceLarge, 64, 1073741888, 1090584640, Menu.CATEGORY_CONTAINER, 1090519040, 1090584576, 16777280, 1073807424, R.attr.theme, 65600, 0, 16777216, 1073807424, R.attr.textAppearanceLarge, 64, 1073741824, Menu.CATEGORY_CONTAINER, 1073741888, 1073807360, R.attr.theme, 1090519104, 0, R.attr.textAppearanceLarge, 65600, 1090584576, 1073807360, 16777216, 1090584640, 1073741824, 1073807424, 1090519040, 16777216, 1090584640, Menu.CATEGORY_CONTAINER, 16777280, 1090519104, 65600, 16777280, 0, 1090584576, 1073741888, 1090519040, 1073807424, 64, R.attr.theme}, new int[]{1049602, 67109888, 2, 68158466, 0, 68157440, 67109890, 1048578, 68158464, 67108866, 67108864, 1026, 67108866, 1049602, 1048576, 67108864, 68157442, 1049600, AccessibilityEventCompat.TYPE_TOUCH_EXPLORATION_GESTURE_END, 2, 1049600, 67109890, 68157440, AccessibilityEventCompat.TYPE_TOUCH_EXPLORATION_GESTURE_END, 1026, 0, 1048578, 68158464, 67109888, 68157442, 68158466, 1048576, 68157442, 1026, 1048576, 67108866, 1049600, 67109888, 2, 68157440, 67109890, 0, AccessibilityEventCompat.TYPE_TOUCH_EXPLORATION_GESTURE_END, 1048578, 0, 68157442, 68158464, AccessibilityEventCompat.TYPE_TOUCH_EXPLORATION_GESTURE_END, 67108864, 68158466, 1049602, 1048576, 68158466, 2, 67109888, 1049602, 1048578, 1049600, 68157440, 67109890, 1026, 67108864, 67108866, 68158464}, new int[]{33554432, IntentCompat.FLAG_ACTIVITY_TASK_ON_HOME, AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT, 33571080, 33570824, 33554688, 16648, 33570816, IntentCompat.FLAG_ACTIVITY_TASK_ON_HOME, 8, 33554440, 16640, 33554696, 33570824, 33571072, 0, 16640, 33554432, 16392, 264, 33554688, 16648, 0, 33554440, 8, 33554696, 33571080, 16392, 33570816, AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT, 264, 33571072, 33571072, 33554696, 16392, 33570816, IntentCompat.FLAG_ACTIVITY_TASK_ON_HOME, 8, 33554440, 33554688, 33554432, 16640, 33571080, 0, 16648, 33554432, AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT, 16392, 33554696, AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT, 0, 33571080, 33570824, 33571072, 264, IntentCompat.FLAG_ACTIVITY_TASK_ON_HOME, 16640, 33570824, 33554688, 264, 8, 16648, 33570816, 33554440}, new int[]{536870928, 524304, 0, 537397248, 524304, AccessibilityEventCompat.TYPE_WINDOW_CONTENT_CHANGED, 536872976, 524288, 2064, 537397264, 526336, 536870912, 536872960, 536870928, 537395200, 526352, 524288, 536872976, 537395216, 0, AccessibilityEventCompat.TYPE_WINDOW_CONTENT_CHANGED, 16, 537397248, 537395216, 537397264, 537395200, 536870912, 2064, 16, 526336, 526352, 536872960, 2064, 536870912, 536872960, 526352, 537397248, 524304, 0, 536872960, 536870912, AccessibilityEventCompat.TYPE_WINDOW_CONTENT_CHANGED, 537395216, 524288, 524304, 537397264, 526336, 16, 537397264, 526336, 524288, 536872976, 536870928, 537395200, 526352, 0, AccessibilityEventCompat.TYPE_WINDOW_CONTENT_CHANGED, 536870928, 536872976, 537397248, 537395200, 2064, 16, 537395216}, new int[]{4096, 128, 4194432, 4194305, 4198529, FragmentTransaction.TRANSIT_FRAGMENT_OPEN, 4224, 0, 4194304, 4194433, Wbxml.EXT_T_1, 4198400, 1, 4198528, 4198400, Wbxml.EXT_T_1, 4194433, 4096, FragmentTransaction.TRANSIT_FRAGMENT_OPEN, 4198529, 0, 4194432, 4194305, 4224, 4198401, 4225, 4198528, 1, 4225, 4198401, 128, 4194304, 4225, 4198400, 4198401, Wbxml.EXT_T_1, 4096, 128, 4194304, 4198401, 4194433, 4225, 4224, 0, 128, 4194305, 1, 4194432, 0, 4194433, 4194432, 4224, Wbxml.EXT_T_1, 4096, 4198529, 4194304, 4198528, 1, FragmentTransaction.TRANSIT_FRAGMENT_OPEN, 4198529, 4194305, 4198528, 4198400, FragmentTransaction.TRANSIT_FRAGMENT_OPEN}, new int[]{136314912, 136347648, 32800, 0, 134250496, 2097184, 136314880, 136347680, 32, 134217728, 2129920, 32800, 2129952, 134250528, 134217760, 136314880, IntentCompat.FLAG_ACTIVITY_CLEAR_TASK, 2129952, 2097184, 134250496, 136347680, 134217760, 0, 2129920, 134217728, 2097152, 134250528, 136314912, 2097152, IntentCompat.FLAG_ACTIVITY_CLEAR_TASK, 136347648, 32, 2097152, IntentCompat.FLAG_ACTIVITY_CLEAR_TASK, 134217760, 136347680, 32800, 134217728, 0, 2129920, 136314912, 134250528, 134250496, 2097184, 136347648, 32, 2097184, 134250496, 136347680, 2097152, 136314880, 134217760, 2129920, 32800, 134250528, 136314880, 32, 136347648, 2129952, 0, 134217728, 136314912, IntentCompat.FLAG_ACTIVITY_CLEAR_TASK, 2129952}};
    private static final int[] cov_2char = {46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, SoapEnvelope.VER11, 111, 112, 113, 114, 115, 116, 117, 118, 119, SoapEnvelope.VER12, 121, 122};

    private Crypt() {
    }

    private static final int byteToUnsigned(byte b) {
        if (b >= 0) {
            return b;
        }
        int value = b + Constants.FEMALE;
        return value;
    }

    private static int fourBytesToInt(byte[] b, int offset) {
        int offset2 = offset + 1;
        int value = byteToUnsigned(b[offset]);
        int offset3 = offset2 + 1;
        int value2 = value | (byteToUnsigned(b[offset2]) << 8);
        int offset4 = offset3 + 1;
        int value3 = value2 | (byteToUnsigned(b[offset3]) << 16);
        int i = offset4 + 1;
        return value3 | (byteToUnsigned(b[offset4]) << 24);
    }

    private static final void intToFourBytes(int iValue, byte[] b, int offset) {
        int offset2 = offset + 1;
        b[offset] = (byte) (iValue & MotionEventCompat.ACTION_MASK);
        int offset3 = offset2 + 1;
        b[offset2] = (byte) ((iValue >>> 8) & MotionEventCompat.ACTION_MASK);
        int offset4 = offset3 + 1;
        b[offset3] = (byte) ((iValue >>> 16) & MotionEventCompat.ACTION_MASK);
        int i = offset4 + 1;
        b[offset4] = (byte) ((iValue >>> 24) & MotionEventCompat.ACTION_MASK);
    }

    private static final void PERM_OP(int a, int b, int n, int m, int[] results) {
        int t = ((a >>> n) ^ b) & m;
        results[0] = a ^ (t << n);
        results[1] = b ^ t;
    }

    private static final int HPERM_OP(int a, int n, int m) {
        int t = ((a << (16 - n)) ^ a) & m;
        return (a ^ t) ^ (t >>> (16 - n));
    }

    private static int[] des_set_key(byte[] key) {
        int c;
        int i;
        int i2;
        int[] schedule = new int[32];
        int c2 = fourBytesToInt(key, 0);
        int d = fourBytesToInt(key, 4);
        int[] results = new int[2];
        PERM_OP(d, c2, 4, 252645135, results);
        int d2 = results[0];
        int c3 = results[1];
        PERM_OP(HPERM_OP(d2, -2, -859045888), HPERM_OP(c3, -2, -859045888), 1, 1431655765, results);
        int d3 = results[0];
        int c4 = results[1];
        PERM_OP(c4, d3, 8, 16711935, results);
        int c5 = results[0];
        int d4 = results[1];
        PERM_OP(d4, c5, 1, 1431655765, results);
        int d5 = results[0];
        int c6 = results[1];
        int d6 = ((d5 & MotionEventCompat.ACTION_MASK) << 16) | (65280 & d5) | ((16711680 & d5) >>> 16) | (((-268435456) & c6) >>> 4);
        int c7 = c6 & 268435455;
        int j = 0;
        for (int i3 = 0; i3 < 16; i3++) {
            if (shifts2[i3]) {
                c = (c7 >>> 2) | (c7 << 26);
                i = d6 >>> 2;
                i2 = d6 << 26;
            } else {
                c = (c7 >>> 1) | (c7 << 27);
                i = d6 >>> 1;
                i2 = d6 << 27;
            }
            int d7 = i | i2;
            c7 = c & 268435455;
            d6 = d7 & 268435455;
            int s = skb[0][c7 & 63] | skb[1][((c7 >>> 6) & 3) | ((c7 >>> 7) & 60)] | skb[2][((c7 >>> 13) & 15) | ((c7 >>> 14) & 48)] | skb[3][((c7 >>> 20) & 1) | ((c7 >>> 21) & 6) | ((c7 >>> 22) & 56)];
            int t = skb[4][d6 & 63] | skb[5][((d6 >>> 7) & 3) | ((d6 >>> 8) & 60)] | skb[6][(d6 >>> 15) & 63] | skb[7][((d6 >>> 21) & 15) | ((d6 >>> 22) & 48)];
            int j2 = j + 1;
            schedule[j] = ((t << 16) | (65535 & s)) & (-1);
            int s2 = (s >>> 16) | ((-65536) & t);
            j = j2 + 1;
            schedule[j2] = ((s2 << 4) | (s2 >>> 28)) & (-1);
        }
        return schedule;
    }

    private static final int D_ENCRYPT(int L, int R, int S, int E0, int E1, int[] s) {
        int v = R ^ (R >>> 16);
        int u = v & E0;
        int v2 = v & E1;
        int u2 = (((u << 16) ^ u) ^ R) ^ s[S];
        int t = (((v2 << 16) ^ v2) ^ R) ^ s[S + 1];
        int t2 = (t >>> 4) | (t << 28);
        return L ^ (((((((SPtrans[1][t2 & 63] | SPtrans[3][(t2 >>> 8) & 63]) | SPtrans[5][(t2 >>> 16) & 63]) | SPtrans[7][(t2 >>> 24) & 63]) | SPtrans[0][u2 & 63]) | SPtrans[2][(u2 >>> 8) & 63]) | SPtrans[4][(u2 >>> 16) & 63]) | SPtrans[6][(u2 >>> 24) & 63]);
    }

    private static final int[] body(int[] schedule, int Eswap0, int Eswap1) {
        int left = 0;
        int right = 0;
        for (int j = 0; j < 25; j++) {
            for (int i = 0; i < 32; i += 4) {
                left = D_ENCRYPT(left, right, i, Eswap0, Eswap1, schedule);
                right = D_ENCRYPT(right, left, i + 2, Eswap0, Eswap1, schedule);
            }
            int t = left;
            left = right;
            right = t;
        }
        int t2 = right;
        int right2 = (left >>> 1) | (left << 31);
        int left2 = (t2 >>> 1) | (t2 << 31);
        int[] results = new int[2];
        PERM_OP(right2 & (-1), left2 & (-1), 1, 1431655765, results);
        int right3 = results[0];
        int left3 = results[1];
        PERM_OP(left3, right3, 8, 16711935, results);
        int left4 = results[0];
        int right4 = results[1];
        PERM_OP(right4, left4, 2, 858993459, results);
        int right5 = results[0];
        int left5 = results[1];
        PERM_OP(left5, right5, 16, Menu.USER_MASK, results);
        int left6 = results[0];
        int right6 = results[1];
        PERM_OP(right6, left6, 4, 252645135, results);
        int right7 = results[0];
        int left7 = results[1];
        int[] out = {left7, right7};
        return out;
    }

    public static final String generate(String original) {
        String salt = Integer.toHexString(new Random().nextInt() & Menu.USER_MASK);
        return crypt(salt, original);
    }

    public static final boolean match(String test, String full) {
        if (full == null || full.length() < 3) {
            return false;
        }
        return full.equals(crypt(full.substring(0, 2), test));
    }

    public static final String crypt(String salt, String original) {
        while (salt.length() < 2) {
            salt = salt + "A";
        }
        StringBuffer buffer = new StringBuffer("             ");
        char charZero = salt.charAt(0);
        char charOne = salt.charAt(1);
        buffer.setCharAt(0, charZero);
        buffer.setCharAt(1, charOne);
        int Eswap0 = con_salt[charZero];
        int Eswap1 = con_salt[charOne] << 4;
        byte[] key = new byte[8];
        for (int i = 0; i < key.length; i++) {
            key[i] = 0;
        }
        for (int i2 = 0; i2 < key.length && i2 < original.length(); i2++) {
            int iChar = original.charAt(i2);
            key[i2] = (byte) (iChar << 1);
        }
        int[] schedule = des_set_key(key);
        int[] out = body(schedule, Eswap0, Eswap1);
        byte[] b = new byte[9];
        intToFourBytes(out[0], b, 0);
        intToFourBytes(out[1], b, 4);
        b[8] = 0;
        int y = 0;
        int u = 128;
        for (int i3 = 2; i3 < 13; i3++) {
            int c = 0;
            for (int j = 0; j < 6; j++) {
                c <<= 1;
                if ((b[y] & u) != 0) {
                    c |= 1;
                }
                u >>>= 1;
                if (u == 0) {
                    y++;
                    u = 128;
                }
                buffer.setCharAt(i3, (char) cov_2char[c]);
            }
        }
        return buffer.toString();
    }

    public static void main(String[] args) throws IOException {
        StringBuffer buf = new StringBuffer();
        while (true) {
            int i = System.in.read();
            if (i >= 32) {
                buf.append((char) i);
            } else {
                System.out.println(generate(buf.toString()));
                return;
            }
        }
    }
}
