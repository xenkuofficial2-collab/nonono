package defpackage;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class NUDm3ByB {
    public final LinkedHashMap f6rOkeW;

    public NUDm3ByB(int i) {
        switch (i) {
            case 1:
                this.f6rOkeW = new LinkedHashMap();
                break;
            default:
                this.f6rOkeW = new LinkedHashMap();
                break;
        }
    }

    public void f6rOkeW(boC2Gc9... boc2gc9Arr) {
        for (boC2Gc9 boc2gc9 : boc2gc9Arr) {
            int i = boc2gc9.f6rOkeW;
            int i2 = boc2gc9.whjgU;
            Integer valueOf = Integer.valueOf(i);
            LinkedHashMap linkedHashMap = this.f6rOkeW;
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                linkedHashMap.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            if (treeMap.containsKey(Integer.valueOf(i2))) {
                Objects.toString(treeMap.get(Integer.valueOf(i2)));
                boc2gc9.toString();
            }
            treeMap.put(Integer.valueOf(i2), boc2gc9);
        }
    }

    public Collection whjgU() {
        Collection values = this.f6rOkeW.values();
        values.getClass();
        return values;
    }
}
