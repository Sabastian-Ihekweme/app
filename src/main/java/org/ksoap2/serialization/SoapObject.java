package org.ksoap2.serialization;

import java.util.Hashtable;
import java.util.Vector;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class SoapObject extends AttributeContainer implements KvmSerializable {
    protected String name;
    protected String namespace;
    protected Vector properties = new Vector();

    public SoapObject(String namespace, String name) {
        this.namespace = namespace;
        this.name = name;
    }

    public boolean equals(Object obj) {
        int numProperties;
        if (!(obj instanceof SoapObject)) {
            return false;
        }
        SoapObject otherSoapObject = (SoapObject) obj;
        if (!this.name.equals(otherSoapObject.name) || !this.namespace.equals(otherSoapObject.namespace) || (numProperties = this.properties.size()) != otherSoapObject.properties.size()) {
            return false;
        }
        for (int propIndex = 0; propIndex < numProperties; propIndex++) {
            PropertyInfo thisProp = (PropertyInfo) this.properties.elementAt(propIndex);
            Object thisPropValue = thisProp.getValue();
            if (!otherSoapObject.hasProperty(thisProp.getName())) {
                return false;
            }
            Object otherPropValue = otherSoapObject.getProperty(thisProp.getName());
            if (!thisPropValue.equals(otherPropValue)) {
                return false;
            }
        }
        return attributesAreEqual(otherSoapObject);
    }

    public String getName() {
        return this.name;
    }

    public String getNamespace() {
        return this.namespace;
    }

    @Override // org.ksoap2.serialization.KvmSerializable
    public Object getProperty(int index) {
        return ((PropertyInfo) this.properties.elementAt(index)).getValue();
    }

    public Object getProperty(String name) {
        Integer index = propertyIndex(name);
        if (index != null) {
            return getProperty(index.intValue());
        }
        throw new RuntimeException(new StringBuffer().append("illegal property: ").append(name).toString());
    }

    public boolean hasProperty(String name) {
        return propertyIndex(name) != null;
    }

    public Object safeGetProperty(String name) {
        Integer i = propertyIndex(name);
        return i != null ? getProperty(i.intValue()) : new NullSoapObject();
    }

    public Object safeGetProperty(String name, Object defaultThing) {
        Integer i = propertyIndex(name);
        if (i != null) {
            Object defaultThing2 = getProperty(i.intValue());
            return defaultThing2;
        }
        return defaultThing;
    }

    private Integer propertyIndex(String name) {
        for (int i = 0; i < this.properties.size(); i++) {
            if (name.equals(((PropertyInfo) this.properties.elementAt(i)).getName())) {
                return new Integer(i);
            }
        }
        return null;
    }

    @Override // org.ksoap2.serialization.KvmSerializable
    public int getPropertyCount() {
        return this.properties.size();
    }

    @Override // org.ksoap2.serialization.KvmSerializable
    public void getPropertyInfo(int index, Hashtable properties, PropertyInfo propertyInfo) {
        getPropertyInfo(index, propertyInfo);
    }

    public void getPropertyInfo(int index, PropertyInfo propertyInfo) {
        PropertyInfo p = (PropertyInfo) this.properties.elementAt(index);
        propertyInfo.name = p.name;
        propertyInfo.namespace = p.namespace;
        propertyInfo.flags = p.flags;
        propertyInfo.type = p.type;
        propertyInfo.elementType = p.elementType;
    }

    public SoapObject newInstance() {
        SoapObject o = new SoapObject(this.namespace, this.name);
        for (int propIndex = 0; propIndex < this.properties.size(); propIndex++) {
            PropertyInfo propertyInfo = (PropertyInfo) this.properties.elementAt(propIndex);
            o.addProperty(propertyInfo);
        }
        for (int attribIndex = 0; attribIndex < getAttributeCount(); attribIndex++) {
            AttributeInfo newAI = new AttributeInfo();
            getAttributeInfo(attribIndex, newAI);
            o.addAttribute(newAI);
        }
        return o;
    }

    public void setProperty(int index, Object value) {
        ((PropertyInfo) this.properties.elementAt(index)).setValue(value);
    }

    public SoapObject addProperty(String name, Object value) {
        PropertyInfo propertyInfo = new PropertyInfo();
        propertyInfo.name = name;
        propertyInfo.type = value == null ? PropertyInfo.OBJECT_CLASS : value.getClass();
        propertyInfo.value = value;
        return addProperty(propertyInfo);
    }

    public SoapObject addProperty(PropertyInfo propertyInfo, Object value) {
        propertyInfo.setValue(value);
        addProperty(propertyInfo);
        return this;
    }

    public SoapObject addProperty(PropertyInfo propertyInfo) {
        this.properties.addElement(propertyInfo);
        return this;
    }

    public String toString() {
        StringBuffer buf = new StringBuffer(new StringBuffer().append(XmlPullParser.NO_NAMESPACE).append(this.name).append("{").toString());
        for (int i = 0; i < getPropertyCount(); i++) {
            buf.append(new StringBuffer().append(XmlPullParser.NO_NAMESPACE).append(((PropertyInfo) this.properties.elementAt(i)).getName()).append("=").append(getProperty(i)).append("; ").toString());
        }
        buf.append("}");
        return buf.toString();
    }
}
