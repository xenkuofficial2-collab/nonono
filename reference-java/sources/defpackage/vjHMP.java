package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class vjHMP {
    public static boolean ezDzCv6;
    public static final pv f6rOkeW = new pv(8, 3);
    public static final gUgBW1mY l844Z = new gUgBW1mY(7);
    public static EuSnp ul9uLJUM;
    public static String whjgU;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0033, code lost:
    
        if (((java.lang.CharSequence) r4).length() == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(DataModel_EyVXRY eyVXRY, ArrayList arrayList, StringBuilder sb) {
        ((ArrayList) eyVXRY.ADIKda).add(FrFCZD.KGq6Kc274(sb.toString()).toString());
        sb.setLength(0);
        if (((ArrayList) eyVXRY.ADIKda).size() == 1) {
            Object obj = ((ArrayList) eyVXRY.ADIKda).get(0);
            obj.getClass();
        }
        arrayList.add(eyVXRY.ADIKda);
        eyVXRY.ADIKda = new ArrayList();
    }

    public static String f6rOkeW(List list, List list2, boolean Ads_z) {
        list.getClass();
        list2.getClass();
        if (Ads_z) {
            list2 = BVWVeKmIb.UwABhz(list2, Timeline_xc1.LjzdkTaiR(list));
        }
        return BVWVeKmIb.RB9Whqf(list2, "\n", null, null, new kyv9TVr(3), 30);
    }

    public static String l844Z(Map map) {
        map.getClass();
        String str = (String) map.get("dataTable");
        return str == null ? "Name,Value,Color\nA,30,#1CBA54\nB,80,#63D1FF\nC,55,#5E5CE6\nD,95,#FF2E54\nE,40,#FFCC00" : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List] */
    public static EuSnp ul9uLJUM(String str, boolean Ads_z) {
        Integer valueOf;
        ArrayList arrayList;
        pv pvVar = f6rOkeW;
        gUgBW1mY gugbw1my = l844Z;
        gugbw1my.DeqBrqJkz();
        try {
            if (str == whjgU && Ads_z == ezDzCv6) {
                EuSnp euSnp = ul9uLJUM;
                if (euSnp != null) {
                    return euSnp;
                }
            }
            gugbw1my.A05T2PMh();
            DataModel_yluye yluyeVar = new DataModel_yluye(Boolean.valueOf(Ads_z), str);
            gugbw1my.DeqBrqJkz();
            try {
                EuSnp euSnp2 = (EuSnp) pvVar.ul9uLJUM(yluyeVar);
                gugbw1my.A05T2PMh();
                if (euSnp2 == null) {
                    ?? whjgU2 = whjgU(str);
                    Iterator it = whjgU2.iterator();
                    if (it.hasNext()) {
                        valueOf = Integer.valueOf(((List) it.next()).size());
                        while (it.hasNext()) {
                            Integer valueOf2 = Integer.valueOf(((List) it.next()).size());
                            if (valueOf.compareTo(valueOf2) < 0) {
                                valueOf = valueOf2;
                            }
                        }
                    } else {
                        valueOf = null;
                    }
                    int intValue = valueOf != null ? valueOf.intValue() : 0;
                    if (!Ads_z || whjgU2.isEmpty()) {
                        arrayList = new ArrayList(intValue);
                        int i = 0;
                        while (i < intValue) {
                            i++;
                            arrayList.add(String.valueOf(i));
                        }
                    } else {
                        arrayList = new ArrayList(intValue);
                        for (int i2 = 0; i2 < intValue; i2++) {
                            String str2 = (String) BVWVeKmIb.rhcemTaC((List) whjgU2.get(0), i2);
                            if (str2 != null) {
                                if (str2.length() <= 0) {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    arrayList.add(str2);
                                }
                            }
                            str2 = String.valueOf(i2 + 1);
                            arrayList.add(str2);
                        }
                    }
                    if (Ads_z) {
                        whjgU2 = BVWVeKmIb.ICM9sxe(whjgU2, 1);
                    }
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(whjgU2, 10));
                    for (List list : whjgU2) {
                        ArrayList arrayList3 = new ArrayList(intValue);
                        for (int i3 = 0; i3 < intValue; i3++) {
                            String str3 = (String) BVWVeKmIb.rhcemTaC(list, i3);
                            if (str3 == null) {
                                str3 = "";
                            }
                            arrayList3.add(str3);
                        }
                        arrayList2.add(arrayList3);
                    }
                    euSnp2 = new EuSnp(arrayList, arrayList2);
                    gugbw1my.DeqBrqJkz();
                    try {
                        pvVar.UgSSdblux(yluyeVar, euSnp2);
                        gugbw1my.A05T2PMh();
                    } finally {
                    }
                }
                gugbw1my.DeqBrqJkz();
                try {
                    whjgU = str;
                    ezDzCv6 = Ads_z;
                    ul9uLJUM = euSnp2;
                    return euSnp2;
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static ArrayList whjgU(String str) {
        Object obj;
        int i;
        String IlzY9q = FrFCZD.IlzY9q(str, "\ufeff");
        XqhpxJYiZ xqhpxJYiZ = new XqhpxJYiZ(IlzY9q);
        while (true) {
            if (!xqhpxJYiZ.hasNext()) {
                obj = null;
                break;
            }
            obj = xqhpxJYiZ.next();
            if (!FrFCZD.M2b6zB((String) obj)) {
                break;
            }
        }
        String str2 = (String) obj;
        char c = ',';
        if (str2 != null) {
            char[] cArr = {',', ';', '\t'};
            int i2 = -1;
            for (int i3 = 0; i3 < 3; i3++) {
                char c2 = cArr[i3];
                int length = str2.length();
                int i4 = 0;
                boolean Ads_z = false;
                for (int i5 = 0; i5 < length; i5++) {
                    char charAt = str2.charAt(i5);
                    if (charAt == '\"') {
                        Ads_z = !Ads_z;
                    } else if (!Ads_z && charAt == c2) {
                        i4++;
                    }
                }
                if (i4 > i2) {
                    c = c2;
                    i2 = i4;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        eyVXRY.ADIKda = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        boolean z2 = false;
        while (i6 < IlzY9q.length()) {
            char charAt2 = IlzY9q.charAt(i6);
            if (z2 && charAt2 == '\"' && (i = i6 + 1) < IlzY9q.length() && IlzY9q.charAt(i) == '\"') {
                sb.append('\"');
                i6 = i;
            } else if (charAt2 == '\"' && (z2 || FrFCZD.M2b6zB(sb))) {
                boolean z3 = !z2;
                if (!z2) {
                    sb.setLength(0);
                }
                z2 = z3;
            } else if (z2) {
                sb.append(charAt2);
            } else if (charAt2 == c) {
                ((ArrayList) eyVXRY.ADIKda).add(FrFCZD.KGq6Kc274(sb.toString()).toString());
                sb.setLength(0);
            } else if (charAt2 != '\r') {
                if (charAt2 == '\n') {
                    ezDzCv6(eyVXRY, arrayList, sb);
                } else {
                    sb.append(charAt2);
                }
            }
            i6++;
        }
        if (sb.length() > 0 || !((Collection) eyVXRY.ADIKda).isEmpty()) {
            ezDzCv6(eyVXRY, arrayList, sb);
        }
        return arrayList;
    }
}
