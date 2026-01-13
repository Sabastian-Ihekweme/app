package org.ksoap2.serialization;

import java.io.IOException;
import java.math.BigDecimal;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class MarshalFloat implements Marshal {
    static Class class$java$lang$Double;
    static Class class$java$lang$Float;
    static Class class$java$math$BigDecimal;

    @Override // org.ksoap2.serialization.Marshal
    public Object readInstance(XmlPullParser parser, String namespace, String name, PropertyInfo propertyInfo) throws XmlPullParserException, IOException {
        String stringValue = parser.nextText();
        if (name.equals("float")) {
            return new Float(stringValue);
        }
        if (name.equals("double")) {
            return new Double(stringValue);
        }
        if (name.equals("decimal")) {
            return new BigDecimal(stringValue);
        }
        throw new RuntimeException("float, double, or decimal expected");
    }

    @Override // org.ksoap2.serialization.Marshal
    public void writeInstance(XmlSerializer writer, Object instance) throws IllegalStateException, IOException, IllegalArgumentException {
        writer.text(instance.toString());
    }

    static Class class$(String x0) {
        try {
            return Class.forName(x0);
        } catch (ClassNotFoundException x1) {
            throw new NoClassDefFoundError(x1.getMessage());
        }
    }

    @Override // org.ksoap2.serialization.Marshal
    public void register(SoapSerializationEnvelope cm) {
        Class clsClass$;
        Class clsClass$2;
        Class clsClass$3;
        String str = cm.xsd;
        if (class$java$lang$Float == null) {
            clsClass$ = class$("java.lang.Float");
            class$java$lang$Float = clsClass$;
        } else {
            clsClass$ = class$java$lang$Float;
        }
        cm.addMapping(str, "float", clsClass$, this);
        String str2 = cm.xsd;
        if (class$java$lang$Double == null) {
            clsClass$2 = class$("java.lang.Double");
            class$java$lang$Double = clsClass$2;
        } else {
            clsClass$2 = class$java$lang$Double;
        }
        cm.addMapping(str2, "double", clsClass$2, this);
        String str3 = cm.xsd;
        if (class$java$math$BigDecimal == null) {
            clsClass$3 = class$("java.math.BigDecimal");
            class$java$math$BigDecimal = clsClass$3;
        } else {
            clsClass$3 = class$java$math$BigDecimal;
        }
        cm.addMapping(str3, "decimal", clsClass$3, this);
    }
}
