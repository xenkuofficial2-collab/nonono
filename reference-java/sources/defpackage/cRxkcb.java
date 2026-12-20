package defpackage;

import java.Ads_io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class cRxkcb implements OeH2scV0n {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ cRxkcb(String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object qTFpCLH;
        Iterable iterable;
        Object qTFpCLH2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                Timeline_EckHGY eckHGY = Timeline_EckHGY.f6rOkeW;
                Timeline_EckHGY.UgSSdblux = str;
                File file = new File(str);
                if (!file.isDirectory()) {
                    file.mkdirs();
                }
                LinkedHashMap linkedHashMap = Timeline_EckHGY.l844Z;
                linkedHashMap.clear();
                HashSet hashSet = Timeline_EckHGY.ADIKda;
                hashSet.clear();
                try {
                    File file2 = new File(str.concat("/free-tier.txt"));
                    if (!file2.isFile()) {
                        file2 = null;
                    }
                    qTFpCLH = file2 != null ? GQ54eJClC.hnbcH(file2) : null;
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                byte[] bArr = (byte[]) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                int i2 = 0;
                if (bArr != null) {
                    List JYycKj = FrFCZD.JYycKj(new String(bArr, ePEtAg9.f6rOkeW));
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(JYycKj, 10));
                    Iterator it = JYycKj.iterator();
                    while (it.hasNext()) {
                        arrayList.add(FrFCZD.KGq6Kc274((String) it.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    kD6XDyk.rinpGNjq6(arrayList2, hashSet);
                }
                File[] listFiles = new File(str).listFiles();
                if (listFiles != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (File file3 : listFiles) {
                        if (file3.isDirectory()) {
                            arrayList3.add(file3);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                    int size2 = arrayList3.size();
                    while (i2 < size2) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        arrayList4.add(((File) obj2).getName());
                    }
                    iterable = BVWVeKmIb.kpJ6UDC(arrayList4);
                } else {
                    iterable = iSrlW8ZYG.ADIKda;
                }
                for (String str2 : BVWVeKmIb.kpJ6UDC(iterable)) {
                    if (!T2AXuk0.w1oFEcp8(str2, ".")) {
                        e1XgQsvpp l844Z = Timeline_EckHGY.l844Z(str + "/" + str2);
                        if (l844Z != null) {
                            String str3 = l844Z.f6rOkeW.f6rOkeW;
                            if (str3.equals(str2)) {
                                linkedHashMap.put(str3, l844Z);
                            }
                        }
                    }
                }
                Timeline_EckHGY.ul9uLJUM();
                break;
            default:
                String str4 = Timeline_EckHGY.UgSSdblux;
                if (str4 != null) {
                    File file4 = new File(v9PYFr2V.ETXmI(str4, "/", str));
                    if (file4.exists()) {
                        try {
                            qTFpCLH2 = Boolean.valueOf(GQ54eJClC.Jtx7w0m(file4));
                        } catch (Throwable th2) {
                            qTFpCLH2 = new DataModel_QTFpCLH(th2);
                        }
                        Object obj3 = Boolean.FALSE;
                        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                            qTFpCLH2 = obj3;
                        }
                        if (((Boolean) qTFpCLH2).booleanValue()) {
                            file4.exists();
                        }
                    }
                    Timeline_EckHGY.l844Z.remove(str);
                    Timeline_EckHGY eckHGY2 = Timeline_EckHGY.f6rOkeW;
                    Timeline_EckHGY.ul9uLJUM();
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
