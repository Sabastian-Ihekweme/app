package net.mandaria.tippytipperlibrary.errors;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.Thread;
import net.mandaria.tippytipperlibrary.R;
import net.mandaria.tippytipperlibrary.activities.Settings;
import net.mandaria.tippytipperlibrary.tasks.SendExceptionEmailTask;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class CustomExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static String TAG = "RadioReddit";
    private Context context;
    private String url = "http://www.bryandenny.com/software/BugReport.aspx";
    private Thread.UncaughtExceptionHandler defaultUEH = Thread.getDefaultUncaughtExceptionHandler();

    public CustomExceptionHandler(Context context) {
        this.context = context;
    }

    public void sendEmail(Throwable e) {
        Log.i(TAG, "Exception caught, preparing email");
        Writer result = new StringWriter();
        PrintWriter printWriter = new PrintWriter(result);
        e.printStackTrace(printWriter);
        String stacktrace = result.toString();
        printWriter.close();
        String appName = this.context.getString(R.string.app_name);
        String version = XmlPullParser.NO_NAMESPACE;
        try {
            version = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
        }
        String application = String.valueOf(appName) + " " + version;
        String debug = String.valueOf("\n\n\n\n\n") + this.context.getString(R.string.email_using_custom_rom) + "\n";
        String debug2 = String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(String.valueOf(debug) + "--------------------\n") + this.context.getString(R.string.email_do_not_edit_message) + "\n\n") + "BRAND: " + Build.BRAND + "\n") + "CPU_ABI: " + Build.CPU_ABI + "\n") + "DEVICE: " + Build.DEVICE + "\n") + "DISPLAY: " + Build.DISPLAY + "\n") + "FINGERPRINT: " + Build.FINGERPRINT + "\n") + "HOST: " + Build.HOST + "\n") + "ID: " + Build.ID + "\n") + "MANUFACTURER: " + Build.MANUFACTURER + "\n") + "MODEL: " + Build.MODEL + "\n") + "PRODUCT: " + Build.PRODUCT + "\n") + "TAGS: " + Build.TAGS + "\n") + "TIME: " + Build.TIME + "\n") + "TYPE: " + Build.TYPE + "\n") + "USER: " + Build.USER + "\n") + "VERSION.CODENAME: " + Build.VERSION.CODENAME + "\n") + "VERSION.INCREMENTAL: " + Build.VERSION.INCREMENTAL + "\n") + "VERSION.RELEASE: " + Build.VERSION.RELEASE + "\n") + "VERSION.SDK: " + Build.VERSION.SDK + "\n") + "VERSION.SDK_INT: " + Build.VERSION.SDK_INT + "\n") + "Total Internal Memory: " + getTotalInternalMemorySize() + "\n") + "Available Internal Memory: " + getAvailableInternalMemorySize() + "\n";
        if (this.url != null) {
            new SendExceptionEmailTask(this.context, stacktrace, debug2, application).execute(new Void[0]);
            Log.i(TAG, "Debug email sent to developer");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t, Throwable e) {
        try {
            boolean enableErrorLogging = Settings.getEnableErrorLogging(this.context);
            if (enableErrorLogging) {
                sendEmail(e);
            }
        } catch (Exception ex) {
            this.defaultUEH.uncaughtException(t, ex);
        }
        this.defaultUEH.uncaughtException(t, e);
    }

    public long getAvailableInternalMemorySize() {
        File path = Environment.getDataDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSize();
        long availableBlocks = stat.getAvailableBlocks();
        return availableBlocks * blockSize;
    }

    public long getTotalInternalMemorySize() {
        File path = Environment.getDataDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSize();
        long totalBlocks = stat.getBlockCount();
        return totalBlocks * blockSize;
    }
}
