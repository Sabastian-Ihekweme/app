package net.mandaria.tippytipperlibrary.preferences;

import android.content.Context;
import android.content.res.TypedArray;
import android.preference.DialogPreference;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import net.mandaria.tippytipperlibrary.R;
import net.mandaria.tippytipperlibrary.widgets.NumberPicker;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class NumberPickerPreference extends DialogPreference {
    private static final String androidns = "http://schemas.android.com/apk/res/android";
    private static final String appns = "http://schemas.android.com/apk/res/net.mandaria.tippytipperlibrary";
    private Context mContext;
    private int mDefault;
    private String mDialogMessage;
    private int mMax;
    private int mMin;
    private NumberPicker mPickInteger;
    private TextView mSplashText;
    private String mSuffix;
    private int mValue;
    private TextView mValueText;

    public NumberPickerPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mValue = 0;
        this.mContext = context;
        this.mDialogMessage = attrs.getAttributeValue(androidns, "dialogMessage");
        this.mSuffix = attrs.getAttributeValue(androidns, "text");
        this.mDefault = attrs.getAttributeIntValue(androidns, "defaultValue", 0);
        this.mMax = attrs.getAttributeIntValue(androidns, "max", 100);
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.SeekBarPreference);
        this.mMin = a.getInt(0, 0);
    }

    @Override // android.preference.DialogPreference
    protected View onCreateDialogView() {
        TableLayout layout = new TableLayout(this.mContext);
        layout.setPadding(6, 6, 6, 6);
        this.mSplashText = new TextView(this.mContext);
        if (this.mDialogMessage != null) {
            this.mSplashText.setText(this.mDialogMessage);
        }
        TableRow row_header = new TableRow(this.mContext);
        row_header.addView(this.mSplashText);
        this.mPickInteger = new NumberPicker(this.mContext);
        this.mPickInteger.setRange(this.mMin, this.mMax);
        TextView suffix = new TextView(this.mContext);
        suffix.setText(this.mSuffix);
        suffix.setTextSize(32.0f);
        TableRow row_one = new TableRow(this.mContext);
        row_one.setGravity(17);
        row_one.addView(this.mPickInteger);
        row_one.addView(suffix);
        layout.addView(row_header);
        TableLayout table_main = new TableLayout(this.mContext);
        table_main.addView(row_one);
        TableRow row_main = new TableRow(this.mContext);
        row_main.setGravity(1);
        row_main.addView(table_main);
        layout.addView(row_main);
        if (shouldPersist()) {
            this.mValue = getPersistedInt(this.mDefault);
        }
        bindData();
        return layout;
    }

    private void bindData() {
        try {
            this.mPickInteger.setCurrent(this.mValue);
        } catch (Exception e) {
        }
    }

    @Override // android.preference.DialogPreference
    protected void onBindDialogView(View v) {
        super.onBindDialogView(v);
        bindData();
    }

    @Override // android.preference.Preference
    protected void onSetInitialValue(boolean restore, Object defaultValue) {
        super.onSetInitialValue(restore, defaultValue);
        if (restore) {
            try {
                this.mValue = shouldPersist() ? getPersistedInt(this.mDefault) : 0;
                return;
            } catch (Exception e) {
                this.mValue = this.mDefault;
                return;
            }
        }
        this.mValue = ((Integer) defaultValue).intValue();
    }

    @Override // android.preference.DialogPreference
    protected void onDialogClosed(boolean positiveResult) {
        if (positiveResult) {
            super.onDialogClosed(positiveResult);
            this.mPickInteger.onClick(null);
            this.mValue = this.mPickInteger.getCurrent();
            if (shouldPersist()) {
                persistInt(this.mValue);
            }
        }
    }
}
