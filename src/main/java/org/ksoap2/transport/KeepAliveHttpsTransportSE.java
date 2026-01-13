package org.ksoap2.transport;

import java.io.IOException;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class KeepAliveHttpsTransportSE extends HttpsTransportSE {
    private HttpsServiceConnectionSE conn;
    private final String file;
    private final String host;
    private final int port;
    private final int timeout;

    public KeepAliveHttpsTransportSE(String host, int port, String file, int timeout) {
        super(host, port, file, timeout);
        this.conn = null;
        this.host = host;
        this.port = port;
        this.file = file;
        this.timeout = timeout;
    }

    @Override // org.ksoap2.transport.HttpsTransportSE, org.ksoap2.transport.HttpTransportSE
    protected ServiceConnection getServiceConnection() throws IOException {
        this.conn = new HttpsServiceConnectionSE(this, this.host, this.port, this.file, this.timeout) { // from class: org.ksoap2.transport.KeepAliveHttpsTransportSE.1
            private final KeepAliveHttpsTransportSE this$0;

            {
                this.this$0 = this;
            }

            @Override // org.ksoap2.transport.HttpsServiceConnectionSE, org.ksoap2.transport.ServiceConnection
            public void setRequestProperty(String key, String value) {
                if (!"Connection".equalsIgnoreCase(key) || !"close".equalsIgnoreCase(value)) {
                    super.setRequestProperty(key, value);
                }
            }
        };
        this.conn.setRequestProperty("Connection", "keep-alive");
        return this.conn;
    }
}
