package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class PquFic3D {
    public static final long[] l844Z = new long[0];
    public final Object ezDzCv6;
    public long f6rOkeW;
    public Object ul9uLJUM;
    public final Object whjgU;

    public PquFic3D(f84bunf f84bunfVar, Ww9PdhNP ww9PdhNP) {
        f84bunfVar.getClass();
        this.whjgU = f84bunfVar;
        this.ezDzCv6 = ww9PdhNP;
        int UgSSdblux = f84bunfVar.UgSSdblux();
        if (UgSSdblux <= 64) {
            this.f6rOkeW = UgSSdblux != 64 ? (-1) << UgSSdblux : 0L;
            this.ul9uLJUM = l844Z;
            return;
        }
        this.f6rOkeW = 0L;
        int i = (UgSSdblux - 1) >>> 6;
        long[] jArr = new long[i];
        if ((UgSSdblux & 63) != 0) {
            jArr[i - 1] = (-1) << UgSSdblux;
        }
        this.ul9uLJUM = jArr;
    }

    public static boolean ADIKda(PquFic3D pquFic3D, double d, float[] fArr) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) pquFic3D.ezDzCv6;
        fArr.getClass();
        if (Math.abs(d) <= Double.MAX_VALUE && d >= 0.0d) {
            long floor = (long) Math.floor(d);
            nrCB6 nrcb6 = (nrCB6) linkedHashMap.get(Long.valueOf(floor / 4096));
            if (nrcb6 != null) {
                short[] sArr = nrcb6.f6rOkeW;
                if (nrcb6.whjgU[(int) (floor % 4096)]) {
                    long j = 1 + floor;
                    nrCB6 nrcb62 = (nrCB6) linkedHashMap.get(Long.valueOf(j / 4096));
                    int i = (int) (j % 4096);
                    if (nrcb62 != null && nrcb62.whjgU[i]) {
                        float f = (float) (d - floor);
                        for (int i2 = 0; i2 < 2; i2++) {
                            float f2 = sArr[(r7 * 2) + i2] / 32768.0f;
                            fArr[i2] = (((nrcb62.f6rOkeW[(2 * i) + i2] / 32768.0f) - f2) * f) + f2;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void HFMOOd6dn(long j, short s, short s2) {
        nrCB6 nrcb6;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.ezDzCv6;
        if (j < 0) {
            return;
        }
        long j2 = j / 4096;
        if (j2 == this.f6rOkeW) {
            nrcb6 = (nrCB6) this.ul9uLJUM;
            nrcb6.getClass();
        } else {
            nrCB6 nrcb62 = (nrCB6) linkedHashMap.get(Long.valueOf(j2));
            if (nrcb62 == null) {
                if (linkedHashMap.size() < 256 && ((Boolean) ((OeH2scV0n) this.whjgU).f6rOkeW()).booleanValue()) {
                    nrcb62 = new nrCB6();
                } else if (linkedHashMap.isEmpty()) {
                    nrcb62 = null;
                    if (nrcb62 == null) {
                        return;
                    }
                } else {
                    Set keySet = linkedHashMap.keySet();
                    keySet.getClass();
                    Object remove = linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                    remove.getClass();
                    nrcb62 = (nrCB6) remove;
                    boolean[] zArr = nrcb62.whjgU;
                    Arrays.fill(zArr, 0, zArr.length, false);
                }
                linkedHashMap.put(Long.valueOf(j2), nrcb62);
                if (nrcb62 == null) {
                }
            }
            this.f6rOkeW = j2;
            this.ul9uLJUM = nrcb62;
            nrcb6 = nrcb62;
        }
        int i = (int) (j % 4096);
        short[] sArr = nrcb6.f6rOkeW;
        int i2 = i * 2;
        sArr[i2] = s;
        sArr[i2 + 1] = s2;
        nrcb6.whjgU[i] = true;
    }

    public yuVIJjIt UgSSdblux() {
        return (yuVIJjIt) this.ul9uLJUM;
    }

    public void ezDzCv6() {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.ul9uLJUM;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((GLRender_Ua1erJ78) it.next()).close();
        }
        ((ArrayList) this.ezDzCv6).clear();
        linkedHashSet.clear();
    }

    public GLRender_Ua1erJ78 f6rOkeW(int i, int i2) {
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.ul9uLJUM;
        long j = this.f6rOkeW;
        ArrayList arrayList = (ArrayList) this.ezDzCv6;
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i3 = -1;
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            GLRender_Ua1erJ78 ua1erJ78 = (GLRender_Ua1erJ78) obj;
            if (ua1erJ78.AAWjF6fH == i && ua1erJ78.QVd7WzeM == i2) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            Object remove = arrayList.remove(i3);
            remove.getClass();
            return (GLRender_Ua1erJ78) remove;
        }
        long j2 = i * i2 * 4;
        while (l844Z() + j2 > j && !arrayList.isEmpty()) {
            Object remove2 = arrayList.remove(0);
            remove2.getClass();
            GLRender_Ua1erJ78 ua1erJ782 = (GLRender_Ua1erJ78) remove2;
            linkedHashSet.remove(ua1erJ782);
            ua1erJ782.close();
        }
        if (l844Z() + j2 > j) {
            Analytics_xd5R7wH.UgSSdblux("Intersection pool lease budget exceeded");
            return null;
        }
        GLRender_Ua1erJ78 ua1erJ783 = new GLRender_Ua1erJ78((GLRender_eiF65DCY) this.whjgU, i, i2);
        linkedHashSet.add(ua1erJ783);
        return ua1erJ783;
    }

    public long l844Z() {
        long j = 0;
        for (GLRender_Ua1erJ78 ua1erJ78 : (LinkedHashSet) this.ul9uLJUM) {
            j += ua1erJ78.AAWjF6fH * ua1erJ78.QVd7WzeM * 4;
        }
        return j;
    }

    public void pCMOplmOO(GLRender_Ua1erJ78 ua1erJ78) {
        ArrayList arrayList = (ArrayList) this.ezDzCv6;
        ua1erJ78.getClass();
        if (!((LinkedHashSet) this.ul9uLJUM).contains(ua1erJ78) || arrayList.contains(ua1erJ78)) {
            Analytics_xd5R7wH.UgSSdblux("Check failed.");
        } else {
            arrayList.add(ua1erJ78);
        }
    }

    public long ul9uLJUM() {
        return this.f6rOkeW;
    }

    public void whjgU() {
        ((LinkedHashMap) this.ezDzCv6).clear();
        this.f6rOkeW = -1L;
        this.ul9uLJUM = null;
    }

    public PquFic3D(GLRender_Bf9bOH bf9bOH) {
        this.whjgU = bf9bOH;
        this.ezDzCv6 = new LinkedHashMap(16, 0.75f, true);
        this.f6rOkeW = -1L;
    }

    public PquFic3D(bfH7b6 bfh7b6, wrznDVW wrzndvw, yuVIJjIt yuvijjit, long j) {
        wrzndvw.getClass();
        yuvijjit.getClass();
        this.whjgU = bfh7b6;
        this.ezDzCv6 = wrzndvw;
        this.ul9uLJUM = yuvijjit;
        this.f6rOkeW = j;
    }

    public PquFic3D(GLRender_eiF65DCY eif65dcy, long j) {
        eif65dcy.getClass();
        this.whjgU = eif65dcy;
        this.f6rOkeW = j;
        this.ezDzCv6 = new ArrayList();
        this.ul9uLJUM = new LinkedHashSet();
    }

    public PquFic3D(String str, long j, List list, fGWhN fgwhn) {
        str.getClass();
        fgwhn.getClass();
        this.whjgU = str;
        this.f6rOkeW = j;
        this.ezDzCv6 = list;
        this.ul9uLJUM = fgwhn;
    }

    public PquFic3D(Zd3i3HDas zd3i3HDas, long j, fv5VBN9 fv5vbn9, ArrayList arrayList) {
        this.whjgU = zd3i3HDas;
        this.f6rOkeW = j;
        this.ezDzCv6 = fv5vbn9;
        this.ul9uLJUM = arrayList;
    }
}
