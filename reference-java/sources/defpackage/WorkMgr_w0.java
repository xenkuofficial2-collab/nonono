package defpackage;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import androidx.work.impl.WorkDatabase_Impl;
import java.Ads_io.File;
import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public class WorkMgr_w0 implements Nhu5dH, v1, ga0 {
    public static final fLotV250 yzolvGg = new fLotV250(15);
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ce, code lost:
    
        if (r9 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WorkMgr_w0(yLL1s yll1s, EffectDef_lr lrVar) {
        Object wzlDGD5;
        this.ADIKda = 11;
        WorkMgr_w0 nccOKIk2y = lrVar.nccOKIk2y();
        int i = yll1s.ADIKda;
        if (i < 0) {
            DpV6Uo.ezDzCv6("negative nearestRange.first");
        }
        int min = Math.min(yll1s.AAWjF6fH, nccOKIk2y.AAWjF6fH - 1);
        if (min < i) {
            MnV6U717 mnV6U717 = rtcsBH.f6rOkeW;
            mnV6U717.getClass();
            this.QVd7WzeM = mnV6U717;
            this.ETXmI = new Object[0];
            this.AAWjF6fH = 0;
            return;
        }
        int i2 = (min - i) + 1;
        this.ETXmI = new Object[i2];
        this.AAWjF6fH = i;
        MnV6U717 mnV6U7172 = new MnV6U717(i2);
        vu2EyTO vu2eyto = (vu2EyTO) nccOKIk2y.QVd7WzeM;
        if (i < 0 || i >= nccOKIk2y.AAWjF6fH) {
            StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(i, "Index ", ", size ");
            VqSO4Lt.append(nccOKIk2y.AAWjF6fH);
            DpV6Uo.l844Z(VqSO4Lt.toString());
        }
        if (min < 0 || min >= nccOKIk2y.AAWjF6fH) {
            StringBuilder VqSO4Lt2 = lwH0w.VqSO4Lt(min, "Index ", ", size ");
            VqSO4Lt2.append(nccOKIk2y.AAWjF6fH);
            DpV6Uo.l844Z(VqSO4Lt2.toString());
        }
        if (min < i) {
            DpV6Uo.f6rOkeW("toIndex (" + min + ") should be not smaller than fromIndex (" + i + ')');
        }
        int v1apS = EffectDef_kpF3wsvz.v1apS(i, vu2eyto);
        int i3 = ((zN406eJ0) vu2eyto.ADIKda[v1apS]).f6rOkeW;
        while (i3 <= min) {
            zN406eJ0 zn406ej0 = (zN406eJ0) vu2eyto.ADIKda[v1apS];
            dLG4I key = zn406ej0.ezDzCv6.getKey();
            int i4 = zn406ej0.f6rOkeW;
            int max = Math.max(i, i4);
            int min2 = Math.min(min, (zn406ej0.whjgU + i4) - 1);
            if (max <= min2) {
                while (true) {
                    if (key != null) {
                        wzlDGD5 = key.invoke(Integer.valueOf(max - i4));
                    }
                    wzlDGD5 = new DataModel_WzlDGD5(max);
                    mnV6U7172.pCMOplmOO(max, wzlDGD5);
                    ((Object[]) this.ETXmI)[max - this.AAWjF6fH] = wzlDGD5;
                    max = max != min2 ? max + 1 : max;
                }
            }
            i3 += zn406ej0.whjgU;
            v1apS++;
        }
        this.QVd7WzeM = mnV6U7172;
    }

    public static void AAWjF6fH(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean Ads_z = false;
        while (i <= length) {
            boolean z2 = EffectDef_kpF3wsvz.rDKpR1(str.charAt(!Ads_z ? i : length), 32) <= 0;
            if (Ads_z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                Ads_z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception unused) {
        }
    }

    public static WorkMgr_w0 BeCsUfuE(long j, String str) {
        return new WorkMgr_w0(str, Long.valueOf(j), 2, 20);
    }

    public static WorkMgr_w0 j8bBm6Bc(String str, boolean Ads_z) {
        return new WorkMgr_w0(str, Boolean.valueOf(Ads_z), 1, 20);
    }

    public static final Float whjgU(double d) {
        Float valueOf = Float.valueOf((float) d);
        if (Math.abs(valueOf.floatValue()) > Float.MAX_VALUE) {
            valueOf = null;
        }
        if (valueOf != null) {
            return Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(valueOf.floatValue(), TimelineKeyframeEngine.ezDzCv6, 100.0f));
        }
        return null;
    }

    @Override // defpackage.Nhu5dH
    public RmnVUSP ADIKda(wxsYeFdA7 wxsyefda7, long j) {
        long j2;
        long K9OlLG = wxsyefda7.K9OlLG();
        int min = (int) Math.min(112800L, wxsyefda7.qLct9R1Ik() - K9OlLG);
        xi0 xi0Var = (xi0) this.ETXmI;
        xi0Var.u7AVZt5(min);
        wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, min);
        int i = xi0Var.ezDzCv6;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (true) {
            if (xi0Var.wG8XtF() < 188) {
                j2 = -9223372036854775807L;
                break;
            }
            byte[] bArr = xi0Var.f6rOkeW;
            int i2 = xi0Var.whjgU;
            while (true) {
                if (i2 >= i) {
                    j2 = -9223372036854775807L;
                    break;
                }
                j2 = -9223372036854775807L;
                if (bArr[i2] == 71) {
                    break;
                }
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long u7AVZt5 = EffectDef_FnJjO.u7AVZt5(xi0Var, i2, this.AAWjF6fH);
            if (u7AVZt5 != j2) {
                long ezDzCv6 = ((sn0) this.QVd7WzeM).ezDzCv6(u7AVZt5);
                if (ezDzCv6 > j) {
                    return j5 == j2 ? new RmnVUSP(ezDzCv6, K9OlLG, -1) : new RmnVUSP(-9223372036854775807L, K9OlLG + j4, 0);
                }
                j5 = ezDzCv6;
                long j6 = i2;
                if (100000 + j5 > j) {
                    return new RmnVUSP(-9223372036854775807L, K9OlLG + j6, 0);
                }
                j4 = j6;
            }
            xi0Var.JDp16(i3);
            j3 = i3;
        }
        return j5 != j2 ? new RmnVUSP(j5, K9OlLG + j3, -2) : RmnVUSP.ul9uLJUM;
    }

    public synchronized void DeqBrqJkz(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                ((ArrayList) this.QVd7WzeM).add(bArr);
                ArrayList arrayList = (ArrayList) this.ETXmI;
                int binarySearch = Collections.binarySearch(arrayList, bArr, yzolvGg);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                arrayList.add(binarySearch, bArr);
                this.AAWjF6fH += length;
                synchronized (this) {
                    while (this.AAWjF6fH > 4096) {
                        byte[] bArr2 = (byte[]) ((ArrayList) this.QVd7WzeM).remove(0);
                        ((ArrayList) this.ETXmI).remove(bArr2);
                        this.AAWjF6fH -= bArr2.length;
                    }
                }
            }
        }
    }

    public void ETXmI() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.ETXmI;
        Set entrySet = linkedHashMap.entrySet();
        entrySet.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if (((oKNEx8s4) ((Map.Entry) obj).getValue()).whjgU.f6rOkeW()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((Map.Entry) obj2).getKey());
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            obj3.getClass();
            oKNEx8s4 oknex8s4 = (oKNEx8s4) linkedHashMap.remove(obj3);
            if (oknex8s4 != null) {
                ((dLG4I) this.QVd7WzeM).invoke(oknex8s4.f6rOkeW);
            }
        }
    }

    public void HFMOOd6dn() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.ETXmI;
        Collection values = linkedHashMap.values();
        values.getClass();
        Collection collection = values;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((oKNEx8s4) it.next()).f6rOkeW);
        }
        linkedHashMap.clear();
        dLG4I dlg4i = (dLG4I) this.QVd7WzeM;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dlg4i.invoke(obj);
        }
    }

    public void HyZdy(e9 e9Var) {
        synchronized (this.QVd7WzeM) {
            try {
                Iterator it = ((LinkedList) this.ETXmI).iterator();
                while (it.hasNext()) {
                    e9 e9Var2 = (e9) it.next();
                    h32 h32Var = h32.YjE2wtb2;
                    if (h32Var.pCMOplmOO.HFMOOd6dn().ETXmI()) {
                        if (!h32Var.pCMOplmOO.HFMOOd6dn().yzolvGg() && !e9Var.equals(e9Var2) && e9Var2.VqSO4Lt.equals(e9Var.VqSO4Lt)) {
                            it.remove();
                            return;
                        }
                    } else if (!e9Var.equals(e9Var2) && e9Var2.wZgCypW.equals(e9Var.wZgCypW)) {
                        it.remove();
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized byte[] IexGxNR(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.ETXmI;
            if (i2 >= arrayList.size()) {
                return new byte[i];
            }
            byte[] bArr = (byte[]) arrayList.get(i2);
            int length = bArr.length;
            if (length >= i) {
                this.AAWjF6fH -= length;
                arrayList.remove(i2);
                ((ArrayList) this.QVd7WzeM).remove(bArr);
                return bArr;
            }
            i2++;
        }
    }

    public void JDp16(int i, vcdmTr vcdmtr) {
        int i2 = i & 67108863;
        long[] jArr = (long[]) this.QVd7WzeM;
        int i3 = this.AAWjF6fH;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 67108863) == i2) {
                long j = jArr[i4];
                long j2 = jArr[i4 + 1];
                vcdmtr.l844Z(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
                return;
            }
        }
    }

    public Object K9OlLG(Serializable serializable, OeH2scV0n oeH2scV0n) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.ETXmI;
        oKNEx8s4 oknex8s4 = (oKNEx8s4) linkedHashMap.remove(serializable);
        if (oknex8s4 != null) {
            linkedHashMap.put(serializable, oknex8s4);
            oknex8s4.whjgU.whjgU();
            return oknex8s4.f6rOkeW;
        }
        while (true) {
            Object obj = null;
            if (linkedHashMap.isEmpty() || linkedHashMap.size() < this.AAWjF6fH) {
                break;
            }
            Set entrySet = linkedHashMap.entrySet();
            entrySet.getClass();
            Iterator it = entrySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!((oKNEx8s4) ((Map.Entry) next).getValue()).whjgU.whjgU) {
                    obj = next;
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry == null) {
                Set entrySet2 = linkedHashMap.entrySet();
                entrySet2.getClass();
                Object vMWSEP5G = BVWVeKmIb.vMWSEP5G(entrySet2);
                vMWSEP5G.getClass();
                entry = (Map.Entry) vMWSEP5G;
            }
            linkedHashMap.remove(entry.getKey());
            ((dLG4I) this.QVd7WzeM).invoke(((oKNEx8s4) entry.getValue()).f6rOkeW);
        }
        Object f6rOkeW = oeH2scV0n.f6rOkeW();
        if (f6rOkeW == null) {
            return null;
        }
        g50 g50Var = new g50();
        oKNEx8s4 oknex8s42 = new oKNEx8s4(f6rOkeW, g50Var);
        g50Var.whjgU();
        linkedHashMap.put(serializable, oknex8s42);
        return f6rOkeW;
    }

    public ArrayList LjzdkTaiR() {
        Collection values = ((LinkedHashMap) this.ETXmI).values();
        values.getClass();
        Collection collection = values;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((oKNEx8s4) it.next()).f6rOkeW);
        }
        return arrayList;
    }

    public zN406eJ0 LyrUgTu(int i) {
        if (i < 0 || i >= this.AAWjF6fH) {
            StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(i, "Index ", ", size ");
            VqSO4Lt.append(this.AAWjF6fH);
            DpV6Uo.l844Z(VqSO4Lt.toString());
        }
        zN406eJ0 zn406ej0 = (zN406eJ0) this.ETXmI;
        if (zn406ej0 != null) {
            int i2 = zn406ej0.f6rOkeW;
            if (i < zn406ej0.whjgU + i2 && i2 <= i) {
                return zn406ej0;
            }
        }
        vu2EyTO vu2eyto = (vu2EyTO) this.QVd7WzeM;
        zN406eJ0 zn406ej02 = (zN406eJ0) vu2eyto.ADIKda[EffectDef_kpF3wsvz.v1apS(i, vu2eyto)];
        this.ETXmI = zn406ej02;
        return zn406ej02;
    }

    public r51 NypfFTf(boolean Ads_z) {
        i41 i41Var;
        i41 i41Var2;
        if (Ads_z && (i41Var2 = (i41) this.ETXmI) != null) {
            throw i41Var2.f6rOkeW();
        }
        r51 ezDzCv6 = r51.ezDzCv6(this.AAWjF6fH, (Object[]) this.QVd7WzeM, this);
        if (!Ads_z || (i41Var = (i41) this.ETXmI) == null) {
            return ezDzCv6;
        }
        throw i41Var.f6rOkeW();
    }

    public void Nz1TwXGk(Object obj, Object obj2) {
        int i = this.AAWjF6fH + 1;
        Object[] objArr = (Object[]) this.QVd7WzeM;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.QVd7WzeM = Arrays.copyOf(objArr, a41.ul9uLJUM(length, i2));
        }
        PoseTrack_WFQv2VwP.YjE2wtb2(obj, obj2);
        Object[] objArr2 = (Object[]) this.QVd7WzeM;
        int i3 = this.AAWjF6fH;
        int i4 = i3 + i3;
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        this.AAWjF6fH = i3 + 1;
    }

    public float[] O6GpiiET() {
        return (float[]) this.ETXmI;
    }

    @Override // defpackage.v1
    public byte QVd7WzeM(b2 b2Var, int i) {
        byte[] bArr = (byte[]) this.QVd7WzeM;
        int i2 = i >>> 3;
        if (i2 != this.AAWjF6fH) {
            ((lPmhInb) this.ETXmI).ADIKda(i2, bArr);
            this.AAWjF6fH = i2;
        }
        return (byte) (((b2Var.whjgU(i) ^ bArr[i % 8]) << 24) >> 24);
    }

    @Override // defpackage.v1
    /* renamed from: UgSSdblux */
    public /* bridge */ /* synthetic */ v1 mo6UgSSdblux() {
        return new WorkMgr_w0((lPmhInb) this.ETXmI);
    }

    public int VqSO4Lt(Object obj) {
        MnV6U717 mnV6U717 = (MnV6U717) this.QVd7WzeM;
        int ul9uLJUM = mnV6U717.ul9uLJUM(obj);
        if (ul9uLJUM >= 0) {
            return mnV6U717.ezDzCv6[ul9uLJUM];
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x008a A[EDGE_INSN: B:86:0x008a->B:69:0x008a BREAK  A[LOOP:3: B:48:0x002b->B:70:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void YjE2wtb2(bY81JwVKU by81jwvku, int i, int i2) {
        Set set;
        Iterable iterable;
        TreeMap treeMap;
        boolean Ads_z;
        SQLiteDatabase sQLiteDatabase = by81jwvku.ADIKda;
        UI_ld9AgrP2i ld9agrp2i = (UI_ld9AgrP2i) this.ETXmI;
        OuYkTrt ouYkTrt = (OuYkTrt) this.QVd7WzeM;
        if (ouYkTrt != null) {
            NUDm3ByB nUDm3ByB = ouYkTrt.ul9uLJUM;
            nUDm3ByB.getClass();
            if (i == i2) {
                iterable = iSrlW8ZYG.ADIKda;
            } else {
                boolean z2 = i2 > i;
                ArrayList arrayList = new ArrayList();
                int i3 = i;
                do {
                    if (z2) {
                        if (i3 >= i2) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) nUDm3ByB.f6rOkeW.get(Integer.valueOf(i3));
                        if (treeMap == null) {
                            break;
                        }
                        for (Integer num : z2 ? treeMap.descendingKeySet() : treeMap.keySet()) {
                            if (z2) {
                                int i4 = i3 + 1;
                                num.getClass();
                                int intValue = num.intValue();
                                if (i4 <= intValue && intValue <= i2) {
                                    Object obj = treeMap.get(num);
                                    obj.getClass();
                                    arrayList.add(obj);
                                    i3 = num.intValue();
                                    Ads_z = true;
                                    break;
                                }
                            } else {
                                num.getClass();
                                int intValue2 = num.intValue();
                                if (i2 <= intValue2 && intValue2 < i3) {
                                    Object obj2 = treeMap.get(num);
                                    obj2.getClass();
                                    arrayList.add(obj2);
                                    i3 = num.intValue();
                                    Ads_z = true;
                                    break;
                                    break;
                                }
                            }
                        }
                        Ads_z = false;
                    } else {
                        if (i3 <= i2) {
                            iterable = arrayList;
                            break;
                        }
                        treeMap = (TreeMap) nUDm3ByB.f6rOkeW.get(Integer.valueOf(i3));
                        if (treeMap == null) {
                        }
                    }
                } while (Ads_z);
                iterable = null;
            }
            if (iterable != null) {
                keVpa yzolvGg2 = Timeline_xc1.yzolvGg();
                Cursor QVd7WzeM = by81jwvku.QVd7WzeM(new ka1("SELECT name FROM sqlite_master WHERE type = 'trigger'", 2));
                while (QVd7WzeM.moveToNext()) {
                    try {
                        yzolvGg2.add(QVd7WzeM.getString(0));
                    } finally {
                    }
                }
                QVd7WzeM.close();
                ListIterator listIterator = Timeline_xc1.AAWjF6fH(yzolvGg2).listIterator(0);
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        break;
                    }
                    String str = (String) l3yuamda6.next();
                    str.getClass();
                    if (str.startsWith("room_fts_content_sync_")) {
                        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((boC2Gc9) it.next()).f6rOkeW(by81jwvku);
                }
                qHHFfY4 AAWjF6fH = UI_ld9AgrP2i.AAWjF6fH(by81jwvku);
                if (!AAWjF6fH.f6rOkeW) {
                    MLInfer_w0AmcI.O6GpiiET(AAWjF6fH.whjgU, "Migration didn't properly handle: ");
                    return;
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                    return;
                }
            }
        }
        OuYkTrt ouYkTrt2 = (OuYkTrt) this.QVd7WzeM;
        if (ouYkTrt2 != null) {
            if (!((i <= i2 || !ouYkTrt2.QVd7WzeM) && ouYkTrt2.AAWjF6fH && ((set = ouYkTrt2.ETXmI) == null || !set.contains(Integer.valueOf(i))))) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Dependency`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkTag`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkName`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Preference`");
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) ld9agrp2i.AAWjF6fH;
                List list = workDatabase_Impl.UgSSdblux;
                if (list != null) {
                    int size = list.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ((NksF7) workDatabase_Impl.UgSSdblux.get(i5)).getClass();
                    }
                }
                UI_ld9AgrP2i.pCMOplmOO(by81jwvku);
                return;
            }
        }
        Analytics_xd5R7wH.UgSSdblux(lwH0w.yzolvGg("A migration from ", " to ", i, " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one Ads_of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.", i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void efpUr(bY81JwVKU by81jwvku) {
        boolean Ads_z;
        List list;
        UI_ld9AgrP2i ld9agrp2i = (UI_ld9AgrP2i) this.ETXmI;
        Cursor QVd7WzeM = by81jwvku.QVd7WzeM(new ka1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'", 2));
        try {
            if (QVd7WzeM.moveToFirst()) {
                if (QVd7WzeM.getInt(0) == 0) {
                    Ads_z = true;
                    QVd7WzeM.close();
                    UI_ld9AgrP2i.pCMOplmOO(by81jwvku);
                    if (!Ads_z) {
                        qHHFfY4 AAWjF6fH = UI_ld9AgrP2i.AAWjF6fH(by81jwvku);
                        if (!AAWjF6fH.f6rOkeW) {
                            MLInfer_w0AmcI.O6GpiiET(AAWjF6fH.whjgU, "Pre-packaged database has an invalid schema: ");
                            return;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase = by81jwvku.ADIKda;
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) ld9agrp2i.AAWjF6fH;
                    list = workDatabase_Impl.UgSSdblux;
                    if (list == null) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ((NksF7) workDatabase_Impl.UgSSdblux.get(i)).getClass();
                        }
                        return;
                    }
                    return;
                }
            }
            Ads_z = false;
            QVd7WzeM.close();
            UI_ld9AgrP2i.pCMOplmOO(by81jwvku);
            if (!Ads_z) {
            }
            SQLiteDatabase sQLiteDatabase2 = by81jwvku.ADIKda;
            sQLiteDatabase2.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
            WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) ld9agrp2i.AAWjF6fH;
            list = workDatabase_Impl2.UgSSdblux;
            if (list == null) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                EffectDef_ts0.DeqBrqJkz(QVd7WzeM, th);
                throw th2;
            }
        }
    }

    public void ezDzCv6(int i, WN7Mk0L2 wN7Mk0L2) {
        if (i < 0) {
            DpV6Uo.f6rOkeW("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        zN406eJ0 zn406ej0 = new zN406eJ0(this.AAWjF6fH, i, wN7Mk0L2);
        this.AAWjF6fH += i;
        ((vu2EyTO) this.QVd7WzeM).ezDzCv6(zn406ej0);
    }

    public void f6rOkeW(String str, ArrayList arrayList, double d, double d2, double d3, double d4, boolean Ads_z) {
        int min;
        Object qTFpCLH;
        ArrayList arrayList2 = (ArrayList) this.QVd7WzeM;
        if (arrayList2.size() < 32 && (min = Math.min(256, 512 - this.AAWjF6fH)) > 0 && !arrayList.isEmpty()) {
            List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList, min);
            String pCMOplmOO = lwH0w.pCMOplmOO(arrayList2.size() + 1, "s");
            String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str).toString());
            if (FrFCZD.M2b6zB(DVehOvVpO)) {
                DVehOvVpO = lwH0w.pCMOplmOO(arrayList2.size() + 1, "Spring ");
            }
            String str2 = DVehOvVpO;
            try {
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(tDwmhV29, 10));
                Iterator it = tDwmhV29.iterator();
                while (it.hasNext()) {
                    arrayList3.add((String) ((DataModel_yluye) it.next()).ADIKda);
                }
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(tDwmhV29, 10));
                Iterator it2 = tDwmhV29.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Integer.valueOf(((Number) ((DataModel_yluye) it2.next()).AAWjF6fH).intValue()));
                }
                Float whjgU = whjgU(d * 50.0d);
                float floatValue = whjgU != null ? whjgU.floatValue() : 50.0f;
                Float whjgU2 = whjgU(100.0d * d3);
                float floatValue2 = whjgU2 != null ? whjgU2.floatValue() : 40.0f;
                Float whjgU3 = whjgU(50.0d * d2);
                float f = TimelineKeyframeEngine.ezDzCv6;
                float floatValue3 = whjgU3 != null ? whjgU3.floatValue() : 0.0f;
                float f2 = (float) d4;
                Float valueOf = Float.valueOf(f2);
                if (Math.abs(f2) > Float.MAX_VALUE) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    f = EffectDef_p54LN8d.j8bBm6Bc(valueOf.floatValue(), TimelineKeyframeEngine.ezDzCv6, 20000.0f);
                }
                qTFpCLH = new Z0ijdx5D(pCMOplmOO, str2, arrayList3, arrayList4, floatValue, floatValue2, floatValue3, f, Ads_z, true, 100.0f);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            Z0ijdx5D z0ijdx5D = (Z0ijdx5D) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
            if (z0ijdx5D == null) {
                return;
            }
            List list = z0ijdx5D.ezDzCv6;
            arrayList2.add(z0ijdx5D);
            kD6XDyk.rinpGNjq6(list, (HashSet) this.ETXmI);
            this.AAWjF6fH = list.size() + this.AAWjF6fH;
        }
    }

    public void jFnKp(Set set) {
        if (set instanceof Collection) {
            int size = set.size() + this.AAWjF6fH;
            Object[] objArr = (Object[]) this.QVd7WzeM;
            int length = objArr.length;
            int i = size + size;
            if (i > length) {
                this.QVd7WzeM = Arrays.copyOf(objArr, a41.ul9uLJUM(length, i));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Nz1TwXGk(entry.getKey(), entry.getValue());
        }
    }

    public void kYyJL6z(int i, int i2, int i3, int i4, int i5, int i6, boolean Ads_z, boolean z2) {
        long[] jArr = (long[]) this.QVd7WzeM;
        int i7 = this.AAWjF6fH;
        int Ads_i8 = i7 + 3;
        this.AAWjF6fH = Ads_i8;
        int length = jArr.length;
        if (length <= Ads_i8) {
            int max = Math.max(length * 2, Ads_i8);
            this.QVd7WzeM = Arrays.copyOf(jArr, max);
            this.ETXmI = Arrays.copyOf((long[]) this.ETXmI, max);
        }
        long[] jArr2 = (long[]) this.QVd7WzeM;
        jArr2[i7] = (i2 << 32) | (i3 & 4294967295L);
        jArr2[i7 + 1] = (i4 << 32) | (i5 & 4294967295L);
        int UI_i9 = i6 & 67108863;
        jArr2[i7 + 2] = ((z2 ? 1L : 0L) << 63) | ((Ads_z ? 1L : 0L) << 62) | 2305843009213693952L | (Math.min(0, 511) << 52) | (UI_i9 << 26) | (i & 67108863);
        if (i6 < 0) {
            return;
        }
        for (int i10 = i7 - 3; i10 >= 0; i10 -= 3) {
            int i11 = i10 + 2;
            long j = jArr2[i11];
            if ((((int) j) & 67108863) == UI_i9) {
                jArr2[i11] = (Math.min(i7 - i10, 511) << 52) | (j & (-2301339409586323457L));
                return;
            }
        }
    }

    public int l844Z(int i, byte[] bArr) {
        int i2 = ((this.AAWjF6fH + 3) / 4) * 4;
        long j = i2 + i;
        rQxAQQ rqxaqq = (rQxAQQ) this.QVd7WzeM;
        rQxAQQ.f6rOkeW(j, rqxaqq.l844Z, "file bytes");
        byte[] bArr2 = (byte[]) this.ETXmI;
        if (j > bArr2.length) {
            this.ETXmI = Arrays.copyOf(bArr2, Math.max((int) j, (int) Math.min(bArr2.length * 2, rqxaqq.l844Z)));
        }
        vgE25n5N.UhKhm3qDn(i2, 0, i, bArr, (byte[]) this.ETXmI);
        this.AAWjF6fH = (int) j;
        return i2;
    }

    public Object lfEweIeJ(int i) {
        SparseArray sparseArray = (SparseArray) this.QVd7WzeM;
        if (this.AAWjF6fH == -1) {
            this.AAWjF6fH = 0;
        }
        while (true) {
            int i2 = this.AAWjF6fH;
            if (i2 > 0 && i < sparseArray.keyAt(i2)) {
                this.AAWjF6fH--;
            }
        }
        while (this.AAWjF6fH < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.AAWjF6fH + 1)) {
            this.AAWjF6fH++;
        }
        return sparseArray.valueAt(this.AAWjF6fH);
    }

    public void nccOKIk2y(bY81JwVKU by81jwvku) {
    }

    public r51 nxY6Wnl() {
        return NypfFTf(true);
    }

    public boolean pCMOplmOO(Object obj) {
        obj.getClass();
        Collection values = ((LinkedHashMap) this.ETXmI).values();
        values.getClass();
        Collection collection = values;
        if (collection.isEmpty()) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((oKNEx8s4) it.next()).f6rOkeW == obj) {
                return true;
            }
        }
        return false;
    }

    public Object qLct9R1Ik(int i) {
        Object[] objArr = (Object[]) this.ETXmI;
        int i2 = i - this.AAWjF6fH;
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    public int rDKpR1() {
        int i = this.AAWjF6fH;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    public float[] rGxYDgGQl() {
        return (float[]) this.QVd7WzeM;
    }

    public String rj2oTU() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.AAWjF6fH + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.QVd7WzeM)[i2];
            if (obj instanceof f84bunf) {
                f84bunf f84bunfVar = (f84bunf) obj;
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(f84bunfVar.l844Z(), nFoYqD.UgSSdblux);
                int[] iArr = (int[]) this.ETXmI;
                if (!efpUr) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(f84bunfVar.HFMOOd6dn(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.ETXmI)[i2]);
                    sb.append("]");
                }
            } else if (obj != Graphics_yhKfRoIU.K9OlLG) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public String toString() {
        switch (this.ADIKda) {
            case 6:
                return rj2oTU();
            default:
                return super.toString();
        }
    }

    public boolean u7AVZt5(int i, int i2) {
        double[] dArr = (double[]) this.ETXmI;
        double d = dArr[i];
        double d2 = dArr[i2];
        if (d < d2) {
            return true;
        }
        if (d != d2) {
            return false;
        }
        int[] iArr = (int[]) this.QVd7WzeM;
        return iArr[i] < iArr[i2];
    }

    public Object udFZ2CUi() {
        String str = (String) this.QVd7WzeM;
        Object obj = this.ETXmI;
        rc rcVar = (rc) se.f6rOkeW.get();
        if (rcVar == null) {
            if (se.whjgU.get() == null) {
                return obj;
            }
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        SharedPreferences sharedPreferences = rcVar.f6rOkeW;
        int i = this.AAWjF6fH - 1;
        if (i == 0) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            try {
                return Boolean.valueOf(sharedPreferences.getBoolean(str, booleanValue));
            } catch (ClassCastException unused) {
                return Boolean.valueOf(sharedPreferences.getString(str, String.valueOf(booleanValue)));
            }
        }
        if (i == 1) {
            try {
                return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
            } catch (ClassCastException unused2) {
                return Long.valueOf(sharedPreferences.getInt(str, (int) r3));
            }
        }
        if (i != 2) {
            return sharedPreferences.getString(str, (String) obj);
        }
        try {
            return Double.valueOf(sharedPreferences.getFloat(str, (float) r3));
        } catch (ClassCastException unused3) {
            return Double.valueOf(sharedPreferences.getString(str, String.valueOf(((Double) obj).doubleValue())));
        }
    }

    @Override // defpackage.Nhu5dH
    /* renamed from: ul9uLJUM */
    public void mo306ul9uLJUM() {
        byte[] bArr = to0.whjgU;
        int length = bArr.length;
        ((xi0) this.ETXmI).nccOKIk2y(0, bArr);
    }

    public int v1apS() {
        return this.AAWjF6fH;
    }

    public void vnhhF08tq(e9 e9Var) {
        synchronized (this.QVd7WzeM) {
            try {
                LinkedList linkedList = (LinkedList) this.ETXmI;
                if (linkedList.size() >= 10) {
                    int size = linkedList.size();
                    StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 30);
                    sb.append("Queue Net_is full, current size = ");
                    sb.append(size);
                    String sb2 = sb.toString();
                    int i = s90.whjgU;
                    s90.ezDzCv6(sb2);
                    linkedList.remove(0);
                }
                int i2 = this.AAWjF6fH;
                this.AAWjF6fH = i2 + 1;
                e9Var.ETXmI = i2;
                synchronized (e9Var.HFMOOd6dn) {
                    try {
                        int i3 = e9Var.QVd7WzeM;
                        int i4 = e9Var.ETXmI;
                        int i5 = e9Var.whjgU;
                        if (!e9Var.ul9uLJUM) {
                            i5 = (i4 * i5) + (i3 * e9Var.f6rOkeW);
                        }
                        if (i5 > e9Var.LyrUgTu) {
                            e9Var.LyrUgTu = i5;
                        }
                    } finally {
                    }
                }
                linkedList.add(e9Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void wDcZsq(double d, int i) {
        int i2 = this.AAWjF6fH;
        int[] iArr = (int[]) this.QVd7WzeM;
        if (i2 == iArr.length) {
            this.QVd7WzeM = Arrays.copyOf(iArr, i2 * 2);
            this.ETXmI = Arrays.copyOf((double[]) this.ETXmI, this.AAWjF6fH * 2);
        }
        int[] iArr2 = (int[]) this.QVd7WzeM;
        int i3 = this.AAWjF6fH;
        iArr2[i3] = i;
        ((double[]) this.ETXmI)[i3] = d;
        this.AAWjF6fH = i3 + 1;
        while (i3 > 0) {
            int i4 = (i3 - 1) / 2;
            if (!u7AVZt5(i3, i4)) {
                return;
            }
            int[] iArr3 = (int[]) this.QVd7WzeM;
            int i5 = iArr3[i3];
            iArr3[i3] = iArr3[i4];
            iArr3[i4] = i5;
            double[] dArr = (double[]) this.ETXmI;
            double d2 = dArr[i3];
            dArr[i3] = dArr[i4];
            dArr[i4] = d2;
            i3 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void wG8XtF(bY81JwVKU by81jwvku) {
        boolean Ads_z;
        WorkMgr_toYETLi3w toyetli3w;
        int i = 2;
        Cursor QVd7WzeM = by81jwvku.QVd7WzeM(new ka1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'", i));
        try {
            if (QVd7WzeM.moveToFirst()) {
                if (QVd7WzeM.getInt(0) != 0) {
                    Ads_z = true;
                    QVd7WzeM.close();
                    if (Ads_z) {
                        qHHFfY4 AAWjF6fH = UI_ld9AgrP2i.AAWjF6fH(by81jwvku);
                        if (!AAWjF6fH.f6rOkeW) {
                            MLInfer_w0AmcI.O6GpiiET(AAWjF6fH.whjgU, "Pre-packaged database has an invalid schema: ");
                            return;
                        } else {
                            SQLiteDatabase sQLiteDatabase = by81jwvku.ADIKda;
                            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                            sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                        }
                    } else {
                        QVd7WzeM = by81jwvku.QVd7WzeM(new ka1("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", i));
                        try {
                            String string = QVd7WzeM.moveToFirst() ? QVd7WzeM.getString(0) : null;
                            QVd7WzeM.close();
                            if (!"7d73d21f1bd82c9e5268b6dcf9fde2cb".equals(string) && !"3071c8717539de5d5353f4c8cd59a032".equals(string)) {
                                Analytics_xd5R7wH.UgSSdblux(lwH0w.ETXmI("Room cannot verify the data integrity. Looks like you'UI_ve changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 7d73d21f1bd82c9e5268b6dcf9fde2cb, found: ", string));
                                return;
                            }
                        } finally {
                        }
                    }
                    UI_ld9AgrP2i ld9agrp2i = (UI_ld9AgrP2i) this.ETXmI;
                    ((WorkDatabase_Impl) ld9agrp2i.AAWjF6fH).f6rOkeW = by81jwvku;
                    by81jwvku.ADIKda.execSQL("PRAGMA foreign_keys = ON");
                    toyetli3w = ((WorkDatabase_Impl) ld9agrp2i.AAWjF6fH).ul9uLJUM;
                    toyetli3w.getClass();
                    synchronized (toyetli3w.QVd7WzeM) {
                        if (!toyetli3w.UgSSdblux) {
                            by81jwvku.ADIKda.execSQL("PRAGMA temp_store = MEMORY;");
                            by81jwvku.ADIKda.execSQL("PRAGMA recursive_triggers='ON';");
                            by81jwvku.ADIKda.execSQL("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                            toyetli3w.ezDzCv6(by81jwvku);
                            toyetli3w.HFMOOd6dn = by81jwvku.ezDzCv6("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                            toyetli3w.UgSSdblux = true;
                        }
                    }
                    List list = ((WorkDatabase_Impl) ld9agrp2i.AAWjF6fH).UgSSdblux;
                    if (list != null) {
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            NksF7 nksF7 = (NksF7) ((WorkDatabase_Impl) ld9agrp2i.AAWjF6fH).UgSSdblux.get(i2);
                            nksF7.getClass();
                            by81jwvku.f6rOkeW();
                            try {
                                StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
                                nksF7.f6rOkeW.getClass();
                                sb.append(System.currentTimeMillis() - 86400000);
                                sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                                by81jwvku.ADIKda.execSQL(sb.toString());
                                by81jwvku.ETXmI();
                                by81jwvku.ul9uLJUM();
                            } catch (Throwable th) {
                                by81jwvku.ul9uLJUM();
                                throw th;
                            }
                        }
                    }
                    this.QVd7WzeM = null;
                    return;
                }
            }
            Ads_z = false;
            QVd7WzeM.close();
            if (Ads_z) {
            }
            UI_ld9AgrP2i ld9agrp2i2 = (UI_ld9AgrP2i) this.ETXmI;
            ((WorkDatabase_Impl) ld9agrp2i2.AAWjF6fH).f6rOkeW = by81jwvku;
            by81jwvku.ADIKda.execSQL("PRAGMA foreign_keys = ON");
            toyetli3w = ((WorkDatabase_Impl) ld9agrp2i2.AAWjF6fH).ul9uLJUM;
            toyetli3w.getClass();
            synchronized (toyetli3w.QVd7WzeM) {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo305wZgCypW(Object obj) {
        int i = MLInfer_gw1.OR3ZV9Ue;
        ((w3) obj).vm8bbaTX(this.AAWjF6fH, (d5) this.QVd7WzeM, (d5) this.ETXmI);
    }

    @Override // defpackage.v1
    public b2 yzolvGg(b2 b2Var, int i, int i2) {
        if (i < 0 || i > i2 || i2 > b2Var.f6rOkeW.length) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr = new byte[i2 - i];
        int i3 = 0;
        while (i < i2) {
            bArr[i3] = QVd7WzeM(b2Var, i);
            i++;
            i3++;
        }
        return b2.l844Z(bArr);
    }

    public /* synthetic */ WorkMgr_w0(int i, Object obj) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
    }

    public WorkMgr_w0(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.ADIKda = 23;
        this.AAWjF6fH = i;
        this.ETXmI = str;
        this.QVd7WzeM = arrayList;
    }

    public /* synthetic */ WorkMgr_w0(int i, d5 d5Var, d5 d5Var2) {
        this.ADIKda = 25;
        this.AAWjF6fH = i;
        this.QVd7WzeM = d5Var;
        this.ETXmI = d5Var2;
    }

    public WorkMgr_w0(lPmhInb lpmhinb) {
        this.ADIKda = 17;
        this.AAWjF6fH = -1;
        this.QVd7WzeM = new byte[8];
        this.ETXmI = lpmhinb;
    }

    public /* synthetic */ WorkMgr_w0(Serializable serializable, Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = serializable;
        this.ETXmI = obj;
        this.AAWjF6fH = i;
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public WorkMgr_w0(int i, byte Ads_b) {
        this(4, 24);
        this.ADIKda = i;
        switch (i) {
            case 10:
                this.QVd7WzeM = new vu2EyTO(new zN406eJ0[16]);
                break;
            case 18:
                this.QVd7WzeM = new Object();
                this.ETXmI = new LinkedList();
                break;
            case 24:
                break;
            case 26:
                iz1 iz1Var = iz1.yzolvGg;
                this.QVd7WzeM = new SparseArray();
                this.ETXmI = iz1Var;
                this.AAWjF6fH = -1;
                break;
            default:
                this.QVd7WzeM = new ArrayList();
                this.ETXmI = new ArrayList(64);
                this.AAWjF6fH = 0;
                break;
        }
    }

    public WorkMgr_w0(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        this.ADIKda = 16;
        this.AAWjF6fH = i2;
        this.QVd7WzeM = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.ETXmI = bArr;
    }

    public WorkMgr_w0(int i, sn0 sn0Var) {
        this.ADIKda = 15;
        this.AAWjF6fH = i;
        this.QVd7WzeM = sn0Var;
        this.ETXmI = new xi0();
    }

    public /* synthetic */ WorkMgr_w0(JFQRMx jFQRMx, byte[] bArr) {
        this.ADIKda = 19;
        Objects.requireNonNull(jFQRMx);
        this.ETXmI = jFQRMx;
        this.QVd7WzeM = bArr;
    }

    public WorkMgr_w0(dLG4I dlg4i, int i) {
        this.ADIKda = 8;
        this.AAWjF6fH = 2;
        this.QVd7WzeM = dlg4i;
        this.ETXmI = new LinkedHashMap();
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public WorkMgr_w0(OuYkTrt ouYkTrt, UI_ld9AgrP2i ld9agrp2i) {
        this(20, 13);
        this.ADIKda = 13;
        this.QVd7WzeM = ouYkTrt;
        this.ETXmI = ld9agrp2i;
    }

    public /* synthetic */ WorkMgr_w0(char c, int i) {
        this.ADIKda = i;
    }

    public WorkMgr_w0(Graphics_YAHK1u yAHK1u) {
        this.ADIKda = 9;
        this.QVd7WzeM = new ArrayList();
        this.ETXmI = new HashSet();
    }

    public WorkMgr_w0(int i, int i2) {
        this.ADIKda = i2;
        switch (i2) {
            case 24:
                this.QVd7WzeM = new Object[i + i];
                this.AAWjF6fH = 0;
                break;
            default:
                this.AAWjF6fH = i;
                break;
        }
    }

    public WorkMgr_w0(rQxAQQ rqxaqq) {
        this.ADIKda = 5;
        rqxaqq.getClass();
        this.QVd7WzeM = rqxaqq;
        this.ETXmI = new byte[1024];
    }

    public WorkMgr_w0(int i, float[] fArr, float[] fArr2) {
        this.ADIKda = 4;
        this.QVd7WzeM = fArr;
        this.AAWjF6fH = i;
        this.ETXmI = fArr2;
    }
}
