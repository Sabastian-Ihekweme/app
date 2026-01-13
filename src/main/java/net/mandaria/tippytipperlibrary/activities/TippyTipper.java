package net.mandaria.tippytipperlibrary.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import com.actionbarsherlock.app.SherlockActivity;
import com.actionbarsherlock.view.Menu;
import com.actionbarsherlock.view.MenuInflater;
import com.actionbarsherlock.view.MenuItem;
import com.flurry.android.FlurryAgent;
import java.util.HashMap;
import java.util.Map;
import net.mandaria.tippytipperlibrary.R;
import net.mandaria.tippytipperlibrary.TippyTipperApplication;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class TippyTipper extends SherlockActivity {
    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bindData();
        View btn_one = findViewById(R.id.btn_one);
        btn_one.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("1");
                FlurryAgent.onEvent("1 Button");
            }
        });
        View btn_two = findViewById(R.id.btn_two);
        btn_two.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("2");
                FlurryAgent.onEvent("2 Button");
            }
        });
        View btn_three = findViewById(R.id.btn_three);
        btn_three.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("3");
                FlurryAgent.onEvent("3 Button");
            }
        });
        View btn_four = findViewById(R.id.btn_four);
        btn_four.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("4");
                FlurryAgent.onEvent("4 Button");
            }
        });
        View btn_five = findViewById(R.id.btn_five);
        btn_five.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("5");
                FlurryAgent.onEvent("5 Button");
            }
        });
        View btn_six = findViewById(R.id.btn_six);
        btn_six.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("6");
                FlurryAgent.onEvent("6 Button");
            }
        });
        View btn_seven = findViewById(R.id.btn_seven);
        btn_seven.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("7");
                FlurryAgent.onEvent("7 Button");
            }
        });
        View btn_eight = findViewById(R.id.btn_eight);
        btn_eight.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("8");
                FlurryAgent.onEvent("8 Button");
            }
        });
        View btn_nine = findViewById(R.id.btn_nine);
        btn_nine.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.9
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("9");
                FlurryAgent.onEvent("9 Button");
            }
        });
        View btn_zero = findViewById(R.id.btn_zero);
        btn_zero.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.10
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.addBillAmount("0");
                FlurryAgent.onEvent("0 Button");
            }
        });
        View btn_delete = findViewById(R.id.btn_delete);
        btn_delete.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.11
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.removeBillAmount();
                FlurryAgent.onEvent("Delete Button");
            }
        });
        btn_delete.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.12
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View v) {
                TippyTipper.this.clearBillAmount();
                return true;
            }
        });
        View btn_clear = findViewById(R.id.btn_clear);
        btn_clear.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.13
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.clearBillAmount();
                FlurryAgent.onEvent("Clear Button");
            }
        });
        btn_clear.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.14
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View v) {
                TippyTipper.this.clearBillAmount();
                return true;
            }
        });
        View btn_ok = findViewById(R.id.btn_ok);
        btn_ok.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.TippyTipper.15
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TippyTipper.this.calcualteTipWithDefaultTipPercentage();
                Intent i = new Intent(TippyTipper.this.getBaseContext(), (Class<?>) Total.class);
                TippyTipper.this.startActivity(i);
            }
        });
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        boolean enableErrorLogging = Settings.getEnableErrorLogging(getBaseContext());
        String API = getString(R.string.flurrykey);
        if (!API.equals(XmlPullParser.NO_NAMESPACE) && enableErrorLogging) {
            FlurryAgent.setContinueSessionMillis(30000L);
            FlurryAgent.onStartSession(this, API);
        }
    }

    @Override // com.actionbarsherlock.app.SherlockActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    @Override // com.actionbarsherlock.app.SherlockActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.actionbarsherlock.app.SherlockActivity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        MenuInflater inflater = getSupportMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        FlurryAgent.onEvent("Menu Button");
        return true;
    }

    @Override // com.actionbarsherlock.app.SherlockActivity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.settings) {
            startActivity(new Intent(this, (Class<?>) Settings.class));
            FlurryAgent.onEvent("Settings Button");
            return true;
        }
        if (item.getItemId() == R.id.about) {
            startActivity(new Intent(this, (Class<?>) About.class));
            FlurryAgent.onEvent("About Button");
            return true;
        }
        if (item.getItemId() == R.id.email_feedback) {
            FlurryAgent.onEvent("Email Feedback");
            TippyTipperApplication.SendEmail(this);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calcualteTipWithDefaultTipPercentage() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        double defaultTipPercentage = Settings.getDefaultTipPercentage(getBaseContext());
        float excludeTaxRate = Settings.getExcludeTaxRate(getBaseContext());
        boolean enableExcludeTaxRate = Settings.getEnableExcludeTaxRate(getBaseContext());
        if (!enableExcludeTaxRate) {
            excludeTaxRate = 0.0f;
        }
        Map<String, String> params = new HashMap<>();
        params.put("Default Tip Percentage", String.valueOf(defaultTipPercentage));
        params.put("Exclude Tax Rate", String.valueOf(excludeTaxRate));
        params.put("Bill Amount", appState.service.getBillAmount());
        FlurryAgent.onEvent("OK Button", params);
        appState.service.calculateTip(defaultTipPercentage / 100.0d, excludeTaxRate / 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBillAmount(String number) {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        appState.service.appendNumberToBillAmount(number);
        bindData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeBillAmount() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        appState.service.removeEndNumberFromBillAmount();
        bindData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBillAmount() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        appState.service.clearBillAmount();
        bindData();
    }

    private void bindData() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        EditText txt_amount = (EditText) findViewById(R.id.txt_amount);
        txt_amount.setText(appState.service.getBillAmount());
    }
}
