package net.mandaria.tippytipperlibrary.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.actionbarsherlock.app.SherlockActivity;
import com.actionbarsherlock.view.Menu;
import com.actionbarsherlock.view.MenuItem;
import com.flurry.android.FlurryAgent;
import java.util.HashMap;
import java.util.Map;
import net.mandaria.tippytipperlibrary.R;
import net.mandaria.tippytipperlibrary.TippyTipperApplication;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class SplitBill extends SherlockActivity {
    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splitbill);
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        splitBill(appState.service.getNumberOfPeople());
        View btn_add_person = findViewById(R.id.btn_add_person);
        btn_add_person.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.SplitBill.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SplitBill.this.addPerson();
                FlurryAgent.onEvent("Add Person Button");
            }
        });
        View btn_remove_person = findViewById(R.id.btn_remove_person);
        btn_remove_person.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.SplitBill.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SplitBill.this.removePerson();
                FlurryAgent.onEvent("Remove Person Button");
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

    @Override // com.actionbarsherlock.app.SherlockActivity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        FlurryAgent.onEvent("Disabled Menu Button");
        return true;
    }

    @Override // com.actionbarsherlock.app.SherlockActivity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() != R.id.settings) {
            return false;
        }
        startActivity(new Intent(this, (Class<?>) Settings.class));
        FlurryAgent.onEvent("Settings Button");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPerson() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        int people = appState.service.getNumberOfPeople() + 1;
        splitBill(people);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removePerson() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        int people = appState.service.getNumberOfPeople() - 1;
        if (people > 1) {
            splitBill(people);
        }
    }

    private void splitBill(int people) {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        appState.service.splitBill(people);
        bindData();
    }

    private void bindData() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        TextView lbl_split_amount = (TextView) findViewById(R.id.lbl_split_amount);
        TextView lbl_split_tip = (TextView) findViewById(R.id.lbl_split_tip);
        TextView lbl_split_adjustment = (TextView) findViewById(R.id.lbl_split_adjustment);
        TextView lbl_split_total = (TextView) findViewById(R.id.lbl_split_total);
        TextView lbl_NumberOfPeople = (TextView) findViewById(R.id.lbl_NumberOfPeople);
        View inflated_splitTax = findViewById(R.id.inflated_splitTax);
        float excludeTaxRate = Settings.getExcludeTaxRate(getBaseContext());
        if (excludeTaxRate != 0.0f) {
            ViewStub stub_splitTax = (ViewStub) findViewById(R.id.stub_splitTax);
            if (stub_splitTax != null) {
                stub_splitTax.setVisibility(0);
            } else if (inflated_splitTax != null) {
                inflated_splitTax.setVisibility(0);
            }
            TextView lbl_split_tax = (TextView) findViewById(R.id.lbl_split_tax);
            lbl_split_tax.setText(appState.service.getSplitTaxAmount());
        } else if (inflated_splitTax != null) {
            inflated_splitTax.setVisibility(8);
        }
        lbl_split_amount.setText(appState.service.getSplitBillAmount());
        lbl_split_tip.setText(appState.service.getSplitTipAmount());
        lbl_split_adjustment.setText(appState.service.getSplitAdjustment());
        lbl_split_total.setText(appState.service.getSplitTotalAmount());
        lbl_NumberOfPeople.setText(Integer.toString(appState.service.getNumberOfPeople()));
        Map<String, String> params = new HashMap<>();
        params.put("Number of People", String.valueOf(appState.service.getNumberOfPeople()));
        params.put("Split Bill Amount", appState.service.getSplitBillAmount());
        params.put("Split Tax Amount", appState.service.getSplitTaxAmount());
        params.put("Split Tip Amount", appState.service.getSplitTipAmount());
        params.put("Split Adjustment Amount", appState.service.getSplitAdjustment());
        params.put("Split Total Amount", appState.service.getSplitTotalAmount());
        FlurryAgent.onEvent("Split Bill Bind Data", params);
    }
}
