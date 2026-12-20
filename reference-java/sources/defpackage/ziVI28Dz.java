package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ziVI28Dz extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ ib3rYY AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ bfH7b6 ETXmI;
    public final /* synthetic */ Float K9OlLG;
    public final /* synthetic */ List LyrUgTu;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ Float VqSO4Lt;
    public final /* synthetic */ float qLct9R1Ik;
    public final /* synthetic */ float rj2oTU;
    public final /* synthetic */ utsFAYc wZgCypW;
    public final /* synthetic */ Zd3i3HDas yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ziVI28Dz(ib3rYY ib3ryy, int i, bfH7b6 bfh7b6, Zd3i3HDas zd3i3HDas, List list, utsFAYc utsfayc, Float f, Float f2, float f3, float f4, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = ib3ryy;
        this.QVd7WzeM = i;
        this.ETXmI = bfh7b6;
        this.yzolvGg = zd3i3HDas;
        this.LyrUgTu = list;
        this.wZgCypW = utsfayc;
        this.K9OlLG = f;
        this.VqSO4Lt = f2;
        this.qLct9R1Ik = f3;
        this.rj2oTU = f4;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new ziVI28Dz(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((ziVI28Dz) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r31v1, types: [PoseTrack_aFXv5A] */
    /* JADX WARN: Type inference failed for: r31v2 */
    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i;
        RHta768t rHta768t;
        Object K54fJgGL;
        ib3rYY ib3ryy;
        u6rhnCywH rj2oTU;
        String str;
        String str2;
        RVPYx rVPYx;
        int i2 = this.ADIKda;
        int i3 = this.QVd7WzeM;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        bfH7b6 bfh7b6 = this.ETXmI;
        try {
            if (i2 == 0) {
                UI_s6jImW7A.rGxYDgGQl(obj);
                ib3rYY ib3ryy2 = this.AAWjF6fH;
                NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                BqgnMmMZ bqgnMmMZ = new BqgnMmMZ(this.LyrUgTu, this.wZgCypW, this.ETXmI, ib3ryy2, this.K9OlLG, this.VqSO4Lt, null, 2);
                this.ADIKda = 1;
                K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, bqgnMmMZ, this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (K54fJgGL == chvqd) {
                    return chvqd;
                }
            } else {
                if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                K54fJgGL = obj;
            }
            ArrayList arrayList = (ArrayList) K54fJgGL;
            int i4 = bfh7b6.yzolvGg;
            RVPYx rVPYx2 = bfh7b6.whjgU;
            if (i3 == i4) {
                bfh7b6.rDKpR1(null);
                wrznDVW ul9uLJUM = rVPYx2.ul9uLJUM();
                if (ul9uLJUM != null && (ib3ryy = ul9uLJUM.K9OlLG) != null) {
                    bfH7b6 bfh7b62 = this.ETXmI;
                    Float f = this.K9OlLG;
                    Float f2 = this.VqSO4Lt;
                    float f3 = this.qLct9R1Ik;
                    float f4 = this.rj2oTU;
                    pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                    PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                    try {
                        if (afxv5a != null) {
                            PoseTrack_aFXv5A YjE2wtb2 = afxv5a.YjE2wtb2(null, null);
                            if (YjE2wtb2 != null) {
                                try {
                                    try {
                                        pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                                        try {
                                            rj2oTU = bfh7b62.rj2oTU(ib3ryy, f.floatValue(), f2.floatValue(), f3, f4);
                                            str = rj2oTU.f6rOkeW;
                                            str2 = bfh7b62.f6rOkeW;
                                            rVPYx = bfh7b62.whjgU;
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                        try {
                                            rVPYx.l844Z(ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, BVWVeKmIb.Iae6nVod2(ib3ryy.pCMOplmOO, rj2oTU), null, 383));
                                            BiWD0 biWD0 = rVPYx.ETXmI;
                                            NVU1I76T nvu1i76t = rVPYx.UgSSdblux;
                                            List list = iSrlW8ZYG.ADIKda;
                                            int size = arrayList.size();
                                            List list2 = list;
                                            int i5 = 0;
                                            while (i5 < size) {
                                                int i6 = i5 + 1;
                                                DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) arrayList.get(i5);
                                                long longValue = ((Number) ghiqyibc.ADIKda).longValue();
                                                float floatValue = ((Number) ghiqyibc.AAWjF6fH).floatValue();
                                                float floatValue2 = ((Number) ghiqyibc.QVd7WzeM).floatValue();
                                                NVU1I76T nvu1i76t2 = nvu1i76t;
                                                long j = rVPYx.wZgCypW;
                                                d24Zke d24zke = d24Zke.LINEAR;
                                                list2 = DepthMeshTextureRenderer.QVd7WzeM(list2, longValue, floatValue, d24zke, j);
                                                list = DepthMeshTextureRenderer.QVd7WzeM(list, longValue, floatValue2, d24zke, rVPYx.wZgCypW);
                                                i5 = i6;
                                                nvu1i76t = nvu1i76t2;
                                            }
                                            NVU1I76T nvu1i76t3 = nvu1i76t;
                                            long HFMOOd6dn = nvu1i76t3.HFMOOd6dn();
                                            long j2 = rVPYx.wZgCypW;
                                            d24Zke d24zke2 = d24Zke.LINEAR;
                                            List QVd7WzeM2 = DepthMeshTextureRenderer.QVd7WzeM(list2, HFMOOd6dn, f3, d24zke2, j2);
                                            List QVd7WzeM3 = DepthMeshTextureRenderer.QVd7WzeM(list, nvu1i76t3.HFMOOd6dn(), f4, d24zke2, rVPYx.wZgCypW);
                                            biWD0.UgSSdblux(str2, "pin:" + str + ":pos.x", QVd7WzeM2);
                                            biWD0.UgSSdblux(str2, "pin:" + str + ":pos.y", QVd7WzeM3);
                                            bfh7b62.nccOKIk2y(str, false);
                                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                                            YjE2wtb2.LjzdkTaiR().wZgCypW();
                                            YjE2wtb2.ezDzCv6();
                                            rVPYx2.whjgU(this.yzolvGg);
                                            return rHta768t2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i = i3;
                                        rHta768t = rHta768t2;
                                        obj = YjE2wtb2;
                                        try {
                                            throw th;
                                        } catch (Throwable th4) {
                                            obj.ezDzCv6();
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    throw th;
                                }
                            }
                        }
                        throw new IllegalStateException("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                    } catch (Exception unused) {
                        if (i != bfh7b6.yzolvGg) {
                            return rHta768t;
                        }
                        bfh7b6.rDKpR1(tt8Ipd.f6rOkeW);
                        return rHta768t;
                    }
                }
            }
            return rHta768t2;
        } catch (Exception unused2) {
            i = i3;
            rHta768t = rHta768t2;
        }
    }
}
