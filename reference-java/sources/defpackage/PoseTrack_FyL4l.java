package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class PoseTrack_FyL4l extends jzU7eHT {
    public final ArrayList AAWjF6fH;
    public final ArrayList ADIKda;
    public final Analytics_xm ETXmI;
    public Kbp5XgXS7 HFMOOd6dn;
    public LinkedHashSet K9OlLG;
    public final URTwCe9Pt LjzdkTaiR;
    public final J0ipPBO LyrUgTu;
    public final GLRender_lv1 O6GpiiET;
    public final J0ipPBO QVd7WzeM;
    public List UgSSdblux;
    public PoseTrack_fPHcPXCO VqSO4Lt;
    public lbPc7RGt0 ezDzCv6;
    public final VUMkWm0 f6rOkeW;
    public final Graphics_gYOzq72AO kYyJL6z;
    public final ArrayList l844Z;
    public final vu2EyTO pCMOplmOO;
    public GLRender_qv0 qLct9R1Ik;
    public final bW8tfPp rGxYDgGQl;
    public boolean rj2oTU;
    public Throwable ul9uLJUM;
    public final ZArS6CTfJ v1apS;
    public ArrayList wZgCypW;
    public final Object whjgU;
    public final J0ipPBO yzolvGg;
    public static final bW8tfPp u7AVZt5 = GLRender_Nah0nt.l844Z(KHgslc.ETXmI);
    public static final AtomicReference nccOKIk2y = new AtomicReference(Boolean.FALSE);

    public PoseTrack_FyL4l(URTwCe9Pt uRTwCe9Pt) {
        VUMkWm0 vUMkWm0 = new VUMkWm0(new GLRender_N2FX9(17, this));
        this.f6rOkeW = vUMkWm0;
        this.whjgU = new Object();
        this.l844Z = new ArrayList();
        this.HFMOOd6dn = new Kbp5XgXS7();
        this.pCMOplmOO = new vu2EyTO(new PoseTrack_tjtcvTYgF[16]);
        this.ADIKda = new ArrayList();
        this.AAWjF6fH = new ArrayList();
        this.QVd7WzeM = new J0ipPBO();
        this.ETXmI = new Analytics_xm(7);
        this.yzolvGg = new J0ipPBO();
        this.LyrUgTu = new J0ipPBO();
        this.rGxYDgGQl = GLRender_Nah0nt.l844Z(a8tcdL.QVd7WzeM);
        this.O6GpiiET = new GLRender_lv1(24, (byte) 0);
        ZArS6CTfJ zArS6CTfJ = new ZArS6CTfJ((lbPc7RGt0) uRTwCe9Pt.O6GpiiET(Graphics_k91.VqSO4Lt));
        zArS6CTfJ.ETXmI(new PoseTrack_XWtVkYo(7, this));
        this.v1apS = zArS6CTfJ;
        this.LjzdkTaiR = uRTwCe9Pt.rGxYDgGQl(vUMkWm0).rGxYDgGQl(zArS6CTfJ);
        this.kYyJL6z = new Graphics_gYOzq72AO(5);
    }

    public static void O6GpiiET(PoseTrack_aFXv5A afxv5a) {
        try {
            if (afxv5a.LjzdkTaiR() instanceof y48ZQbJL) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            afxv5a.ezDzCv6();
        }
    }

    public static final void wG8XtF(ArrayList arrayList, PoseTrack_FyL4l fyL4l, PoseTrack_tjtcvTYgF tjtcvtygf) {
        arrayList.clear();
        synchronized (fyL4l.whjgU) {
            Iterator it = fyL4l.AAWjF6fH.iterator();
            if (it.hasNext()) {
                ((duCqq6jce) it.next()).getClass();
                throw null;
            }
        }
    }

    @Override // defpackage.jzU7eHT
    public final URTwCe9Pt AAWjF6fH() {
        return this.LjzdkTaiR;
    }

    @Override // defpackage.jzU7eHT
    public final u3nOIClR ETXmI(duCqq6jce ducqq6jce) {
        u3nOIClR u3noiclr;
        synchronized (this.whjgU) {
            u3noiclr = (u3nOIClR) this.yzolvGg.QVd7WzeM(ducqq6jce);
        }
        return u3noiclr;
    }

    @Override // defpackage.jzU7eHT
    public final long HFMOOd6dn() {
        return 1000L;
    }

    public final void JDp16(Throwable th, PoseTrack_tjtcvTYgF tjtcvtygf) {
        if (!((Boolean) nccOKIk2y.get()).booleanValue() || (th instanceof IuofUxc2o)) {
            synchronized (this.whjgU) {
                GLRender_qv0 qv0Var = this.qLct9R1Ik;
                if (qv0Var != null) {
                    throw ((Throwable) qv0Var.ADIKda);
                }
                this.qLct9R1Ik = new GLRender_qv0(th);
            }
            throw th;
        }
        synchronized (this.whjgU) {
            try {
                this.ADIKda.clear();
                this.pCMOplmOO.ADIKda();
                this.HFMOOd6dn = new Kbp5XgXS7();
                this.AAWjF6fH.clear();
                this.QVd7WzeM.f6rOkeW();
                this.yzolvGg.f6rOkeW();
                this.qLct9R1Ik = new GLRender_qv0(th);
                if (tjtcvtygf != null) {
                    lfEweIeJ(tjtcvtygf);
                }
                LjzdkTaiR();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.jzU7eHT
    public final void K9OlLG(d1j8kzvbl d1j8kzvblVar) {
        GLRender_lv1 lv1Var = this.O6GpiiET;
        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) lv1Var.get();
        if (kbp5XgXS7 == null) {
            Kbp5XgXS7 kbp5XgXS72 = CftwEg.f6rOkeW;
            kbp5XgXS7 = new Kbp5XgXS7();
            lv1Var.j8bBm6Bc(kbp5XgXS7);
        }
        kbp5XgXS7.f6rOkeW(d1j8kzvblVar);
    }

    public final Neb3bh LjzdkTaiR() {
        bW8tfPp bw8tfpp = this.rGxYDgGQl;
        int compareTo = ((a8tcdL) bw8tfpp.getValue()).compareTo(a8tcdL.AAWjF6fH);
        ArrayList arrayList = this.AAWjF6fH;
        ArrayList arrayList2 = this.ADIKda;
        vu2EyTO vu2eyto = this.pCMOplmOO;
        if (compareTo <= 0) {
            for (PoseTrack_tjtcvTYgF tjtcvtygf : nccOKIk2y()) {
            }
            this.l844Z.clear();
            this.UgSSdblux = iSrlW8ZYG.ADIKda;
            this.HFMOOd6dn = new Kbp5XgXS7();
            vu2eyto.ADIKda();
            arrayList2.clear();
            arrayList.clear();
            this.wZgCypW = null;
            PoseTrack_fPHcPXCO fphcpxco = this.VqSO4Lt;
            if (fphcpxco != null) {
                fphcpxco.K9OlLG(null);
            }
            this.VqSO4Lt = null;
            this.qLct9R1Ik = null;
            return null;
        }
        GLRender_qv0 qv0Var = this.qLct9R1Ik;
        a8tcdL a8tcdl = a8tcdL.LyrUgTu;
        a8tcdL a8tcdl2 = a8tcdL.QVd7WzeM;
        if (qv0Var == null) {
            if (this.ezDzCv6 == null) {
                this.HFMOOd6dn = new Kbp5XgXS7();
                vu2eyto.ADIKda();
                if (kYyJL6z()) {
                    a8tcdl2 = a8tcdL.ETXmI;
                }
            } else {
                a8tcdl2 = (vu2eyto.QVd7WzeM == 0 && !this.HFMOOd6dn.pCMOplmOO() && arrayList2.isEmpty() && arrayList.isEmpty() && !kYyJL6z() && !this.QVd7WzeM.AAWjF6fH()) ? a8tcdL.yzolvGg : a8tcdl;
            }
        }
        bw8tfpp.AAWjF6fH(null, a8tcdl2);
        if (a8tcdl2 != a8tcdl) {
            return null;
        }
        PoseTrack_fPHcPXCO fphcpxco2 = this.VqSO4Lt;
        this.VqSO4Lt = null;
        return fphcpxco2;
    }

    @Override // defpackage.jzU7eHT
    public final void LyrUgTu(Set set) {
    }

    @Override // defpackage.jzU7eHT
    public final void QVd7WzeM(PoseTrack_tjtcvTYgF tjtcvtygf) {
        Neb3bh neb3bh;
        synchronized (this.whjgU) {
            if (this.pCMOplmOO.AAWjF6fH(tjtcvtygf)) {
                neb3bh = null;
            } else {
                this.pCMOplmOO.ezDzCv6(tjtcvtygf);
                neb3bh = LjzdkTaiR();
            }
        }
        if (neb3bh != null) {
            ((PoseTrack_fPHcPXCO) neb3bh).resumeWith(RHta768t.f6rOkeW);
        }
    }

    @Override // defpackage.jzU7eHT
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.jzU7eHT
    public final void VqSO4Lt(PoseTrack_tjtcvTYgF tjtcvtygf) {
        synchronized (this.whjgU) {
            try {
                LinkedHashSet linkedHashSet = this.K9OlLG;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.K9OlLG = linkedHashSet;
                }
                linkedHashSet.add(tjtcvtygf);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x013a, code lost:
    
        r3 = r11.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013f, code lost:
    
        if (r4 >= r3) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0149, code lost:
    
        if (((defpackage.DataModel_yluye) r11.get(r4)).AAWjF6fH == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x014b, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014e, code lost:
    
        r3 = new java.util.ArrayList(r11.size());
        r4 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x015c, code lost:
    
        if (r9 >= r4) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x015e, code lost:
    
        r12 = (defpackage.DataModel_yluye) r11.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0166, code lost:
    
        if (r12.AAWjF6fH != null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0168, code lost:
    
        r12 = (defpackage.duCqq6jce) r12.ADIKda;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x016f, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0172, code lost:
    
        r4 = r18.whjgU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0174, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0175, code lost:
    
        defpackage.kD6XDyk.rinpGNjq6(r3, r18.AAWjF6fH);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017a, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017b, code lost:
    
        r3 = new java.util.ArrayList(r11.size());
        r4 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0189, code lost:
    
        if (r9 >= r4) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x018b, code lost:
    
        r12 = r11.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0194, code lost:
    
        if (((defpackage.DataModel_yluye) r12).AAWjF6fH == null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0196, code lost:
    
        r3.add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0199, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019c, code lost:
    
        r11 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List YjE2wtb2(List list, Kbp5XgXS7 kbp5XgXS7) {
        PoseTrack_aFXv5A YjE2wtb2;
        ArrayList arrayList;
        HashMap hashMap = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            ((duCqq6jce) obj).getClass();
            Object obj2 = hashMap.get(null);
            if (obj2 == null) {
                obj2 = new ArrayList();
                hashMap.put(null, obj2);
            }
            ((ArrayList) obj2).add(obj);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            PoseTrack_tjtcvTYgF tjtcvtygf = (PoseTrack_tjtcvTYgF) entry.getKey();
            List list2 = (List) entry.getValue();
            if (tjtcvtygf.wDcZsq.rDKpR1) {
                PoseTrack_ozfQRXd.ezDzCv6("Check failed");
            }
            PoseTrack_XWtVkYo xWtVkYo = new PoseTrack_XWtVkYo(6, tjtcvtygf);
            Graphics_HFC7p hFC7p = new Graphics_HFC7p(tjtcvtygf, 2, kbp5XgXS7);
            pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
            PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
            if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(xWtVkYo, hFC7p)) == null) {
                Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                return null;
            }
            try {
                pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                try {
                    synchronized (this.whjgU) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                duCqq6jce ducqq6jce = (duCqq6jce) list2.get(i2);
                                J0ipPBO j0ipPBO = this.QVd7WzeM;
                                ducqq6jce.getClass();
                                Object f6rOkeW = pJCdOy.f6rOkeW(j0ipPBO);
                                arrayList.add(new DataModel_yluye(ducqq6jce, f6rOkeW));
                            }
                            int size3 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size3) {
                                    break;
                                }
                                DataModel_yluye yluyeVar = (DataModel_yluye) arrayList.get(i3);
                                if (yluyeVar.AAWjF6fH == null) {
                                    Analytics_xm xmVar = this.ETXmI;
                                    ((duCqq6jce) yluyeVar.ADIKda).getClass();
                                    if (((J0ipPBO) xmVar.AAWjF6fH).whjgU(null)) {
                                        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                                        int size4 = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size4) {
                                            Object obj3 = arrayList.get(i4);
                                            i4++;
                                            DataModel_yluye yluyeVar2 = (DataModel_yluye) obj3;
                                            if (yluyeVar2.AAWjF6fH == null) {
                                                Analytics_xm xmVar2 = this.ETXmI;
                                                ((duCqq6jce) yluyeVar2.ADIKda).getClass();
                                                J0ipPBO j0ipPBO2 = (J0ipPBO) xmVar2.AAWjF6fH;
                                                if (j0ipPBO2.ADIKda()) {
                                                    ((J0ipPBO) xmVar2.QVd7WzeM).f6rOkeW();
                                                }
                                            }
                                            arrayList2.add(yluyeVar2);
                                        }
                                        arrayList = arrayList2;
                                    }
                                }
                                i3++;
                            }
                        } finally {
                        }
                    }
                    int size5 = arrayList.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size5) {
                            break;
                        }
                        if (((DataModel_yluye) arrayList.get(i5)).AAWjF6fH != null) {
                            break;
                        }
                        i5++;
                    }
                    tjtcvtygf.qLct9R1Ik(arrayList);
                    pXEiAqk.VqSO4Lt(AAWjF6fH);
                } catch (Throwable th) {
                    pXEiAqk.VqSO4Lt(AAWjF6fH);
                    throw th;
                }
            } finally {
                O6GpiiET(YjE2wtb2);
            }
        }
        return BVWVeKmIb.ChGta(hashMap.keySet());
    }

    public final void efpUr(PoseTrack_tjtcvTYgF tjtcvtygf) {
        synchronized (this.whjgU) {
            ArrayList arrayList = this.AAWjF6fH;
            if (arrayList.size() > 0) {
                ((duCqq6jce) arrayList.get(0)).getClass();
                throw null;
            }
        }
    }

    @Override // defpackage.jzU7eHT
    public final void f6rOkeW(PoseTrack_tjtcvTYgF tjtcvtygf, HZG6iE9 hZG6iE9) {
        a8tcdL a8tcdl;
        boolean contains;
        PoseTrack_aFXv5A YjE2wtb2;
        boolean Ads_z = tjtcvtygf.wDcZsq.rDKpR1;
        synchronized (this.whjgU) {
            a8tcdL a8tcdl2 = (a8tcdL) this.rGxYDgGQl.getValue();
            a8tcdl = a8tcdL.AAWjF6fH;
            contains = a8tcdl2.compareTo(a8tcdl) > 0 ? true ^ nccOKIk2y().contains(tjtcvtygf) : true;
        }
        try {
            PoseTrack_XWtVkYo xWtVkYo = new PoseTrack_XWtVkYo(6, tjtcvtygf);
            Graphics_HFC7p hFC7p = new Graphics_HFC7p(tjtcvtygf, 2, (Object) null);
            pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
            PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
            if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(xWtVkYo, hFC7p)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            }
            try {
                pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                try {
                    tjtcvtygf.AAWjF6fH(hZG6iE9);
                    synchronized (this.whjgU) {
                        if (((a8tcdL) this.rGxYDgGQl.getValue()).compareTo(a8tcdl) > 0 && !nccOKIk2y().contains(tjtcvtygf)) {
                            this.l844Z.add(tjtcvtygf);
                            this.UgSSdblux = null;
                        }
                    }
                    if (!Ads_z) {
                        PoseTrack_ZdhyOTyW9.QVd7WzeM().yzolvGg();
                    }
                    try {
                        efpUr(tjtcvtygf);
                        try {
                            tjtcvtygf.ul9uLJUM();
                            tjtcvtygf.UgSSdblux();
                            if (Ads_z) {
                                return;
                            }
                            PoseTrack_ZdhyOTyW9.QVd7WzeM().yzolvGg();
                        } catch (Throwable th) {
                            JDp16(th, null);
                        }
                    } catch (Throwable th2) {
                        JDp16(th2, tjtcvtygf);
                    }
                } finally {
                    pXEiAqk.VqSO4Lt(AAWjF6fH);
                }
            } finally {
                O6GpiiET(YjE2wtb2);
            }
        } catch (Throwable th3) {
            if (contains) {
                synchronized (this.whjgU) {
                }
            }
            JDp16(th3, tjtcvtygf);
        }
    }

    public final boolean kYyJL6z() {
        return !this.rj2oTU && (this.f6rOkeW.ETXmI.get() & 134217727) > 0;
    }

    @Override // defpackage.jzU7eHT
    public final boolean l844Z() {
        return false;
    }

    public final void lfEweIeJ(PoseTrack_tjtcvTYgF tjtcvtygf) {
        ArrayList arrayList = this.wZgCypW;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.wZgCypW = arrayList;
        }
        if (!arrayList.contains(tjtcvtygf)) {
            arrayList.add(tjtcvtygf);
        }
        if (this.l844Z.remove(tjtcvtygf)) {
            this.UgSSdblux = null;
        }
    }

    public final List nccOKIk2y() {
        List list = this.UgSSdblux;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.l844Z;
        List arrayList2 = arrayList.isEmpty() ? iSrlW8ZYG.ADIKda : new ArrayList(arrayList);
        this.UgSSdblux = arrayList2;
        return arrayList2;
    }

    @Override // defpackage.jzU7eHT
    public final CNz0M pCMOplmOO() {
        return null;
    }

    public final boolean rDKpR1() {
        synchronized (this.whjgU) {
            boolean Ads_z = true;
            if (this.HFMOOd6dn.HFMOOd6dn()) {
                if (this.pCMOplmOO.QVd7WzeM == 0 && !kYyJL6z() && !this.QVd7WzeM.AAWjF6fH()) {
                    Ads_z = false;
                }
                return Ads_z;
            }
            List nccOKIk2y2 = nccOKIk2y();
            VBnGb vBnGb = new VBnGb(this.HFMOOd6dn);
            this.HFMOOd6dn = new Kbp5XgXS7();
            try {
                int size = nccOKIk2y2.size();
                for (int i = 0; i < size; i++) {
                    ((PoseTrack_tjtcvTYgF) nccOKIk2y2.get(i)).u7AVZt5(vBnGb);
                    if (((a8tcdL) this.rGxYDgGQl.getValue()).compareTo(a8tcdL.AAWjF6fH) <= 0) {
                        break;
                    }
                }
                synchronized (this.whjgU) {
                    if (LjzdkTaiR() != null) {
                        throw new IllegalStateException("called outside Ads_of runRecomposeAndApplyChanges");
                    }
                    if (this.pCMOplmOO.QVd7WzeM == 0 && !kYyJL6z() && !this.QVd7WzeM.AAWjF6fH()) {
                        Ads_z = false;
                    }
                }
                return Ads_z;
            } catch (Throwable th) {
                synchronized (this.whjgU) {
                    Kbp5XgXS7 kbp5XgXS7 = this.HFMOOd6dn;
                    kbp5XgXS7.getClass();
                    Iterator<E> it = vBnGb.iterator();
                    while (it.hasNext()) {
                        kbp5XgXS7.QVd7WzeM(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.jzU7eHT
    public final void rGxYDgGQl(PoseTrack_tjtcvTYgF tjtcvtygf) {
        synchronized (this.whjgU) {
            if (this.l844Z.remove(tjtcvtygf)) {
                this.UgSSdblux = null;
            }
            this.pCMOplmOO.ETXmI(tjtcvtygf);
            this.ADIKda.remove(tjtcvtygf);
        }
    }

    public final boolean u7AVZt5() {
        boolean Ads_z;
        synchronized (this.whjgU) {
            if (!this.HFMOOd6dn.pCMOplmOO() && this.pCMOplmOO.QVd7WzeM == 0) {
                Ads_z = kYyJL6z();
            }
        }
        return Ads_z;
    }

    @Override // defpackage.jzU7eHT
    public final boolean ul9uLJUM() {
        return ((Boolean) nccOKIk2y.get()).booleanValue();
    }

    public final void v1apS() {
        synchronized (this.whjgU) {
            if (((a8tcdL) this.rGxYDgGQl.getValue()).compareTo(a8tcdL.yzolvGg) >= 0) {
                bW8tfPp bw8tfpp = this.rGxYDgGQl;
                a8tcdL a8tcdl = a8tcdL.AAWjF6fH;
                bw8tfpp.getClass();
                bw8tfpp.AAWjF6fH(null, a8tcdl);
            }
        }
        this.v1apS.f6rOkeW(null);
    }

    public final PoseTrack_tjtcvTYgF wDcZsq(PoseTrack_tjtcvTYgF tjtcvtygf, Kbp5XgXS7 kbp5XgXS7) {
        PoseTrack_aFXv5A YjE2wtb2;
        if (!tjtcvtygf.wDcZsq.rDKpR1) {
            int i = 3;
            if (tjtcvtygf.JDp16 == 3) {
                return null;
            }
            LinkedHashSet linkedHashSet = this.K9OlLG;
            if (linkedHashSet == null || !linkedHashSet.contains(tjtcvtygf)) {
                PoseTrack_XWtVkYo xWtVkYo = new PoseTrack_XWtVkYo(6, tjtcvtygf);
                Graphics_HFC7p hFC7p = new Graphics_HFC7p(tjtcvtygf, 2, kbp5XgXS7);
                pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(xWtVkYo, hFC7p)) == null) {
                    Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                } else {
                    try {
                        pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                        if (kbp5XgXS7 != null) {
                            try {
                                if (kbp5XgXS7.pCMOplmOO()) {
                                    NjTMcn njTMcn = new NjTMcn(kbp5XgXS7, i, tjtcvtygf);
                                    PoseTrack_A9wpCYS a9wpCYS = tjtcvtygf.wDcZsq;
                                    if (a9wpCYS.rDKpR1) {
                                        PoseTrack_ozfQRXd.ezDzCv6("Preparing a composition while composing Net_is not supported");
                                    }
                                    a9wpCYS.rDKpR1 = true;
                                    try {
                                        njTMcn.f6rOkeW();
                                        a9wpCYS.rDKpR1 = false;
                                    } catch (Throwable th) {
                                        a9wpCYS.rDKpR1 = false;
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                pXEiAqk.VqSO4Lt(AAWjF6fH);
                                throw th2;
                            }
                        }
                        boolean kYyJL6z = tjtcvtygf.kYyJL6z();
                        pXEiAqk.VqSO4Lt(AAWjF6fH);
                        if (kYyJL6z) {
                            return tjtcvtygf;
                        }
                    } finally {
                        O6GpiiET(YjE2wtb2);
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.jzU7eHT
    public final Kbp5XgXS7 whjgU(PoseTrack_tjtcvTYgF tjtcvtygf, Analytics_hLre3N hlre3n, HZG6iE9 hZG6iE9) {
        GLRender_lv1 lv1Var = this.O6GpiiET;
        try {
            Analytics_hLre3N hlre3n2 = tjtcvtygf.kYyJL6z;
            tjtcvtygf.kYyJL6z = hlre3n;
            try {
                f6rOkeW(tjtcvtygf, hZG6iE9);
                Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) lv1Var.get();
                if (kbp5XgXS7 == null) {
                    kbp5XgXS7 = CftwEg.f6rOkeW;
                    kbp5XgXS7.getClass();
                }
                return kbp5XgXS7;
            } finally {
                tjtcvtygf.kYyJL6z = hlre3n2;
            }
        } finally {
            lv1Var.j8bBm6Bc(null);
        }
    }

    @Override // defpackage.jzU7eHT
    public final Kbp5XgXS7 yzolvGg(PoseTrack_tjtcvTYgF tjtcvtygf, Analytics_hLre3N hlre3n, Kbp5XgXS7 kbp5XgXS7) {
        GLRender_lv1 lv1Var = this.O6GpiiET;
        try {
            rDKpR1();
            tjtcvtygf.u7AVZt5(new VBnGb(kbp5XgXS7));
            Analytics_hLre3N hlre3n2 = tjtcvtygf.kYyJL6z;
            tjtcvtygf.kYyJL6z = hlre3n;
            try {
                PoseTrack_tjtcvTYgF wDcZsq = wDcZsq(tjtcvtygf, null);
                if (wDcZsq != null) {
                    efpUr(tjtcvtygf);
                    wDcZsq.ul9uLJUM();
                    wDcZsq.UgSSdblux();
                }
                Kbp5XgXS7 kbp5XgXS72 = (Kbp5XgXS7) lv1Var.get();
                if (kbp5XgXS72 == null) {
                    kbp5XgXS72 = CftwEg.f6rOkeW;
                    kbp5XgXS72.getClass();
                }
                return kbp5XgXS72;
            } finally {
                tjtcvtygf.kYyJL6z = hlre3n2;
            }
        } finally {
            lv1Var.j8bBm6Bc(null);
        }
    }
}
