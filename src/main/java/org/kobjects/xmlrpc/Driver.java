package org.kobjects.xmlrpc;

import java.io.FileReader;
import org.kobjects.xml.XmlReader;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class Driver {
    public static void main(String[] args) throws Exception {
        XmlReader parser = new XmlReader(new FileReader(args[0]));
        XmlRpcParser rpcParser = new XmlRpcParser(parser);
        rpcParser.parseResponse();
    }
}
