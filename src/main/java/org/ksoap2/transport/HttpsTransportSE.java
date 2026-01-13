package org.ksoap2.transport;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class HttpsTransportSE extends HttpTransportSE {
    static final String PROTOCOL = "https";
    private HttpsServiceConnectionSE conn;
    private final String file;
    private final String host;
    private final int port;
    private final int timeout;

    public HttpsTransportSE(String host, int port, String file, int timeout) {
        super(new StringBuffer().append("https://").append(host).append(":").append(port).append(file).toString());
        this.conn = null;
        this.host = host;
        this.port = port;
        this.file = file;
        this.timeout = timeout;
    }

    @Override // org.ksoap2.transport.HttpTransportSE
    public ServiceConnection getConnection() {
        return this.conn;
    }

    @Override // org.ksoap2.transport.HttpTransportSE
    protected ServiceConnection getServiceConnection() throws IOException {
        this.conn = new HttpsServiceConnectionSE(this.host, this.port, this.file, this.timeout);
        return this.conn;
    }

    @Override // org.ksoap2.transport.HttpTransportSE, org.ksoap2.transport.Transport
    public String getHost() {
        try {
            String retVal = new URL(this.url).getHost();
            return retVal;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // org.ksoap2.transport.HttpTransportSE, org.ksoap2.transport.Transport
    public int getPort() {
        try {
            int retVal = new URL(this.url).getPort();
            return retVal;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // org.ksoap2.transport.HttpTransportSE, org.ksoap2.transport.Transport
    public String getPath() {
        try {
            String retVal = new URL(this.url).getPath();
            return retVal;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
