package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class RBMrQ {
    public final xTCUf4aI AAWjF6fH;
    public final xTCUf4aI ADIKda;
    public final xTCUf4aI ETXmI;
    public final LinkedHashMap HFMOOd6dn;
    public final xTCUf4aI QVd7WzeM;
    public final Set UgSSdblux;
    public final long ezDzCv6;
    public final List f6rOkeW;
    public final Map l844Z;
    public final HashMap pCMOplmOO;
    public final long ul9uLJUM;
    public final Map whjgU;

    public RBMrQ(List list, Map map, long j, long j2, Map map2, Set set) {
        map2.getClass();
        this.f6rOkeW = list;
        this.whjgU = map;
        this.ezDzCv6 = j;
        this.ul9uLJUM = j2;
        this.l844Z = map2;
        this.UgSSdblux = set;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv < 16 ? 16 : ABtCvv);
        for (Object obj : list) {
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        this.HFMOOd6dn = linkedHashMap;
        this.pCMOplmOO = new HashMap();
        final int i = 0;
        this.ADIKda = new xTCUf4aI(new OeH2scV0n(this) { // from class: D4WaH4h
            public final /* synthetic */ RBMrQ AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i2 = i;
                boolean Ads_z = true;
                int i3 = 1;
                int i4 = 0;
                RBMrQ rBMrQ = this.AAWjF6fH;
                switch (i2) {
                    case 0:
                        List list2 = rBMrQ.f6rOkeW;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            wrznDVW wrzndvw = (wrznDVW) obj2;
                            if (wrzndvw.ul9uLJUM instanceof p1HJVeMJ1) {
                                HashSet hashSet = new HashSet();
                                while (true) {
                                    String str = wrzndvw.f6rOkeW;
                                    if (hashSet.add(str) && !EffectDef_kpF3wsvz.efpUr(rBMrQ.l844Z.get(str), Boolean.FALSE) && wrzndvw.K9OlLG(rBMrQ.ezDzCv6, rBMrQ.ul9uLJUM)) {
                                        String str2 = wrzndvw.AAWjF6fH;
                                        if (str2 != null) {
                                            wrzndvw = rBMrQ.ul9uLJUM(str2);
                                            if (wrzndvw == null) {
                                                break;
                                            }
                                        } else {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size = arrayList.size();
                        while (i4 < size) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            String l844Z = rBMrQ.l844Z((wrznDVW) obj3);
                            Object obj4 = linkedHashMap2.get(l844Z);
                            if (obj4 == null) {
                                obj4 = lwH0w.rj2oTU(l844Z, linkedHashMap2);
                            }
                            ((List) obj4).add(obj3);
                        }
                        return linkedHashMap2;
                    case 1:
                        List list3 = rBMrQ.f6rOkeW;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj5 : list3) {
                            wrznDVW wrzndvw2 = (wrznDVW) obj5;
                            if (wrzndvw2.ul9uLJUM instanceof p1HJVeMJ1) {
                                long j3 = rBMrQ.ul9uLJUM;
                                HashSet hashSet2 = new HashSet();
                                long j4 = 0;
                                long j5 = j3;
                                while (true) {
                                    String str3 = wrzndvw2.f6rOkeW;
                                    if (hashSet2.add(str3) && !EffectDef_kpF3wsvz.efpUr(rBMrQ.l844Z.get(str3), Boolean.FALSE)) {
                                        j4 = Math.max(j4, wrzndvw2.pCMOplmOO);
                                        j5 = Math.min(j5, wrzndvw2.ezDzCv6(j3));
                                        if (j4 < j5) {
                                            String str4 = wrzndvw2.AAWjF6fH;
                                            if (str4 != null) {
                                                wrzndvw2 = rBMrQ.ul9uLJUM(str4);
                                                if (wrzndvw2 == null) {
                                                    break;
                                                }
                                            } else {
                                                arrayList2.add(obj5);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj6 = arrayList2.get(i4);
                            i4++;
                            String l844Z2 = rBMrQ.l844Z((wrznDVW) obj6);
                            Object obj7 = linkedHashMap3.get(l844Z2);
                            if (obj7 == null) {
                                obj7 = lwH0w.rj2oTU(l844Z2, linkedHashMap3);
                            }
                            ((List) obj7).add(obj6);
                        }
                        return linkedHashMap3;
                    case 2:
                        Collection<List> values = ((Map) rBMrQ.AAWjF6fH.getValue()).values();
                        if (!(values instanceof Collection) || !values.isEmpty()) {
                            for (List list4 : values) {
                                if (list4 == null || !list4.isEmpty()) {
                                    Iterator it = list4.iterator();
                                    while (it.hasNext()) {
                                        if (rBMrQ.UgSSdblux.contains(((wrznDVW) it.next()).f6rOkeW)) {
                                            return Boolean.valueOf(Ads_z);
                                        }
                                    }
                                }
                            }
                        }
                        Ads_z = false;
                        return Boolean.valueOf(Ads_z);
                    default:
                        for (wrznDVW wrzndvw3 : rBMrQ.f6rOkeW) {
                            BR5hKZl9 bR5hKZl9 = wrzndvw3.ul9uLJUM;
                            String str5 = wrzndvw3.f6rOkeW;
                            if ((bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof WqvhZ9)) {
                                int hashCode = (wrzndvw3.hashCode() + (i3 * 31)) * 31;
                                Object obj8 = rBMrQ.whjgU.get(str5);
                                int hashCode2 = (hashCode + (obj8 != null ? obj8.hashCode() : 0)) * 31;
                                Object obj9 = rBMrQ.l844Z.get(str5);
                                i3 = (obj9 != null ? obj9.hashCode() : 0) + hashCode2;
                            }
                        }
                        if (((Boolean) rBMrQ.QVd7WzeM.getValue()).booleanValue()) {
                            i3 = (i3 * 31) + Long.hashCode(rBMrQ.ezDzCv6);
                        }
                        return Integer.valueOf(i3);
                }
            }
        });
        final int i2 = 1;
        this.AAWjF6fH = new xTCUf4aI(new OeH2scV0n(this) { // from class: D4WaH4h
            public final /* synthetic */ RBMrQ AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i22 = i2;
                boolean Ads_z = true;
                int i3 = 1;
                int i4 = 0;
                RBMrQ rBMrQ = this.AAWjF6fH;
                switch (i22) {
                    case 0:
                        List list2 = rBMrQ.f6rOkeW;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            wrznDVW wrzndvw = (wrznDVW) obj2;
                            if (wrzndvw.ul9uLJUM instanceof p1HJVeMJ1) {
                                HashSet hashSet = new HashSet();
                                while (true) {
                                    String str = wrzndvw.f6rOkeW;
                                    if (hashSet.add(str) && !EffectDef_kpF3wsvz.efpUr(rBMrQ.l844Z.get(str), Boolean.FALSE) && wrzndvw.K9OlLG(rBMrQ.ezDzCv6, rBMrQ.ul9uLJUM)) {
                                        String str2 = wrzndvw.AAWjF6fH;
                                        if (str2 != null) {
                                            wrzndvw = rBMrQ.ul9uLJUM(str2);
                                            if (wrzndvw == null) {
                                                break;
                                            }
                                        } else {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size = arrayList.size();
                        while (i4 < size) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            String l844Z = rBMrQ.l844Z((wrznDVW) obj3);
                            Object obj4 = linkedHashMap2.get(l844Z);
                            if (obj4 == null) {
                                obj4 = lwH0w.rj2oTU(l844Z, linkedHashMap2);
                            }
                            ((List) obj4).add(obj3);
                        }
                        return linkedHashMap2;
                    case 1:
                        List list3 = rBMrQ.f6rOkeW;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj5 : list3) {
                            wrznDVW wrzndvw2 = (wrznDVW) obj5;
                            if (wrzndvw2.ul9uLJUM instanceof p1HJVeMJ1) {
                                long j3 = rBMrQ.ul9uLJUM;
                                HashSet hashSet2 = new HashSet();
                                long j4 = 0;
                                long j5 = j3;
                                while (true) {
                                    String str3 = wrzndvw2.f6rOkeW;
                                    if (hashSet2.add(str3) && !EffectDef_kpF3wsvz.efpUr(rBMrQ.l844Z.get(str3), Boolean.FALSE)) {
                                        j4 = Math.max(j4, wrzndvw2.pCMOplmOO);
                                        j5 = Math.min(j5, wrzndvw2.ezDzCv6(j3));
                                        if (j4 < j5) {
                                            String str4 = wrzndvw2.AAWjF6fH;
                                            if (str4 != null) {
                                                wrzndvw2 = rBMrQ.ul9uLJUM(str4);
                                                if (wrzndvw2 == null) {
                                                    break;
                                                }
                                            } else {
                                                arrayList2.add(obj5);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj6 = arrayList2.get(i4);
                            i4++;
                            String l844Z2 = rBMrQ.l844Z((wrznDVW) obj6);
                            Object obj7 = linkedHashMap3.get(l844Z2);
                            if (obj7 == null) {
                                obj7 = lwH0w.rj2oTU(l844Z2, linkedHashMap3);
                            }
                            ((List) obj7).add(obj6);
                        }
                        return linkedHashMap3;
                    case 2:
                        Collection<List> values = ((Map) rBMrQ.AAWjF6fH.getValue()).values();
                        if (!(values instanceof Collection) || !values.isEmpty()) {
                            for (List list4 : values) {
                                if (list4 == null || !list4.isEmpty()) {
                                    Iterator it = list4.iterator();
                                    while (it.hasNext()) {
                                        if (rBMrQ.UgSSdblux.contains(((wrznDVW) it.next()).f6rOkeW)) {
                                            return Boolean.valueOf(Ads_z);
                                        }
                                    }
                                }
                            }
                        }
                        Ads_z = false;
                        return Boolean.valueOf(Ads_z);
                    default:
                        for (wrznDVW wrzndvw3 : rBMrQ.f6rOkeW) {
                            BR5hKZl9 bR5hKZl9 = wrzndvw3.ul9uLJUM;
                            String str5 = wrzndvw3.f6rOkeW;
                            if ((bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof WqvhZ9)) {
                                int hashCode = (wrzndvw3.hashCode() + (i3 * 31)) * 31;
                                Object obj8 = rBMrQ.whjgU.get(str5);
                                int hashCode2 = (hashCode + (obj8 != null ? obj8.hashCode() : 0)) * 31;
                                Object obj9 = rBMrQ.l844Z.get(str5);
                                i3 = (obj9 != null ? obj9.hashCode() : 0) + hashCode2;
                            }
                        }
                        if (((Boolean) rBMrQ.QVd7WzeM.getValue()).booleanValue()) {
                            i3 = (i3 * 31) + Long.hashCode(rBMrQ.ezDzCv6);
                        }
                        return Integer.valueOf(i3);
                }
            }
        });
        final int i3 = 2;
        this.QVd7WzeM = new xTCUf4aI(new OeH2scV0n(this) { // from class: D4WaH4h
            public final /* synthetic */ RBMrQ AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i22 = i3;
                boolean Ads_z = true;
                int i32 = 1;
                int i4 = 0;
                RBMrQ rBMrQ = this.AAWjF6fH;
                switch (i22) {
                    case 0:
                        List list2 = rBMrQ.f6rOkeW;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            wrznDVW wrzndvw = (wrznDVW) obj2;
                            if (wrzndvw.ul9uLJUM instanceof p1HJVeMJ1) {
                                HashSet hashSet = new HashSet();
                                while (true) {
                                    String str = wrzndvw.f6rOkeW;
                                    if (hashSet.add(str) && !EffectDef_kpF3wsvz.efpUr(rBMrQ.l844Z.get(str), Boolean.FALSE) && wrzndvw.K9OlLG(rBMrQ.ezDzCv6, rBMrQ.ul9uLJUM)) {
                                        String str2 = wrzndvw.AAWjF6fH;
                                        if (str2 != null) {
                                            wrzndvw = rBMrQ.ul9uLJUM(str2);
                                            if (wrzndvw == null) {
                                                break;
                                            }
                                        } else {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size = arrayList.size();
                        while (i4 < size) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            String l844Z = rBMrQ.l844Z((wrznDVW) obj3);
                            Object obj4 = linkedHashMap2.get(l844Z);
                            if (obj4 == null) {
                                obj4 = lwH0w.rj2oTU(l844Z, linkedHashMap2);
                            }
                            ((List) obj4).add(obj3);
                        }
                        return linkedHashMap2;
                    case 1:
                        List list3 = rBMrQ.f6rOkeW;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj5 : list3) {
                            wrznDVW wrzndvw2 = (wrznDVW) obj5;
                            if (wrzndvw2.ul9uLJUM instanceof p1HJVeMJ1) {
                                long j3 = rBMrQ.ul9uLJUM;
                                HashSet hashSet2 = new HashSet();
                                long j4 = 0;
                                long j5 = j3;
                                while (true) {
                                    String str3 = wrzndvw2.f6rOkeW;
                                    if (hashSet2.add(str3) && !EffectDef_kpF3wsvz.efpUr(rBMrQ.l844Z.get(str3), Boolean.FALSE)) {
                                        j4 = Math.max(j4, wrzndvw2.pCMOplmOO);
                                        j5 = Math.min(j5, wrzndvw2.ezDzCv6(j3));
                                        if (j4 < j5) {
                                            String str4 = wrzndvw2.AAWjF6fH;
                                            if (str4 != null) {
                                                wrzndvw2 = rBMrQ.ul9uLJUM(str4);
                                                if (wrzndvw2 == null) {
                                                    break;
                                                }
                                            } else {
                                                arrayList2.add(obj5);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj6 = arrayList2.get(i4);
                            i4++;
                            String l844Z2 = rBMrQ.l844Z((wrznDVW) obj6);
                            Object obj7 = linkedHashMap3.get(l844Z2);
                            if (obj7 == null) {
                                obj7 = lwH0w.rj2oTU(l844Z2, linkedHashMap3);
                            }
                            ((List) obj7).add(obj6);
                        }
                        return linkedHashMap3;
                    case 2:
                        Collection<List> values = ((Map) rBMrQ.AAWjF6fH.getValue()).values();
                        if (!(values instanceof Collection) || !values.isEmpty()) {
                            for (List list4 : values) {
                                if (list4 == null || !list4.isEmpty()) {
                                    Iterator it = list4.iterator();
                                    while (it.hasNext()) {
                                        if (rBMrQ.UgSSdblux.contains(((wrznDVW) it.next()).f6rOkeW)) {
                                            return Boolean.valueOf(Ads_z);
                                        }
                                    }
                                }
                            }
                        }
                        Ads_z = false;
                        return Boolean.valueOf(Ads_z);
                    default:
                        for (wrznDVW wrzndvw3 : rBMrQ.f6rOkeW) {
                            BR5hKZl9 bR5hKZl9 = wrzndvw3.ul9uLJUM;
                            String str5 = wrzndvw3.f6rOkeW;
                            if ((bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof WqvhZ9)) {
                                int hashCode = (wrzndvw3.hashCode() + (i32 * 31)) * 31;
                                Object obj8 = rBMrQ.whjgU.get(str5);
                                int hashCode2 = (hashCode + (obj8 != null ? obj8.hashCode() : 0)) * 31;
                                Object obj9 = rBMrQ.l844Z.get(str5);
                                i32 = (obj9 != null ? obj9.hashCode() : 0) + hashCode2;
                            }
                        }
                        if (((Boolean) rBMrQ.QVd7WzeM.getValue()).booleanValue()) {
                            i32 = (i32 * 31) + Long.hashCode(rBMrQ.ezDzCv6);
                        }
                        return Integer.valueOf(i32);
                }
            }
        });
        final int i4 = 3;
        this.ETXmI = new xTCUf4aI(new OeH2scV0n(this) { // from class: D4WaH4h
            public final /* synthetic */ RBMrQ AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i22 = i4;
                boolean Ads_z = true;
                int i32 = 1;
                int i42 = 0;
                RBMrQ rBMrQ = this.AAWjF6fH;
                switch (i22) {
                    case 0:
                        List list2 = rBMrQ.f6rOkeW;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            wrznDVW wrzndvw = (wrznDVW) obj2;
                            if (wrzndvw.ul9uLJUM instanceof p1HJVeMJ1) {
                                HashSet hashSet = new HashSet();
                                while (true) {
                                    String str = wrzndvw.f6rOkeW;
                                    if (hashSet.add(str) && !EffectDef_kpF3wsvz.efpUr(rBMrQ.l844Z.get(str), Boolean.FALSE) && wrzndvw.K9OlLG(rBMrQ.ezDzCv6, rBMrQ.ul9uLJUM)) {
                                        String str2 = wrzndvw.AAWjF6fH;
                                        if (str2 != null) {
                                            wrzndvw = rBMrQ.ul9uLJUM(str2);
                                            if (wrzndvw == null) {
                                                break;
                                            }
                                        } else {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int size = arrayList.size();
                        while (i42 < size) {
                            Object obj3 = arrayList.get(i42);
                            i42++;
                            String l844Z = rBMrQ.l844Z((wrznDVW) obj3);
                            Object obj4 = linkedHashMap2.get(l844Z);
                            if (obj4 == null) {
                                obj4 = lwH0w.rj2oTU(l844Z, linkedHashMap2);
                            }
                            ((List) obj4).add(obj3);
                        }
                        return linkedHashMap2;
                    case 1:
                        List list3 = rBMrQ.f6rOkeW;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj5 : list3) {
                            wrznDVW wrzndvw2 = (wrznDVW) obj5;
                            if (wrzndvw2.ul9uLJUM instanceof p1HJVeMJ1) {
                                long j3 = rBMrQ.ul9uLJUM;
                                HashSet hashSet2 = new HashSet();
                                long j4 = 0;
                                long j5 = j3;
                                while (true) {
                                    String str3 = wrzndvw2.f6rOkeW;
                                    if (hashSet2.add(str3) && !EffectDef_kpF3wsvz.efpUr(rBMrQ.l844Z.get(str3), Boolean.FALSE)) {
                                        j4 = Math.max(j4, wrzndvw2.pCMOplmOO);
                                        j5 = Math.min(j5, wrzndvw2.ezDzCv6(j3));
                                        if (j4 < j5) {
                                            String str4 = wrzndvw2.AAWjF6fH;
                                            if (str4 != null) {
                                                wrzndvw2 = rBMrQ.ul9uLJUM(str4);
                                                if (wrzndvw2 == null) {
                                                    break;
                                                }
                                            } else {
                                                arrayList2.add(obj5);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int size2 = arrayList2.size();
                        while (i42 < size2) {
                            Object obj6 = arrayList2.get(i42);
                            i42++;
                            String l844Z2 = rBMrQ.l844Z((wrznDVW) obj6);
                            Object obj7 = linkedHashMap3.get(l844Z2);
                            if (obj7 == null) {
                                obj7 = lwH0w.rj2oTU(l844Z2, linkedHashMap3);
                            }
                            ((List) obj7).add(obj6);
                        }
                        return linkedHashMap3;
                    case 2:
                        Collection<List> values = ((Map) rBMrQ.AAWjF6fH.getValue()).values();
                        if (!(values instanceof Collection) || !values.isEmpty()) {
                            for (List list4 : values) {
                                if (list4 == null || !list4.isEmpty()) {
                                    Iterator it = list4.iterator();
                                    while (it.hasNext()) {
                                        if (rBMrQ.UgSSdblux.contains(((wrznDVW) it.next()).f6rOkeW)) {
                                            return Boolean.valueOf(Ads_z);
                                        }
                                    }
                                }
                            }
                        }
                        Ads_z = false;
                        return Boolean.valueOf(Ads_z);
                    default:
                        for (wrznDVW wrzndvw3 : rBMrQ.f6rOkeW) {
                            BR5hKZl9 bR5hKZl9 = wrzndvw3.ul9uLJUM;
                            String str5 = wrzndvw3.f6rOkeW;
                            if ((bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof WqvhZ9)) {
                                int hashCode = (wrzndvw3.hashCode() + (i32 * 31)) * 31;
                                Object obj8 = rBMrQ.whjgU.get(str5);
                                int hashCode2 = (hashCode + (obj8 != null ? obj8.hashCode() : 0)) * 31;
                                Object obj9 = rBMrQ.l844Z.get(str5);
                                i32 = (obj9 != null ? obj9.hashCode() : 0) + hashCode2;
                            }
                        }
                        if (((Boolean) rBMrQ.QVd7WzeM.getValue()).booleanValue()) {
                            i32 = (i32 * 31) + Long.hashCode(rBMrQ.ezDzCv6);
                        }
                        return Integer.valueOf(i32);
                }
            }
        });
    }

    public static RBMrQ whjgU(RBMrQ rBMrQ, Map map) {
        List list = rBMrQ.f6rOkeW;
        long j = rBMrQ.ezDzCv6;
        long j2 = rBMrQ.ul9uLJUM;
        Map map2 = rBMrQ.l844Z;
        Set set = rBMrQ.UgSSdblux;
        map.getClass();
        map2.getClass();
        return new RBMrQ(list, map, j, j2, map2, set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RBMrQ)) {
            return false;
        }
        RBMrQ rBMrQ = (RBMrQ) obj;
        return this.f6rOkeW.equals(rBMrQ.f6rOkeW) && this.whjgU.equals(rBMrQ.whjgU) && this.ezDzCv6 == rBMrQ.ezDzCv6 && this.ul9uLJUM == rBMrQ.ul9uLJUM && EffectDef_kpF3wsvz.efpUr(this.l844Z, rBMrQ.l844Z) && this.UgSSdblux.equals(rBMrQ.UgSSdblux);
    }

    public final Map ezDzCv6() {
        return this.whjgU;
    }

    public final List f6rOkeW(wrznDVW wrzndvw) {
        wrzndvw.getClass();
        List list = (List) ((Map) this.ADIKda.getValue()).get(l844Z(wrzndvw));
        return list == null ? iSrlW8ZYG.ADIKda : list;
    }

    public final int hashCode() {
        return this.UgSSdblux.hashCode() + cJndfciT.LyrUgTu(this.l844Z, x81uH1X.UgSSdblux(this.ul9uLJUM, x81uH1X.UgSSdblux(this.ezDzCv6, cJndfciT.LyrUgTu(this.whjgU, this.f6rOkeW.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String l844Z(wrznDVW wrzndvw) {
        wrzndvw.getClass();
        String str = wrzndvw.f6rOkeW;
        HashMap hashMap = this.pCMOplmOO;
        if (hashMap.containsKey(str)) {
            return (String) hashMap.get(str);
        }
        LinkedHashMap linkedHashMap = this.HFMOOd6dn;
        linkedHashMap.getClass();
        String str2 = wrzndvw.AAWjF6fH;
        HashSet hashSet = new HashSet();
        while (str2 != null && hashSet.add(str2)) {
            wrznDVW wrzndvw2 = (wrznDVW) linkedHashMap.get(str2);
            if (wrzndvw2 == null || !pE6DD.l844Z(wrzndvw2)) {
                break;
            }
            str2 = wrzndvw2.AAWjF6fH;
        }
        hashMap.put(str, str2);
        return str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SceneLightFrame(layers=");
        sb.append(this.f6rOkeW);
        sb.append(", transforms=");
        sb.append(this.whjgU);
        sb.append(", timeMs=");
        sb.append(this.ezDzCv6);
        x81uH1X.rGxYDgGQl(sb, ", durationMs=", this.ul9uLJUM, ", visibility=");
        sb.append(this.l844Z);
        sb.append(", timeVaryingLightIds=");
        sb.append(this.UgSSdblux);
        sb.append(")");
        return sb.toString();
    }

    public final wrznDVW ul9uLJUM(String str) {
        str.getClass();
        return (wrznDVW) this.HFMOOd6dn.get(str);
    }
}
