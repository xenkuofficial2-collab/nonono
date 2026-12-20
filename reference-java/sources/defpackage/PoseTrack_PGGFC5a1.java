package defpackage;

import androidx.compose.foundation.lazy.layout.BJ6if9D7;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_PGGFC5a1 implements BjKJWH {
    public static final WorkMgr_kKz4q kYyJL6z = GLRender_Nah0nt.BeCsUfuE(new kqX6QuKU(10), new Graphics_Owk69U7t(28));
    public final boolean AAWjF6fH;
    public final R7rNW ADIKda;
    public final aDOqF ETXmI;
    public final fz3a4 HFMOOd6dn;
    public final PoseTrack_mLnolHr K9OlLG;
    public final WorkMgr_UtE8I3HR0 LjzdkTaiR;
    public final BJ6if9D7 LyrUgTu;
    public final DataModel_V5wTnZ O6GpiiET;
    public MKA2OqNGg QVd7WzeM;
    public final DataModel_V5wTnZ UgSSdblux;
    public final UI_ld9AgrP2i VqSO4Lt;
    public IuXBIv8 ezDzCv6;
    public final YQgjW1oa f6rOkeW;
    public final cZrAJ4e l844Z;
    public float pCMOplmOO;
    public final YUeN5ejVD qLct9R1Ik;
    public final DataModel_V5wTnZ rGxYDgGQl;
    public final bcOBOeMNL rj2oTU;
    public boolean ul9uLJUM;
    public final bcOBOeMNL v1apS;
    public final UI_UCRH6ME wZgCypW;
    public boolean whjgU;
    public final jibbSHc83 yzolvGg;

    public PoseTrack_PGGFC5a1(int i, int i2) {
        YQgjW1oa yQgjW1oa = new YQgjW1oa();
        yQgjW1oa.f6rOkeW = -1;
        yQgjW1oa.ezDzCv6 = -1;
        this.f6rOkeW = yQgjW1oa;
        this.l844Z = new cZrAJ4e(i, i2, 1);
        this.UgSSdblux = new DataModel_V5wTnZ(bX7eL.f6rOkeW, DepthMeshTextureRenderer.lfEweIeJ);
        this.HFMOOd6dn = new fz3a4();
        this.ADIKda = new R7rNW(new knpFlr2(15, this));
        this.AAWjF6fH = true;
        this.ETXmI = new aDOqF(this, 1);
        this.yzolvGg = new jibbSHc83();
        this.LyrUgTu = new BJ6if9D7();
        this.wZgCypW = new UI_UCRH6ME(9);
        this.K9OlLG = new PoseTrack_mLnolHr(new GLRender_SUeOQ7x(this, i));
        this.VqSO4Lt = new UI_ld9AgrP2i(10, this);
        this.qLct9R1Ik = new YUeN5ejVD();
        this.rj2oTU = AudioDecodeAAC_Merged.qLct9R1Ik();
        Boolean bool = Boolean.FALSE;
        this.rGxYDgGQl = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.O6GpiiET = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.v1apS = AudioDecodeAAC_Merged.qLct9R1Ik();
        this.LjzdkTaiR = new WorkMgr_UtE8I3HR0(6);
    }

    public static Object UgSSdblux(PoseTrack_PGGFC5a1 pGGFC5a1, int i, ml5g8EE ml5g8ee) {
        pGGFC5a1.getClass();
        Object ul9uLJUM = pGGFC5a1.ul9uLJUM(ThEksu.ADIKda, new Billing_tJO1yKvz(pGGFC5a1, i, null), ml5g8ee);
        return ul9uLJUM == cHVQD.ADIKda ? ul9uLJUM : RHta768t.f6rOkeW;
    }

    public final IuXBIv8 AAWjF6fH() {
        return (IuXBIv8) this.UgSSdblux.getValue();
    }

    public final int ADIKda() {
        return this.l844Z.ezDzCv6.HFMOOd6dn();
    }

    public final void ETXmI(int i) {
        cZrAJ4e czraj4e = this.l844Z;
        if (czraj4e.whjgU.HFMOOd6dn() != i || czraj4e.ezDzCv6.HFMOOd6dn() != 0) {
            BJ6if9D7 bJ6if9D7 = this.LyrUgTu;
            bJ6if9D7.ul9uLJUM();
            bJ6if9D7.whjgU = null;
        }
        czraj4e.f6rOkeW(i, 0);
        czraj4e.l844Z = null;
        MKA2OqNGg mKA2OqNGg = this.QVd7WzeM;
        if (mKA2OqNGg != null) {
            mKA2OqNGg.QVd7WzeM();
        }
    }

    public final void HFMOOd6dn(IuXBIv8 iuXBIv8, boolean Ads_z, boolean z2) {
        String str;
        long j;
        List list = iuXBIv8.QVd7WzeM;
        int i = iuXBIv8.LyrUgTu;
        int i2 = iuXBIv8.whjgU;
        PoseTrack_YlTQSAJ ylTQSAJ = iuXBIv8.f6rOkeW;
        this.K9OlLG.l844Z = list.size();
        WorkMgr_UtE8I3HR0 utE8I3HR0 = this.LjzdkTaiR;
        cZrAJ4e czraj4e = this.l844Z;
        if (!Ads_z && this.whjgU) {
            this.ezDzCv6 = iuXBIv8;
            pXEiAqk kYyJL6z2 = Graphics_eUIIUBuip.kYyJL6z();
            dLG4I l844Z = kYyJL6z2 != null ? kYyJL6z2.l844Z() : null;
            pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z2);
            try {
                if (((Number) ((G4tDHF71Z) utE8I3HR0.QVd7WzeM).AAWjF6fH.getValue()).floatValue() != TimelineKeyframeEngine.ezDzCv6 && ylTQSAJ != null && ylTQSAJ.f6rOkeW == czraj4e.whjgU.HFMOOd6dn() && i2 == czraj4e.ezDzCv6.HFMOOd6dn()) {
                    gmEdy1 gmedy1 = (gmEdy1) utE8I3HR0.AAWjF6fH;
                    if (gmedy1 != null) {
                        gmedy1.f6rOkeW(null);
                    }
                    utE8I3HR0.QVd7WzeM = new G4tDHF71Z(EffectDef_uz.HFMOOd6dn, Float.valueOf(TimelineKeyframeEngine.ezDzCv6), null, 60);
                }
                return;
            } finally {
                Graphics_eUIIUBuip.efpUr(kYyJL6z2, u7AVZt5, l844Z);
            }
        }
        if (Ads_z) {
            this.whjgU = true;
        }
        this.O6GpiiET.setValue(Boolean.valueOf(((ylTQSAJ != null ? ylTQSAJ.f6rOkeW : 0) == 0 && i2 == 0) ? false : true));
        this.rGxYDgGQl.setValue(Boolean.valueOf(iuXBIv8.ezDzCv6));
        this.pCMOplmOO -= iuXBIv8.ul9uLJUM;
        this.UgSSdblux.setValue(iuXBIv8);
        if (z2) {
            czraj4e.getClass();
            if (i2 < TimelineKeyframeEngine.ezDzCv6) {
                DpV6Uo.ezDzCv6("scrollOffset should be non-negative");
            }
            czraj4e.ezDzCv6.ADIKda(i2);
        } else {
            PoseTrack_YlTQSAJ ylTQSAJ2 = (PoseTrack_YlTQSAJ) BVWVeKmIb.Jtx7w0m(list);
            PoseTrack_YlTQSAJ ylTQSAJ3 = (PoseTrack_YlTQSAJ) BVWVeKmIb.NrZbcH(list);
            if (ylTQSAJ2 != null) {
                str = "scrollOffset should be non-negative";
                j = ylTQSAJ2.f6rOkeW;
            } else {
                str = "scrollOffset should be non-negative";
                j = -1;
            }
            EffectDef_lr.UhKhm3qDn(j, "firstVisibleItem:index");
            EffectDef_lr.UhKhm3qDn(ylTQSAJ3 != null ? ylTQSAJ3.f6rOkeW : -1L, "lastVisibleItem:index");
            czraj4e.getClass();
            czraj4e.l844Z = ylTQSAJ != null ? ylTQSAJ.ADIKda : null;
            if (czraj4e.ul9uLJUM || i > 0) {
                czraj4e.ul9uLJUM = true;
                if (i2 < TimelineKeyframeEngine.ezDzCv6) {
                    DpV6Uo.ezDzCv6(str);
                }
                czraj4e.f6rOkeW(ylTQSAJ != null ? ylTQSAJ.f6rOkeW : 0, i2);
            }
            if (this.AAWjF6fH) {
                YQgjW1oa yQgjW1oa = this.f6rOkeW;
                int i3 = yQgjW1oa.f6rOkeW;
                boolean z3 = yQgjW1oa.whjgU;
                if (i3 != -1 && !list.isEmpty() && i3 != YQgjW1oa.f6rOkeW(iuXBIv8, z3)) {
                    yQgjW1oa.f6rOkeW = -1;
                    WF91rOL2 wF91rOL2 = (WF91rOL2) yQgjW1oa.l844Z;
                    if (wF91rOL2 != null) {
                        wF91rOL2.cancel();
                    }
                    yQgjW1oa.l844Z = null;
                }
                int i4 = yQgjW1oa.ezDzCv6;
                if (i4 != -1 && yQgjW1oa.ul9uLJUM != TimelineKeyframeEngine.ezDzCv6 && i4 != i && !list.isEmpty()) {
                    int f6rOkeW = YQgjW1oa.f6rOkeW(iuXBIv8, yQgjW1oa.ul9uLJUM < TimelineKeyframeEngine.ezDzCv6);
                    if (f6rOkeW >= 0 && f6rOkeW < i) {
                        yQgjW1oa.f6rOkeW = f6rOkeW;
                        yQgjW1oa.l844Z = UI_ld9AgrP2i.LyrUgTu(this.VqSO4Lt, f6rOkeW);
                    }
                }
                yQgjW1oa.ezDzCv6 = i;
            }
        }
        if (Ads_z) {
            utE8I3HR0.wZgCypW(iuXBIv8.UgSSdblux, iuXBIv8.ADIKda, iuXBIv8.pCMOplmOO);
        }
    }

    public final void QVd7WzeM(float f, IuXBIv8 iuXBIv8) {
        WF91rOL2 wF91rOL2;
        WF91rOL2 wF91rOL22;
        if (this.AAWjF6fH) {
            boolean isEmpty = iuXBIv8.QVd7WzeM.isEmpty();
            YQgjW1oa yQgjW1oa = this.f6rOkeW;
            if (!isEmpty) {
                boolean Ads_z = f < TimelineKeyframeEngine.ezDzCv6;
                int f6rOkeW = YQgjW1oa.f6rOkeW(iuXBIv8, Ads_z);
                if (f6rOkeW >= 0 && f6rOkeW < iuXBIv8.LyrUgTu) {
                    if (f6rOkeW != yQgjW1oa.f6rOkeW) {
                        if (yQgjW1oa.whjgU != Ads_z) {
                            yQgjW1oa.f6rOkeW = -1;
                            WF91rOL2 wF91rOL23 = (WF91rOL2) yQgjW1oa.l844Z;
                            if (wF91rOL23 != null) {
                                wF91rOL23.cancel();
                            }
                            yQgjW1oa.l844Z = null;
                        }
                        yQgjW1oa.whjgU = Ads_z;
                        yQgjW1oa.f6rOkeW = f6rOkeW;
                        yQgjW1oa.l844Z = UI_ld9AgrP2i.LyrUgTu(this.VqSO4Lt, f6rOkeW);
                    }
                    List list = iuXBIv8.QVd7WzeM;
                    if (Ads_z) {
                        PoseTrack_YlTQSAJ ylTQSAJ = (PoseTrack_YlTQSAJ) BVWVeKmIb.Kw4VCW3(list);
                        if (((ylTQSAJ.ETXmI + ylTQSAJ.yzolvGg) + iuXBIv8.VqSO4Lt) - iuXBIv8.yzolvGg < (-f) && (wF91rOL22 = (WF91rOL2) yQgjW1oa.l844Z) != null) {
                            wF91rOL22.f6rOkeW();
                        }
                    } else if (iuXBIv8.ETXmI - ((PoseTrack_YlTQSAJ) BVWVeKmIb.K54fJgGL(list)).ETXmI < f && (wF91rOL2 = (WF91rOL2) yQgjW1oa.l844Z) != null) {
                        wF91rOL2.f6rOkeW();
                    }
                }
            }
            yQgjW1oa.ul9uLJUM = f;
        }
    }

    @Override // defpackage.BjKJWH
    public final boolean ezDzCv6() {
        return ((Boolean) this.rGxYDgGQl.getValue()).booleanValue();
    }

    @Override // defpackage.BjKJWH
    public final boolean f6rOkeW() {
        return this.ADIKda.f6rOkeW();
    }

    @Override // defpackage.BjKJWH
    public final float l844Z(float f) {
        return this.ADIKda.l844Z(f);
    }

    public final int pCMOplmOO() {
        return this.l844Z.whjgU.HFMOOd6dn();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (UI_r6.ADIKda.ul9uLJUM(r7, r8, r0) != r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (UI_r6.yzolvGg.pCMOplmOO(r0) == r5) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.BjKJWH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(ThEksu thEksu, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        fBbSz fbbsz;
        int i;
        HZG6iE9 hZG6iE92;
        if (zoQjxgQI instanceof fBbSz) {
            fbbsz = (fBbSz) zoQjxgQI;
            int i2 = fbbsz.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fbbsz.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj = fbbsz.QVd7WzeM;
                i = fbbsz.yzolvGg;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    fbbsz.ADIKda = thEksu;
                    fbbsz.AAWjF6fH = (ml5g8EE) hZG6iE9;
                    fbbsz.yzolvGg = 1;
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
                    HZG6iE9 hZG6iE93 = (HZG6iE9) fbbsz.AAWjF6fH;
                    thEksu = fbbsz.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    hZG6iE92 = hZG6iE93;
                }
                fbbsz.ADIKda = null;
                fbbsz.AAWjF6fH = null;
                fbbsz.yzolvGg = 2;
            }
        }
        fbbsz = new fBbSz(this, zoQjxgQI);
        Object obj2 = fbbsz.QVd7WzeM;
        i = fbbsz.yzolvGg;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        fbbsz.ADIKda = null;
        fbbsz.AAWjF6fH = null;
        fbbsz.yzolvGg = 2;
    }

    @Override // defpackage.BjKJWH
    public final boolean whjgU() {
        return ((Boolean) this.O6GpiiET.getValue()).booleanValue();
    }
}
