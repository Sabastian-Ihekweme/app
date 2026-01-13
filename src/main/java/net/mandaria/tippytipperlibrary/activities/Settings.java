package net.mandaria.tippytipperlibrary.activities;

import android.content.Context;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.actionbarsherlock.app.SherlockPreferenceActivity;
import com.flurry.android.FlurryAgent;
import net.mandaria.tippytipperlibrary.R;
import net.mandaria.tippytipperlibrary.TippyTipperApplication;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class Settings extends SherlockPreferenceActivity {
    @Override // android.preference.PreferenceActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addPreferencesFromResource(R.xml.settings);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        boolean enableErrorLogging = getEnableErrorLogging(getBaseContext());
        String API = getString(R.string.flurrykey);
        if (!API.equals(XmlPullParser.NO_NAMESPACE) && enableErrorLogging) {
            FlurryAgent.setContinueSessionMillis(30000L);
            FlurryAgent.onStartSession(this, API);
        }
    }

    @Override // com.actionbarsherlock.app.SherlockPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    public static int getDefaultTipPercentage(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt("default_tip_percentage", 15);
    }

    public static int getTipPercentagePresetOne(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt("tip_percentage_one", 10);
    }

    public static int getTipPercentagePresetTwo(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt("tip_percentage_two", 15);
    }

    public static int getTipPercentagePresetThree(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt("tip_percentage_three", 20);
    }

    public static int getDefaultNumberOfPeopleToSplitBill(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt("default_number_of_people", 2);
    }

    public static boolean getEnableErrorLogging(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean("enable_error_logging", true);
    }

    public static boolean getEnableAds(Context context) {
        boolean adsEnabledByDefault = true;
        if (TippyTipperApplication.isProVersion(context)) {
            adsEnabledByDefault = false;
        }
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean("enable_ads", adsEnabledByDefault);
    }

    public static boolean getEnableExcludeTaxRate(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean("enable_exclude_tax_rate", false);
    }

    public static boolean isSetToRoundByTip(Context context) {
        String RoundType = PreferenceManager.getDefaultSharedPreferences(context).getString("round_type", "round_total");
        return RoundType.equals("round_tip");
    }

    public static float getExcludeTaxRate(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getFloat("exclude_tax", 0.0f);
    }

    public static int getAdRefreshRate(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt("ad_refresh_rate", 60000);
    }

    public static void setAdRefreshRate(Context context, int adRefreshRate) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putInt("ad_refresh_rate", adRefreshRate).commit();
    }

    public static int getInHouseAdsPercentage(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt("in_house_ads_percentage", 0);
    }

    public static void setInHouseAdsPercentage(Context context, int inHouseAdsPercentage) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putInt("in_house_ads_percentage", inHouseAdsPercentage).commit();
    }
}
