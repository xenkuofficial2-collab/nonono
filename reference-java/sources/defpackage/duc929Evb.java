package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class duc929Evb extends ml5g8EE implements GDlMcAC {
    public List AAWjF6fH;
    public List ADIKda;
    public Kbp5XgXS7 ETXmI;
    public Kbp5XgXS7 K9OlLG;
    public Kbp5XgXS7 LyrUgTu;
    public List QVd7WzeM;
    public int VqSO4Lt;
    public /* synthetic */ Mxjmjm2sz qLct9R1Ik;
    public final /* synthetic */ PoseTrack_FyL4l rj2oTU;
    public Set wZgCypW;
    public Kbp5XgXS7 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public duc929Evb(PoseTrack_FyL4l fyL4l, Skjdi skjdi) {
        super(3, skjdi);
        this.rj2oTU = fyL4l;
    }

    public static final void ETXmI(List list, PoseTrack_FyL4l fyL4l) {
        list.clear();
        synchronized (fyL4l.whjgU) {
            try {
                ArrayList arrayList = fyL4l.AAWjF6fH;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    list.add((duCqq6jce) arrayList.get(i));
                }
                fyL4l.AAWjF6fH.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void QVd7WzeM(PoseTrack_FyL4l fyL4l, List list, List list2, List list3, Kbp5XgXS7 kbp5XgXS7, Kbp5XgXS7 kbp5XgXS72, Kbp5XgXS7 kbp5XgXS73, Kbp5XgXS7 kbp5XgXS74) {
        char c;
        long j;
        long j2;
        synchronized (fyL4l.whjgU) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i = 0; i < size; i++) {
                    PoseTrack_tjtcvTYgF tjtcvtygf = (PoseTrack_tjtcvTYgF) list3.get(i);
                    tjtcvtygf.f6rOkeW();
                    fyL4l.lfEweIeJ(tjtcvtygf);
                }
                list3.clear();
                Object[] objArr = kbp5XgXS7.whjgU;
                long[] jArr = kbp5XgXS7.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    j = 255;
                    while (true) {
                        long j3 = jArr[i2];
                        c = 7;
                        j2 = -9187201950435737472L;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j3 & 255) < 128) {
                                    PoseTrack_tjtcvTYgF tjtcvtygf2 = (PoseTrack_tjtcvTYgF) objArr[(i2 << 3) + i4];
                                    tjtcvtygf2.f6rOkeW();
                                    fyL4l.lfEweIeJ(tjtcvtygf2);
                                }
                                j3 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                } else {
                    c = 7;
                    j = 255;
                    j2 = -9187201950435737472L;
                }
                kbp5XgXS7.whjgU();
                Object[] objArr2 = kbp5XgXS72.whjgU;
                long[] jArr2 = kbp5XgXS72.f6rOkeW;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr2[i5];
                        if ((((~j4) << c) & j4 & j2) != j2) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j4 & j) < 128) {
                                    ((PoseTrack_tjtcvTYgF) objArr2[(i5 << 3) + i7]).HFMOOd6dn();
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                kbp5XgXS72.whjgU();
                kbp5XgXS73.whjgU();
                Object[] objArr3 = kbp5XgXS74.whjgU;
                long[] jArr3 = kbp5XgXS74.f6rOkeW;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int Ads_i8 = 0;
                    while (true) {
                        long j5 = jArr3[Ads_i8];
                        if ((((~j5) << c) & j5 & j2) != j2) {
                            int UI_i9 = 8 - ((~(Ads_i8 - length3)) >>> 31);
                            for (int i10 = 0; i10 < UI_i9; i10++) {
                                if ((j5 & j) < 128) {
                                    PoseTrack_tjtcvTYgF tjtcvtygf3 = (PoseTrack_tjtcvTYgF) objArr3[(Ads_i8 << 3) + i10];
                                    tjtcvtygf3.f6rOkeW();
                                    fyL4l.lfEweIeJ(tjtcvtygf3);
                                }
                                j5 >>= 8;
                            }
                            if (UI_i9 != 8) {
                                break;
                            }
                        }
                        if (Ads_i8 == length3) {
                            break;
                        } else {
                            Ads_i8++;
                        }
                    }
                }
                kbp5XgXS74.whjgU();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0098 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0124 -> B:6:0x012c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01c5 -> B:20:0x0093). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mxjmjm2sz mxjmjm2sz;
        Kbp5XgXS7 kbp5XgXS7;
        Kbp5XgXS7 kbp5XgXS72;
        List list;
        Set set;
        List list2;
        Kbp5XgXS7 kbp5XgXS73;
        List list3;
        Kbp5XgXS7 kbp5XgXS74;
        List list4;
        Kbp5XgXS7 kbp5XgXS75;
        List list5;
        Kbp5XgXS7 kbp5XgXS76;
        PoseTrack_FyL4l fyL4l;
        Object obj2;
        PoseTrack_fPHcPXCO fphcpxco;
        cHVQD chvqd;
        Mxjmjm2sz mxjmjm2sz2;
        V4v3QFHZ v4v3QFHZ;
        duc929Evb duc929evb = this;
        cHVQD chvqd2 = cHVQD.ADIKda;
        int i = duc929evb.VqSO4Lt;
        int i2 = 2;
        int i3 = 1;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            mxjmjm2sz = duc929evb.qLct9R1Ik;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Kbp5XgXS7 kbp5XgXS77 = CftwEg.f6rOkeW;
            kbp5XgXS7 = new Kbp5XgXS7();
            Kbp5XgXS7 kbp5XgXS78 = new Kbp5XgXS7();
            Kbp5XgXS7 kbp5XgXS79 = new Kbp5XgXS7();
            VBnGb vBnGb = new VBnGb(kbp5XgXS79);
            kbp5XgXS72 = new Kbp5XgXS7();
            list = arrayList;
            set = vBnGb;
            list2 = arrayList2;
            kbp5XgXS73 = kbp5XgXS79;
            list3 = arrayList3;
            kbp5XgXS74 = kbp5XgXS78;
            synchronized (duc929evb.rj2oTU.whjgU) {
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Kbp5XgXS7 kbp5XgXS710 = duc929evb.K9OlLG;
                set = duc929evb.wZgCypW;
                kbp5XgXS73 = duc929evb.LyrUgTu;
                kbp5XgXS74 = duc929evb.yzolvGg;
                kbp5XgXS7 = duc929evb.ETXmI;
                list3 = duc929evb.QVd7WzeM;
                list2 = duc929evb.AAWjF6fH;
                list = duc929evb.ADIKda;
                Mxjmjm2sz mxjmjm2sz3 = duc929evb.qLct9R1Ik;
                UI_s6jImW7A.rGxYDgGQl(obj);
                kbp5XgXS72 = kbp5XgXS710;
                mxjmjm2sz = mxjmjm2sz3;
                PoseTrack_FyL4l fyL4l2 = duc929evb.rj2oTU;
                synchronized (fyL4l2.whjgU) {
                    try {
                        if (fyL4l2.QVd7WzeM.AAWjF6fH()) {
                            V4v3QFHZ whjgU = pJCdOy.whjgU(fyL4l2.QVd7WzeM);
                            fyL4l2.QVd7WzeM.f6rOkeW();
                            Analytics_xm xmVar = fyL4l2.ETXmI;
                            ((J0ipPBO) xmVar.AAWjF6fH).f6rOkeW();
                            ((J0ipPBO) xmVar.QVd7WzeM).f6rOkeW();
                            fyL4l2.LyrUgTu.f6rOkeW();
                            v4v3QFHZ = new V4v3QFHZ(whjgU.whjgU);
                            Object[] objArr = whjgU.f6rOkeW;
                            int i4 = whjgU.whjgU;
                            int i5 = 0;
                            while (i5 < i4) {
                                int i6 = i5;
                                duCqq6jce ducqq6jce = (duCqq6jce) objArr[i5];
                                v4v3QFHZ.f6rOkeW(new DataModel_yluye(ducqq6jce, fyL4l2.yzolvGg.HFMOOd6dn(ducqq6jce)));
                                i5 = i6 + 1;
                                chvqd2 = chvqd2;
                                mxjmjm2sz = mxjmjm2sz;
                            }
                            chvqd = chvqd2;
                            mxjmjm2sz2 = mxjmjm2sz;
                            fyL4l2.yzolvGg.f6rOkeW();
                        } else {
                            chvqd = chvqd2;
                            mxjmjm2sz2 = mxjmjm2sz;
                            v4v3QFHZ = FInZ8.whjgU;
                            v4v3QFHZ.getClass();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Object[] objArr2 = v4v3QFHZ.f6rOkeW;
                int i7 = v4v3QFHZ.whjgU;
                for (int Ads_i8 = 0; Ads_i8 < i7; Ads_i8++) {
                    DataModel_yluye yluyeVar = (DataModel_yluye) objArr2[Ads_i8];
                }
                i2 = 2;
                i3 = 1;
                duc929evb = this;
                chvqd2 = chvqd;
                mxjmjm2sz = mxjmjm2sz2;
                synchronized (duc929evb.rj2oTU.whjgU) {
                }
                PoseTrack_FyL4l fyL4l3 = duc929evb.rj2oTU;
                duc929evb.qLct9R1Ik = mxjmjm2sz;
                duc929evb.ADIKda = list;
                duc929evb.AAWjF6fH = list2;
                duc929evb.QVd7WzeM = list3;
                duc929evb.ETXmI = kbp5XgXS7;
                duc929evb.yzolvGg = kbp5XgXS74;
                duc929evb.LyrUgTu = kbp5XgXS73;
                duc929evb.wZgCypW = set;
                duc929evb.K9OlLG = kbp5XgXS72;
                duc929evb.VqSO4Lt = i3;
                if (fyL4l3.u7AVZt5()) {
                    obj2 = RHta768t.f6rOkeW;
                } else {
                    PoseTrack_fPHcPXCO fphcpxco2 = new PoseTrack_fPHcPXCO(i3, EffectDef_ahYTF0COw.HyZdy(duc929evb));
                    fphcpxco2.rj2oTU();
                    synchronized (fyL4l3.whjgU) {
                        if (fyL4l3.u7AVZt5()) {
                            fphcpxco = fphcpxco2;
                        } else {
                            fyL4l3.VqSO4Lt = fphcpxco2;
                            fphcpxco = null;
                        }
                    }
                    if (fphcpxco != null) {
                        fphcpxco.resumeWith(RHta768t.f6rOkeW);
                    }
                    obj2 = fphcpxco2.VqSO4Lt();
                    if (obj2 != cHVQD.ADIKda) {
                        obj2 = RHta768t.f6rOkeW;
                    }
                }
                if (obj2 != chvqd2) {
                    List list6 = list;
                    kbp5XgXS75 = kbp5XgXS7;
                    kbp5XgXS76 = kbp5XgXS72;
                    list4 = list3;
                    list5 = list6;
                    Set set2 = set;
                    Kbp5XgXS7 kbp5XgXS711 = kbp5XgXS74;
                    Kbp5XgXS7 kbp5XgXS712 = kbp5XgXS73;
                    fyL4l = duc929evb.rj2oTU;
                    bW8tfPp bw8tfpp = PoseTrack_FyL4l.u7AVZt5;
                    if (fyL4l.rDKpR1()) {
                        List list7 = list4;
                        kbp5XgXS72 = kbp5XgXS76;
                        kbp5XgXS7 = kbp5XgXS75;
                        list = list5;
                        list3 = list7;
                        duc929evb = this;
                        kbp5XgXS73 = kbp5XgXS712;
                        kbp5XgXS74 = kbp5XgXS711;
                        set = set2;
                        synchronized (duc929evb.rj2oTU.whjgU) {
                        }
                    } else {
                        PoseTrack_GW05vOU gW05vOU = new PoseTrack_GW05vOU(duc929evb.rj2oTU, kbp5XgXS712, kbp5XgXS76, list5, list2, kbp5XgXS75, list4, kbp5XgXS711, set2);
                        duc929evb.qLct9R1Ik = mxjmjm2sz;
                        duc929evb.ADIKda = list5;
                        duc929evb.AAWjF6fH = list2;
                        duc929evb.QVd7WzeM = list4;
                        duc929evb.ETXmI = kbp5XgXS75;
                        duc929evb.yzolvGg = kbp5XgXS711;
                        duc929evb.LyrUgTu = kbp5XgXS712;
                        duc929evb.wZgCypW = set2;
                        duc929evb.K9OlLG = kbp5XgXS76;
                        duc929evb.VqSO4Lt = i2;
                        if (mxjmjm2sz.QVd7WzeM(gW05vOU, duc929evb) != chvqd2) {
                            List list8 = list4;
                            kbp5XgXS72 = kbp5XgXS76;
                            kbp5XgXS7 = kbp5XgXS75;
                            list = list5;
                            list3 = list8;
                            kbp5XgXS73 = kbp5XgXS712;
                            kbp5XgXS74 = kbp5XgXS711;
                            set = set2;
                            PoseTrack_FyL4l fyL4l22 = duc929evb.rj2oTU;
                            synchronized (fyL4l22.whjgU) {
                            }
                        }
                    }
                }
                return chvqd2;
            }
            Kbp5XgXS7 kbp5XgXS713 = duc929evb.K9OlLG;
            set = duc929evb.wZgCypW;
            kbp5XgXS73 = duc929evb.LyrUgTu;
            kbp5XgXS74 = duc929evb.yzolvGg;
            Kbp5XgXS7 kbp5XgXS714 = duc929evb.ETXmI;
            List list9 = duc929evb.QVd7WzeM;
            list2 = duc929evb.AAWjF6fH;
            List list10 = duc929evb.ADIKda;
            Mxjmjm2sz mxjmjm2sz4 = duc929evb.qLct9R1Ik;
            UI_s6jImW7A.rGxYDgGQl(obj);
            kbp5XgXS76 = kbp5XgXS713;
            mxjmjm2sz = mxjmjm2sz4;
            list4 = list9;
            list5 = list10;
            kbp5XgXS75 = kbp5XgXS714;
            Set set22 = set;
            Kbp5XgXS7 kbp5XgXS7112 = kbp5XgXS74;
            Kbp5XgXS7 kbp5XgXS7122 = kbp5XgXS73;
            fyL4l = duc929evb.rj2oTU;
            bW8tfPp bw8tfpp2 = PoseTrack_FyL4l.u7AVZt5;
            if (fyL4l.rDKpR1()) {
            }
        }
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        duc929Evb duc929evb = new duc929Evb(this.rj2oTU, (Skjdi) obj3);
        duc929evb.qLct9R1Ik = (Mxjmjm2sz) obj2;
        duc929evb.invokeSuspend(RHta768t.f6rOkeW);
        return cHVQD.ADIKda;
    }
}
