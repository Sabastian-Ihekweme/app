package net.mandaria.tippytipperlibrary.preferences;

import android.content.Context;
import android.preference.DialogPreference;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import net.mandaria.tippytipperlibrary.widgets.NumberPicker;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class DecimalPreference extends DialogPreference {
    private static final String androidns = "http://schemas.android.com/apk/res/android";
    private static final String appns = "http://schemas.android.com/apk/res/net.mandaria.tippytipperlibrary";
    private Context mContext;
    private int mDecimal;
    private float mDefault;
    private String mDialogMessage;
    private int mInteger;
    private NumberPicker mPickDecimal;
    private NumberPicker mPickInteger;
    private TextView mSplashText;
    private String mSuffix;
    private float mValue;
    private TextView mValueText;

    public DecimalPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mValue = 0.0f;
        this.mDecimal = 0;
        this.mContext = context;
        this.mDialogMessage = attrs.getAttributeValue(androidns, "dialogMessage");
        this.mSuffix = attrs.getAttributeValue(androidns, "text");
        this.mDefault = attrs.getAttributeIntValue(androidns, "defaultValue", 0);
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
        this.mPickDecimal = new NumberPicker(this.mContext);
        this.mPickDecimal.setFormatter(NumberPicker.THREE_DIGIT_FORMATTER);
        TextView dot = new TextView(this.mContext);
        dot.setText(".");
        dot.setTextSize(32.0f);
        TextView percent = new TextView(this.mContext);
        percent.setText("%");
        percent.setTextSize(32.0f);
        TableRow row_one = new TableRow(this.mContext);
        row_one.setGravity(17);
        row_one.addView(this.mPickInteger);
        row_one.addView(dot);
        row_one.addView(this.mPickDecimal);
        row_one.addView(percent);
        layout.addView(row_header);
        TableLayout table_main = new TableLayout(this.mContext);
        table_main.addView(row_one);
        TableRow row_main = new TableRow(this.mContext);
        row_main.setGravity(1);
        row_main.addView(table_main);
        layout.addView(row_main);
        if (shouldPersist()) {
            this.mValue = getPersistedFloat(this.mDefault);
        }
        bindData();
        return layout;
    }

    private void bindData() {
        this.mInteger = (int) Math.floor(this.mValue);
        float decimal = (this.mValue * 1000.0f) - (this.mInteger * 1000);
        this.mDecimal = (int) decimal;
        try {
            this.mPickInteger.setCurrent(this.mInteger);
            this.mPickDecimal.setCurrent(this.mDecimal);
        } catch (Exception e) {
            int i = 0 + 1;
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
                this.mValue = shouldPersist() ? getPersistedFloat(this.mDefault) : 0.0f;
                return;
            } catch (Exception e) {
                this.mValue = this.mDefault;
                return;
            }
        }
        this.mValue = ((Float) defaultValue).floatValue();
    }

    @Override // android.preference.DialogPreference
    protected void onDialogClosed(boolean positiveResult) {
        if (positiveResult) {
            super.onDialogClosed(positiveResult);
            this.mPickInteger.onClick(null);
            this.mPickDecimal.onClick(null);
            String value = String.valueOf(this.mPickInteger.getCurrent()) + "." + this.mPickDecimal.getCurrentFormatted();
            this.mValue = Float.valueOf(value).floatValue();
            if (shouldPersist()) {
                persistFloat(this.mValue);
            }
        }
    }
}
