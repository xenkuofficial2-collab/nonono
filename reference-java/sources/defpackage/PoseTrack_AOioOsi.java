package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_AOioOsi implements WF91rOL2 {
    public boolean AAWjF6fH;
    public Object ADIKda;
    public boolean ETXmI;
    public boolean HFMOOd6dn;
    public final /* synthetic */ dFMsijD K9OlLG;
    public long LyrUgTu;
    public FgFgefi QVd7WzeM;
    public boolean UgSSdblux;
    public final dLG4I ezDzCv6;
    public final int f6rOkeW;
    public WsgP9 l844Z;
    public boolean pCMOplmOO;
    public uj7tU9 ul9uLJUM;
    public long wZgCypW = UlqbpXgZ.f6rOkeW();
    public final UI_un0 whjgU;
    public long yzolvGg;

    public PoseTrack_AOioOsi(dFMsijD dfmsijd, int i, UI_un0 un0Var, dLG4I dlg4i) {
        this.K9OlLG = dfmsijd;
        this.f6rOkeW = i;
        this.whjgU = un0Var;
        this.ezDzCv6 = dlg4i;
    }

    public final void HFMOOd6dn() {
        long wZgCypW;
        long f6rOkeW = UlqbpXgZ.f6rOkeW();
        long j = this.wZgCypW;
        long j2 = Long.MAX_VALUE;
        if (((j - 1) | 1) != Long.MAX_VALUE) {
            wZgCypW = (1 | (f6rOkeW - 1)) == Long.MAX_VALUE ? EffectDef_t4.wZgCypW(f6rOkeW) : EffectDef_t4.wG8XtF(f6rOkeW, j);
        } else if (f6rOkeW == j) {
            int i = c7YK6F.ETXmI;
            wZgCypW = 0;
        } else {
            wZgCypW = c7YK6F.UgSSdblux(EffectDef_t4.wZgCypW(j));
        }
        long j3 = wZgCypW >> 1;
        int i2 = c7YK6F.ETXmI;
        if ((((int) wZgCypW) & 1) == 0) {
            j2 = j3;
        } else if (j3 <= 9223372036854L) {
            j2 = j3 < -9223372036854L ? Long.MIN_VALUE : j3 * 1000000;
        }
        this.LyrUgTu = j2;
        long j4 = this.yzolvGg - j2;
        this.yzolvGg = j4;
        this.wZgCypW = f6rOkeW;
        EffectDef_lr.UhKhm3qDn(j4, "compose:lazy:prefetch:available_time_nanos");
    }

    public final boolean UgSSdblux(long j, long j2) {
        if (this.ETXmI) {
            j2 = 0;
        }
        return j > j2;
    }

    @Override // defpackage.WF91rOL2
    public final void cancel() {
        if (this.HFMOOd6dn) {
            return;
        }
        this.HFMOOd6dn = true;
        whjgU();
    }

    public final boolean ezDzCv6(BJJ4CtOA bJJ4CtOA) {
        boolean ul9uLJUM;
        if (!this.K9OlLG.ADIKda) {
            return false;
        }
        if (this.ETXmI) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                ul9uLJUM = ul9uLJUM(bJJ4CtOA);
            } finally {
                Trace.endSection();
            }
        } else {
            ul9uLJUM = ul9uLJUM(bJJ4CtOA);
        }
        EffectDef_lr.UhKhm3qDn(-1L, "compose:lazy:prefetch:execute:item");
        return ul9uLJUM;
    }

    @Override // defpackage.WF91rOL2
    public final void f6rOkeW() {
        this.ETXmI = true;
    }

    public final boolean l844Z() {
        return this.pCMOplmOO;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.f6rOkeW);
        sb.append(", constraints = ");
        sb.append(this.ul9uLJUM);
        sb.append(", isComposed = ");
        sb.append(l844Z());
        sb.append(", isMeasured = ");
        sb.append(this.UgSSdblux);
        sb.append(", isCanceled = ");
        return x81uH1X.K9OlLG(sb, this.HFMOOd6dn, " }");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0156, code lost:
    
        if (l844Z() == false) goto L156;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ul9uLJUM(BJJ4CtOA bJJ4CtOA) {
        List list;
        FgFgefi fgFgefi;
        int i = this.f6rOkeW;
        long j = i;
        EffectDef_lr.UhKhm3qDn(j, "compose:lazy:prefetch:execute:item");
        dFMsijD dfmsijd = this.K9OlLG;
        prLbgvk prlbgvk = (prLbgvk) ((Gq6OQX) dfmsijd.AAWjF6fH).whjgU.f6rOkeW();
        if (!this.HFMOOd6dn) {
            int f6rOkeW = prlbgvk.f6rOkeW();
            if (i >= 0 && i < f6rOkeW) {
                Object ezDzCv6 = prlbgvk.ezDzCv6(i);
                Object obj = this.ADIKda;
                if (obj != null && !ezDzCv6.equals(obj)) {
                    whjgU();
                    return false;
                }
                Object ul9uLJUM = prlbgvk.ul9uLJUM(i);
                UI_un0 un0Var = this.whjgU;
                r6WaGk r6wagk = (r6WaGk) un0Var.ETXmI;
                if (un0Var.QVd7WzeM != ul9uLJUM || r6wagk == null) {
                    J0ipPBO j0ipPBO = (J0ipPBO) un0Var.AAWjF6fH;
                    Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(ul9uLJUM);
                    Object obj2 = HFMOOd6dn;
                    if (HFMOOd6dn == null) {
                        r6WaGk r6wagk2 = new r6WaGk();
                        r6wagk2.ul9uLJUM = -1;
                        j0ipPBO.yzolvGg(ul9uLJUM, r6wagk2);
                        obj2 = r6wagk2;
                    }
                    r6wagk = (r6WaGk) obj2;
                    un0Var.QVd7WzeM = ul9uLJUM;
                    un0Var.ETXmI = r6wagk;
                }
                l844Z();
                long f6rOkeW2 = bJJ4CtOA.f6rOkeW();
                this.yzolvGg = f6rOkeW2;
                this.wZgCypW = UlqbpXgZ.f6rOkeW();
                this.LyrUgTu = 0L;
                EffectDef_lr.UhKhm3qDn(f6rOkeW2, "compose:lazy:prefetch:available_time_nanos");
                if (!l844Z()) {
                    if (UgSSdblux(this.yzolvGg, r6wagk.f6rOkeW)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            if (this.l844Z != null) {
                                DpV6Uo.f6rOkeW("Request was already composed!");
                            }
                            HZG6iE9 f6rOkeW3 = ((Gq6OQX) dfmsijd.AAWjF6fH).f6rOkeW(ezDzCv6, i, ul9uLJUM);
                            this.ADIKda = ezDzCv6;
                            PoseTrack_U0mTbV f6rOkeW4 = ((PoseTrack_dlRYbzBTh) dfmsijd.QVd7WzeM).f6rOkeW();
                            MKA2OqNGg mKA2OqNGg = f6rOkeW4.ADIKda;
                            if (mKA2OqNGg.Nz1TwXGk()) {
                                f6rOkeW4.l844Z();
                                if (!f6rOkeW4.wZgCypW.ezDzCv6(ezDzCv6)) {
                                    f6rOkeW4.rGxYDgGQl.QVd7WzeM(ezDzCv6);
                                    J0ipPBO j0ipPBO2 = f6rOkeW4.qLct9R1Ik;
                                    Object HFMOOd6dn2 = j0ipPBO2.HFMOOd6dn(ezDzCv6);
                                    if (HFMOOd6dn2 == null) {
                                        HFMOOd6dn2 = f6rOkeW4.ADIKda(ezDzCv6);
                                        if (HFMOOd6dn2 != null) {
                                            int QVd7WzeM = ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.wZgCypW()).AAWjF6fH).QVd7WzeM(HFMOOd6dn2);
                                            int i2 = ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.wZgCypW()).AAWjF6fH).QVd7WzeM;
                                            mKA2OqNGg.kYyJL6z = true;
                                            mKA2OqNGg.HyZdy(QVd7WzeM, i2, 1);
                                            mKA2OqNGg.kYyJL6z = false;
                                            f6rOkeW4.LjzdkTaiR++;
                                        } else {
                                            int i3 = ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.wZgCypW()).AAWjF6fH).QVd7WzeM;
                                            MKA2OqNGg mKA2OqNGg2 = new MKA2OqNGg(2);
                                            mKA2OqNGg.kYyJL6z = true;
                                            mKA2OqNGg.wG8XtF(i3, mKA2OqNGg2);
                                            mKA2OqNGg.kYyJL6z = false;
                                            f6rOkeW4.LjzdkTaiR++;
                                            HFMOOd6dn2 = mKA2OqNGg2;
                                        }
                                        j0ipPBO2.yzolvGg(ezDzCv6, HFMOOd6dn2);
                                    }
                                    f6rOkeW4.pCMOplmOO((MKA2OqNGg) HFMOOd6dn2, ezDzCv6, false, f6rOkeW3);
                                }
                            }
                            this.l844Z = !mKA2OqNGg.Nz1TwXGk() ? new JjLGNV() : new PoseTrack_wJheBw(f6rOkeW4, ezDzCv6);
                            this.pCMOplmOO = true;
                            Trace.endSection();
                            HFMOOd6dn();
                            r6wagk.f6rOkeW = r6WaGk.f6rOkeW(this.LyrUgTu, r6wagk.f6rOkeW);
                        } finally {
                        }
                    }
                }
                int i4 = 3;
                if (!this.AAWjF6fH) {
                    if (this.yzolvGg > 0) {
                        Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                        try {
                            WsgP9 wsgP9 = this.l844Z;
                            if (wsgP9 != null) {
                                DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                                wsgP9.ul9uLJUM(new vrjPa5r(i4, eyVXRY));
                                List list2 = (List) eyVXRY.ADIKda;
                                if (list2 != null) {
                                    fgFgefi = new FgFgefi(this, list2);
                                    this.QVd7WzeM = fgFgefi;
                                    this.AAWjF6fH = true;
                                }
                            } else {
                                DpV6Uo.whjgU("Should precompose before resolving nested prefetch states");
                                Analytics_xd5R7wH.AAWjF6fH();
                            }
                            fgFgefi = null;
                            this.QVd7WzeM = fgFgefi;
                            this.AAWjF6fH = true;
                        } finally {
                        }
                    }
                    return true;
                }
                FgFgefi fgFgefi2 = this.QVd7WzeM;
                if (fgFgefi2 != null) {
                    int i5 = r6wagk.ul9uLJUM;
                    boolean Ads_z = this.ETXmI;
                    List[] listArr = fgFgefi2.whjgU;
                    int i6 = fgFgefi2.ezDzCv6;
                    List list3 = fgFgefi2.f6rOkeW;
                    if (i6 < list3.size()) {
                        if (fgFgefi2.UgSSdblux.HFMOOd6dn) {
                            DpV6Uo.ezDzCv6("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list3.size();
                            for (int i7 = 0; i7 < size; i7++) {
                                ((PoseTrack_mLnolHr) list3.get(i7)).ul9uLJUM = i5;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (fgFgefi2.ezDzCv6 < list3.size()) {
                                try {
                                    if (listArr[fgFgefi2.ezDzCv6] == null) {
                                        if (bJJ4CtOA.f6rOkeW() <= 0) {
                                            return true;
                                        }
                                        int Ads_i8 = fgFgefi2.ezDzCv6;
                                        PoseTrack_mLnolHr mlnolhr = (PoseTrack_mLnolHr) list3.get(Ads_i8);
                                        dLG4I dlg4i = mlnolhr.f6rOkeW;
                                        if (dlg4i == null) {
                                            list = iSrlW8ZYG.ADIKda;
                                        } else {
                                            YwQUeZ ywQUeZ = new YwQUeZ(mlnolhr, mlnolhr.ul9uLJUM);
                                            dlg4i.invoke(ywQUeZ);
                                            ArrayList arrayList = ywQUeZ.whjgU;
                                            mlnolhr.UgSSdblux = arrayList.size();
                                            list = arrayList;
                                        }
                                        listArr[Ads_i8] = list;
                                    }
                                    List list4 = listArr[fgFgefi2.ezDzCv6];
                                    list4.getClass();
                                    while (fgFgefi2.ul9uLJUM < list4.size()) {
                                        PoseTrack_AOioOsi aOioOsi = (PoseTrack_AOioOsi) list4.get(fgFgefi2.ul9uLJUM);
                                        if (Ads_z) {
                                            PoseTrack_AOioOsi aOioOsi2 = aOioOsi != null ? aOioOsi : null;
                                            if (aOioOsi2 != null) {
                                                aOioOsi2.ETXmI = true;
                                            }
                                        }
                                        fgFgefi2.l844Z = true;
                                        if (aOioOsi.ezDzCv6(bJJ4CtOA)) {
                                            return true;
                                        }
                                        fgFgefi2.ul9uLJUM++;
                                    }
                                    fgFgefi2.ul9uLJUM = 0;
                                    fgFgefi2.ezDzCv6++;
                                } finally {
                                }
                            }
                        } finally {
                        }
                    }
                }
                FgFgefi fgFgefi3 = this.QVd7WzeM;
                if (fgFgefi3 != null && fgFgefi3.l844Z) {
                    HFMOOd6dn();
                    EffectDef_lr.UhKhm3qDn(j, "compose:lazy:prefetch:execute:item");
                    FgFgefi fgFgefi4 = this.QVd7WzeM;
                    if (fgFgefi4 != null) {
                        fgFgefi4.l844Z = false;
                    }
                }
                uj7tU9 uj7tu9 = this.ul9uLJUM;
                if (!this.UgSSdblux && uj7tu9 != null) {
                    if (UgSSdblux(this.yzolvGg, r6wagk.ezDzCv6)) {
                        Trace.beginSection("compose:lazy:prefetch:measure");
                        try {
                            long j2 = uj7tu9.f6rOkeW;
                            if (this.HFMOOd6dn) {
                                DpV6Uo.f6rOkeW("Callers should check whether the request Net_is still valid before calling performMeasure()");
                            }
                            if (this.UgSSdblux) {
                                DpV6Uo.f6rOkeW("Request was already measured!");
                            }
                            this.UgSSdblux = true;
                            WsgP9 wsgP92 = this.l844Z;
                            if (wsgP92 != null) {
                                int whjgU = wsgP92.whjgU();
                                for (int UI_i9 = 0; UI_i9 < whjgU; UI_i9++) {
                                    wsgP92.l844Z(UI_i9, j2);
                                }
                            } else {
                                DpV6Uo.whjgU("performComposition() must be called before performMeasure()");
                                Analytics_xd5R7wH.AAWjF6fH();
                            }
                            Trace.endSection();
                            HFMOOd6dn();
                            r6wagk.ezDzCv6 = r6WaGk.f6rOkeW(this.LyrUgTu, r6wagk.ezDzCv6);
                            dLG4I dlg4i2 = this.ezDzCv6;
                            if (dlg4i2 != null) {
                                dlg4i2.invoke(this);
                            }
                        } finally {
                        }
                    }
                    return true;
                }
                FgFgefi fgFgefi5 = this.QVd7WzeM;
                if (!this.UgSSdblux || !this.AAWjF6fH || fgFgefi5 == null) {
                    return false;
                }
                List list5 = fgFgefi5.f6rOkeW;
                int size2 = list5.size();
                int i10 = Integer.MAX_VALUE;
                for (int i11 = 0; i11 < size2; i11++) {
                    i10 = Math.min(i10, ((PoseTrack_mLnolHr) list5.get(i11)).l844Z);
                }
                if (i10 == Integer.MAX_VALUE) {
                    i10 = 0;
                }
                int i12 = r6wagk.ul9uLJUM;
                r6wagk.ul9uLJUM = i12 == -1 ? i10 : ((i12 * 3) + i10) / 4;
                int size3 = list5.size();
                int i13 = Integer.MAX_VALUE;
                for (int i14 = 0; i14 < size3; i14++) {
                    i13 = Math.min(i13, ((PoseTrack_mLnolHr) list5.get(i14)).UgSSdblux);
                }
                if (i13 == Integer.MAX_VALUE) {
                    i13 = 0;
                }
                if (i13 >= i10) {
                    return false;
                }
                r6wagk.ezDzCv6 = 0L;
                return false;
            }
        }
        whjgU();
        return false;
    }

    public final void whjgU() {
        WsgP9 wsgP9 = this.l844Z;
        if (wsgP9 != null) {
            wsgP9.f6rOkeW();
        }
        this.l844Z = null;
        this.QVd7WzeM = null;
    }
}
