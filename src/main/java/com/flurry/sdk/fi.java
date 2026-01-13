package com.flurry.sdk;

import java.io.PrintStream;
import java.io.PrintWriter;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public abstract class fi implements Runnable {
    private static final String a = fi.class.getSimpleName();
    PrintStream i;
    PrintWriter j;

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            if (this.i != null) {
                th.printStackTrace(this.i);
            } else if (this.j != null) {
                th.printStackTrace(this.j);
            } else {
                th.printStackTrace();
            }
            ex.a(6, a, XmlPullParser.NO_NAMESPACE, th);
        }
    }
}
