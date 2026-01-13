package org.kxml2.kdom;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class Document extends Node {
    String encoding;
    protected int rootIndex = -1;
    Boolean standalone;

    public String getEncoding() {
        return this.encoding;
    }

    public void setEncoding(String enc) {
        this.encoding = enc;
    }

    public void setStandalone(Boolean standalone) {
        this.standalone = standalone;
    }

    public Boolean getStandalone() {
        return this.standalone;
    }

    public String getName() {
        return "#document";
    }

    @Override // org.kxml2.kdom.Node
    public void addChild(int index, int type, Object child) {
        if (type == 2) {
            this.rootIndex = index;
        } else if (this.rootIndex >= index) {
            this.rootIndex++;
        }
        super.addChild(index, type, child);
    }

    @Override // org.kxml2.kdom.Node
    public void parse(XmlPullParser parser) throws XmlPullParserException, IOException {
        parser.require(0, null, null);
        parser.nextToken();
        this.encoding = parser.getInputEncoding();
        this.standalone = (Boolean) parser.getProperty("http://xmlpull.org/v1/doc/properties.html#xmldecl-standalone");
        super.parse(parser);
        if (parser.getEventType() != 1) {
            throw new RuntimeException("Document end expected!");
        }
    }

    @Override // org.kxml2.kdom.Node
    public void removeChild(int index) {
        if (index == this.rootIndex) {
            this.rootIndex = -1;
        } else if (index < this.rootIndex) {
            this.rootIndex--;
        }
        super.removeChild(index);
    }

    public Element getRootElement() {
        if (this.rootIndex == -1) {
            throw new RuntimeException("Document has no root element!");
        }
        return (Element) getChild(this.rootIndex);
    }

    @Override // org.kxml2.kdom.Node
    public void write(XmlSerializer writer) throws IllegalStateException, IOException, IllegalArgumentException {
        writer.startDocument(this.encoding, this.standalone);
        writeChildren(writer);
        writer.endDocument();
    }
}
