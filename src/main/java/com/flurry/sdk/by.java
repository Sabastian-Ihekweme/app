package com.flurry.sdk;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class by {
    private static final String b = by.class.getSimpleName();
    boolean a;
    private final bz c;
    private final File d;
    private String e;

    public by() {
        this(eg.a().b());
    }

    public by(Context context) {
        this.c = new bz();
        this.d = context.getFileStreamPath(".flurryinstallreceiver.");
        ex.a(3, b, "Referrer file name if it exists:  " + this.d);
    }

    public synchronized void a() {
        this.d.delete();
        this.e = null;
        this.a = true;
    }

    public synchronized Map<String, List<String>> a(boolean z) {
        Map<String, List<String>> mapA;
        b();
        mapA = this.c.a(this.e);
        if (z) {
            a();
        }
        return mapA;
    }

    public synchronized void a(String str) {
        this.a = true;
        b(str);
        c();
    }

    private void b(String str) {
        if (str != null) {
            this.e = str;
        }
    }

    private void b() throws Throwable {
        if (!this.a) {
            this.a = true;
            ex.a(4, b, "Loading referrer info from file: " + this.d.getAbsolutePath());
            String strB = et.b(this.d);
            ex.a(b, "Referrer file contents: " + strB);
            b(strB);
        }
    }

    private void c() throws Throwable {
        et.a(this.d, this.e);
    }
}
