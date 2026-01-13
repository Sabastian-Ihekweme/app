package com.flurry.sdk;

import android.os.Build;
import android.text.TextUtils;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public final class ez extends fb {
    private final int a;

    public ez(String str, int i) {
        super(a(str, i));
        this.a = i;
    }

    private static fc a(String str, int i) {
        if (!b(str, i)) {
            return null;
        }
        return fa.a(str);
    }

    private static boolean b(String str, int i) {
        return !TextUtils.isEmpty(str) && Build.VERSION.SDK_INT >= i;
    }
}
