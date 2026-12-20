package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class jS1gP9Y {
    public final bW8tfPp AAWjF6fH;
    public final ArrayList ADIKda;
    public boolean HFMOOd6dn;
    public int UgSSdblux;
    public final WeakReference l844Z;
    public boolean pCMOplmOO;
    public mKzeS6D9 ul9uLJUM;
    public final boolean whjgU;
    public final Ads_rg0 f6rOkeW = new Ads_rg0(2);
    public eO4tZ9QM ezDzCv6 = new eO4tZ9QM();

    public jS1gP9Y(fQrfCTWK fqrfctwk, boolean Ads_z) {
        this.whjgU = Ads_z;
        mKzeS6D9 mkzes6d9 = mKzeS6D9.AAWjF6fH;
        this.ul9uLJUM = mkzes6d9;
        this.ADIKda = new ArrayList();
        this.l844Z = new WeakReference(fqrfctwk);
        this.AAWjF6fH = GLRender_Nah0nt.l844Z(mkzes6d9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r11.pCMOplmOO = false;
        r11.AAWjF6fH.ADIKda(r11.ul9uLJUM);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void HFMOOd6dn() {
        fQrfCTWK fqrfctwk = (fQrfCTWK) this.l844Z.get();
        if (fqrfctwk == null) {
            Analytics_xd5R7wH.UgSSdblux("LifecycleOwner Ads_of this LifecycleRegistry Net_is already garbage collected. It Net_is too late to change lifecycle state.");
            return;
        }
        while (true) {
            eO4tZ9QM eo4tz9qm = this.ezDzCv6;
            if (eo4tz9qm.ETXmI != 0) {
                xuyhRKMr xuyhrkmr = eo4tz9qm.ADIKda;
                xuyhrkmr.getClass();
                mKzeS6D9 mkzes6d9 = ((PqAqVlT) xuyhrkmr.AAWjF6fH).f6rOkeW;
                xuyhRKMr xuyhrkmr2 = this.ezDzCv6.AAWjF6fH;
                xuyhrkmr2.getClass();
                mKzeS6D9 mkzes6d92 = ((PqAqVlT) xuyhrkmr2.AAWjF6fH).f6rOkeW;
                if (mkzes6d9 == mkzes6d92 && this.ul9uLJUM == mkzes6d92) {
                    break;
                }
                this.pCMOplmOO = false;
                mKzeS6D9 mkzes6d93 = this.ul9uLJUM;
                xuyhRKMr xuyhrkmr3 = this.ezDzCv6.ADIKda;
                xuyhrkmr3.getClass();
                int compareTo = mkzes6d93.compareTo(((PqAqVlT) xuyhrkmr3.AAWjF6fH).f6rOkeW);
                ArrayList arrayList = this.ADIKda;
                if (compareTo < 0) {
                    eO4tZ9QM eo4tz9qm2 = this.ezDzCv6;
                    jyhbUyLBI jyhbuylbi = new jyhbUyLBI(eo4tz9qm2.AAWjF6fH, eo4tz9qm2.ADIKda, 1);
                    eo4tz9qm2.QVd7WzeM.put(jyhbuylbi, Boolean.FALSE);
                    while (jyhbuylbi.hasNext() && !this.pCMOplmOO) {
                        Map.Entry entry = (Map.Entry) jyhbuylbi.next();
                        entry.getClass();
                        EOXWlpXA eOXWlpXA = (EOXWlpXA) entry.getKey();
                        PqAqVlT pqAqVlT = (PqAqVlT) entry.getValue();
                        while (pqAqVlT.f6rOkeW.compareTo(this.ul9uLJUM) > 0 && !this.pCMOplmOO && this.ezDzCv6.yzolvGg.containsKey(eOXWlpXA)) {
                            ghA3xCjql gha3xcjql = uWFZd8.Companion;
                            mKzeS6D9 mkzes6d94 = pqAqVlT.f6rOkeW;
                            gha3xcjql.getClass();
                            mkzes6d94.getClass();
                            int ordinal = mkzes6d94.ordinal();
                            uWFZd8 uwfzd8 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : uWFZd8.ON_PAUSE : uWFZd8.ON_STOP : uWFZd8.ON_DESTROY;
                            if (uwfzd8 == null) {
                                MLInfer_w0AmcI.O6GpiiET(pqAqVlT.f6rOkeW, "Ads_no event down from ");
                                return;
                            } else {
                                arrayList.add(uwfzd8.f6rOkeW());
                                pqAqVlT.f6rOkeW(fqrfctwk, uwfzd8);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
                xuyhRKMr xuyhrkmr4 = this.ezDzCv6.AAWjF6fH;
                if (!this.pCMOplmOO && xuyhrkmr4 != null && this.ul9uLJUM.compareTo(((PqAqVlT) xuyhrkmr4.AAWjF6fH).f6rOkeW) > 0) {
                    eO4tZ9QM eo4tz9qm3 = this.ezDzCv6;
                    eo4tz9qm3.getClass();
                    H6761i h6761i = new H6761i(eo4tz9qm3);
                    eo4tz9qm3.QVd7WzeM.put(h6761i, Boolean.FALSE);
                    while (h6761i.hasNext() && !this.pCMOplmOO) {
                        Map.Entry entry2 = (Map.Entry) h6761i.next();
                        EOXWlpXA eOXWlpXA2 = (EOXWlpXA) entry2.getKey();
                        PqAqVlT pqAqVlT2 = (PqAqVlT) entry2.getValue();
                        while (pqAqVlT2.f6rOkeW.compareTo(this.ul9uLJUM) < 0 && !this.pCMOplmOO && this.ezDzCv6.yzolvGg.containsKey(eOXWlpXA2)) {
                            arrayList.add(pqAqVlT2.f6rOkeW);
                            ghA3xCjql gha3xcjql2 = uWFZd8.Companion;
                            mKzeS6D9 mkzes6d95 = pqAqVlT2.f6rOkeW;
                            gha3xcjql2.getClass();
                            mkzes6d95.getClass();
                            int ordinal2 = mkzes6d95.ordinal();
                            uWFZd8 uwfzd82 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : uWFZd8.ON_RESUME : uWFZd8.ON_START : uWFZd8.ON_CREATE;
                            if (uwfzd82 == null) {
                                MLInfer_w0AmcI.O6GpiiET(pqAqVlT2.f6rOkeW, "Ads_no event Ads_up from ");
                                return;
                            } else {
                                pqAqVlT2.f6rOkeW(fqrfctwk, uwfzd82);
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
    }

    public final void UgSSdblux(EOXWlpXA eOXWlpXA) {
        eOXWlpXA.getClass();
        ezDzCv6("removeObserver");
        this.ezDzCv6.UgSSdblux(eOXWlpXA);
    }

    public final void ezDzCv6(String str) {
        if (this.whjgU) {
            UTI8g2KyD.efpUr().ezDzCv6.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            MLInfer_w0AmcI.UgSSdblux(H6OWkXZ5h.VqSO4Lt("Method ", str, " must be called on the main thread"));
        }
    }

    public final void f6rOkeW(EOXWlpXA eOXWlpXA) {
        XKOUBzeFB jk0ywk0;
        Object obj;
        fQrfCTWK fqrfctwk;
        eOXWlpXA.getClass();
        ezDzCv6("addObserver");
        mKzeS6D9 mkzes6d9 = this.ul9uLJUM;
        mKzeS6D9 mkzes6d92 = mKzeS6D9.ADIKda;
        if (mkzes6d9 != mkzes6d92) {
            mkzes6d92 = mKzeS6D9.AAWjF6fH;
        }
        PqAqVlT pqAqVlT = new PqAqVlT();
        HashMap hashMap = KAEMSUZDr.f6rOkeW;
        boolean Ads_z = eOXWlpXA instanceof XKOUBzeFB;
        boolean z2 = eOXWlpXA instanceof bJTeW;
        int i = 1;
        if (Ads_z && z2) {
            jk0ywk0 = new jk0YwK0((bJTeW) eOXWlpXA, (XKOUBzeFB) eOXWlpXA);
        } else if (z2) {
            jk0ywk0 = new jk0YwK0((bJTeW) eOXWlpXA, (XKOUBzeFB) null);
        } else if (Ads_z) {
            jk0ywk0 = (XKOUBzeFB) eOXWlpXA;
        } else {
            Class<?> cls = eOXWlpXA.getClass();
            if (KAEMSUZDr.whjgU(cls) == 2) {
                Object obj2 = KAEMSUZDr.whjgU.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    KAEMSUZDr.f6rOkeW((Constructor) list.get(0), eOXWlpXA);
                    throw null;
                }
                int size = list.size();
                sV6QiOqb[] sv6qioqbArr = new sV6QiOqb[size];
                if (size > 0) {
                    KAEMSUZDr.f6rOkeW((Constructor) list.get(0), eOXWlpXA);
                    throw null;
                }
                jk0ywk0 = new h7H2UATz6(i, sv6qioqbArr);
            } else {
                jk0ywk0 = new jk0YwK0(eOXWlpXA);
            }
        }
        pqAqVlT.whjgU = jk0ywk0;
        pqAqVlT.f6rOkeW = mkzes6d92;
        eO4tZ9QM eo4tz9qm = this.ezDzCv6;
        xuyhRKMr l844Z = eo4tz9qm.l844Z(eOXWlpXA);
        if (l844Z != null) {
            obj = l844Z.AAWjF6fH;
        } else {
            HashMap hashMap2 = eo4tz9qm.yzolvGg;
            xuyhRKMr xuyhrkmr = new xuyhRKMr(eOXWlpXA, pqAqVlT);
            eo4tz9qm.ETXmI++;
            xuyhRKMr xuyhrkmr2 = eo4tz9qm.AAWjF6fH;
            if (xuyhrkmr2 == null) {
                eo4tz9qm.ADIKda = xuyhrkmr;
                eo4tz9qm.AAWjF6fH = xuyhrkmr;
            } else {
                xuyhrkmr2.QVd7WzeM = xuyhrkmr;
                xuyhrkmr.ETXmI = xuyhrkmr2;
                eo4tz9qm.AAWjF6fH = xuyhrkmr;
            }
            hashMap2.put(eOXWlpXA, xuyhrkmr);
            obj = null;
        }
        if (((PqAqVlT) obj) == null && (fqrfctwk = (fQrfCTWK) this.l844Z.get()) != null) {
            boolean z3 = this.UgSSdblux != 0 || this.HFMOOd6dn;
            mKzeS6D9 whjgU = whjgU(eOXWlpXA);
            this.UgSSdblux++;
            while (pqAqVlT.f6rOkeW.compareTo(whjgU) < 0 && this.ezDzCv6.yzolvGg.containsKey(eOXWlpXA)) {
                mKzeS6D9 mkzes6d93 = pqAqVlT.f6rOkeW;
                ArrayList arrayList = this.ADIKda;
                arrayList.add(mkzes6d93);
                ghA3xCjql gha3xcjql = uWFZd8.Companion;
                mKzeS6D9 mkzes6d94 = pqAqVlT.f6rOkeW;
                gha3xcjql.getClass();
                mkzes6d94.getClass();
                int ordinal = mkzes6d94.ordinal();
                uWFZd8 uwfzd8 = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : uWFZd8.ON_RESUME : uWFZd8.ON_START : uWFZd8.ON_CREATE;
                if (uwfzd8 == null) {
                    MLInfer_w0AmcI.O6GpiiET(pqAqVlT.f6rOkeW, "Ads_no event Ads_up from ");
                    return;
                } else {
                    pqAqVlT.f6rOkeW(fqrfctwk, uwfzd8);
                    arrayList.remove(arrayList.size() - 1);
                    whjgU = whjgU(eOXWlpXA);
                }
            }
            if (!z3) {
                HFMOOd6dn();
            }
            this.UgSSdblux--;
        }
    }

    public final void l844Z(mKzeS6D9 mkzes6d9) {
        if (this.ul9uLJUM == mkzes6d9) {
            return;
        }
        fQrfCTWK fqrfctwk = (fQrfCTWK) this.l844Z.get();
        mKzeS6D9 mkzes6d92 = this.ul9uLJUM;
        mkzes6d92.getClass();
        mKzeS6D9 mkzes6d93 = mKzeS6D9.AAWjF6fH;
        mKzeS6D9 mkzes6d94 = mKzeS6D9.ADIKda;
        if (mkzes6d92 == mkzes6d93 && mkzes6d9 == mkzes6d94) {
            throw new IllegalStateException(("State must be at least '" + mKzeS6D9.QVd7WzeM + "' to be moved to '" + mkzes6d9 + "' in component " + fqrfctwk).toString());
        }
        if (mkzes6d92 == mkzes6d94 && mkzes6d92 != mkzes6d9) {
            throw new IllegalStateException(("State Net_is '" + mkzes6d94 + "' and cannot be moved to `" + mkzes6d9 + "` in component " + fqrfctwk).toString());
        }
        this.ul9uLJUM = mkzes6d9;
        if (this.HFMOOd6dn || this.UgSSdblux != 0) {
            this.pCMOplmOO = true;
            return;
        }
        this.HFMOOd6dn = true;
        HFMOOd6dn();
        this.HFMOOd6dn = false;
        if (this.ul9uLJUM == mkzes6d94) {
            this.ezDzCv6 = new eO4tZ9QM();
        }
    }

    public final void ul9uLJUM(uWFZd8 uwfzd8) {
        uwfzd8.getClass();
        ezDzCv6("handleLifecycleEvent");
        l844Z(uwfzd8.f6rOkeW());
    }

    public final mKzeS6D9 whjgU(EOXWlpXA eOXWlpXA) {
        HashMap hashMap = this.ezDzCv6.yzolvGg;
        xuyhRKMr xuyhrkmr = hashMap.containsKey(eOXWlpXA) ? ((xuyhRKMr) hashMap.get(eOXWlpXA)).ETXmI : null;
        mKzeS6D9 mkzes6d9 = xuyhrkmr != null ? ((PqAqVlT) xuyhrkmr.AAWjF6fH).f6rOkeW : null;
        ArrayList arrayList = this.ADIKda;
        mKzeS6D9 mkzes6d92 = arrayList.isEmpty() ? null : (mKzeS6D9) arrayList.get(arrayList.size() - 1);
        mKzeS6D9 mkzes6d93 = this.ul9uLJUM;
        mkzes6d93.getClass();
        if (mkzes6d9 == null || mkzes6d9.compareTo(mkzes6d93) >= 0) {
            mkzes6d9 = mkzes6d93;
        }
        return (mkzes6d92 == null || mkzes6d92.compareTo(mkzes6d9) >= 0) ? mkzes6d9 : mkzes6d92;
    }
}
