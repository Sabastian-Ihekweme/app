package com.flurry.sdk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class ek<K, V> {
    private final Map<K, List<V>> a = new HashMap();
    private int b;

    public List<V> a(K k) {
        if (k == null) {
            return null;
        }
        return a((ek<K, V>) k, false);
    }

    public void a(K k, V v) {
        if (k != null) {
            a((ek<K, V>) k, true).add(v);
        }
    }

    public boolean b(K k, V v) {
        List<V> listA;
        boolean zRemove = false;
        if (k != null && (listA = a((ek<K, V>) k, false)) != null) {
            zRemove = listA.remove(v);
            if (listA.size() == 0) {
                this.a.remove(k);
            }
        }
        return zRemove;
    }

    private List<V> a(K k, boolean z) {
        List<V> arrayList = this.a.get(k);
        if (z && arrayList == null) {
            if (this.b > 0) {
                arrayList = new ArrayList<>(this.b);
            } else {
                arrayList = new ArrayList<>();
            }
            this.a.put(k, arrayList);
        }
        return arrayList;
    }
}
