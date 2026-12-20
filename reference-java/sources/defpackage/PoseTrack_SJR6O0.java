package defpackage;

import androidx.compose.foundation.lazy.layout.BJ6if9D7;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_SJR6O0 implements BjKJWH {
    public static final WorkMgr_kKz4q LjzdkTaiR = GLRender_Nah0nt.BeCsUfuE(new kqX6QuKU(9), new Graphics_Owk69U7t(23));
    public MKA2OqNGg AAWjF6fH;
    public final boolean ADIKda;
    public final jibbSHc83 ETXmI;
    public float HFMOOd6dn;
    public final UI_uv0 K9OlLG;
    public final UI_UCRH6ME LyrUgTu;
    public final DataModel_V5wTnZ O6GpiiET;
    public final aDOqF QVd7WzeM;
    public final fz3a4 UgSSdblux;
    public final YUeN5ejVD VqSO4Lt;
    public FkhE9OMk ezDzCv6;
    public final YQgjW1oa f6rOkeW;
    public final DataModel_V5wTnZ l844Z;
    public final R7rNW pCMOplmOO;
    public final bcOBOeMNL qLct9R1Ik;
    public final DataModel_V5wTnZ rGxYDgGQl;
    public final bcOBOeMNL rj2oTU;
    public final cZrAJ4e ul9uLJUM;
    public final WorkMgr_UtE8I3HR0 v1apS;
    public final PoseTrack_mLnolHr wZgCypW;
    public boolean whjgU;
    public final BJ6if9D7 yzolvGg;

    public PoseTrack_SJR6O0(int i, int i2) {
        YQgjW1oa yQgjW1oa = new YQgjW1oa();
        yQgjW1oa.f6rOkeW = -1;
        yQgjW1oa.l844Z = new vu2EyTO(new WF91rOL2[16]);
        yQgjW1oa.ezDzCv6 = -1;
        this.f6rOkeW = yQgjW1oa;
        this.ul9uLJUM = new cZrAJ4e(i, i2, 0);
        this.l844Z = new DataModel_V5wTnZ(kwmO43.f6rOkeW, DepthMeshTextureRenderer.lfEweIeJ);
        this.UgSSdblux = new fz3a4();
        this.pCMOplmOO = new R7rNW(new knpFlr2(11, this));
        this.ADIKda = true;
        this.QVd7WzeM = new aDOqF(this, 0);
        this.ETXmI = new jibbSHc83();
        this.yzolvGg = new BJ6if9D7();
        this.LyrUgTu = new UI_UCRH6ME(9);
        this.wZgCypW = new PoseTrack_mLnolHr(new SQn3bu(this, i, 2));
        this.K9OlLG = new UI_uv0(9, this);
        this.VqSO4Lt = new YUeN5ejVD();
        this.qLct9R1Ik = AudioDecodeAAC_Merged.qLct9R1Ik();
        this.rj2oTU = AudioDecodeAAC_Merged.qLct9R1Ik();
        Boolean bool = Boolean.FALSE;
        this.rGxYDgGQl = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.O6GpiiET = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.v1apS = new WorkMgr_UtE8I3HR0(6);
    }

    public static Object ADIKda(PoseTrack_SJR6O0 sjr6o0, int i, ml5g8EE ml5g8ee) {
        sjr6o0.getClass();
        Object ul9uLJUM = sjr6o0.ul9uLJUM(ThEksu.ADIKda, new PoseTrack_ZxVdY7M(sjr6o0, i, null), ml5g8ee);
        return ul9uLJUM == cHVQD.ADIKda ? ul9uLJUM : RHta768t.f6rOkeW;
    }

    public final FkhE9OMk HFMOOd6dn() {
        return (FkhE9OMk) this.l844Z.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void UgSSdblux(FkhE9OMk fkhE9OMk, boolean Ads_z, boolean z2) {
        Object obj;
        int i;
        List list = fkhE9OMk.yzolvGg;
        int i2 = fkhE9OMk.K9OlLG;
        int i3 = fkhE9OMk.whjgU;
        LdABhX ldABhX = fkhE9OMk.f6rOkeW;
        this.wZgCypW.l844Z = list.size();
        if (!Ads_z && this.whjgU) {
            this.ezDzCv6 = fkhE9OMk;
            return;
        }
        if (Ads_z) {
            this.whjgU = true;
        }
        this.HFMOOd6dn -= fkhE9OMk.ul9uLJUM;
        this.l844Z.setValue(fkhE9OMk);
        this.O6GpiiET.setValue(Boolean.valueOf(((ldABhX != null ? ldABhX.f6rOkeW : 0) == 0 && i3 == 0) ? false : true));
        this.rGxYDgGQl.setValue(Boolean.valueOf(fkhE9OMk.ezDzCv6));
        cZrAJ4e czraj4e = this.ul9uLJUM;
        if (z2) {
            czraj4e.getClass();
            if (i3 < TimelineKeyframeEngine.ezDzCv6) {
                DpV6Uo.ezDzCv6("scrollOffset should be non-negative");
            }
            czraj4e.ezDzCv6.ADIKda(i3);
        } else {
            czraj4e.getClass();
            if (ldABhX != null) {
                PoseTrack_LHyLa1wa[] lHyLa1waArr = ldABhX.whjgU;
                PoseTrack_LHyLa1wa lHyLa1wa = lHyLa1waArr.length == 0 ? null : lHyLa1waArr[0];
                if (lHyLa1wa != null) {
                    obj = lHyLa1wa.whjgU;
                    czraj4e.l844Z = obj;
                    if (!czraj4e.ul9uLJUM || i2 > 0) {
                        czraj4e.ul9uLJUM = true;
                        if (i3 < TimelineKeyframeEngine.ezDzCv6) {
                            DpV6Uo.ezDzCv6("scrollOffset should be non-negative (" + i3 + ')');
                        }
                        if (ldABhX != null) {
                            PoseTrack_LHyLa1wa[] lHyLa1waArr2 = ldABhX.whjgU;
                            PoseTrack_LHyLa1wa lHyLa1wa2 = lHyLa1waArr2.length != 0 ? lHyLa1waArr2[0] : null;
                            if (lHyLa1wa2 != null) {
                                i = lHyLa1wa2.f6rOkeW;
                                czraj4e.f6rOkeW(i, i3);
                            }
                        }
                        i = 0;
                        czraj4e.f6rOkeW(i, i3);
                    }
                    if (this.ADIKda) {
                        YQgjW1oa yQgjW1oa = this.f6rOkeW;
                        vu2EyTO vu2eyto = (vu2EyTO) yQgjW1oa.l844Z;
                        int i4 = yQgjW1oa.f6rOkeW;
                        boolean z3 = yQgjW1oa.whjgU;
                        if (i4 != -1 && !list.isEmpty() && i4 != YQgjW1oa.whjgU(fkhE9OMk, z3)) {
                            yQgjW1oa.f6rOkeW = -1;
                            Object[] objArr = vu2eyto.ADIKda;
                            int i5 = vu2eyto.QVd7WzeM;
                            for (int i6 = 0; i6 < i5; i6++) {
                                ((WF91rOL2) objArr[i6]).cancel();
                            }
                            vu2eyto.ADIKda();
                        }
                        int i7 = yQgjW1oa.ezDzCv6;
                        if (i7 != -1 && yQgjW1oa.ul9uLJUM != TimelineKeyframeEngine.ezDzCv6 && i7 != i2 && !list.isEmpty()) {
                            int whjgU = YQgjW1oa.whjgU(fkhE9OMk, yQgjW1oa.ul9uLJUM < TimelineKeyframeEngine.ezDzCv6);
                            int Ads_i8 = yQgjW1oa.ul9uLJUM < TimelineKeyframeEngine.ezDzCv6 ? ((PoseTrack_LHyLa1wa) BVWVeKmIb.Kw4VCW3(list)).f6rOkeW + 1 : ((PoseTrack_LHyLa1wa) BVWVeKmIb.K54fJgGL(list)).f6rOkeW - 1;
                            if (Ads_i8 >= 0 && Ads_i8 < i2 && whjgU != yQgjW1oa.f6rOkeW && whjgU >= 0) {
                                yQgjW1oa.f6rOkeW = whjgU;
                                vu2eyto.ADIKda();
                                vu2eyto.l844Z(this.K9OlLG.l844Z(whjgU), vu2eyto.QVd7WzeM);
                            }
                        }
                        yQgjW1oa.ezDzCv6 = i2;
                    }
                }
            }
            obj = null;
            czraj4e.l844Z = obj;
            if (!czraj4e.ul9uLJUM) {
            }
            czraj4e.ul9uLJUM = true;
            if (i3 < TimelineKeyframeEngine.ezDzCv6) {
            }
            if (ldABhX != null) {
            }
            i = 0;
            czraj4e.f6rOkeW(i, i3);
            if (this.ADIKda) {
            }
        }
        if (Ads_z) {
            this.v1apS.wZgCypW(fkhE9OMk.UgSSdblux, fkhE9OMk.ADIKda, fkhE9OMk.pCMOplmOO);
        }
    }

    @Override // defpackage.BjKJWH
    public final boolean ezDzCv6() {
        return ((Boolean) this.rGxYDgGQl.getValue()).booleanValue();
    }

    @Override // defpackage.BjKJWH
    public final boolean f6rOkeW() {
        return this.pCMOplmOO.f6rOkeW();
    }

    @Override // defpackage.BjKJWH
    public final float l844Z(float f) {
        return this.pCMOplmOO.l844Z(f);
    }

    public final void pCMOplmOO(float f, FkhE9OMk fkhE9OMk) {
        if (this.ADIKda) {
            YQgjW1oa yQgjW1oa = this.f6rOkeW;
            vu2EyTO vu2eyto = (vu2EyTO) yQgjW1oa.l844Z;
            List list = fkhE9OMk.yzolvGg;
            List list2 = fkhE9OMk.yzolvGg;
            m2OfPOg7 m2ofpog7 = fkhE9OMk.VqSO4Lt;
            if (!list.isEmpty()) {
                int i = 0;
                boolean Ads_z = f < TimelineKeyframeEngine.ezDzCv6;
                int whjgU = YQgjW1oa.whjgU(fkhE9OMk, Ads_z);
                int i2 = Ads_z ? ((PoseTrack_LHyLa1wa) BVWVeKmIb.Kw4VCW3(list2)).f6rOkeW + 1 : ((PoseTrack_LHyLa1wa) BVWVeKmIb.K54fJgGL(list2)).f6rOkeW - 1;
                if (i2 >= 0 && i2 < fkhE9OMk.K9OlLG) {
                    if (whjgU != yQgjW1oa.f6rOkeW && whjgU >= 0) {
                        if (yQgjW1oa.whjgU != Ads_z) {
                            Object[] objArr = vu2eyto.ADIKda;
                            int i3 = vu2eyto.QVd7WzeM;
                            for (int i4 = 0; i4 < i3; i4++) {
                                ((WF91rOL2) objArr[i4]).cancel();
                            }
                        }
                        yQgjW1oa.whjgU = Ads_z;
                        yQgjW1oa.f6rOkeW = whjgU;
                        vu2eyto.ADIKda();
                        vu2eyto.l844Z(this.K9OlLG.l844Z(whjgU), vu2eyto.QVd7WzeM);
                    }
                    if (Ads_z) {
                        PoseTrack_LHyLa1wa lHyLa1wa = (PoseTrack_LHyLa1wa) BVWVeKmIb.Kw4VCW3(list2);
                        if (((EffectDef_Vc02bE4.jFnKp(lHyLa1wa, m2ofpog7) + ((int) (m2ofpog7 == m2OfPOg7.ADIKda ? lHyLa1wa.LyrUgTu & 4294967295L : lHyLa1wa.LyrUgTu >> 32))) + fkhE9OMk.rj2oTU) - fkhE9OMk.wZgCypW < (-f)) {
                            Object[] objArr2 = vu2eyto.ADIKda;
                            int i5 = vu2eyto.QVd7WzeM;
                            while (i < i5) {
                                ((WF91rOL2) objArr2[i]).f6rOkeW();
                                i++;
                            }
                        }
                    } else if (fkhE9OMk.LyrUgTu - EffectDef_Vc02bE4.jFnKp((PoseTrack_LHyLa1wa) BVWVeKmIb.K54fJgGL(list2), m2ofpog7) < f) {
                        Object[] objArr3 = vu2eyto.ADIKda;
                        int i6 = vu2eyto.QVd7WzeM;
                        while (i < i6) {
                            ((WF91rOL2) objArr3[i]).f6rOkeW();
                            i++;
                        }
                    }
                }
            }
            yQgjW1oa.ul9uLJUM = f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (UI_r6.pCMOplmOO.ul9uLJUM(r7, r8, r0) != r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (UI_r6.ETXmI.pCMOplmOO(r0) == r5) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.BjKJWH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(ThEksu thEksu, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        jbSJ1HuKC jbsj1hukc;
        int i;
        HZG6iE9 hZG6iE92;
        if (zoQjxgQI instanceof jbSJ1HuKC) {
            jbsj1hukc = (jbSJ1HuKC) zoQjxgQI;
            int i2 = jbsj1hukc.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jbsj1hukc.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj = jbsj1hukc.QVd7WzeM;
                i = jbsj1hukc.yzolvGg;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    jbsj1hukc.ADIKda = thEksu;
                    jbsj1hukc.AAWjF6fH = (ml5g8EE) hZG6iE9;
                    jbsj1hukc.yzolvGg = 1;
                    hZG6iE92 = hZG6iE9;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    HZG6iE9 hZG6iE93 = (HZG6iE9) jbsj1hukc.AAWjF6fH;
                    thEksu = jbsj1hukc.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    hZG6iE92 = hZG6iE93;
                }
                jbsj1hukc.ADIKda = null;
                jbsj1hukc.AAWjF6fH = null;
                jbsj1hukc.yzolvGg = 2;
            }
        }
        jbsj1hukc = new jbSJ1HuKC(this, zoQjxgQI);
        Object obj2 = jbsj1hukc.QVd7WzeM;
        i = jbsj1hukc.yzolvGg;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        jbsj1hukc.ADIKda = null;
        jbsj1hukc.AAWjF6fH = null;
        jbsj1hukc.yzolvGg = 2;
    }

    @Override // defpackage.BjKJWH
    public final boolean whjgU() {
        return ((Boolean) this.O6GpiiET.getValue()).booleanValue();
    }
}
