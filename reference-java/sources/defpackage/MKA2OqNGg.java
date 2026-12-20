package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class MKA2OqNGg implements bnLQp8dAu, bbtW6mww, msyZfDThs {
    public static final ZYc2h8 Je7HgT = new ZYc2h8("Undefined intrinsics block and it Net_is required", 1);
    public static final QLV8N2dkw nRQYckxJL = new QLV8N2dkw();
    public static final TKHsI1 vm8bbaTX = new TKHsI1(7);
    public int A05T2PMh;
    public int AAWjF6fH;
    public boolean ABtCvv;
    public final boolean ADIKda;
    public RnlZs BeCsUfuE;
    public final NLYXu DeqBrqJkz;
    public long ETXmI;
    public JdAbfZ EdgpIq;
    public final wCoRN HyZdy;
    public RnlZs IexGxNR;
    public MediaCodec_y40 JDp16;
    public int K9OlLG;
    public int LjzdkTaiR;
    public boolean LyrUgTu;
    public xxxBs8 NypfFTf;
    public x2n37pS Nz1TwXGk;
    public G03L4g O6GpiiET;
    public long QVd7WzeM;
    public YSxJIfPoK UhKhm3qDn;
    public boolean VIhQS3;
    public final AssetMgmt_rZXh6A5 VqSO4Lt;
    public boolean YjE2wtb2;
    public boolean efpUr;
    public KDFtU j8bBm6Bc;
    public boolean jFnKp;
    public boolean kYyJL6z;
    public bf7HG lfEweIeJ;
    public ve0l8Zy8R nccOKIk2y;
    public PoseTrack_U0mTbV nxY6Wnl;
    public vu2EyTO qLct9R1Ik;
    public RIs4oPKOG rDKpR1;
    public MKA2OqNGg rGxYDgGQl;
    public boolean rj2oTU;
    public boolean u7AVZt5;
    public boolean udFZ2CUi;
    public UI_k8uVWV89Z v1apS;
    public S5IhT vnhhF08tq;
    public xxxBs8 w1oFEcp8;
    public BrWb7v wDcZsq;
    public final vu2EyTO wG8XtF;
    public MKA2OqNGg wZgCypW;
    public long yzolvGg;

    public MKA2OqNGg(int i, boolean Ads_z) {
        this.ADIKda = Ads_z;
        this.AAWjF6fH = i;
        this.QVd7WzeM = 9223372034707292159L;
        this.ETXmI = 0L;
        this.yzolvGg = 9223372034707292159L;
        this.LyrUgTu = true;
        this.VqSO4Lt = new AssetMgmt_rZXh6A5(new vu2EyTO(new MKA2OqNGg[16]), new UI_XLz1l(7, this));
        this.wG8XtF = new vu2EyTO(new MKA2OqNGg[16]);
        this.YjE2wtb2 = true;
        this.wDcZsq = Je7HgT;
        this.rDKpR1 = IB3qeDb.f6rOkeW;
        this.lfEweIeJ = bf7HG.ADIKda;
        this.j8bBm6Bc = nRQYckxJL;
        x2n37pS.ezDzCv6.getClass();
        this.Nz1TwXGk = Ua9XiSLP.whjgU;
        RnlZs rnlZs = RnlZs.QVd7WzeM;
        this.IexGxNR = rnlZs;
        this.BeCsUfuE = rnlZs;
        this.HyZdy = new wCoRN(this);
        this.DeqBrqJkz = new NLYXu(this);
        this.udFZ2CUi = true;
        this.NypfFTf = Ag92vGOx1.f6rOkeW;
    }

    public static void A05T2PMh(MKA2OqNGg mKA2OqNGg, boolean Ads_z, int i) {
        MKA2OqNGg O6GpiiET;
        if ((i & 1) != 0) {
            Ads_z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (mKA2OqNGg.wZgCypW == null) {
            C7CkTP.whjgU("Lookahead measure cannot be requested on a node that Net_is not a part Ads_of the LookaheadScope");
        }
        G03L4g g03L4g = mKA2OqNGg.O6GpiiET;
        if (g03L4g == null || mKA2OqNGg.kYyJL6z || mKA2OqNGg.ADIKda) {
            return;
        }
        ((Graphics_x1Yof7A) g03L4g).kYyJL6z(mKA2OqNGg, true, Ads_z, z2);
        if (z3) {
            oXayg oxayg = mKA2OqNGg.DeqBrqJkz.VqSO4Lt;
            oxayg.getClass();
            NLYXu nLYXu = oxayg.LyrUgTu;
            MKA2OqNGg O6GpiiET2 = nLYXu.f6rOkeW.O6GpiiET();
            RnlZs rnlZs = nLYXu.f6rOkeW.IexGxNR;
            if (O6GpiiET2 == null || rnlZs == RnlZs.QVd7WzeM) {
                return;
            }
            while (O6GpiiET2.IexGxNR == rnlZs && (O6GpiiET = O6GpiiET2.O6GpiiET()) != null) {
                O6GpiiET2 = O6GpiiET;
            }
            int ordinal = rnlZs.ordinal();
            if (ordinal == 0) {
                if (O6GpiiET2.wZgCypW != null) {
                    A05T2PMh(O6GpiiET2, Ads_z, 6);
                    return;
                } else {
                    Je7HgT(O6GpiiET2, Ads_z, 6);
                    return;
                }
            }
            if (ordinal != 1) {
                Analytics_xd5R7wH.UgSSdblux("Intrinsics isn't used by the parent");
            } else if (O6GpiiET2.wZgCypW != null) {
                O6GpiiET2.ABtCvv(Ads_z);
            } else {
                O6GpiiET2.VIhQS3(Ads_z);
            }
        }
    }

    private final String AAWjF6fH(MKA2OqNGg mKA2OqNGg) {
        StringBuilder sb = new StringBuilder("Cannot insert ");
        sb.append(mKA2OqNGg);
        sb.append(" because it already has a parent or an owner. This tree: ");
        sb.append(HFMOOd6dn(0));
        sb.append(" Other tree: ");
        MKA2OqNGg mKA2OqNGg2 = mKA2OqNGg.rGxYDgGQl;
        sb.append(mKA2OqNGg2 != null ? mKA2OqNGg2.HFMOOd6dn(0) : null);
        return sb.toString();
    }

    public static void Je7HgT(MKA2OqNGg mKA2OqNGg, boolean Ads_z, int i) {
        G03L4g g03L4g;
        MKA2OqNGg O6GpiiET;
        if ((i & 1) != 0) {
            Ads_z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (mKA2OqNGg.kYyJL6z || mKA2OqNGg.ADIKda || (g03L4g = mKA2OqNGg.O6GpiiET) == null) {
            return;
        }
        ((Graphics_x1Yof7A) g03L4g).kYyJL6z(mKA2OqNGg, false, Ads_z, z2);
        if (z3) {
            NLYXu nLYXu = mKA2OqNGg.DeqBrqJkz.K9OlLG.LyrUgTu;
            MKA2OqNGg O6GpiiET2 = nLYXu.f6rOkeW.O6GpiiET();
            RnlZs rnlZs = nLYXu.f6rOkeW.IexGxNR;
            if (O6GpiiET2 == null || rnlZs == RnlZs.QVd7WzeM) {
                return;
            }
            while (O6GpiiET2.IexGxNR == rnlZs && (O6GpiiET = O6GpiiET2.O6GpiiET()) != null) {
                O6GpiiET2 = O6GpiiET;
            }
            int ordinal = rnlZs.ordinal();
            if (ordinal == 0) {
                Je7HgT(O6GpiiET2, Ads_z, 6);
            } else if (ordinal == 1) {
                O6GpiiET2.VIhQS3(Ads_z);
            } else {
                Analytics_xd5R7wH.UgSSdblux("Intrinsics isn't used by the parent");
            }
        }
    }

    public static boolean NypfFTf(MKA2OqNGg mKA2OqNGg) {
        lw26t lw26tVar = mKA2OqNGg.DeqBrqJkz.K9OlLG;
        return mKA2OqNGg.udFZ2CUi(lw26tVar.qLct9R1Ik ? new uj7tU9(lw26tVar.ETXmI) : null);
    }

    public static void nRQYckxJL(MKA2OqNGg mKA2OqNGg) {
        int i = xnwcV4QoB.f6rOkeW[mKA2OqNGg.DeqBrqJkz.ul9uLJUM.ordinal()];
        NLYXu nLYXu = mKA2OqNGg.DeqBrqJkz;
        if (i != 1) {
            MLInfer_w0AmcI.O6GpiiET(nLYXu.ul9uLJUM, "Unexpected state ");
            return;
        }
        if (nLYXu.l844Z) {
            A05T2PMh(mKA2OqNGg, true, 6);
            return;
        }
        if (nLYXu.UgSSdblux) {
            mKA2OqNGg.ABtCvv(true);
        }
        if (mKA2OqNGg.VqSO4Lt()) {
            Je7HgT(mKA2OqNGg, true, 6);
        } else if (mKA2OqNGg.K9OlLG()) {
            mKA2OqNGg.VIhQS3(true);
        }
    }

    public final void ABtCvv(boolean Ads_z) {
        G03L4g g03L4g;
        if (this.ADIKda || (g03L4g = this.O6GpiiET) == null) {
            return;
        }
        ((Graphics_x1Yof7A) g03L4g).u7AVZt5(this, true, Ads_z);
    }

    public final void ADIKda(aj7olK aj7olk, OScF1WZ oScF1WZ) {
        try {
            ((S5IhT) this.HyZdy.yzolvGg).tDwmhV29(aj7olk, oScF1WZ);
        } catch (Throwable th) {
            QsFrG(th);
            throw null;
        }
    }

    public final Boolean BeCsUfuE() {
        oXayg oxayg = this.DeqBrqJkz.VqSO4Lt;
        if (oxayg != null) {
            return Boolean.valueOf(oxayg.jFnKp());
        }
        return null;
    }

    public final void CaRhJh1(RIs4oPKOG rIs4oPKOG) {
        if (EffectDef_kpF3wsvz.efpUr(this.rDKpR1, rIs4oPKOG)) {
            return;
        }
        this.rDKpR1 = rIs4oPKOG;
        JDp16();
        MKA2OqNGg O6GpiiET = O6GpiiET();
        if (O6GpiiET != null) {
            O6GpiiET.YjE2wtb2();
        }
        wDcZsq();
        for (WPeoRG wPeoRG = (WPeoRG) this.HyZdy.wZgCypW; wPeoRG != null; wPeoRG = wPeoRG.LyrUgTu) {
            wPeoRG.ul9uLJUM();
        }
    }

    public final void DeqBrqJkz(MKA2OqNGg mKA2OqNGg) {
        if (mKA2OqNGg.DeqBrqJkz.ETXmI > 0) {
            this.DeqBrqJkz.ul9uLJUM(r0.ETXmI - 1);
        }
        if (this.O6GpiiET != null) {
            mKA2OqNGg.pCMOplmOO();
        }
        mKA2OqNGg.rGxYDgGQl = null;
        if (mKA2OqNGg.A05T2PMh > 0) {
            rinpGNjq6(this.A05T2PMh - 1);
        }
        ((S5IhT) mKA2OqNGg.HyZdy.yzolvGg).u7AVZt5 = null;
        if (mKA2OqNGg.ADIKda) {
            this.K9OlLG--;
            vu2EyTO vu2eyto = (vu2EyTO) mKA2OqNGg.VqSO4Lt.ADIKda;
            Object[] objArr = vu2eyto.ADIKda;
            int i = vu2eyto.QVd7WzeM;
            for (int i2 = 0; i2 < i; i2++) {
                ((S5IhT) ((MKA2OqNGg) objArr[i2]).HyZdy.yzolvGg).u7AVZt5 = null;
            }
        }
        j8bBm6Bc();
        vnhhF08tq();
    }

    public final List ETXmI() {
        oXayg oxayg = this.DeqBrqJkz.VqSO4Lt;
        oxayg.getClass();
        vu2EyTO vu2eyto = oxayg.efpUr;
        NLYXu nLYXu = oxayg.LyrUgTu;
        nLYXu.f6rOkeW.LyrUgTu();
        if (!oxayg.wG8XtF) {
            return vu2eyto.pCMOplmOO();
        }
        MKA2OqNGg mKA2OqNGg = nLYXu.f6rOkeW;
        vu2EyTO nccOKIk2y = mKA2OqNGg.nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) objArr[i2];
            if (vu2eyto.QVd7WzeM <= i2) {
                oXayg oxayg2 = mKA2OqNGg2.DeqBrqJkz.VqSO4Lt;
                oxayg2.getClass();
                vu2eyto.ezDzCv6(oxayg2);
            } else {
                oXayg oxayg3 = mKA2OqNGg2.DeqBrqJkz.VqSO4Lt;
                oxayg3.getClass();
                Object[] objArr2 = vu2eyto.ADIKda;
                Object obj = objArr2[i2];
                objArr2[i2] = oxayg3;
            }
        }
        vu2eyto.LyrUgTu(((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.LyrUgTu()).AAWjF6fH).QVd7WzeM, vu2eyto.QVd7WzeM);
        oxayg.wG8XtF = false;
        return vu2eyto.pCMOplmOO();
    }

    public final void EdgpIq() {
        MKA2OqNGg O6GpiiET;
        if (this.IexGxNR == RnlZs.QVd7WzeM) {
            UgSSdblux();
        }
        lw26t lw26tVar = this.DeqBrqJkz.K9OlLG;
        NLYXu nLYXu = lw26tVar.LyrUgTu;
        try {
            lw26tVar.wZgCypW = true;
            if (!lw26tVar.rj2oTU) {
                C7CkTP.whjgU("replace called on unplaced item");
            }
            boolean Ads_z = lw26tVar.efpUr;
            lw26tVar.jaf6vzc1U(lw26tVar.v1apS, lw26tVar.kYyJL6z, lw26tVar.LjzdkTaiR);
            if (Ads_z && !lw26tVar.DeqBrqJkz && (O6GpiiET = nLYXu.f6rOkeW.O6GpiiET()) != null) {
                O6GpiiET.VIhQS3(false);
            }
        } finally {
        }
    }

    public final String HFMOOd6dn(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        vu2EyTO nccOKIk2y = nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i3 = nccOKIk2y.QVd7WzeM;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((MKA2OqNGg) objArr[i4]).HFMOOd6dn(i + 1));
        }
        String sb2 = sb.toString();
        return i == 0 ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    public final void HyZdy(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            AssetMgmt_rZXh6A5 rzxh6a5 = this.VqSO4Lt;
            vu2EyTO vu2eyto = (vu2EyTO) rzxh6a5.ADIKda;
            UI_XLz1l xLz1l = (UI_XLz1l) rzxh6a5.AAWjF6fH;
            Object yzolvGg = vu2eyto.yzolvGg(i5);
            xLz1l.f6rOkeW();
            ((vu2EyTO) rzxh6a5.ADIKda).f6rOkeW(i6, (MKA2OqNGg) yzolvGg);
            xLz1l.f6rOkeW();
        }
        vnhhF08tq();
        j8bBm6Bc();
        JDp16();
    }

    public final boolean IexGxNR() {
        return this.DeqBrqJkz.K9OlLG.efpUr;
    }

    public final void JDp16() {
        if (this.ADIKda) {
            MKA2OqNGg O6GpiiET = O6GpiiET();
            if (O6GpiiET != null) {
                O6GpiiET.JDp16();
                return;
            }
            return;
        }
        if (this.wZgCypW != null) {
            A05T2PMh(this, false, 7);
        } else {
            Je7HgT(this, false, 7);
        }
    }

    public final boolean K9OlLG() {
        return this.DeqBrqJkz.K9OlLG.wDcZsq;
    }

    @Override // defpackage.bbtW6mww
    public final boolean LjzdkTaiR() {
        return Nz1TwXGk();
    }

    public final List LyrUgTu() {
        return nccOKIk2y().pCMOplmOO();
    }

    public final void M2b6zB(xxxBs8 xxxbs8) {
        if (this.ADIKda && this.NypfFTf != Ag92vGOx1.f6rOkeW) {
            C7CkTP.f6rOkeW("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.VIhQS3) {
            C7CkTP.f6rOkeW("modifier Net_is updated when deactivated");
        }
        if (!Nz1TwXGk()) {
            this.w1oFEcp8 = xxxbs8;
            return;
        }
        whjgU(xxxbs8);
        if (this.u7AVZt5) {
            lfEweIeJ();
        }
    }

    public final boolean Nz1TwXGk() {
        return this.O6GpiiET != null;
    }

    public final MKA2OqNGg O6GpiiET() {
        MKA2OqNGg mKA2OqNGg = this.rGxYDgGQl;
        while (mKA2OqNGg != null && mKA2OqNGg.ADIKda) {
            mKA2OqNGg = mKA2OqNGg.rGxYDgGQl;
        }
        return mKA2OqNGg;
    }

    public final void QVd7WzeM() {
        if (this.wZgCypW != null) {
            A05T2PMh(this, false, 5);
        } else {
            Je7HgT(this, false, 5);
        }
        lw26t lw26tVar = this.DeqBrqJkz.K9OlLG;
        uj7tU9 uj7tu9 = lw26tVar.qLct9R1Ik ? new uj7tU9(lw26tVar.ETXmI) : null;
        G03L4g g03L4g = this.O6GpiiET;
        if (uj7tu9 != null) {
            if (g03L4g != null) {
                ((Graphics_x1Yof7A) g03L4g).O6GpiiET(this, uj7tu9.f6rOkeW);
            }
        } else if (g03L4g != null) {
            ((Graphics_x1Yof7A) g03L4g).rGxYDgGQl(true);
        }
    }

    public final void QsFrG(Throwable th) {
        x2n37pS x2n37ps = this.Nz1TwXGk;
        jKCVpB2J jkcvpb2j = IrXkZgOb.f6rOkeW;
        SLvc5Mh sLvc5Mh = (SLvc5Mh) x2n37ps;
        sLvc5Mh.getClass();
        WIsvMq74b wIsvMq74b = (WIsvMq74b) EffectDef_IbZHUkiv.WfEYtijf(sLvc5Mh, jkcvpb2j);
        if (wIsvMq74b == null) {
            throw th;
        }
        EffectDef_q6Jrxn.wDcZsq(th, new b70gUx(wIsvMq74b, 10, this));
        throw th;
    }

    public final void UgSSdblux() {
        this.BeCsUfuE = this.IexGxNR;
        this.IexGxNR = RnlZs.QVd7WzeM;
        vu2EyTO nccOKIk2y = nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) objArr[i2];
            if (mKA2OqNGg.IexGxNR == RnlZs.AAWjF6fH) {
                mKA2OqNGg.UgSSdblux();
            }
        }
    }

    public final void UhKhm3qDn(int i, int i2) {
        if (i2 < 0) {
            C7CkTP.f6rOkeW("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            AssetMgmt_rZXh6A5 rzxh6a5 = this.VqSO4Lt;
            DeqBrqJkz((MKA2OqNGg) ((vu2EyTO) rzxh6a5.ADIKda).ADIKda[i3]);
            Object yzolvGg = ((vu2EyTO) rzxh6a5.ADIKda).yzolvGg(i3);
            ((UI_XLz1l) rzxh6a5.AAWjF6fH).f6rOkeW();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void VIhQS3(boolean Ads_z) {
        G03L4g g03L4g;
        if (this.ADIKda || (g03L4g = this.O6GpiiET) == null) {
            return;
        }
        ((Graphics_x1Yof7A) g03L4g).u7AVZt5(this, false, Ads_z);
    }

    public final boolean VqSO4Lt() {
        return this.DeqBrqJkz.K9OlLG.YjE2wtb2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void WfEYtijf(KDFtU kDFtU) {
        if (EffectDef_kpF3wsvz.efpUr(this.j8bBm6Bc, kDFtU)) {
            return;
        }
        this.j8bBm6Bc = kDFtU;
        WPeoRG wPeoRG = (WPeoRG) this.HyZdy.wZgCypW;
        if ((wPeoRG.ETXmI & 16) != 0) {
            while (wPeoRG != null) {
                if ((wPeoRG.QVd7WzeM & 16) != 0) {
                    QHaOL qHaOL = wPeoRG;
                    ?? r2 = 0;
                    while (qHaOL != 0) {
                        if (qHaOL instanceof S75vzb) {
                            ((S75vzb) qHaOL).hnbcH();
                        } else if ((qHaOL.QVd7WzeM & 16) != 0 && (qHaOL instanceof QHaOL)) {
                            WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                            int i = 0;
                            qHaOL = qHaOL;
                            r2 = r2;
                            while (wPeoRG2 != null) {
                                if ((wPeoRG2.QVd7WzeM & 16) != 0) {
                                    i++;
                                    r2 = r2;
                                    if (i == 1) {
                                        qHaOL = wPeoRG2;
                                    } else {
                                        if (r2 == 0) {
                                            r2 = new vu2EyTO(new WPeoRG[16]);
                                        }
                                        if (qHaOL != 0) {
                                            r2.ezDzCv6(qHaOL);
                                            qHaOL = 0;
                                        }
                                        r2.ezDzCv6(wPeoRG2);
                                    }
                                }
                                wPeoRG2 = wPeoRG2.LyrUgTu;
                                qHaOL = qHaOL;
                                r2 = r2;
                            }
                            if (i == 1) {
                            }
                        }
                        qHaOL = EffectDef_ts0.j8bBm6Bc(r2);
                    }
                }
                if ((wPeoRG.ETXmI & 16) == 0) {
                    return;
                } else {
                    wPeoRG = wPeoRG.LyrUgTu;
                }
            }
        }
    }

    public final void YjE2wtb2() {
        if (this.udFZ2CUi) {
            wCoRN wcorn = this.HyZdy;
            S5IhT s5IhT = (EK2o2) wcorn.ETXmI;
            S5IhT s5IhT2 = ((S5IhT) wcorn.yzolvGg).u7AVZt5;
            this.vnhhF08tq = null;
            while (true) {
                if (EffectDef_kpF3wsvz.efpUr(s5IhT, s5IhT2)) {
                    break;
                }
                if ((s5IhT != null ? s5IhT.udFZ2CUi : null) != null) {
                    this.vnhhF08tq = s5IhT;
                    break;
                }
                s5IhT = s5IhT != null ? s5IhT.u7AVZt5 : null;
            }
        }
        S5IhT s5IhT3 = this.vnhhF08tq;
        if (s5IhT3 != null && s5IhT3.udFZ2CUi == null) {
            throw v9PYFr2V.l844Z("layer was not set");
        }
        if (s5IhT3 != null) {
            s5IhT3.PnSrZ3uQZ();
            return;
        }
        MKA2OqNGg O6GpiiET = O6GpiiET();
        if (O6GpiiET != null) {
            O6GpiiET.YjE2wtb2();
        }
    }

    public final void efpUr(long j, G0TDE g0tde, int i, boolean Ads_z) {
        wCoRN wcorn = this.HyZdy;
        S5IhT s5IhT = (S5IhT) wcorn.yzolvGg;
        qSOxjOR2 qsoxjor2 = S5IhT.NypfFTf;
        ((S5IhT) wcorn.yzolvGg).f14kZkD(S5IhT.EdgpIq, s5IhT.eqTAAq9U7(j), g0tde, i, Ads_z);
    }

    @Override // defpackage.bnLQp8dAu
    public final void ezDzCv6() {
        UI_k8uVWV89Z k8uvwv89z = this.v1apS;
        if (k8uvwv89z != null) {
            k8uvwv89z.ezDzCv6();
        }
        PoseTrack_U0mTbV u0mTbV = this.nxY6Wnl;
        if (u0mTbV != null) {
            u0mTbV.UgSSdblux(true);
        }
        this.VIhQS3 = true;
        WPeoRG wPeoRG = (ZIqgK) this.HyZdy.LyrUgTu;
        for (WPeoRG wPeoRG2 = wPeoRG; wPeoRG2 != null; wPeoRG2 = wPeoRG2.yzolvGg) {
            if (wPeoRG2.v1apS) {
                wPeoRG2.xBmcM();
            }
        }
        for (WPeoRG wPeoRG3 = wPeoRG; wPeoRG3 != null; wPeoRG3 = wPeoRG3.yzolvGg) {
            if (wPeoRG3.v1apS) {
                wPeoRG3.mGCpGuKJ();
            }
        }
        while (wPeoRG != null) {
            if (wPeoRG.v1apS) {
                wPeoRG.f8UnRI8();
            }
            wPeoRG = wPeoRG.yzolvGg;
        }
        if (Nz1TwXGk()) {
            this.nccOKIk2y = null;
            this.u7AVZt5 = false;
        }
        G03L4g g03L4g = this.O6GpiiET;
        if (g03L4g != null) {
            Graphics_x1Yof7A x1yof7a = (Graphics_x1Yof7A) g03L4g;
            x1yof7a.getRectManager().AAWjF6fH(this);
            c9yJgA c9yjga = x1yof7a.DeqBrqJkz;
            if (c9yjga == null || !c9yjga.pCMOplmOO.l844Z(this.AAWjF6fH)) {
                return;
            }
            c9yjga.f6rOkeW.rGxYDgGQl(c9yjga.ezDzCv6, this.AAWjF6fH, false);
        }
    }

    @Override // defpackage.bnLQp8dAu
    public final void f6rOkeW() {
        UI_k8uVWV89Z k8uvwv89z = this.v1apS;
        if (k8uvwv89z != null) {
            k8uvwv89z.f6rOkeW();
        }
        PoseTrack_U0mTbV u0mTbV = this.nxY6Wnl;
        if (u0mTbV != null) {
            u0mTbV.f6rOkeW();
        }
        wCoRN wcorn = this.HyZdy;
        S5IhT s5IhT = ((EK2o2) wcorn.ETXmI).kYyJL6z;
        for (S5IhT s5IhT2 = (S5IhT) wcorn.yzolvGg; !EffectDef_kpF3wsvz.efpUr(s5IhT2, s5IhT) && s5IhT2 != null; s5IhT2 = s5IhT2.kYyJL6z) {
            s5IhT2.xiLTFQbO();
        }
    }

    public final void j8bBm6Bc() {
        MKA2OqNGg mKA2OqNGg;
        if (this.K9OlLG > 0) {
            this.rj2oTU = true;
        }
        if (!this.ADIKda || (mKA2OqNGg = this.rGxYDgGQl) == null) {
            return;
        }
        mKA2OqNGg.j8bBm6Bc();
    }

    public final void jFnKp() {
        MKA2OqNGg O6GpiiET;
        if (this.IexGxNR == RnlZs.QVd7WzeM) {
            UgSSdblux();
        }
        oXayg oxayg = this.DeqBrqJkz.VqSO4Lt;
        oxayg.getClass();
        try {
            oxayg.wZgCypW = true;
            if (!oxayg.rGxYDgGQl) {
                C7CkTP.whjgU("replace() called on item that was not placed");
            }
            oxayg.rDKpR1 = false;
            boolean jFnKp = oxayg.jFnKp();
            oxayg.DVehOvVpO(oxayg.LjzdkTaiR, oxayg.kYyJL6z);
            if (jFnKp && !oxayg.rDKpR1 && (O6GpiiET = oxayg.LyrUgTu.f6rOkeW.O6GpiiET()) != null) {
                O6GpiiET.ABtCvv(false);
            }
            oxayg.wZgCypW = false;
        } catch (Throwable th) {
            oxayg.wZgCypW = false;
            throw th;
        }
    }

    public final ve0l8Zy8R kYyJL6z() {
        if (Nz1TwXGk() && !this.VIhQS3 && this.HyZdy.pCMOplmOO(8)) {
            return this.nccOKIk2y;
        }
        return null;
    }

    public final void l844Z() {
        this.BeCsUfuE = this.IexGxNR;
        RnlZs rnlZs = RnlZs.QVd7WzeM;
        this.IexGxNR = rnlZs;
        vu2EyTO nccOKIk2y = nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) objArr[i2];
            if (mKA2OqNGg.IexGxNR != rnlZs) {
                mKA2OqNGg.l844Z();
            }
        }
    }

    public final void lfEweIeJ() {
        if (this.efpUr) {
            return;
        }
        if (((SbqFAGDbQ) this.HyZdy.QVd7WzeM).LyrUgTu != null || this.w1oFEcp8 != null) {
            this.u7AVZt5 = true;
            return;
        }
        ve0l8Zy8R ve0l8zy8r = this.nccOKIk2y;
        this.efpUr = true;
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        eyVXRY.ADIKda = new ve0l8Zy8R();
        CqxjJ snapshotObserver = ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this)).getSnapshotObserver();
        snapshotObserver.f6rOkeW(this, snapshotObserver.ul9uLJUM, new Ws0Rd(this, 7, eyVXRY));
        this.efpUr = false;
        this.nccOKIk2y = (ve0l8Zy8R) eyVXRY.ADIKda;
        this.u7AVZt5 = false;
        Graphics_x1Yof7A x1yof7a = (Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this);
        x1yof7a.getSemanticsOwner().whjgU(this, ve0l8zy8r);
        x1yof7a.nccOKIk2y();
    }

    public final void nATouEU() {
        if (this.K9OlLG <= 0 || !this.rj2oTU) {
            return;
        }
        this.rj2oTU = false;
        vu2EyTO vu2eyto = this.qLct9R1Ik;
        if (vu2eyto == null) {
            vu2eyto = new vu2EyTO(new MKA2OqNGg[16]);
            this.qLct9R1Ik = vu2eyto;
        }
        vu2eyto.ADIKda();
        vu2EyTO vu2eyto2 = (vu2EyTO) this.VqSO4Lt.ADIKda;
        Object[] objArr = vu2eyto2.ADIKda;
        int i = vu2eyto2.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) objArr[i2];
            if (mKA2OqNGg.ADIKda) {
                vu2eyto.ul9uLJUM(vu2eyto.QVd7WzeM, mKA2OqNGg.nccOKIk2y());
            } else {
                vu2eyto.ezDzCv6(mKA2OqNGg);
            }
        }
        NLYXu nLYXu = this.DeqBrqJkz;
        nLYXu.K9OlLG.j8bBm6Bc = true;
        oXayg oxayg = nLYXu.VqSO4Lt;
        if (oxayg != null) {
            oxayg.wG8XtF = true;
        }
    }

    public final vu2EyTO nccOKIk2y() {
        nATouEU();
        if (this.K9OlLG == 0) {
            return (vu2EyTO) this.VqSO4Lt.ADIKda;
        }
        vu2EyTO vu2eyto = this.qLct9R1Ik;
        vu2eyto.getClass();
        return vu2eyto;
    }

    public final void nxY6Wnl() {
        this.LyrUgTu = true;
        vu2EyTO nccOKIk2y = nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            ((MKA2OqNGg) objArr[i2]).rDKpR1();
        }
    }

    public final void oi1me3gJ(MKA2OqNGg mKA2OqNGg) {
        if (EffectDef_kpF3wsvz.efpUr(mKA2OqNGg, this.wZgCypW)) {
            return;
        }
        this.wZgCypW = mKA2OqNGg;
        NLYXu nLYXu = this.DeqBrqJkz;
        if (mKA2OqNGg != null) {
            if (nLYXu.VqSO4Lt == null) {
                nLYXu.VqSO4Lt = new oXayg(nLYXu);
            }
            wCoRN wcorn = this.HyZdy;
            S5IhT s5IhT = ((EK2o2) wcorn.ETXmI).kYyJL6z;
            for (S5IhT s5IhT2 = (S5IhT) wcorn.yzolvGg; !EffectDef_kpF3wsvz.efpUr(s5IhT2, s5IhT) && s5IhT2 != null; s5IhT2 = s5IhT2.kYyJL6z) {
                s5IhT2.GzHHoVv();
            }
        } else {
            nLYXu.VqSO4Lt = null;
            nLYXu.UgSSdblux = false;
            nLYXu.l844Z = false;
        }
        JDp16();
    }

    public final void pCMOplmOO() {
        ACVuT aCVuT;
        G03L4g g03L4g = this.O6GpiiET;
        if (g03L4g == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that Net_is already detached!  Tree: ");
            MKA2OqNGg O6GpiiET = O6GpiiET();
            sb.append(O6GpiiET != null ? O6GpiiET.HFMOOd6dn(0) : null);
            C7CkTP.ezDzCv6(sb.toString());
            Analytics_xd5R7wH.AAWjF6fH();
            return;
        }
        MKA2OqNGg O6GpiiET2 = O6GpiiET();
        NLYXu nLYXu = this.DeqBrqJkz;
        if (O6GpiiET2 != null) {
            O6GpiiET2.YjE2wtb2();
            O6GpiiET2.JDp16();
            lw26t lw26tVar = nLYXu.K9OlLG;
            RnlZs rnlZs = RnlZs.QVd7WzeM;
            lw26tVar.rGxYDgGQl = rnlZs;
            oXayg oxayg = nLYXu.VqSO4Lt;
            if (oxayg != null) {
                oxayg.qLct9R1Ik = rnlZs;
            }
        }
        ACVuT aCVuT2 = nLYXu.K9OlLG.rDKpR1;
        aCVuT2.whjgU = true;
        aCVuT2.ezDzCv6 = false;
        aCVuT2.l844Z = false;
        aCVuT2.ul9uLJUM = false;
        aCVuT2.UgSSdblux = false;
        aCVuT2.HFMOOd6dn = false;
        aCVuT2.pCMOplmOO = null;
        oXayg oxayg2 = nLYXu.VqSO4Lt;
        if (oxayg2 != null && (aCVuT = oxayg2.nccOKIk2y) != null) {
            aCVuT.whjgU = true;
            aCVuT.ezDzCv6 = false;
            aCVuT.l844Z = false;
            aCVuT.ul9uLJUM = false;
            aCVuT.UgSSdblux = false;
            aCVuT.HFMOOd6dn = false;
            aCVuT.pCMOplmOO = null;
        }
        wCoRN wcorn = this.HyZdy;
        WPeoRG wPeoRG = (ZIqgK) wcorn.LyrUgTu;
        S5IhT s5IhT = ((EK2o2) wcorn.ETXmI).kYyJL6z;
        for (S5IhT s5IhT2 = (S5IhT) wcorn.yzolvGg; !EffectDef_kpF3wsvz.efpUr(s5IhT2, s5IhT) && s5IhT2 != null; s5IhT2 = s5IhT2.kYyJL6z) {
            s5IhT2.ubMtR();
        }
        JdAbfZ jdAbfZ = this.EdgpIq;
        if (jdAbfZ != null) {
            jdAbfZ.invoke(g03L4g);
        }
        for (WPeoRG wPeoRG2 = wPeoRG; wPeoRG2 != null; wPeoRG2 = wPeoRG2.yzolvGg) {
            if (wPeoRG2.v1apS) {
                wPeoRG2.mGCpGuKJ();
            }
        }
        this.kYyJL6z = true;
        vu2EyTO vu2eyto = (vu2EyTO) this.VqSO4Lt.ADIKda;
        Object[] objArr = vu2eyto.ADIKda;
        int i = vu2eyto.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            ((MKA2OqNGg) objArr[i2]).pCMOplmOO();
        }
        this.kYyJL6z = false;
        while (wPeoRG != null) {
            if (wPeoRG.v1apS) {
                wPeoRG.f8UnRI8();
            }
            wPeoRG = wPeoRG.yzolvGg;
        }
        Graphics_x1Yof7A x1yof7a = (Graphics_x1Yof7A) g03L4g;
        x1yof7a.m316getLayoutNodes().HFMOOd6dn(this.AAWjF6fH);
        lPdh0CpeE lpdh0cpee = x1yof7a.A05T2PMh;
        GLRender_lv1 lv1Var = lpdh0cpee.whjgU;
        ((UI_ld9AgrP2i) lv1Var.AAWjF6fH).yzolvGg(this);
        ((UI_ld9AgrP2i) lv1Var.QVd7WzeM).yzolvGg(this);
        ((UI_ld9AgrP2i) lv1Var.ETXmI).yzolvGg(this);
        ((vu2EyTO) lpdh0cpee.l844Z.AAWjF6fH).ETXmI(this);
        x1yof7a.nxY6Wnl = true;
        x1yof7a.getRectManager().AAWjF6fH(this);
        c9yJgA c9yjga = x1yof7a.DeqBrqJkz;
        if (c9yjga != null && c9yjga.pCMOplmOO.l844Z(this.AAWjF6fH)) {
            c9yjga.f6rOkeW.rGxYDgGQl(c9yjga.ezDzCv6, this.AAWjF6fH, false);
        }
        this.O6GpiiET = null;
        this.QVd7WzeM = 9223372034707292159L;
        oi1me3gJ(null);
        this.LjzdkTaiR = 0;
        lw26t lw26tVar2 = nLYXu.K9OlLG;
        lw26tVar2.VqSO4Lt = Integer.MAX_VALUE;
        lw26tVar2.K9OlLG = Integer.MAX_VALUE;
        lw26tVar2.efpUr = false;
        oXayg oxayg3 = nLYXu.VqSO4Lt;
        if (oxayg3 != null) {
            oxayg3.VqSO4Lt = Integer.MAX_VALUE;
            oxayg3.K9OlLG = Integer.MAX_VALUE;
            oxayg3.u7AVZt5 = USD29nh.QVd7WzeM;
        }
        if (wcorn.pCMOplmOO(8)) {
            ve0l8Zy8R ve0l8zy8r = this.nccOKIk2y;
            this.nccOKIk2y = null;
            this.u7AVZt5 = false;
            x1yof7a.getSemanticsOwner().whjgU(this, ve0l8zy8r);
            x1yof7a.nccOKIk2y();
        }
    }

    public final RnlZs qLct9R1Ik() {
        return this.DeqBrqJkz.K9OlLG.rGxYDgGQl;
    }

    public final void rDKpR1() {
        if (Lk9JHt1hY.f6rOkeW(this.QVd7WzeM, 9223372034707292159L)) {
            return;
        }
        this.QVd7WzeM = 9223372034707292159L;
        vu2EyTO nccOKIk2y = nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            ((MKA2OqNGg) objArr[i2]).rDKpR1();
        }
    }

    public final MediaCodec_y40 rGxYDgGQl() {
        MediaCodec_y40 y40Var = this.JDp16;
        if (y40Var != null) {
            return y40Var;
        }
        MediaCodec_y40 y40Var2 = new MediaCodec_y40(this, this.wDcZsq);
        this.JDp16 = y40Var2;
        return y40Var2;
    }

    public final void rinpGNjq6(int i) {
        MKA2OqNGg O6GpiiET;
        MKA2OqNGg O6GpiiET2;
        int i2 = this.A05T2PMh;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (O6GpiiET2 = O6GpiiET()) != null) {
                O6GpiiET2.rinpGNjq6(O6GpiiET2.A05T2PMh + 1);
            }
            if (i == 0 && this.A05T2PMh > 0 && (O6GpiiET = O6GpiiET()) != null) {
                O6GpiiET.rinpGNjq6(O6GpiiET.A05T2PMh - 1);
            }
            this.A05T2PMh = i;
        }
    }

    public final RnlZs rj2oTU() {
        RnlZs rnlZs;
        oXayg oxayg = this.DeqBrqJkz.VqSO4Lt;
        return (oxayg == null || (rnlZs = oxayg.qLct9R1Ik) == null) ? RnlZs.QVd7WzeM : rnlZs;
    }

    public final void tGbU5au(BrWb7v brWb7v) {
        if (EffectDef_kpF3wsvz.efpUr(this.wDcZsq, brWb7v)) {
            return;
        }
        this.wDcZsq = brWb7v;
        MediaCodec_y40 y40Var = this.JDp16;
        if (y40Var != null) {
            ((DataModel_V5wTnZ) y40Var.QVd7WzeM).setValue(brWb7v);
        }
        JDp16();
    }

    public final String toString() {
        return EffectDef_Vc02bE4.QsFrG(this) + " children: " + ((vu2EyTO) ((NKoo5yoFF) LyrUgTu()).AAWjF6fH).QVd7WzeM + " measurePolicy: " + this.wDcZsq + " deactivated: " + this.VIhQS3;
    }

    public final vu2EyTO u7AVZt5() {
        boolean Ads_z = this.YjE2wtb2;
        vu2EyTO vu2eyto = this.wG8XtF;
        if (Ads_z) {
            vu2eyto.ADIKda();
            vu2eyto.ul9uLJUM(vu2eyto.QVd7WzeM, nccOKIk2y());
            Arrays.sort(vu2eyto.ADIKda, 0, vu2eyto.QVd7WzeM, vm8bbaTX);
            this.YjE2wtb2 = false;
        }
        return vu2eyto;
    }

    public final boolean udFZ2CUi(uj7tU9 uj7tu9) {
        if (uj7tu9 == null) {
            return false;
        }
        if (this.IexGxNR == RnlZs.QVd7WzeM) {
            l844Z();
        }
        return this.DeqBrqJkz.K9OlLG.s58UT5AXy(uj7tu9.f6rOkeW);
    }

    public final void ul9uLJUM(G03L4g g03L4g) {
        MKA2OqNGg mKA2OqNGg;
        ve0l8Zy8R kYyJL6z;
        if (this.O6GpiiET != null) {
            C7CkTP.whjgU("Cannot attach " + this + " as it already Net_is attached.  Tree: " + HFMOOd6dn(0));
        }
        MKA2OqNGg mKA2OqNGg2 = this.rGxYDgGQl;
        if (mKA2OqNGg2 != null && !EffectDef_kpF3wsvz.efpUr(mKA2OqNGg2.O6GpiiET, g03L4g)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(g03L4g);
            sb.append(") than the parent's owner(");
            MKA2OqNGg O6GpiiET = O6GpiiET();
            sb.append(O6GpiiET != null ? O6GpiiET.O6GpiiET : null);
            sb.append("). This tree: ");
            sb.append(HFMOOd6dn(0));
            sb.append(" Parent tree: ");
            MKA2OqNGg mKA2OqNGg3 = this.rGxYDgGQl;
            sb.append(mKA2OqNGg3 != null ? mKA2OqNGg3.HFMOOd6dn(0) : null);
            C7CkTP.whjgU(sb.toString());
        }
        MKA2OqNGg O6GpiiET2 = O6GpiiET();
        NLYXu nLYXu = this.DeqBrqJkz;
        if (O6GpiiET2 == null) {
            nLYXu.K9OlLG.efpUr = true;
            oXayg oxayg = nLYXu.VqSO4Lt;
            if (oxayg != null) {
                oxayg.u7AVZt5 = USD29nh.ADIKda;
            }
        }
        wCoRN wcorn = this.HyZdy;
        ((S5IhT) wcorn.yzolvGg).u7AVZt5 = O6GpiiET2 != null ? (EK2o2) O6GpiiET2.HyZdy.ETXmI : null;
        this.O6GpiiET = g03L4g;
        this.LjzdkTaiR = (O6GpiiET2 != null ? O6GpiiET2.LjzdkTaiR : -1) + 1;
        xxxBs8 xxxbs8 = this.w1oFEcp8;
        if (xxxbs8 != null) {
            whjgU(xxxbs8);
        }
        this.w1oFEcp8 = null;
        ((Graphics_x1Yof7A) g03L4g).m316getLayoutNodes().pCMOplmOO(this.AAWjF6fH, this);
        MKA2OqNGg mKA2OqNGg4 = this.rGxYDgGQl;
        if (mKA2OqNGg4 == null || (mKA2OqNGg = mKA2OqNGg4.wZgCypW) == null) {
            mKA2OqNGg = this.wZgCypW;
        }
        oi1me3gJ(mKA2OqNGg);
        if (this.wZgCypW == null && wcorn.pCMOplmOO(512)) {
            oi1me3gJ(this);
        }
        if (!this.VIhQS3) {
            for (WPeoRG wPeoRG = (WPeoRG) wcorn.wZgCypW; wPeoRG != null; wPeoRG = wPeoRG.LyrUgTu) {
                wPeoRG.s58UT5AXy();
            }
        }
        vu2EyTO vu2eyto = (vu2EyTO) this.VqSO4Lt.ADIKda;
        Object[] objArr = vu2eyto.ADIKda;
        int i = vu2eyto.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            ((MKA2OqNGg) objArr[i2]).ul9uLJUM(g03L4g);
        }
        if (!this.VIhQS3) {
            wcorn.ADIKda();
        }
        JDp16();
        if (O6GpiiET2 != null) {
            O6GpiiET2.JDp16();
        }
        YSxJIfPoK ySxJIfPoK = this.UhKhm3qDn;
        if (ySxJIfPoK != null) {
            ySxJIfPoK.invoke(g03L4g);
        }
        nLYXu.AAWjF6fH();
        if (!this.VIhQS3 && wcorn.pCMOplmOO(8)) {
            lfEweIeJ();
        }
        c9yJgA c9yjga = ((Graphics_x1Yof7A) g03L4g).DeqBrqJkz;
        if (c9yjga == null || (kYyJL6z = kYyJL6z()) == null || !kYyJL6z.ADIKda.whjgU(bY4lO.VqSO4Lt)) {
            return;
        }
        c9yjga.pCMOplmOO.f6rOkeW(this.AAWjF6fH);
        c9yjga.f6rOkeW.rGxYDgGQl(c9yjga.ezDzCv6, this.AAWjF6fH, true);
    }

    public final int v1apS() {
        return this.DeqBrqJkz.K9OlLG.VqSO4Lt;
    }

    public final void vm8bbaTX() {
        vu2EyTO nccOKIk2y = nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) objArr[i2];
            RnlZs rnlZs = mKA2OqNGg.BeCsUfuE;
            mKA2OqNGg.IexGxNR = rnlZs;
            if (rnlZs != RnlZs.QVd7WzeM) {
                mKA2OqNGg.vm8bbaTX();
            }
        }
    }

    public final void vnhhF08tq() {
        if (!this.ADIKda) {
            this.YjE2wtb2 = true;
            return;
        }
        MKA2OqNGg O6GpiiET = O6GpiiET();
        if (O6GpiiET != null) {
            O6GpiiET.vnhhF08tq();
        }
    }

    public final void w1oFEcp8() {
        AssetMgmt_rZXh6A5 rzxh6a5 = this.VqSO4Lt;
        int i = ((vu2EyTO) rzxh6a5.ADIKda).QVd7WzeM;
        while (true) {
            i--;
            vu2EyTO vu2eyto = (vu2EyTO) rzxh6a5.ADIKda;
            if (-1 >= i) {
                vu2eyto.ADIKda();
                ((UI_XLz1l) rzxh6a5.AAWjF6fH).f6rOkeW();
                return;
            }
            DeqBrqJkz((MKA2OqNGg) vu2eyto.ADIKda[i]);
        }
    }

    public final void wDcZsq() {
        wCoRN wcorn = this.HyZdy;
        S5IhT s5IhT = (S5IhT) wcorn.yzolvGg;
        EK2o2 eK2o2 = (EK2o2) wcorn.ETXmI;
        while (s5IhT != eK2o2) {
            s5IhT.getClass();
            dp4u2xsIm dp4u2xsim = (dp4u2xsIm) s5IhT;
            BRiN4vv bRiN4vv = dp4u2xsim.udFZ2CUi;
            if (bRiN4vv != null) {
                ((c4e4WJvLo) bRiN4vv).ezDzCv6();
            }
            s5IhT = dp4u2xsim.kYyJL6z;
        }
        BRiN4vv bRiN4vv2 = ((EK2o2) wcorn.ETXmI).udFZ2CUi;
        if (bRiN4vv2 != null) {
            ((c4e4WJvLo) bRiN4vv2).ezDzCv6();
        }
    }

    public final void wG8XtF(int i, MKA2OqNGg mKA2OqNGg) {
        if (mKA2OqNGg.rGxYDgGQl != null && mKA2OqNGg.O6GpiiET != null) {
            C7CkTP.whjgU(AAWjF6fH(mKA2OqNGg));
        }
        mKA2OqNGg.rGxYDgGQl = this;
        AssetMgmt_rZXh6A5 rzxh6a5 = this.VqSO4Lt;
        ((vu2EyTO) rzxh6a5.ADIKda).f6rOkeW(i, mKA2OqNGg);
        ((UI_XLz1l) rzxh6a5.AAWjF6fH).f6rOkeW();
        vnhhF08tq();
        if (mKA2OqNGg.ADIKda) {
            this.K9OlLG++;
        }
        j8bBm6Bc();
        G03L4g g03L4g = this.O6GpiiET;
        if (g03L4g != null) {
            mKA2OqNGg.ul9uLJUM(g03L4g);
        }
        if (mKA2OqNGg.DeqBrqJkz.ETXmI > 0) {
            NLYXu nLYXu = this.DeqBrqJkz;
            nLYXu.ul9uLJUM(nLYXu.ETXmI + 1);
        }
        if (mKA2OqNGg.A05T2PMh > 0) {
            rinpGNjq6(this.A05T2PMh + 1);
        }
    }

    public final List wZgCypW() {
        return ((vu2EyTO) this.VqSO4Lt.ADIKda).pCMOplmOO();
    }

    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v3, types: [S5IhT, WPeoRG] */
    public final void whjgU(xxxBs8 xxxbs8) {
        ?? r7;
        vu2EyTO vu2eyto;
        wCoRN wcorn;
        SbqFAGDbQ sbqFAGDbQ;
        vu2EyTO vu2eyto2;
        boolean Ads_z;
        boolean z2;
        boolean z3;
        wCoRN wcorn2;
        boolean Ads_z4;
        PoseTrack_mJxlXbh mjxlxbh;
        wCoRN wcorn3 = this.HyZdy;
        boolean pCMOplmOO = wcorn3.pCMOplmOO(16);
        WPeoRG wPeoRG = (ZIqgK) wcorn3.LyrUgTu;
        boolean pCMOplmOO2 = wcorn3.pCMOplmOO(1024);
        this.NypfFTf = xxxbs8;
        EK2o2 eK2o2 = (EK2o2) wcorn3.ETXmI;
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) wcorn3.AAWjF6fH;
        WPeoRG wPeoRG2 = (WPeoRG) wcorn3.wZgCypW;
        SbqFAGDbQ sbqFAGDbQ2 = (SbqFAGDbQ) wcorn3.QVd7WzeM;
        if (wPeoRG2 == sbqFAGDbQ2) {
            C7CkTP.whjgU("padChain called on already padded chain");
        }
        WPeoRG wPeoRG3 = (WPeoRG) wcorn3.wZgCypW;
        wPeoRG3.yzolvGg = sbqFAGDbQ2;
        sbqFAGDbQ2.LyrUgTu = wPeoRG3;
        vu2EyTO vu2eyto3 = (vu2EyTO) wcorn3.K9OlLG;
        int i = vu2eyto3 != null ? vu2eyto3.QVd7WzeM : 0;
        vu2EyTO vu2eyto4 = (vu2EyTO) wcorn3.VqSO4Lt;
        if (vu2eyto4 == null) {
            vu2eyto4 = new vu2EyTO(new ZKvxV[16]);
        }
        vu2EyTO vu2eyto5 = (vu2EyTO) wcorn3.qLct9R1Ik;
        vu2eyto5.ezDzCv6(xxxbs8);
        PoseTrack_mJxlXbh mjxlxbh2 = null;
        while (true) {
            int i2 = vu2eyto5.QVd7WzeM;
            if (i2 == 0) {
                break;
            }
            xxxBs8 xxxbs82 = (xxxBs8) vu2eyto5.yzolvGg(i2 - 1);
            if (xxxbs82 instanceof y62iNt) {
                y62iNt y62int = (y62iNt) xxxbs82;
                vu2eyto5.ezDzCv6(y62int.whjgU);
                vu2eyto5.ezDzCv6(y62int.f6rOkeW);
            } else if (xxxbs82 instanceof ZKvxV) {
                vu2eyto4.ezDzCv6(xxxbs82);
            } else {
                if (mjxlxbh2 == null) {
                    mjxlxbh = new PoseTrack_mJxlXbh(18, vu2eyto4);
                    mjxlxbh2 = mjxlxbh;
                } else {
                    mjxlxbh = mjxlxbh2;
                }
                xxxbs82.whjgU(mjxlxbh);
            }
        }
        int i3 = vu2eyto4.QVd7WzeM;
        if (i3 == i) {
            WPeoRG wPeoRG4 = sbqFAGDbQ2.LyrUgTu;
            wCoRN wcorn4 = wcorn3;
            int i4 = 0;
            while (wPeoRG4 != null && i4 < i) {
                if (vu2eyto3 == null) {
                    throw v9PYFr2V.l844Z("expected prior modifier list to be non-empty");
                }
                ZKvxV zKvxV = (ZKvxV) vu2eyto3.ADIKda[i4];
                ZKvxV zKvxV2 = (ZKvxV) vu2eyto4.ADIKda[i4];
                if (EffectDef_kpF3wsvz.efpUr(zKvxV, zKvxV2)) {
                    wcorn2 = wcorn4;
                    Ads_z4 = 2;
                } else {
                    wcorn2 = wcorn4;
                    Ads_z4 = zKvxV.getClass() == zKvxV2.getClass();
                }
                if (!Ads_z4) {
                    wPeoRG4 = wPeoRG4.yzolvGg;
                    break;
                }
                if (Ads_z4) {
                    wCoRN.ETXmI(zKvxV, zKvxV2, wPeoRG4);
                }
                wPeoRG4 = wPeoRG4.LyrUgTu;
                i4++;
                wcorn4 = wcorn2;
            }
            wcorn2 = wcorn4;
            if (i4 >= i) {
                wcorn3 = wcorn2;
                z2 = false;
                wcorn = wcorn3;
                vu2eyto = vu2eyto3;
                sbqFAGDbQ = sbqFAGDbQ2;
                vu2eyto2 = vu2eyto4;
                Ads_z = false;
                r7 = z2;
            } else {
                if (vu2eyto3 == null) {
                    throw v9PYFr2V.l844Z("expected prior modifier list to be non-empty");
                }
                if (wPeoRG4 == null) {
                    throw v9PYFr2V.l844Z("structuralUpdate requires a non-null tail");
                }
                boolean z5 = mKA2OqNGg.w1oFEcp8 != null;
                vu2eyto = vu2eyto3;
                vu2eyto2 = vu2eyto4;
                z3 = false;
                WPeoRG wPeoRG5 = wPeoRG4;
                wcorn = wcorn2;
                wcorn.AAWjF6fH(i4, vu2eyto, vu2eyto2, wPeoRG5, !z5);
                sbqFAGDbQ = sbqFAGDbQ2;
                Ads_z = true;
                r7 = z3;
            }
        } else {
            r7 = 0;
            z3 = false;
            z2 = false;
            xxxBs8 xxxbs83 = mKA2OqNGg.w1oFEcp8;
            if (xxxbs83 != null && i == 0) {
                WPeoRG wPeoRG6 = sbqFAGDbQ2;
                for (int i5 = 0; i5 < vu2eyto4.QVd7WzeM; i5++) {
                    wPeoRG6 = wCoRN.UgSSdblux((ZKvxV) vu2eyto4.ADIKda[i5], wPeoRG6);
                }
                int i6 = 0;
                for (WPeoRG wPeoRG7 = wPeoRG.yzolvGg; wPeoRG7 != null && wPeoRG7 != sbqFAGDbQ2; wPeoRG7 = wPeoRG7.yzolvGg) {
                    i6 |= wPeoRG7.QVd7WzeM;
                    wPeoRG7.ETXmI = i6;
                }
                wcorn = wcorn3;
                vu2eyto = vu2eyto3;
                sbqFAGDbQ = sbqFAGDbQ2;
                vu2eyto2 = vu2eyto4;
                Ads_z = true;
                r7 = z3;
            } else if (i3 != 0) {
                if (vu2eyto3 == null) {
                    vu2eyto3 = new vu2EyTO(new ZKvxV[16]);
                }
                vu2eyto = vu2eyto3;
                wcorn = wcorn3;
                sbqFAGDbQ = sbqFAGDbQ2;
                vu2eyto2 = vu2eyto4;
                wcorn.AAWjF6fH(0, vu2eyto, vu2eyto2, sbqFAGDbQ, !(xxxbs83 != null));
                Ads_z = true;
            } else {
                if (vu2eyto3 == null) {
                    throw v9PYFr2V.l844Z("expected prior modifier list to be non-empty");
                }
                WPeoRG wPeoRG8 = sbqFAGDbQ2.LyrUgTu;
                for (int i7 = 0; wPeoRG8 != null && i7 < vu2eyto3.QVd7WzeM; i7++) {
                    wPeoRG8 = wCoRN.HFMOOd6dn(wPeoRG8).LyrUgTu;
                }
                MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
                eK2o2.u7AVZt5 = O6GpiiET != null ? (EK2o2) O6GpiiET.HyZdy.ETXmI : null;
                wcorn3.yzolvGg = eK2o2;
                wcorn = wcorn3;
                vu2eyto = vu2eyto3;
                sbqFAGDbQ = sbqFAGDbQ2;
                vu2eyto2 = vu2eyto4;
                Ads_z = false;
                r7 = z2;
            }
        }
        wcorn.K9OlLG = vu2eyto2;
        if (vu2eyto != null) {
            vu2eyto.ADIKda();
        } else {
            vu2eyto = r7;
        }
        wcorn.VqSO4Lt = vu2eyto;
        WPeoRG wPeoRG9 = sbqFAGDbQ.LyrUgTu;
        if (wPeoRG9 != null) {
            wPeoRG = wPeoRG9;
        }
        wPeoRG.yzolvGg = r7;
        sbqFAGDbQ.LyrUgTu = r7;
        sbqFAGDbQ.ETXmI = -1;
        sbqFAGDbQ.K9OlLG = r7;
        if (wPeoRG == sbqFAGDbQ) {
            C7CkTP.whjgU("trimChain did not update the head");
        }
        wcorn.wZgCypW = wPeoRG;
        if (Ads_z) {
            wcorn.QVd7WzeM();
        }
        boolean pCMOplmOO3 = wcorn.pCMOplmOO(16);
        boolean pCMOplmOO4 = wcorn.pCMOplmOO(1024);
        this.DeqBrqJkz.AAWjF6fH();
        if (this.wZgCypW == null && wcorn.pCMOplmOO(512)) {
            oi1me3gJ(this);
        }
        if (pCMOplmOO == pCMOplmOO3 && pCMOplmOO2 == pCMOplmOO4) {
            return;
        }
        UCXDF rectManager = ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this)).getRectManager();
        rectManager.getClass();
        if (Nz1TwXGk()) {
            WorkMgr_w0 w0Var = rectManager.f6rOkeW;
            int Ads_i8 = this.AAWjF6fH & 67108863;
            long[] jArr = (long[]) w0Var.QVd7WzeM;
            int UI_i9 = w0Var.AAWjF6fH;
            for (int i10 = 0; i10 < jArr.length - 2 && i10 < UI_i9; i10 += 3) {
                int i11 = i10 + 2;
                long j = jArr[i11];
                if ((((int) j) & 67108863) == Ads_i8) {
                    jArr[i11] = (4611686018427387903L & j) | ((pCMOplmOO4 ? 1L : 0L) * 4611686018427387904L) | ((pCMOplmOO3 ? 1L : 0L) * Long.MIN_VALUE);
                    return;
                }
            }
        }
    }

    public final List yzolvGg() {
        return this.DeqBrqJkz.K9OlLG.vMWSEP5G();
    }

    public MKA2OqNGg(int i) {
        this(PoseTrack_JJERC.f6rOkeW.addAndGet(1), (i & 1) == 0);
    }
}
