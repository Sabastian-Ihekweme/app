package net.mandaria.tippytipperlibrary;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import net.mandaria.tippytipperlibrary.errors.CustomExceptionHandler;
import net.mandaria.tippytipperlibrary.services.TipCalculatorService;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class TippyTipperApplication extends Application {
    public static final boolean usePlayStoreLink = true;
    public TipCalculatorService service = new TipCalculatorService();

    @Override // android.app.Application
    public void onCreate() {
        Thread.setDefaultUncaughtExceptionHandler(new CustomExceptionHandler(getApplicationContext()));
        super.onCreate();
    }

    public static boolean isProVersion(Context context) {
        return context.getString(R.string.app_name).toLowerCase().contains("donate");
    }

    public static String getPaidVersionLink() {
        return "https://play.google.com/store/apps/details?id=net.mandaria.tippytipperdonate";
    }

    public static int getApplicationID(Context context) {
        if (!getPaidVersionLink().contains("amazon")) {
            return 5;
        }
        return 6;
    }

    public static void SendEmail(Context context) {
        Intent sendIntent = new Intent("android.intent.action.SEND");
        sendIntent.setType("application/octet-stream");
        sendIntent.putExtra("android.intent.extra.EMAIL", new String[]{context.getString(R.string.email_address)});
        String appName = context.getString(R.string.app_name);
        String version = XmlPullParser.NO_NAMESPACE;
        try {
            version = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
        }
        sendIntent.putExtra("android.intent.extra.SUBJECT", String.valueOf(appName) + " " + version);
        String body = String.valueOf("\n\n\n\n\n") + context.getString(R.string.email_using_custom_rom) + "\n";
        sendIntent.putExtra("android.intent.extra.TEXT", String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(body) + "--------------------\n") + context.getString(R.string.email_do_not_edit_message) + "\n\n") + "BOARD: " + Build.BOARD + "\n") + "BRAND: " + Build.BRAND + "\n") + "CPU_ABI: " + Build.CPU_ABI + "\n") + "DEVICE: " + Build.DEVICE + "\n") + "DISPLAY: " + Build.DISPLAY + "\n") + "FINGERPRINT: " + Build.FINGERPRINT + "\n") + "HOST: " + Build.HOST + "\n") + "ID: " + Build.ID + "\n") + "MANUFACTURER: " + Build.MANUFACTURER + "\n") + "MODEL: " + Build.MODEL + "\n") + "PRODUCT: " + Build.PRODUCT + "\n") + "TAGS: " + Build.TAGS + "\n") + "TIME: " + Build.TIME + "\n") + "TYPE: " + Build.TYPE + "\n") + "USER: " + Build.USER + "\n") + "VERSION.CODENAME: " + Build.VERSION.CODENAME + "\n") + "VERSION.INCREMENTAL: " + Build.VERSION.INCREMENTAL + "\n") + "VERSION.RELEASE: " + Build.VERSION.RELEASE + "\n") + "VERSION.SDK: " + Build.VERSION.SDK + "\n") + "VERSION.SDK_INT: " + Build.VERSION.SDK_INT + "\n");
        context.startActivity(Intent.createChooser(sendIntent, "Send Mail"));
    }
}
