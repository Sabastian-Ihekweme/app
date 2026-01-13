package org.ksoap2.transport;

import android.support.v4.view.accessibility.AccessibilityEventCompat;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.util.List;
import org.ksoap2.HeaderProperty;
import org.ksoap2.SoapEnvelope;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class HttpTransportSE extends Transport {
    private ServiceConnection connection;

    public HttpTransportSE(String url) {
        super((Proxy) null, url);
    }

    public HttpTransportSE(Proxy proxy, String url) {
        super(proxy, url);
    }

    public HttpTransportSE(String url, int timeout) {
        super(url, timeout);
    }

    @Override // org.ksoap2.transport.Transport
    public void call(String soapAction, SoapEnvelope envelope) throws XmlPullParserException, IOException {
        call(soapAction, envelope, null);
    }

    @Override // org.ksoap2.transport.Transport
    public List call(String soapAction, SoapEnvelope envelope, List headers) throws XmlPullParserException, IOException {
        InputStream is;
        if (soapAction == null) {
            soapAction = "\"\"";
        }
        byte[] requestData = createRequestData(envelope);
        this.requestDump = this.debug ? new String(requestData) : null;
        this.responseDump = null;
        this.connection = getServiceConnection();
        this.connection.setRequestProperty("User-Agent", "kSOAP/2.0");
        this.connection.setRequestProperty("SOAPAction", soapAction);
        this.connection.setRequestProperty("Content-Type", "text/xml");
        this.connection.setRequestProperty("Connection", "close");
        this.connection.setRequestProperty("Content-Length", new StringBuffer().append(XmlPullParser.NO_NAMESPACE).append(requestData.length).toString());
        if (headers != null) {
            for (int i = 0; i < headers.size(); i++) {
                HeaderProperty hp = (HeaderProperty) headers.get(i);
                this.connection.setRequestProperty(hp.getKey(), hp.getValue());
            }
        }
        this.connection.setRequestMethod("POST");
        this.connection.connect();
        OutputStream os = this.connection.openOutputStream();
        os.write(requestData, 0, requestData.length);
        os.flush();
        os.close();
        List retHeaders = null;
        try {
            this.connection.connect();
            is = this.connection.openInputStream();
            retHeaders = this.connection.getResponseProperties();
        } catch (IOException e) {
            is = this.connection.getErrorStream();
            if (is == null) {
                this.connection.disconnect();
                throw e;
            }
        }
        if (this.debug) {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT];
            while (true) {
                int rd = is.read(buf, 0, AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT);
                if (rd == -1) {
                    break;
                }
                bos.write(buf, 0, rd);
            }
            bos.flush();
            byte[] buf2 = bos.toByteArray();
            this.responseDump = new String(buf2);
            is.close();
            is = new ByteArrayInputStream(buf2);
        }
        parseResponse(envelope, is);
        return retHeaders;
    }

    public ServiceConnection getConnection() {
        return (ServiceConnectionSE) this.connection;
    }

    protected ServiceConnection getServiceConnection() throws IOException {
        return new ServiceConnectionSE(this.proxy, this.url);
    }

    @Override // org.ksoap2.transport.Transport
    public String getHost() {
        try {
            String retVal = new URL(this.url).getHost();
            return retVal;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // org.ksoap2.transport.Transport
    public int getPort() {
        try {
            int retVal = new URL(this.url).getPort();
            return retVal;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // org.ksoap2.transport.Transport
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
