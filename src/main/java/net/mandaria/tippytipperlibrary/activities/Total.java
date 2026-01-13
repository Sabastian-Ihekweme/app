package net.mandaria.tippytipperlibrary.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewStub;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.actionbarsherlock.app.SherlockActivity;
import com.actionbarsherlock.view.Menu;
import com.actionbarsherlock.view.MenuInflater;
import com.actionbarsherlock.view.MenuItem;
import com.flurry.android.FlurryAgent;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.mandaria.tippytipperlibrary.R;
import net.mandaria.tippytipperlibrary.TippyTipperApplication;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class Total extends SherlockActivity {
    WebView adView;
    LinearLayout div_ads;
    private long mLastAdServedMillis = 0;
    private Handler mHandler = new Handler();
    private Runnable mUpdateTimeTask = new Runnable() { // from class: net.mandaria.tippytipperlibrary.activities.Total.1
        @Override // java.lang.Runnable
        public void run() {
            if (SystemClock.elapsedRealtime() - Total.this.mLastAdServedMillis > Settings.getAdRefreshRate(Total.this)) {
                Total.this.displayAd();
                Total.this.mLastAdServedMillis = SystemClock.elapsedRealtime();
            }
            Total.this.mHandler.postDelayed(this, 1000L);
        }
    };

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_total);
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        calculateTip(Double.valueOf(appState.service.getTipPercentageAsDouble()));
        View btn_SplitBill = findViewById(R.id.btn_SplitBill);
        btn_SplitBill.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.Total.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Total.this.splitBillWithDefaultNumberOfPeople();
                Intent i = new Intent(Total.this.getBaseContext(), (Class<?>) SplitBill.class);
                Total.this.startActivity(i);
            }
        });
        View btn_round_down = findViewById(R.id.btn_round_down);
        btn_round_down.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.Total.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Total.this.roundDown();
            }
        });
        View btn_round_up = findViewById(R.id.btn_round_up);
        btn_round_up.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.Total.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Total.this.roundUp();
            }
        });
        SeekBar seek_tip_percentage = (SeekBar) findViewById(R.id.seek_tip_percentage);
        seek_tip_percentage.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: net.mandaria.tippytipperlibrary.activities.Total.5
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (!fromUser) {
                    return;
                }
                Total.this.calculateTip(Double.valueOf(progress));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                Total.this.tipPercentageSliderOnStopTouch();
            }
        });
        this.adView = (WebView) findViewById(R.id.ad);
        this.div_ads = (LinearLayout) findViewById(R.id.div_ads);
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
        UpdateAdValues();
        refreshBillAmount();
        Button btn_TipAmount1 = (Button) findViewById(R.id.btn_TipAmount1);
        double tipPercentagePresetOne = Settings.getTipPercentagePresetOne(getBaseContext());
        btn_TipAmount1.setText(String.valueOf((int) tipPercentagePresetOne) + "%");
        btn_TipAmount1.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.Total.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                double tipPercentagePresetOne2 = Settings.getTipPercentagePresetOne(Total.this.getBaseContext());
                Total.this.calculateTip(Double.valueOf(tipPercentagePresetOne2));
                Map<String, String> params = new HashMap<>();
                params.put("Tip Percentage Preset", String.valueOf(tipPercentagePresetOne2));
                FlurryAgent.onEvent("Tip Preset One Button", params);
            }
        });
        Button btn_TipAmount2 = (Button) findViewById(R.id.btn_TipAmount2);
        double tipPercentagePresetTwo = Settings.getTipPercentagePresetTwo(getBaseContext());
        btn_TipAmount2.setText(String.valueOf((int) tipPercentagePresetTwo) + "%");
        btn_TipAmount2.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.Total.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                double tipPercentagePresetTwo2 = Settings.getTipPercentagePresetTwo(Total.this.getBaseContext());
                Total.this.calculateTip(Double.valueOf(tipPercentagePresetTwo2));
                Map<String, String> params = new HashMap<>();
                params.put("Tip Percentage Preset", String.valueOf(tipPercentagePresetTwo2));
                FlurryAgent.onEvent("Tip Preset Two Button", params);
            }
        });
        Button btn_TipAmount3 = (Button) findViewById(R.id.btn_TipAmount3);
        double tipPercentagePresetThree = Settings.getTipPercentagePresetThree(getBaseContext());
        btn_TipAmount3.setText(String.valueOf((int) tipPercentagePresetThree) + "%");
        btn_TipAmount3.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.Total.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                double tipPercentagePresetThree2 = Settings.getTipPercentagePresetThree(Total.this.getBaseContext());
                Total.this.calculateTip(Double.valueOf(tipPercentagePresetThree2));
                Map<String, String> params = new HashMap<>();
                params.put("Tip Percentage Preset", String.valueOf(tipPercentagePresetThree2));
                FlurryAgent.onEvent("Tip Preset Three Button", params);
            }
        });
    }

    @Override // com.actionbarsherlock.app.SherlockActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    @Override // com.actionbarsherlock.app.SherlockActivity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        MenuInflater inflater = getSupportMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        FlurryAgent.onEvent("Menu Button");
        return true;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        startUpdateTimer();
        displayAd();
    }

    @Override // com.actionbarsherlock.app.SherlockActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        stopUpdateTimer();
    }

    private void startUpdateTimer() {
        this.mHandler.removeCallbacks(this.mUpdateTimeTask);
        this.mHandler.postDelayed(this.mUpdateTimeTask, 0L);
    }

    private void stopUpdateTimer() {
        this.mHandler.removeCallbacks(this.mUpdateTimeTask);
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
    public void tipPercentageSliderOnStopTouch() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        Map<String, String> params = new HashMap<>();
        params.put("Bill Amount", appState.service.getBillAmount());
        params.put("Tax Amount", appState.service.getTaxAmount());
        params.put("Tip Amount", appState.service.getTipAmount());
        params.put("Tip Percentage", appState.service.getTipPercentage());
        params.put("Tax Percentage", appState.service.getTaxPercentage());
        FlurryAgent.onEvent("Tip Percentage Slider", params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void splitBillWithDefaultNumberOfPeople() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        int numberOfPeople = Settings.getDefaultNumberOfPeopleToSplitBill(getBaseContext());
        Map<String, String> params = new HashMap<>();
        params.put("Default Number Of People", String.valueOf(numberOfPeople));
        params.put("Bill Amount", appState.service.getBillAmount());
        params.put("Tax Amount", appState.service.getTaxAmount());
        params.put("Tip Amount", appState.service.getTipAmount());
        params.put("Total Amount", appState.service.getTotalAmount());
        params.put("Tip Percentage", appState.service.getTipPercentage());
        params.put("Tax Percentage", appState.service.getTaxPercentage());
        FlurryAgent.onEvent("Split Bill Button", params);
        appState.service.splitBill(numberOfPeople);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateTip(Double percent) {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        float excludeTaxRate = Settings.getExcludeTaxRate(getBaseContext());
        boolean enableExcludeTaxRate = Settings.getEnableExcludeTaxRate(getBaseContext());
        if (!enableExcludeTaxRate) {
            excludeTaxRate = 0.0f;
        }
        appState.service.calculateTip(percent.doubleValue() / 100.0d, excludeTaxRate / 100.0d);
        bindData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void roundDown() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        boolean roundTip = Settings.isSetToRoundByTip(getBaseContext());
        String preRoundTipAmount = appState.service.getTipAmount();
        String preRoundTotalAmount = appState.service.getTotalAmount();
        appState.service.roundDown(roundTip);
        Map<String, String> params = new HashMap<>();
        params.put("Round Tip", String.valueOf(roundTip));
        params.put("Pre Round Tip Amount", preRoundTipAmount);
        params.put("Pre Round Total Amount", preRoundTotalAmount);
        params.put("Bill Amount", appState.service.getBillAmount());
        params.put("Tax Amount", appState.service.getTaxAmount());
        params.put("Tip Amount", appState.service.getTipAmount());
        params.put("Total Amount", appState.service.getTotalAmount());
        FlurryAgent.onEvent("Round Down Button", params);
        bindData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void roundUp() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        boolean roundTip = Settings.isSetToRoundByTip(getBaseContext());
        String preRoundTipAmount = appState.service.getTipAmount();
        String preRoundTotalAmount = appState.service.getTotalAmount();
        appState.service.roundUp(roundTip);
        Map<String, String> params = new HashMap<>();
        params.put("Round Tip", String.valueOf(roundTip));
        params.put("Pre Round Tip Amount", preRoundTipAmount);
        params.put("Pre Round Total Amount", preRoundTotalAmount);
        params.put("Bill Amount", appState.service.getBillAmount());
        params.put("Tax Amount", appState.service.getTaxAmount());
        params.put("Tip Amount", appState.service.getTipAmount());
        params.put("Total Amount", appState.service.getTotalAmount());
        FlurryAgent.onEvent("Round Up Button", params);
        bindData();
    }

    public void refreshBillAmount() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        double tipPercent = appState.service.getTipPercentageAsDouble();
        float excludeTaxRate = Settings.getExcludeTaxRate(getBaseContext());
        boolean enableExcludeTaxRate = Settings.getEnableExcludeTaxRate(getBaseContext());
        if (!enableExcludeTaxRate) {
            excludeTaxRate = 0.0f;
        }
        if (excludeTaxRate == 0.0f) {
            appState.service.refreshBillAmount();
            appState.service.calculateTip(appState.service.getTipPercentageAsDouble() / 100.0d, excludeTaxRate);
            bindData();
            return;
        }
        calculateTip(Double.valueOf(tipPercent));
    }

    private void bindData() {
        TippyTipperApplication appState = (TippyTipperApplication) getApplication();
        TextView lbl_bill_amount = (TextView) findViewById(R.id.lbl_bill_amount);
        TextView lbl_tip_amount = (TextView) findViewById(R.id.lbl_tip_amount);
        TextView lbl_total_amount = (TextView) findViewById(R.id.lbl_total_amount);
        SeekBar seek_tip_percentage = (SeekBar) findViewById(R.id.seek_tip_percentage);
        View inflated_excludetax = findViewById(R.id.inflated_excludeTax);
        TextView lbl_tip_text = (TextView) findViewById(R.id.lbl_tip_text);
        float excludeTaxRate = Settings.getExcludeTaxRate(getBaseContext());
        boolean enableExcludeTaxRate = Settings.getEnableExcludeTaxRate(getBaseContext());
        if (!enableExcludeTaxRate) {
            excludeTaxRate = 0.0f;
        }
        if (excludeTaxRate != 0.0f) {
            ViewStub stub_excludeTax = (ViewStub) findViewById(R.id.stub_excludeTax);
            if (stub_excludeTax != null) {
                stub_excludeTax.setVisibility(0);
            } else if (inflated_excludetax != null) {
                inflated_excludetax.setVisibility(0);
            }
            TextView lbl_tax_amount = (TextView) findViewById(R.id.lbl_tax_amount);
            lbl_tax_amount.setText(appState.service.getTaxAmount());
            TextView lbl_tax_text = (TextView) findViewById(R.id.lbl_tax_text);
            String tax_text = lbl_tax_text.getText().toString();
            if (!tax_text.contains(appState.service.getTaxPercentage())) {
                lbl_tax_text.setText(getString(R.string.tax).replace(":", " (" + appState.service.getTaxPercentage() + "):"));
            }
        } else if (inflated_excludetax != null) {
            inflated_excludetax.setVisibility(8);
        }
        String tip_text = lbl_tip_text.getText().toString();
        if (!tip_text.contains(appState.service.getTipPercentage())) {
            lbl_tip_text.setText(getString(R.string.tip).replace(":", " (" + appState.service.getTipPercentage() + "):"));
        }
        lbl_bill_amount.setText(appState.service.getBillAmount());
        lbl_tip_amount.setText(appState.service.getTipAmount());
        lbl_total_amount.setText(appState.service.getTotalAmount());
        seek_tip_percentage.setProgress(appState.service.getTipPercentageRounded());
    }

    private void UpdateAdValues() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displayAd() {
        Random r = new Random();
        int randomInt = r.nextInt(100);
        if (randomInt < Settings.getInHouseAdsPercentage(this) && Settings.getEnableAds(this)) {
            this.div_ads.setVisibility(0);
            this.adView.setWebViewClient(new WebViewClient() { // from class: net.mandaria.tippytipperlibrary.activities.Total.9
                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                    Total.this.div_ads.setVisibility(8);
                    super.onReceivedError(view, errorCode, description, failingUrl);
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                    try {
                        Intent i = new Intent("android.intent.action.VIEW");
                        i.setData(Uri.parse(url));
                        Total.this.startActivity(i);
                    } catch (Exception e) {
                        Toast.makeText(Total.this, "Web Browser Error: Application is not installed on your phone", 1).show();
                    }
                    return true;
                }
            });
            int applicationID = TippyTipperApplication.getApplicationID(this);
            this.adView.loadUrl("http://www.bryandenny.com/software/android/default.aspx?id=" + applicationID);
            return;
        }
        this.div_ads.setVisibility(8);
    }
}
