package net.mandaria.tippytipperlibrary.activities;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.actionbarsherlock.app.SherlockActivity;
import com.flurry.android.FlurryAgent;
import net.mandaria.tippytipperlibrary.R;
import net.mandaria.tippytipperlibrary.TippyTipperApplication;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class About extends SherlockActivity {
    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        getSupportActionBar().setTitle(getString(R.string.about));
        TextView lbl_AboutDetails = (TextView) findViewById(R.id.lbl_AboutDetails);
        lbl_AboutDetails.setMovementMethod(LinkMovementMethod.getInstance());
        lbl_AboutDetails.setText(Html.fromHtml(getString(R.string.aboutdetails)));
        String version = "1.0";
        try {
            version = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
        }
        TextView lbl_VersionNumber = (TextView) findViewById(R.id.lbl_VersionNumber);
        lbl_VersionNumber.setText(" v." + version);
        Button btn_BuyDonateVersion = (Button) findViewById(R.id.btn_BuyDonateVersion);
        btn_BuyDonateVersion.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.About.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FlurryAgent.onEvent("radio reddit - About - Go Pro");
                String url = TippyTipperApplication.getPaidVersionLink();
                About.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            }
        });
        if (TippyTipperApplication.isProVersion(this)) {
            btn_BuyDonateVersion.setEnabled(false);
            btn_BuyDonateVersion.setText(getString(R.string.thanks_for_purchasing));
        }
        Button btn_VisitBryanDennyCom = (Button) findViewById(R.id.btn_VisitBryanDennyCom);
        btn_VisitBryanDennyCom.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.About.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FlurryAgent.onEvent("radio reddit - About - radioreddit.com");
                About.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.bryandenny.com")));
            }
        });
        Button btn_MoreAppsByDev = (Button) findViewById(R.id.btn_MoreAppsByDev);
        btn_MoreAppsByDev.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.About.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FlurryAgent.onEvent("radio reddit - About - Help translate");
                About.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.bryandenny.com/software/")));
            }
        });
        Button btn_SourceCodeProject = (Button) findViewById(R.id.btn_SourceCodeProject);
        btn_SourceCodeProject.setOnClickListener(new View.OnClickListener() { // from class: net.mandaria.tippytipperlibrary.activities.About.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FlurryAgent.onEvent("radio reddit - About - Source code project");
                About.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://code.google.com/p/tippytipper/")));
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
}
