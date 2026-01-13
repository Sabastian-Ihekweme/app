package com.flurry.sdk;

import android.telephony.TelephonyManager;
import java.util.Arrays;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class em {
    private static final String a = em.class.getSimpleName();
    private static byte[] b;

    public static byte[] a() {
        if (b != null) {
            return b;
        }
        if (eg.a().b().checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
            return null;
        }
        b();
        return b;
    }

    private static void b() {
        String deviceId;
        TelephonyManager telephonyManager = (TelephonyManager) eg.a().b().getSystemService("phone");
        if (telephonyManager != null && (deviceId = telephonyManager.getDeviceId()) != null && deviceId.trim().length() > 0) {
            try {
                byte[] bArrD = fh.d(deviceId);
                if (bArrD != null && bArrD.length == 20) {
                    b = bArrD;
                } else {
                    ex.a(6, a, "sha1 is not 20 bytes long: " + Arrays.toString(bArrD));
                }
            } catch (Exception e) {
                ex.a(6, a, "Exception in generateHashedImei()");
            }
        }
    }
}
