package com.actionbarsherlock.view;

import android.content.Context;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public abstract class Window extends android.view.Window {
    public static final long FEATURE_ACTION_BAR = 8;
    public static final long FEATURE_ACTION_BAR_OVERLAY = 9;
    public static final long FEATURE_ACTION_MODE_OVERLAY = 10;
    public static final long FEATURE_INDETERMINATE_PROGRESS = 5;
    public static final long FEATURE_NO_TITLE = 1;
    public static final long FEATURE_PROGRESS = 2;

    public interface Callback {
        boolean onMenuItemSelected(int i, MenuItem menuItem);
    }

    private Window(Context context) {
        super(context);
    }
}
