package com.actionbarsherlock.internal.widget;

import android.view.View;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
final class IcsView {
    private IcsView() {
    }

    public static int getMeasuredStateInt(View child) {
        return (child.getMeasuredWidth() & (-16777216)) | ((child.getMeasuredHeight() >> 16) & (-256));
    }
}
