package org.ksoap2.transport;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.util.List;
import org.ksoap2.SoapEnvelope;
import org.kxml2.io.KXmlParser;
import org.kxml2.io.KXmlSerializer;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public abstract class Transport {
    public boolean debug;
    protected Proxy proxy;
    public String requestDump;
    public String responseDump;
    protected int timeout;
    protected String url;
    private String xmlVersionTag;

    public abstract List call(String str, SoapEnvelope soapEnvelope, List list) throws XmlPullParserException, IOException;

    public abstract String getHost();

    public abstract String getPath();

    public abstract int getPort();

    public Transport() {
        this.timeout = 20000;
        this.xmlVersionTag = XmlPullParser.NO_NAMESPACE;
    }

    public Transport(String url) {
        this((Proxy) null, url);
    }

    public Transport(String url, int timeout) {
        this.timeout = 20000;
        this.xmlVersionTag = XmlPullParser.NO_NAMESPACE;
        this.url = url;
        this.timeout = timeout;
    }

    public Transport(Proxy proxy, String url) {
        this.timeout = 20000;
        this.xmlVersionTag = XmlPullParser.NO_NAMESPACE;
        this.proxy = proxy;
        this.url = url;
    }

    protected void parseResponse(SoapEnvelope envelope, InputStream is) throws XmlPullParserException, IOException {
        XmlPullParser xp = new KXmlParser();
        xp.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, true);
        xp.setInput(is, null);
        envelope.parse(xp);
    }

    protected byte[] createRequestData(SoapEnvelope envelope) throws IllegalStateException, IOException, IllegalArgumentException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        bos.write(this.xmlVersionTag.getBytes());
        XmlSerializer xw = new KXmlSerializer();
        xw.setOutput(bos, null);
        envelope.write(xw);
        xw.flush();
        bos.write(13);
        bos.write(10);
        bos.flush();
        return bos.toByteArray();
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setXmlVersionTag(String tag) {
        this.xmlVersionTag = tag;
    }

    public void reset() {
    }

    public void call(String targetNamespace, SoapEnvelope envelope) throws XmlPullParserException, IOException {
        call(targetNamespace, envelope, null);
    }
}
