package org.kobjects.pim;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class VCard extends PimItem {
    public VCard() {
    }

    public VCard(VCard orig) {
        super(orig);
    }

    @Override // org.kobjects.pim.PimItem
    public String getType() {
        return "vcard";
    }

    @Override // org.kobjects.pim.PimItem
    public int getArraySize(String name) {
        if (name.equals("n")) {
            return 5;
        }
        return name.equals("adr") ? 6 : -1;
    }
}
