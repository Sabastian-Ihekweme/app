package com.flurry.sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public final class el {
    private static final String a = el.class.getSimpleName();

    public static PackageInfo a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 20815);
        } catch (PackageManager.NameNotFoundException e) {
            ex.a(a, "Cannot find package info for package: " + context.getPackageName());
            return null;
        }
    }

    public static ApplicationInfo b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e) {
            ex.a(a, "Cannot find application info for package: " + context.getPackageName());
            return null;
        }
    }

    public static String c(Context context) {
        PackageInfo packageInfoA = a(context);
        return (packageInfoA == null || packageInfoA.packageName == null) ? XmlPullParser.NO_NAMESPACE : packageInfoA.packageName;
    }

    public static String d(Context context) {
        PackageInfo packageInfoA = a(context);
        return (packageInfoA == null || packageInfoA.versionName == null) ? XmlPullParser.NO_NAMESPACE : packageInfoA.versionName;
    }

    public static Bundle e(Context context) {
        ApplicationInfo applicationInfoB = b(context);
        return (applicationInfoB == null || applicationInfoB.metaData == null) ? Bundle.EMPTY : applicationInfoB.metaData;
    }
}
