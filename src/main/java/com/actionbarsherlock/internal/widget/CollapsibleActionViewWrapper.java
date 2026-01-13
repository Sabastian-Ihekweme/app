package com.actionbarsherlock.internal.widget;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class CollapsibleActionViewWrapper extends FrameLayout implements CollapsibleActionView {
    private final com.actionbarsherlock.view.CollapsibleActionView child;

    /* JADX WARN: Multi-variable type inference failed */
    public CollapsibleActionViewWrapper(View view) {
        super(view.getContext());
        this.child = (com.actionbarsherlock.view.CollapsibleActionView) view;
        addView(view);
    }

    @Override // android.view.CollapsibleActionView
    public void onActionViewExpanded() {
        this.child.onActionViewExpanded();
    }

    @Override // android.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        this.child.onActionViewCollapsed();
    }

    public View unwrap() {
        return getChildAt(0);
    }
}
