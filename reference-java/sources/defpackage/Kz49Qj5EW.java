package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Kz49Qj5EW extends WPeoRG implements iYGErAw52, PncqM, p2qBjXAnJ, S75vzb, cyF6uYmy, vjDYg7, lSNejU, zDXvvp, WC03US, iYghCe, TOVfE716, YJHUTS, bbtW6mww, Hawi2 {
    public ZKvxV LjzdkTaiR;
    public XCnR6 kYyJL6z;
    public HashSet u7AVZt5;

    @Override // defpackage.iYGErAw52
    public final int CaRhJh1(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        return ((EFNhD8tqv) zKvxV).ezDzCv6(new C0Vyclqi(v9ecn1gai, v9ecn1gai.getLayoutDirection()), new kpo2EdRwR(udni3or, p8cKyW.AAWjF6fH, bJhuj3Zx.AAWjF6fH, 1), WbezOwy.whjgU(0, i, 0, 13)).getHeight();
    }

    @Override // defpackage.lSNejU
    public final Object DVehOvVpO(Object obj) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        return (dkLJlX9z) zKvxV;
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        tDwmhV29();
    }

    @Override // defpackage.zDXvvp
    public final void K9OlLG(HCC68jVF hCC68jVF) {
    }

    @Override // defpackage.bbtW6mww
    public final boolean LjzdkTaiR() {
        return this.v1apS;
    }

    public final void MknLd6D() {
        if (this.v1apS) {
            this.u7AVZt5.clear();
            ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getSnapshotObserver().f6rOkeW(this, PoseTrack_b2K87u.efpUr, new VL4Ok(this, 1));
        }
    }

    @Override // defpackage.PncqM
    public final void NypfFTf() {
        EffectDef_ZbzY8.O6GpiiET(this);
    }

    @Override // defpackage.iYghCe
    public final void Nz1TwXGk(EuNWYEeI euNWYEeI) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        C7CkTP.whjgU("onFocusEvent called on wrong node");
        zKvxV.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.iYGErAw52
    public final int RJNeFuOXC(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        return ((EFNhD8tqv) zKvxV).ezDzCv6(new C0Vyclqi(v9ecn1gai, v9ecn1gai.getLayoutDirection()), new kpo2EdRwR(udni3or, p8cKyW.ADIKda, bJhuj3Zx.AAWjF6fH, 1), WbezOwy.whjgU(0, i, 0, 13)).getHeight();
    }

    public final void SVzd8(boolean Ads_z) {
        if (!this.v1apS) {
            C7CkTP.whjgU("initializeModifier called on unattached node");
        }
        ZKvxV zKvxV = this.LjzdkTaiR;
        if ((this.QVd7WzeM & 32) != 0) {
            if (zKvxV instanceof fMBjbmk) {
                VL4Ok vL4Ok = new VL4Ok(this, 0);
                V4v3QFHZ v4v3QFHZ = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).Kw4VCW3;
                if (v4v3QFHZ.UgSSdblux(vL4Ok) < 0) {
                    v4v3QFHZ.f6rOkeW(vL4Ok);
                }
            }
            if (zKvxV instanceof ec9d6tqP) {
                ec9d6tqP ec9d6tqp = (ec9d6tqP) zKvxV;
                XCnR6 xCnR6 = this.kYyJL6z;
                if (xCnR6 == null || !xCnR6.v1apS(ec9d6tqp.getKey())) {
                    XCnR6 xCnR62 = new XCnR6();
                    xCnR62.LyrUgTu = ec9d6tqp;
                    this.kYyJL6z = xCnR62;
                    ZIqgK zIqgK = (ZIqgK) EffectDef_ts0.tGbU5au(this).HyZdy.LyrUgTu;
                    zIqgK.getClass();
                    if (zIqgK.LjzdkTaiR) {
                        J38UB modifierLocalManager = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getModifierLocalManager();
                        wdpiQb key = ec9d6tqp.getKey();
                        modifierLocalManager.whjgU.ezDzCv6(this);
                        modifierLocalManager.ezDzCv6.ezDzCv6(key);
                        modifierLocalManager.f6rOkeW();
                    }
                } else {
                    xCnR6.LyrUgTu = ec9d6tqp;
                    J38UB modifierLocalManager2 = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getModifierLocalManager();
                    wdpiQb key2 = ec9d6tqp.getKey();
                    modifierLocalManager2.whjgU.ezDzCv6(this);
                    modifierLocalManager2.ezDzCv6.ezDzCv6(key2);
                    modifierLocalManager2.f6rOkeW();
                }
            }
        }
        if ((this.QVd7WzeM & 4) != 0 && !Ads_z) {
            EffectDef_ts0.rinpGNjq6(this, 2).PnSrZ3uQZ();
        }
        if ((this.QVd7WzeM & 2) != 0) {
            ZIqgK zIqgK2 = (ZIqgK) EffectDef_ts0.tGbU5au(this).HyZdy.LyrUgTu;
            zIqgK2.getClass();
            if (zIqgK2.LjzdkTaiR) {
                S5IhT s5IhT = this.K9OlLG;
                s5IhT.getClass();
                ((dp4u2xsIm) s5IhT).XONlhL95(this);
                BRiN4vv bRiN4vv = s5IhT.udFZ2CUi;
                if (bRiN4vv != null) {
                    ((c4e4WJvLo) bRiN4vv).ezDzCv6();
                }
            }
            if (!Ads_z) {
                EffectDef_ts0.rinpGNjq6(this, 2).PnSrZ3uQZ();
                EffectDef_ts0.tGbU5au(this).JDp16();
            }
        }
        if (zKvxV instanceof aDOqF) {
            aDOqF adoqf = (aDOqF) zKvxV;
            MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(this);
            switch (adoqf.f6rOkeW) {
                case 0:
                    ((PoseTrack_SJR6O0) adoqf.whjgU).AAWjF6fH = tGbU5au;
                    break;
                case 1:
                    ((PoseTrack_PGGFC5a1) adoqf.whjgU).QVd7WzeM = tGbU5au;
                    break;
                default:
                    ((FIA8Zj) adoqf.whjgU).kYyJL6z.setValue(tGbU5au);
                    break;
            }
        }
        if ((this.QVd7WzeM & 256) != 0 && (zKvxV instanceof jibbSHc83)) {
            ZIqgK zIqgK3 = (ZIqgK) EffectDef_ts0.tGbU5au(this).HyZdy.LyrUgTu;
            zIqgK3.getClass();
            if (zIqgK3.LjzdkTaiR) {
                EffectDef_ts0.tGbU5au(this).JDp16();
            }
        }
        int i = this.QVd7WzeM;
        if ((i & 16) != 0 && (zKvxV instanceof qEHlM0)) {
            ((qEHlM0) zKvxV).ul9uLJUM.AAWjF6fH = this.K9OlLG;
        }
        if ((i & 8) != 0) {
            ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).nccOKIk2y();
        }
    }

    @Override // defpackage.iYGErAw52
    public final int UgSSdblux(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        return ((EFNhD8tqv) zKvxV).ezDzCv6(new C0Vyclqi(v9ecn1gai, v9ecn1gai.getLayoutDirection()), new kpo2EdRwR(udni3or, p8cKyW.AAWjF6fH, bJhuj3Zx.ADIKda, 1), WbezOwy.whjgU(0, 0, i, 7)).getWidth();
    }

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        SVzd8(true);
    }

    @Override // defpackage.WC03US
    public final void WfEYtijf(S5IhT s5IhT) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        jibbSHc83 jibbshc83 = (jibbSHc83) zKvxV;
        ArrayList arrayList = jibbshc83.whjgU;
        if (jibbshc83.f6rOkeW) {
            return;
        }
        jibbshc83.f6rOkeW = true;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Skjdi) arrayList.get(i)).resumeWith(RHta768t.f6rOkeW);
        }
        arrayList.clear();
    }

    @Override // defpackage.p2qBjXAnJ
    public final void YjE2wtb2(ve0l8Zy8R ve0l8zy8r) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        ve0l8Zy8R HFMOOd6dn = ((U1Z7Fe6Dz) zKvxV).HFMOOd6dn();
        ve0l8zy8r.getClass();
        J0ipPBO j0ipPBO = ve0l8zy8r.ADIKda;
        if (HFMOOd6dn.QVd7WzeM) {
            ve0l8zy8r.QVd7WzeM = true;
        }
        if (HFMOOd6dn.ETXmI) {
            ve0l8zy8r.ETXmI = true;
        }
        J0ipPBO j0ipPBO2 = HFMOOd6dn.ADIKda;
        Object[] objArr = j0ipPBO2.whjgU;
        Object[] objArr2 = j0ipPBO2.ezDzCv6;
        long[] jArr = j0ipPBO2.f6rOkeW;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        y2rNGlqb y2rnglqb = (y2rNGlqb) obj;
                        if (!j0ipPBO.whjgU(y2rnglqb)) {
                            j0ipPBO.yzolvGg(y2rnglqb, obj2);
                        } else if (obj2 instanceof mVN6m5) {
                            Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(y2rnglqb);
                            HFMOOd6dn2.getClass();
                            mVN6m5 mvn6m5 = (mVN6m5) HFMOOd6dn2;
                            String str = mvn6m5.f6rOkeW;
                            if (str == null) {
                                str = ((mVN6m5) obj2).f6rOkeW;
                            }
                            EevsR eevsR = mvn6m5.whjgU;
                            if (eevsR == null) {
                                eevsR = ((mVN6m5) obj2).whjgU;
                            }
                            j0ipPBO.yzolvGg(y2rnglqb, new mVN6m5(str, eevsR));
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.PncqM
    public final void bZnQgG(T77YT68 t77yt68) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        lwH0w.kYyJL6z(zKvxV);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0122 A[ORIG_RETURN, RETURN] */
    @Override // defpackage.S75vzb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void efpUr(X2nRp x2nRp, gLc475y7 glc475y7, long j) {
        boolean Ads_z;
        boolean z2;
        boolean z3;
        U7tpG u7tpG;
        U7tpG u7tpG2;
        gLc475y7 glc475y72;
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        Graphics_hp hpVar = ((qEHlM0) zKvxV).ul9uLJUM;
        qEHlM0 qehlm0 = (qEHlM0) hpVar.yzolvGg;
        List list = x2nRp.f6rOkeW;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            NwW454 nwW454 = (NwW454) list.get(i);
            if (EffectDef_AzTh91e.yzolvGg(nwW454) || EffectDef_AzTh91e.wZgCypW(nwW454)) {
                Ads_z = false;
                break;
            }
        }
        Ads_z = true;
        if (Ads_z) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!((NwW454) list.get(i2)).whjgU()) {
                }
            }
            z2 = true;
            if (!qehlm0.ezDzCv6) {
                int size3 = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size3) {
                        NwW454 nwW4542 = (NwW454) list.get(i3);
                        if (EffectDef_AzTh91e.yzolvGg(nwW4542) || EffectDef_AzTh91e.wZgCypW(nwW4542)) {
                            break;
                        } else {
                            i3++;
                        }
                    } else if (!z2) {
                        z3 = false;
                    }
                }
            }
            z3 = true;
            u7tpG = (U7tpG) hpVar.QVd7WzeM;
            u7tpG2 = U7tpG.QVd7WzeM;
            glc475y72 = gLc475y7.QVd7WzeM;
            if (u7tpG != u7tpG2) {
                if (glc475y7 == gLc475y7.ADIKda && z3) {
                    hpVar.ETXmI = x2nRp;
                    hpVar.f6rOkeW(x2nRp, !Ads_z || qehlm0.ezDzCv6);
                }
                if (glc475y7 == gLc475y7.AAWjF6fH && Ads_z && x2nRp == ((X2nRp) hpVar.ETXmI) && qehlm0.ezDzCv6) {
                    int size4 = list.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        ((NwW454) list.get(i4)).f6rOkeW();
                    }
                }
                if (glc475y7 == glc475y72 && !z3 && x2nRp != ((X2nRp) hpVar.ETXmI)) {
                    hpVar.f6rOkeW(x2nRp, true);
                }
            }
            if (glc475y7 != glc475y72) {
                int size5 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size5) {
                        hpVar.QVd7WzeM = U7tpG.ADIKda;
                        ((qEHlM0) hpVar.yzolvGg).ezDzCv6 = false;
                        hpVar.ETXmI = null;
                        break;
                    } else if (!EffectDef_AzTh91e.wZgCypW((NwW454) list.get(i5))) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (x2nRp == ((X2nRp) hpVar.ETXmI) && Ads_z) {
                    int size6 = list.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size6) {
                            break;
                        }
                        if (!((NwW454) list.get(i6)).whjgU()) {
                            i6++;
                        } else if (!qehlm0.ezDzCv6) {
                            hpVar.l844Z(x2nRp);
                            return;
                        }
                    }
                    int size7 = list.size();
                    for (int i7 = 0; i7 < size7; i7++) {
                        ((NwW454) list.get(i7)).f6rOkeW();
                    }
                    return;
                }
                return;
            }
            return;
        }
        z2 = false;
        if (!qehlm0.ezDzCv6) {
        }
        z3 = true;
        u7tpG = (U7tpG) hpVar.QVd7WzeM;
        u7tpG2 = U7tpG.QVd7WzeM;
        glc475y72 = gLc475y7.QVd7WzeM;
        if (u7tpG != u7tpG2) {
        }
        if (glc475y7 != glc475y72) {
        }
    }

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        return ((EFNhD8tqv) zKvxV).ezDzCv6(fcxfHPJn, udni3or, j);
    }

    @Override // defpackage.Hawi2
    public final RIs4oPKOG f6rOkeW() {
        return EffectDef_ts0.tGbU5au(this).rDKpR1;
    }

    @Override // defpackage.S75vzb
    public final boolean fOimT() {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        ((qEHlM0) zKvxV).ul9uLJUM.getClass();
        return true;
    }

    @Override // defpackage.Hawi2
    public final bf7HG getLayoutDirection() {
        return EffectDef_ts0.tGbU5au(this).lfEweIeJ;
    }

    @Override // defpackage.S75vzb
    public final void jFnKp() {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        Graphics_hp hpVar = ((qEHlM0) zKvxV).ul9uLJUM;
        U7tpG u7tpG = (U7tpG) hpVar.QVd7WzeM;
        qEHlM0 qehlm0 = (qEHlM0) hpVar.yzolvGg;
        if (u7tpG == U7tpG.AAWjF6fH) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0);
            obtain.setSource(0);
            ((JdAbfZ) qehlm0.pCMOplmOO()).invoke(obtain);
            obtain.recycle();
            hpVar.QVd7WzeM = U7tpG.ADIKda;
            qehlm0.ezDzCv6 = false;
            hpVar.ETXmI = null;
        }
    }

    @Override // defpackage.Hawi2
    public final long l844Z() {
        return EffectDef_VVuLd.w1oFEcp8(EffectDef_ts0.rinpGNjq6(this, Token.CATCH).QVd7WzeM);
    }

    @Override // defpackage.TOVfE716
    public final void lfEweIeJ(yDNLzDdl0 ydnlzddl0) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        C7CkTP.whjgU("applyFocusProperties called on wrong node");
        zKvxV.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.zDXvvp
    public final void rj2oTU(long j) {
    }

    public final void tDwmhV29() {
        if (!this.v1apS) {
            C7CkTP.whjgU("unInitializeModifier called on unattached node");
        }
        ZKvxV zKvxV = this.LjzdkTaiR;
        if ((this.QVd7WzeM & 32) != 0) {
            if (zKvxV instanceof ec9d6tqP) {
                J38UB modifierLocalManager = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getModifierLocalManager();
                wdpiQb key = ((ec9d6tqP) zKvxV).getKey();
                modifierLocalManager.ul9uLJUM.ezDzCv6(EffectDef_ts0.tGbU5au(this));
                modifierLocalManager.l844Z.ezDzCv6(key);
                modifierLocalManager.f6rOkeW();
            }
            if (zKvxV instanceof fMBjbmk) {
                ((fMBjbmk) zKvxV).ul9uLJUM(EffectDef_ahYTF0COw.f6rOkeW);
            }
        }
        if ((this.QVd7WzeM & 8) != 0) {
            ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).nccOKIk2y();
        }
    }

    public final String toString() {
        return this.LjzdkTaiR.toString();
    }

    @Override // defpackage.sBrs9isV1, defpackage.S75vzb
    public final void ul9uLJUM() {
        if (this.LjzdkTaiR instanceof qEHlM0) {
            jFnKp();
        }
    }

    @Override // defpackage.cyF6uYmy
    public final GLRender_Nah0nt vm8bbaTX() {
        XCnR6 xCnR6 = this.kYyJL6z;
        return xCnR6 != null ? xCnR6 : ShasyYA.LyrUgTu;
    }

    @Override // defpackage.S75vzb
    public final void w1oFEcp8() {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        ((qEHlM0) zKvxV).ul9uLJUM.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.cyF6uYmy, defpackage.vjDYg7
    public final Object whjgU(wdpiQb wdpiqb) {
        wCoRN wcorn;
        this.u7AVZt5.add(wdpiqb);
        if (!this.ADIKda.v1apS) {
            C7CkTP.whjgU("visitAncestors called on an unattached node");
        }
        WPeoRG wPeoRG = this.ADIKda.yzolvGg;
        MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(this);
        while (tGbU5au != null) {
            if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 32) != 0) {
                while (wPeoRG != null) {
                    if ((wPeoRG.QVd7WzeM & 32) != 0) {
                        QHaOL qHaOL = wPeoRG;
                        ?? r3 = 0;
                        while (qHaOL != 0) {
                            if (qHaOL instanceof cyF6uYmy) {
                                cyF6uYmy cyf6uymy = (cyF6uYmy) qHaOL;
                                if (cyf6uymy.vm8bbaTX().v1apS(wdpiqb)) {
                                    return cyf6uymy.vm8bbaTX().JDp16(wdpiqb);
                                }
                            } else if ((qHaOL.QVd7WzeM & 32) != 0 && (qHaOL instanceof QHaOL)) {
                                WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                                int i = 0;
                                qHaOL = qHaOL;
                                r3 = r3;
                                while (wPeoRG2 != null) {
                                    if ((wPeoRG2.QVd7WzeM & 32) != 0) {
                                        i++;
                                        r3 = r3;
                                        if (i == 1) {
                                            qHaOL = wPeoRG2;
                                        } else {
                                            if (r3 == 0) {
                                                r3 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (qHaOL != 0) {
                                                r3.ezDzCv6(qHaOL);
                                                qHaOL = 0;
                                            }
                                            r3.ezDzCv6(wPeoRG2);
                                        }
                                    }
                                    wPeoRG2 = wPeoRG2.LyrUgTu;
                                    qHaOL = qHaOL;
                                    r3 = r3;
                                }
                                if (i == 1) {
                                }
                            }
                            qHaOL = EffectDef_ts0.j8bBm6Bc(r3);
                        }
                    }
                    wPeoRG = wPeoRG.yzolvGg;
                }
            }
            tGbU5au = tGbU5au.O6GpiiET();
            wPeoRG = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
        }
        return wdpiqb.f6rOkeW.f6rOkeW();
    }

    @Override // defpackage.iYGErAw52
    public final int y5Wb1RRUB(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        ZKvxV zKvxV = this.LjzdkTaiR;
        zKvxV.getClass();
        return ((EFNhD8tqv) zKvxV).ezDzCv6(new C0Vyclqi(v9ecn1gai, v9ecn1gai.getLayoutDirection()), new kpo2EdRwR(udni3or, p8cKyW.ADIKda, bJhuj3Zx.ADIKda, 1), WbezOwy.whjgU(0, 0, i, 7)).getWidth();
    }
}
