package org.ksoap2.transport;

import java.io.IOException;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class AndroidHttpTransport extends HttpTransportSE {
    public AndroidHttpTransport(String url) {
        super(url);
    }

    public AndroidHttpTransport(String url, int timeout) {
        super(url, timeout);
    }

    @Override // org.ksoap2.transport.HttpTransportSE
    protected ServiceConnection getServiceConnection() throws IOException {
        return new AndroidServiceConnection(this.url, this.timeout);
    }
}
