package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_A9wpCYS {
    public CJPjc AAWjF6fH;
    public SLvc5Mh BeCsUfuE;
    public mZqYa7MrZ DeqBrqJkz;
    public int ETXmI;
    public ffmSgA9Py EdgpIq;
    public final WorkMgr_ODfsaj HFMOOd6dn;
    public final GjotN HyZdy;
    public boolean IexGxNR;
    public final ArrayList JDp16;
    public aWTqYk K9OlLG;
    public boolean LjzdkTaiR;
    public final URTwCe9Pt NypfFTf;
    public yCstJF Nz1TwXGk;
    public int QVd7WzeM;
    public final H96bl9DI0 UgSSdblux;
    public long UhKhm3qDn;
    public boolean VqSO4Lt;
    public boolean YjE2wtb2;
    public int efpUr;
    public final C5oBVE ezDzCv6;
    public final UI_Yo2Pv f6rOkeW;
    public C5oBVE j8bBm6Bc;
    public H96bl9DI0 jFnKp;
    public final H96bl9DI0 l844Z;
    public qilMAlM7 lfEweIeJ;
    public S34mh1JZj nxY6Wnl;
    public final PoseTrack_tjtcvTYgF pCMOplmOO;
    public boolean qLct9R1Ik;
    public boolean rDKpR1;
    public boolean u7AVZt5;
    public final WIsvMq74b udFZ2CUi;
    public final p0kxOuM ul9uLJUM;
    public Gd97N v1apS;
    public Analytics_hLre3N vnhhF08tq;
    public boolean w1oFEcp8;
    public final sIBPr wDcZsq;
    public int wG8XtF;
    public int[] wZgCypW;
    public final jzU7eHT whjgU;
    public int yzolvGg;
    public final ArrayList ADIKda = new ArrayList();
    public final lPmhInb LyrUgTu = new lPmhInb(2, (byte) 0);
    public final ArrayList rj2oTU = new ArrayList();
    public final lPmhInb rGxYDgGQl = new lPmhInb(2, (byte) 0);
    public SLvc5Mh O6GpiiET = SLvc5Mh.LyrUgTu;
    public final lPmhInb kYyJL6z = new lPmhInb(2, (byte) 0);
    public int nccOKIk2y = -1;

    public PoseTrack_A9wpCYS(UI_Yo2Pv yo2Pv, jzU7eHT jzu7eht, C5oBVE c5oBVE, p0kxOuM p0kxoum, H96bl9DI0 h96bl9DI0, H96bl9DI0 h96bl9DI02, WorkMgr_ODfsaj oDfsaj, PoseTrack_tjtcvTYgF tjtcvtygf) {
        this.f6rOkeW = yo2Pv;
        this.whjgU = jzu7eht;
        this.ezDzCv6 = c5oBVE;
        this.ul9uLJUM = p0kxoum;
        this.l844Z = h96bl9DI0;
        this.UgSSdblux = h96bl9DI02;
        this.HFMOOd6dn = oDfsaj;
        this.pCMOplmOO = tjtcvtygf;
        this.YjE2wtb2 = jzu7eht.UgSSdblux() || jzu7eht.ul9uLJUM();
        this.wDcZsq = new sIBPr(0, this);
        this.JDp16 = new ArrayList();
        qilMAlM7 pCMOplmOO = c5oBVE.pCMOplmOO();
        pCMOplmOO.ezDzCv6();
        this.lfEweIeJ = pCMOplmOO;
        C5oBVE c5oBVE2 = new C5oBVE();
        if (jzu7eht.UgSSdblux()) {
            c5oBVE2.UgSSdblux();
        }
        if (jzu7eht.ul9uLJUM()) {
            c5oBVE2.rj2oTU = new Gd97N();
        }
        this.j8bBm6Bc = c5oBVE2;
        yCstJF ETXmI = c5oBVE2.ETXmI();
        ETXmI.l844Z(true);
        this.Nz1TwXGk = ETXmI;
        this.HyZdy = new GjotN(this, h96bl9DI0);
        qilMAlM7 pCMOplmOO2 = this.j8bBm6Bc.pCMOplmOO();
        try {
            mZqYa7MrZ f6rOkeW = pCMOplmOO2.f6rOkeW(0);
            pCMOplmOO2.ezDzCv6();
            this.DeqBrqJkz = f6rOkeW;
            this.nxY6Wnl = new S34mh1JZj();
            this.udFZ2CUi = new WIsvMq74b(this);
            URTwCe9Pt AAWjF6fH = jzu7eht.AAWjF6fH();
            URTwCe9Pt wDcZsq = wDcZsq();
            this.NypfFTf = AAWjF6fH.rGxYDgGQl(wDcZsq == null ? eNIMli.ADIKda : wDcZsq);
        } catch (Throwable th) {
            pCMOplmOO2.ezDzCv6();
            throw th;
        }
    }

    public static final int UhKhm3qDn(PoseTrack_A9wpCYS a9wpCYS, int i, boolean Ads_z, int i2) {
        qilMAlM7 qilmalm7 = a9wpCYS.lfEweIeJ;
        GjotN gjotN = a9wpCYS.HyZdy;
        boolean AAWjF6fH = qilmalm7.AAWjF6fH(i);
        int[] iArr = qilmalm7.whjgU;
        if (AAWjF6fH) {
            int ADIKda = qilmalm7.ADIKda(i);
            Object K9OlLG = qilmalm7.K9OlLG(i, iArr);
            if (ADIKda == 206 && EffectDef_kpF3wsvz.efpUr(K9OlLG, PoseTrack_ozfQRXd.l844Z)) {
                Object pCMOplmOO = qilmalm7.pCMOplmOO(i, 0);
                yuTZcCm yutzccm = pCMOplmOO instanceof yuTZcCm ? (yuTZcCm) pCMOplmOO : null;
                if (yutzccm != null) {
                    for (PoseTrack_A9wpCYS a9wpCYS2 : yutzccm.ADIKda.l844Z) {
                        C5oBVE c5oBVE = a9wpCYS2.ezDzCv6;
                        if (c5oBVE.AAWjF6fH > 0 && (c5oBVE.ADIKda[1] & 67108864) != 0) {
                            PoseTrack_tjtcvTYgF tjtcvtygf = a9wpCYS2.pCMOplmOO;
                            synchronized (tjtcvtygf.ETXmI) {
                                tjtcvtygf.K9OlLG();
                                J0ipPBO j0ipPBO = tjtcvtygf.v1apS;
                                tjtcvtygf.v1apS = UI_s6jImW7A.pCMOplmOO();
                                try {
                                    tjtcvtygf.wDcZsq.JYycKj(j0ipPBO);
                                } finally {
                                }
                            }
                            H96bl9DI0 h96bl9DI0 = new H96bl9DI0();
                            a9wpCYS2.jFnKp = h96bl9DI0;
                            qilMAlM7 pCMOplmOO2 = a9wpCYS2.ezDzCv6.pCMOplmOO();
                            try {
                                a9wpCYS2.lfEweIeJ = pCMOplmOO2;
                                GjotN gjotN2 = a9wpCYS2.HyZdy;
                                H96bl9DI0 h96bl9DI02 = gjotN2.whjgU;
                                try {
                                    gjotN2.whjgU = h96bl9DI0;
                                    a9wpCYS2.w1oFEcp8(0);
                                    GjotN gjotN3 = a9wpCYS2.HyZdy;
                                    gjotN3.whjgU();
                                    if (gjotN3.ezDzCv6) {
                                        gjotN3.whjgU.rGxYDgGQl.hRCPsn(eQJL6riV.ezDzCv6);
                                        if (gjotN3.ezDzCv6) {
                                            gjotN3.ul9uLJUM(false);
                                            gjotN3.ul9uLJUM(false);
                                            gjotN3.whjgU.rGxYDgGQl.hRCPsn(z4Nq7Qu.ezDzCv6);
                                            gjotN3.ezDzCv6 = false;
                                        }
                                    }
                                } finally {
                                }
                            } finally {
                                pCMOplmOO2.ezDzCv6();
                            }
                        }
                        a9wpCYS.whjgU.VqSO4Lt(a9wpCYS2.pCMOplmOO);
                    }
                }
                return qilmalm7.wZgCypW(i);
            }
            if (!qilmalm7.ETXmI(i)) {
                return qilmalm7.wZgCypW(i);
            }
        } else if (qilmalm7.ul9uLJUM(i)) {
            int i3 = iArr[(i * 5) + 3] + i;
            int i4 = 0;
            for (int i5 = i + 1; i5 < i3; i5 += iArr[(i5 * 5) + 3]) {
                boolean ETXmI = qilmalm7.ETXmI(i5);
                if (ETXmI) {
                    gjotN.ezDzCv6();
                    Object LyrUgTu = qilmalm7.LyrUgTu(i5);
                    gjotN.ezDzCv6();
                    gjotN.pCMOplmOO.add(LyrUgTu);
                }
                i4 += UhKhm3qDn(a9wpCYS, i5, ETXmI || Ads_z, ETXmI ? 0 : i2 + i4);
                if (ETXmI) {
                    gjotN.ezDzCv6();
                    gjotN.f6rOkeW();
                }
            }
            if (!qilmalm7.ETXmI(i)) {
                return i4;
            }
        } else if (!qilmalm7.ETXmI(i)) {
            return qilmalm7.wZgCypW(i);
        }
        return 1;
    }

    public final void A05T2PMh() {
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        int i = qilmalm7.ADIKda;
        this.ETXmI = i >= 0 ? qilmalm7.whjgU[(i * 5) + 1] & 67108863 : 0;
        qilmalm7.rGxYDgGQl();
    }

    public final void AAWjF6fH() {
        this.AAWjF6fH = null;
        this.QVd7WzeM = 0;
        this.ETXmI = 0;
        this.UhKhm3qDn = 0L;
        this.qLct9R1Ik = false;
        GjotN gjotN = this.HyZdy;
        gjotN.ezDzCv6 = false;
        gjotN.ul9uLJUM.ezDzCv6 = 0;
        gjotN.UgSSdblux = 0;
        gjotN.l844Z = true;
        gjotN.HFMOOd6dn = 0;
        gjotN.pCMOplmOO.clear();
        gjotN.ADIKda = -1;
        gjotN.AAWjF6fH = -1;
        gjotN.QVd7WzeM = -1;
        gjotN.ETXmI = 0;
        this.JDp16.clear();
        this.wZgCypW = null;
        this.K9OlLG = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ABtCvv() {
        long rotateLeft;
        if (this.rj2oTU.isEmpty()) {
            this.ETXmI = this.lfEweIeJ.rj2oTU() + this.ETXmI;
            return;
        }
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        int HFMOOd6dn = qilmalm7.HFMOOd6dn();
        int[] iArr = qilmalm7.whjgU;
        int i = qilmalm7.HFMOOd6dn;
        Object K9OlLG = i < qilmalm7.pCMOplmOO ? qilmalm7.K9OlLG(i, iArr) : null;
        Object UgSSdblux = qilmalm7.UgSSdblux();
        int i2 = this.yzolvGg;
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (K9OlLG != null) {
            rotateLeft = Long.rotateLeft(Long.rotateLeft(this.UhKhm3qDn, 3) ^ (K9OlLG instanceof Enum ? ((Enum) K9OlLG).ordinal() : K9OlLG.hashCode()), 3);
        } else {
            if (UgSSdblux != null && HFMOOd6dn == 207 && !UgSSdblux.equals(ss1Var)) {
                this.UhKhm3qDn = Long.rotateLeft(Long.rotateLeft(this.UhKhm3qDn, 3) ^ UgSSdblux.hashCode(), 3) ^ i2;
                CaRhJh1(null, (iArr[(qilmalm7.HFMOOd6dn * 5) + 1] & 1073741824) != 0);
                DeqBrqJkz();
                qilmalm7.l844Z();
                if (K9OlLG == null) {
                    if (K9OlLG instanceof Enum) {
                        this.UhKhm3qDn = Long.rotateRight(Long.rotateRight(this.UhKhm3qDn, 3) ^ ((Enum) K9OlLG).ordinal(), 3);
                        return;
                    } else {
                        this.UhKhm3qDn = Long.rotateRight(Long.rotateRight(this.UhKhm3qDn, 3) ^ K9OlLG.hashCode(), 3);
                        return;
                    }
                }
                if (UgSSdblux == null || HFMOOd6dn != 207 || UgSSdblux.equals(ss1Var)) {
                    this.UhKhm3qDn = Long.rotateRight(HFMOOd6dn ^ Long.rotateRight(this.UhKhm3qDn ^ i2, 3), 3);
                    return;
                } else {
                    this.UhKhm3qDn = Long.rotateRight(Long.rotateRight(this.UhKhm3qDn ^ i2, 3) ^ UgSSdblux.hashCode(), 3);
                    return;
                }
            }
            rotateLeft = Long.rotateLeft(Long.rotateLeft(this.UhKhm3qDn, 3) ^ HFMOOd6dn, 3) ^ i2;
        }
        this.UhKhm3qDn = rotateLeft;
        CaRhJh1(null, (iArr[(qilmalm7.HFMOOd6dn * 5) + 1] & 1073741824) != 0);
        DeqBrqJkz();
        qilmalm7.l844Z();
        if (K9OlLG == null) {
        }
    }

    public final boolean ADIKda(Object obj) {
        if (IexGxNR() == obj) {
            return false;
        }
        bZnQgG(obj);
        return true;
    }

    public final List BeCsUfuE() {
        jzU7eHT jzu7eht = this.whjgU;
        CNz0M pCMOplmOO = jzu7eht.pCMOplmOO();
        PoseTrack_tjtcvTYgF tjtcvtygf = pCMOplmOO != null ? (PoseTrack_tjtcvTYgF) pCMOplmOO : null;
        if (tjtcvtygf != null) {
            C5oBVE c5oBVE = tjtcvtygf.LyrUgTu;
            qilMAlM7 pCMOplmOO2 = c5oBVE.pCMOplmOO();
            try {
                Integer BeCsUfuE = ModelVideoImportPipeline.BeCsUfuE(pCMOplmOO2, jzu7eht, 0, pCMOplmOO2.ezDzCv6);
                if (BeCsUfuE != null) {
                    try {
                        return ModelVideoImportPipeline.bZnQgG(c5oBVE.pCMOplmOO(), BeCsUfuE.intValue(), 0);
                    } finally {
                    }
                }
            } finally {
            }
        }
        return iSrlW8ZYG.ADIKda;
    }

    public final void CaRhJh1(Object obj, boolean Ads_z) {
        if (Ads_z) {
            qilMAlM7 qilmalm7 = this.lfEweIeJ;
            if (qilmalm7.QVd7WzeM <= 0) {
                if ((qilmalm7.whjgU[(qilmalm7.HFMOOd6dn * 5) + 1] & 1073741824) == 0) {
                    brlA9J.f6rOkeW("Expected a node group");
                }
                qilmalm7.O6GpiiET();
                return;
            }
            return;
        }
        if (obj != null && this.lfEweIeJ.UgSSdblux() != obj) {
            GjotN gjotN = this.HyZdy;
            gjotN.getClass();
            gjotN.ul9uLJUM(false);
            GtD5mWqR gtD5mWqR = gjotN.whjgU.rGxYDgGQl;
            gtD5mWqR.hRCPsn(Vs8Eg1Hx.ezDzCv6);
            Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, obj);
        }
        this.lfEweIeJ.O6GpiiET();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        if (r4.whjgU < UI_r6) goto L11;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0339  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void DeqBrqJkz() {
        txfTIJ txftij;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j;
        boolean Ads_z;
        MnV6U717 mnV6U717;
        long j2;
        int l844Z;
        int Ads_i8;
        int hashCode;
        Object whjgU;
        Graphics_yhKfRoIU yhkfroiu = Graphics_yhKfRoIU.nccOKIk2y;
        boolean z2 = this.rDKpR1;
        this.rDKpR1 = true;
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        int UI_i9 = qilmalm7.ADIKda;
        int i10 = (UI_i9 * 5) + 3;
        int i11 = qilmalm7.whjgU[i10] + UI_i9;
        int i12 = this.QVd7WzeM;
        long j3 = this.UhKhm3qDn;
        int i13 = this.ETXmI;
        int i14 = this.yzolvGg;
        int i15 = qilmalm7.HFMOOd6dn;
        ArrayList arrayList = this.rj2oTU;
        int l844Z2 = PoseTrack_ozfQRXd.l844Z(arrayList, i15);
        if (l844Z2 < 0) {
            l844Z2 = -(l844Z2 + 1);
        }
        if (l844Z2 < arrayList.size()) {
            txftij = (txfTIJ) arrayList.get(l844Z2);
        }
        txftij = null;
        int i16 = 1;
        int i17 = UI_i9;
        int i18 = 0;
        while (txftij != null) {
            d1j8kzvbl d1j8kzvblVar = txftij.f6rOkeW;
            int i19 = txftij.whjgU;
            Graphics_yhKfRoIU yhkfroiu2 = yhkfroiu;
            int l844Z3 = PoseTrack_ozfQRXd.l844Z(arrayList, i19);
            if (l844Z3 >= 0) {
            }
            Object obj = txftij.ezDzCv6;
            if (obj == null) {
                d1j8kzvblVar.getClass();
                i3 = i11;
                i = i10;
                i2 = i12;
            } else {
                int i20 = 8;
                J0ipPBO j0ipPBO = d1j8kzvblVar.HFMOOd6dn;
                if (j0ipPBO == null) {
                    i3 = i11;
                    i = i10;
                    i2 = i12;
                } else {
                    i = i10;
                    if (obj instanceof RYpepIW) {
                        RYpepIW rYpepIW = (RYpepIW) obj;
                        MQJI7Wx mQJI7Wx = rYpepIW.QVd7WzeM;
                        if (mQJI7Wx == null) {
                            mQJI7Wx = yhkfroiu2;
                        }
                        i2 = i12;
                        i6 = !mQJI7Wx.UgSSdblux(rYpepIW.ADIKda().UgSSdblux, j0ipPBO.HFMOOd6dn(rYpepIW)) ? 1 : 0;
                        i3 = i11;
                        i4 = i13;
                        i5 = i14;
                    } else {
                        i2 = i12;
                        if (obj instanceof Kbp5XgXS7) {
                            Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) obj;
                            if (kbp5XgXS7.pCMOplmOO()) {
                                Object[] objArr = kbp5XgXS7.whjgU;
                                long[] jArr = kbp5XgXS7.f6rOkeW;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    i4 = i13;
                                    i5 = i14;
                                    int DataModel_i21 = 0;
                                    while (true) {
                                        long j4 = jArr[DataModel_i21];
                                        i3 = i11;
                                        Object[] objArr2 = objArr;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i22 = 8 - ((~(DataModel_i21 - length)) >>> 31);
                                            int i23 = 0;
                                            while (i23 < i22) {
                                                if ((j4 & 255) < 128) {
                                                    i7 = i23;
                                                    Object obj2 = objArr2[(DataModel_i21 << 3) + i23];
                                                    j = j4;
                                                    if (!(obj2 instanceof RYpepIW)) {
                                                        break;
                                                    }
                                                    RYpepIW rYpepIW2 = (RYpepIW) obj2;
                                                    MQJI7Wx mQJI7Wx2 = rYpepIW2.QVd7WzeM;
                                                    if (mQJI7Wx2 == null) {
                                                        mQJI7Wx2 = yhkfroiu2;
                                                    }
                                                    if (!mQJI7Wx2.UgSSdblux(rYpepIW2.ADIKda().UgSSdblux, j0ipPBO.HFMOOd6dn(rYpepIW2))) {
                                                        break;
                                                    }
                                                } else {
                                                    i7 = i23;
                                                    j = j4;
                                                }
                                                j4 = j >> i20;
                                                i23 = i7 + 1;
                                            }
                                            if (i22 != i20) {
                                                break;
                                            }
                                        }
                                        if (DataModel_i21 == length) {
                                            break;
                                        }
                                        DataModel_i21++;
                                        i11 = i3;
                                        objArr = objArr2;
                                        i20 = 8;
                                    }
                                    i6 = 0;
                                }
                            }
                            i3 = i11;
                            i4 = i13;
                            i5 = i14;
                            i6 = 0;
                        } else {
                            i3 = i11;
                        }
                    }
                    if (i6 == 0) {
                        this.lfEweIeJ.qLct9R1Ik(i19);
                        int i24 = this.lfEweIeJ.HFMOOd6dn;
                        udFZ2CUi(i17, i24, UI_i9);
                        int VqSO4Lt = this.lfEweIeJ.VqSO4Lt(i24);
                        while (VqSO4Lt != UI_i9 && !this.lfEweIeJ.ETXmI(VqSO4Lt)) {
                            VqSO4Lt = this.lfEweIeJ.VqSO4Lt(VqSO4Lt);
                        }
                        int i25 = this.lfEweIeJ.ETXmI(VqSO4Lt) ? 0 : i2;
                        if (VqSO4Lt != i24) {
                            int ICM9sxe = (ICM9sxe(VqSO4Lt) - this.lfEweIeJ.wZgCypW(i24)) + i25;
                            while (i25 < ICM9sxe && VqSO4Lt != i19) {
                                VqSO4Lt++;
                                while (VqSO4Lt < i19) {
                                    qilMAlM7 qilmalm72 = this.lfEweIeJ;
                                    int i26 = qilmalm72.whjgU[(VqSO4Lt * 5) + 3] + VqSO4Lt;
                                    if (i19 >= i26) {
                                        i25 += qilmalm72.ETXmI(VqSO4Lt) ? i16 : ICM9sxe(VqSO4Lt);
                                        VqSO4Lt = i26;
                                    }
                                }
                                break;
                            }
                        }
                        this.QVd7WzeM = i25;
                        this.yzolvGg = jFnKp(i24);
                        int VqSO4Lt2 = this.lfEweIeJ.VqSO4Lt(i24);
                        long j5 = 0;
                        int i27 = 3;
                        int i28 = 0;
                        while (true) {
                            if (VqSO4Lt2 < 0) {
                                break;
                            }
                            if (VqSO4Lt2 == UI_i9) {
                                j5 ^= Long.rotateLeft(j3, i28);
                                break;
                            }
                            qilMAlM7 qilmalm73 = this.lfEweIeJ;
                            boolean QVd7WzeM = qilmalm73.QVd7WzeM(VqSO4Lt2);
                            int[] iArr = qilmalm73.whjgU;
                            if (QVd7WzeM) {
                                Object K9OlLG = qilmalm73.K9OlLG(VqSO4Lt2, iArr);
                                if (K9OlLG != null) {
                                    hashCode = K9OlLG instanceof Enum ? ((Enum) K9OlLG).ordinal() : K9OlLG.hashCode();
                                    Ads_i8 = i24;
                                } else {
                                    Ads_i8 = i24;
                                    hashCode = 0;
                                }
                            } else {
                                int ADIKda = qilmalm73.ADIKda(VqSO4Lt2);
                                Ads_i8 = i24;
                                hashCode = (ADIKda != 207 || (whjgU = qilmalm73.whjgU(VqSO4Lt2, iArr)) == null || whjgU.equals(FIgRr.f6rOkeW)) ? ADIKda : whjgU.hashCode();
                            }
                            if (hashCode == 126665345) {
                                j5 ^= Long.rotateLeft(hashCode, i28);
                                break;
                            }
                            j5 = (j5 ^ Long.rotateLeft(hashCode, i27)) ^ Long.rotateLeft(this.lfEweIeJ.QVd7WzeM(VqSO4Lt2) ? 0 : jFnKp(VqSO4Lt2), i28);
                            i27 = (i27 + 6) % 64;
                            i28 = (i28 + 6) % 64;
                            VqSO4Lt2 = this.lfEweIeJ.VqSO4Lt(VqSO4Lt2);
                            i24 = Ads_i8;
                        }
                        Ads_i8 = i24;
                        this.UhKhm3qDn = j5;
                        this.BeCsUfuE = null;
                        HZG6iE9 hZG6iE9 = d1j8kzvblVar.ul9uLJUM;
                        if (hZG6iE9 == null) {
                            Analytics_xd5R7wH.UgSSdblux("Invalid restart scope");
                            return;
                        }
                        hZG6iE9.invoke(this, Integer.valueOf(i16));
                        this.BeCsUfuE = null;
                        qilMAlM7 qilmalm74 = this.lfEweIeJ;
                        int i29 = qilmalm74.whjgU[i] + UI_i9;
                        int i30 = qilmalm74.HFMOOd6dn;
                        if (i30 < UI_i9 || i30 > i29) {
                            PoseTrack_ozfQRXd.ezDzCv6("Index " + UI_i9 + " Net_is not a parent Ads_of " + i30);
                        }
                        qilmalm74.ADIKda = UI_i9;
                        qilmalm74.pCMOplmOO = i29;
                        qilmalm74.ETXmI = 0;
                        qilmalm74.yzolvGg = 0;
                        Ads_z = z2;
                        i17 = Ads_i8;
                        i18 = i16;
                    } else {
                        ArrayList arrayList2 = this.JDp16;
                        arrayList2.add(d1j8kzvblVar);
                        this.HFMOOd6dn.AAWjF6fH();
                        PoseTrack_tjtcvTYgF tjtcvtygf = d1j8kzvblVar.f6rOkeW;
                        if (tjtcvtygf == null || (mnV6U717 = d1j8kzvblVar.UgSSdblux) == null) {
                            Ads_z = z2;
                        } else {
                            d1j8kzvblVar.ul9uLJUM(i16);
                            try {
                                Object[] objArr3 = mnV6U717.whjgU;
                                int[] iArr2 = mnV6U717.ezDzCv6;
                                long[] jArr2 = mnV6U717.f6rOkeW;
                                int length2 = jArr2.length - 2;
                                Ads_z = z2;
                                if (length2 >= 0) {
                                    int i31 = 0;
                                    while (true) {
                                        long j6 = jArr2[i31];
                                        long[] jArr3 = jArr2;
                                        Object[] objArr4 = objArr3;
                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i32 = 8 - ((~(i31 - length2)) >>> 31);
                                            int i33 = 0;
                                            while (i33 < i32) {
                                                if ((j6 & 255) < 128) {
                                                    int i34 = (i31 << 3) + i33;
                                                    j2 = j6;
                                                    Object obj3 = objArr4[i34];
                                                    int i35 = iArr2[i34];
                                                    tjtcvtygf.nccOKIk2y(obj3);
                                                } else {
                                                    j2 = j6;
                                                }
                                                i33++;
                                                j6 = j2 >> 8;
                                            }
                                            if (i32 != 8) {
                                                break;
                                            }
                                        }
                                        if (i31 == length2) {
                                            break;
                                        }
                                        i31++;
                                        objArr3 = objArr4;
                                        jArr2 = jArr3;
                                    }
                                }
                                d1j8kzvblVar.ul9uLJUM(false);
                            } catch (Throwable th) {
                                d1j8kzvblVar.ul9uLJUM(false);
                                throw th;
                            }
                        }
                        i16 = 1;
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                    l844Z = PoseTrack_ozfQRXd.l844Z(arrayList, this.lfEweIeJ.HFMOOd6dn);
                    if (l844Z < 0) {
                        l844Z = -(l844Z + 1);
                    }
                    if (l844Z >= arrayList.size()) {
                        txfTIJ txftij2 = (txfTIJ) arrayList.get(l844Z);
                        i11 = i3;
                        if (txftij2.whjgU < i11) {
                            txftij = txftij2;
                            z2 = Ads_z;
                            yhkfroiu = yhkfroiu2;
                            i10 = i;
                            i12 = i2;
                            i13 = i4;
                            i14 = i5;
                        }
                    } else {
                        i11 = i3;
                    }
                    txftij = null;
                    z2 = Ads_z;
                    yhkfroiu = yhkfroiu2;
                    i10 = i;
                    i12 = i2;
                    i13 = i4;
                    i14 = i5;
                }
            }
            i4 = i13;
            i5 = i14;
            i6 = i16;
            if (i6 == 0) {
            }
            l844Z = PoseTrack_ozfQRXd.l844Z(arrayList, this.lfEweIeJ.HFMOOd6dn);
            if (l844Z < 0) {
            }
            if (l844Z >= arrayList.size()) {
            }
            txftij = null;
            z2 = Ads_z;
            yhkfroiu = yhkfroiu2;
            i10 = i;
            i12 = i2;
            i13 = i4;
            i14 = i5;
        }
        boolean z3 = z2;
        int i36 = i12;
        int i37 = i13;
        int i38 = i14;
        if (i18 != 0) {
            udFZ2CUi(i17, UI_i9, UI_i9);
            this.lfEweIeJ.rGxYDgGQl();
            int ICM9sxe2 = ICM9sxe(UI_i9);
            this.QVd7WzeM = i36 + ICM9sxe2;
            this.ETXmI = i37 + ICM9sxe2;
            this.yzolvGg = i38;
        } else {
            A05T2PMh();
        }
        this.UhKhm3qDn = j3;
        this.rDKpR1 = z3;
    }

    public final void ETXmI(OeH2scV0n oeH2scV0n) {
        if (!this.qLct9R1Ik) {
            PoseTrack_ozfQRXd.ezDzCv6("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.qLct9R1Ik = false;
        if (!this.w1oFEcp8) {
            PoseTrack_ozfQRXd.ezDzCv6("createNode() can only be called when inserting");
        }
        lPmhInb lpmhinb = this.LyrUgTu;
        int i = lpmhinb.whjgU[lpmhinb.ezDzCv6 - 1];
        yCstJF ycstjf = this.Nz1TwXGk;
        mZqYa7MrZ whjgU = ycstjf.whjgU(ycstjf.v1apS);
        this.ETXmI++;
        S34mh1JZj s34mh1JZj = this.nxY6Wnl;
        GtD5mWqR gtD5mWqR = s34mh1JZj.rGxYDgGQl;
        gtD5mWqR.hRCPsn(VaHlXa.ul9uLJUM);
        Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, oeH2scV0n);
        gtD5mWqR.v1apS[gtD5mWqR.LjzdkTaiR - gtD5mWqR.rGxYDgGQl[gtD5mWqR.O6GpiiET - 1].f6rOkeW] = i;
        Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 1, whjgU);
        GtD5mWqR gtD5mWqR2 = s34mh1JZj.O6GpiiET;
        gtD5mWqR2.hRCPsn(VaHlXa.l844Z);
        gtD5mWqR2.v1apS[gtD5mWqR2.LjzdkTaiR - gtD5mWqR2.rGxYDgGQl[gtD5mWqR2.O6GpiiET - 1].f6rOkeW] = i;
        Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR2, 0, whjgU);
    }

    public final boolean EdgpIq(int i, boolean Ads_z) {
        if ((i & 1) == 0 && (this.w1oFEcp8 || this.u7AVZt5)) {
            if (this.vnhhF08tq != null) {
                wG8XtF();
            }
        } else if (!Ads_z && rDKpR1()) {
            return false;
        }
        return true;
    }

    public final boolean HFMOOd6dn(Object obj) {
        if (EffectDef_kpF3wsvz.efpUr(IexGxNR(), obj)) {
            return false;
        }
        bZnQgG(obj);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r10 == null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object HyZdy(PoseTrack_tjtcvTYgF tjtcvtygf, PoseTrack_tjtcvTYgF tjtcvtygf2, Integer num, List list, OeH2scV0n oeH2scV0n) {
        Object f6rOkeW;
        boolean Ads_z = this.rDKpR1;
        int i = this.QVd7WzeM;
        try {
            this.rDKpR1 = true;
            this.QVd7WzeM = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                DataModel_yluye yluyeVar = (DataModel_yluye) list.get(i2);
                d1j8kzvbl d1j8kzvblVar = (d1j8kzvbl) yluyeVar.ADIKda;
                Object obj = yluyeVar.AAWjF6fH;
                if (obj != null) {
                    OR3ZV9Ue(d1j8kzvblVar, obj);
                } else {
                    OR3ZV9Ue(d1j8kzvblVar, null);
                }
            }
            if (tjtcvtygf != null) {
                int intValue = num != null ? num.intValue() : -1;
                if (tjtcvtygf2 == null || tjtcvtygf2 == tjtcvtygf || intValue < 0) {
                    f6rOkeW = oeH2scV0n.f6rOkeW();
                } else {
                    tjtcvtygf.nccOKIk2y = tjtcvtygf2;
                    tjtcvtygf.efpUr = intValue;
                    try {
                        f6rOkeW = oeH2scV0n.f6rOkeW();
                        tjtcvtygf.nccOKIk2y = null;
                        tjtcvtygf.efpUr = 0;
                    } catch (Throwable th) {
                        tjtcvtygf.nccOKIk2y = null;
                        tjtcvtygf.efpUr = 0;
                        throw th;
                    }
                }
            }
            f6rOkeW = oeH2scV0n.f6rOkeW();
            this.rDKpR1 = Ads_z;
            this.QVd7WzeM = i;
            return f6rOkeW;
        } catch (Throwable th2) {
            this.rDKpR1 = Ads_z;
            this.QVd7WzeM = i;
            throw th2;
        }
    }

    public final int ICM9sxe(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.wZgCypW;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.lfEweIeJ.wZgCypW(i) : i2;
        }
        aWTqYk awtqyk = this.K9OlLG;
        if (awtqyk != null && awtqyk.ezDzCv6(i) >= 0) {
            int ezDzCv6 = awtqyk.ezDzCv6(i);
            if (ezDzCv6 >= 0) {
                return awtqyk.ezDzCv6[ezDzCv6];
            }
            MLInfer_w0AmcI.rGxYDgGQl(lwH0w.pCMOplmOO(i, "Cannot find value for key "));
        }
        return 0;
    }

    public final Object IexGxNR() {
        boolean Ads_z = this.w1oFEcp8;
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (!Ads_z) {
            Object yzolvGg = this.lfEweIeJ.yzolvGg();
            if (!this.u7AVZt5 || (yzolvGg instanceof yuTZcCm)) {
                return yzolvGg;
            }
        } else if (this.qLct9R1Ik) {
            PoseTrack_ozfQRXd.ezDzCv6("A call to createNode(), emitNode() or useNode() expected");
            return ss1Var;
        }
        return ss1Var;
    }

    public final void IlzY9q(Object obj) {
        int i;
        qilMAlM7 qilmalm7;
        int i2;
        yCstJF ycstjf;
        if (obj instanceof CunGhg) {
            CunGhg cunGhg = (CunGhg) obj;
            mZqYa7MrZ mzqya7mrz = null;
            if (this.w1oFEcp8) {
                yCstJF ycstjf2 = this.Nz1TwXGk;
                int i3 = ycstjf2.rGxYDgGQl;
                if (i3 > ycstjf2.v1apS + 1) {
                    int i4 = i3 - 1;
                    int wDcZsq = ycstjf2.wDcZsq(i4, ycstjf2.whjgU);
                    while (true) {
                        i2 = i4;
                        i4 = wDcZsq;
                        ycstjf = this.Nz1TwXGk;
                        if (i4 == ycstjf.v1apS || i4 < 0) {
                            break;
                        } else {
                            wDcZsq = ycstjf.wDcZsq(i4, ycstjf.whjgU);
                        }
                    }
                    mzqya7mrz = ycstjf.whjgU(i2);
                }
            } else {
                qilMAlM7 qilmalm72 = this.lfEweIeJ;
                int i5 = qilmalm72.HFMOOd6dn;
                if (i5 > qilmalm72.ADIKda + 1) {
                    int i6 = i5 - 1;
                    int VqSO4Lt = qilmalm72.VqSO4Lt(i6);
                    while (true) {
                        i = i6;
                        i6 = VqSO4Lt;
                        qilmalm7 = this.lfEweIeJ;
                        if (i6 == qilmalm7.ADIKda || i6 < 0) {
                            break;
                        } else {
                            VqSO4Lt = qilmalm7.VqSO4Lt(i6);
                        }
                    }
                    mzqya7mrz = qilmalm7.f6rOkeW(i);
                }
            }
            SAcSWdf sAcSWdf = new SAcSWdf(cunGhg, mzqya7mrz);
            if (this.w1oFEcp8) {
                GtD5mWqR gtD5mWqR = this.HyZdy.whjgU.rGxYDgGQl;
                gtD5mWqR.hRCPsn(vJM3PR.ezDzCv6);
                Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, sAcSWdf);
            }
            this.ul9uLJUM.add(obj);
            obj = sAcSWdf;
        }
        bZnQgG(obj);
    }

    public final boolean JDp16() {
        return this.w1oFEcp8;
    }

    public final void JYycKj(J0ipPBO j0ipPBO) {
        ArrayList arrayList = this.rj2oTU;
        for (int NypfFTf = oq9Xze3p.NypfFTf(arrayList); -1 < NypfFTf; NypfFTf--) {
            txfTIJ txftij = (txfTIJ) arrayList.get(NypfFTf);
            mZqYa7MrZ mzqya7mrz = txftij.f6rOkeW.ezDzCv6;
            if (mzqya7mrz == null || !mzqya7mrz.f6rOkeW()) {
                arrayList.remove(NypfFTf);
            } else {
                int i = txftij.whjgU;
                int i2 = mzqya7mrz.f6rOkeW;
                if (i != i2) {
                    txftij.whjgU = i2;
                }
            }
        }
        Object[] objArr = j0ipPBO.whjgU;
        Object[] objArr2 = j0ipPBO.ezDzCv6;
        long[] jArr = j0ipPBO.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            obj.getClass();
                            d1j8kzvbl d1j8kzvblVar = (d1j8kzvbl) obj;
                            mZqYa7MrZ mzqya7mrz2 = d1j8kzvblVar.ezDzCv6;
                            if (mzqya7mrz2 != null) {
                                int i7 = mzqya7mrz2.f6rOkeW;
                                if (obj2 == DepthMeshTextureRenderer.vnhhF08tq) {
                                    obj2 = null;
                                }
                                arrayList.add(new txfTIJ(d1j8kzvblVar, i7, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        ZX2rm3VDs.CaRhJh1(arrayList, PoseTrack_ozfQRXd.UgSSdblux);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Je7HgT(int i, Object obj, Object obj2, int i2) {
        long rotateLeft;
        boolean Ads_z;
        CJPjc cJPjc;
        CJPjc cJPjc2;
        int i3;
        int i4;
        Object[] objArr;
        Object[] objArr2;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int Ads_i8;
        Object obj3 = obj;
        if (this.qLct9R1Ik) {
            PoseTrack_ozfQRXd.ezDzCv6("A call to createNode(), emitNode() or useNode() expected");
        }
        int UI_i9 = this.yzolvGg;
        Object obj4 = FIgRr.f6rOkeW;
        if (obj3 != null) {
            rotateLeft = Long.rotateLeft(Long.rotateLeft(this.UhKhm3qDn, 3) ^ (obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj3.hashCode()), 3);
        } else {
            if (obj2 != null && i == 207 && !obj2.equals(obj4)) {
                this.UhKhm3qDn = Long.rotateLeft(Long.rotateLeft(this.UhKhm3qDn, 3) ^ obj2.hashCode(), 3) ^ UI_i9;
                if (obj3 == null) {
                    this.yzolvGg++;
                }
                boolean z3 = i2 == 0;
                if (!this.w1oFEcp8) {
                    this.lfEweIeJ.QVd7WzeM++;
                    yCstJF ycstjf = this.Nz1TwXGk;
                    int i10 = ycstjf.rGxYDgGQl;
                    if (z3) {
                        ycstjf.vnhhF08tq(obj4, obj4, true, i);
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = obj4;
                        }
                        ycstjf.vnhhF08tq(obj3, obj2, false, i);
                    } else {
                        if (obj3 == null) {
                            obj3 = obj4;
                        }
                        ycstjf.vnhhF08tq(obj3, obj4, false, i);
                    }
                    CJPjc cJPjc3 = this.AAWjF6fH;
                    if (cJPjc3 != null) {
                        int i11 = (-2) - i10;
                        MLE8Ncm5 mLE8Ncm5 = new MLE8Ncm5(-1, i, i11, -1);
                        cJPjc3.l844Z.pCMOplmOO(i11, new pL3VOzk6u(-1, this.QVd7WzeM - cJPjc3.whjgU, 0));
                        cJPjc3.ul9uLJUM.add(mLE8Ncm5);
                    }
                    u7AVZt5(z3, null);
                    return;
                }
                boolean Ads_z4 = i2 == 1 && this.u7AVZt5;
                if (this.AAWjF6fH == null) {
                    int HFMOOd6dn = this.lfEweIeJ.HFMOOd6dn();
                    if (!Ads_z4 && HFMOOd6dn == i) {
                        qilMAlM7 qilmalm7 = this.lfEweIeJ;
                        int i12 = qilmalm7.HFMOOd6dn;
                        if (EffectDef_kpF3wsvz.efpUr(obj3, i12 < qilmalm7.pCMOplmOO ? qilmalm7.K9OlLG(i12, qilmalm7.whjgU) : null)) {
                            CaRhJh1(obj2, z3);
                        }
                    }
                    qilMAlM7 qilmalm72 = this.lfEweIeJ;
                    int[] iArr = qilmalm72.whjgU;
                    ArrayList arrayList = new ArrayList();
                    if (qilmalm72.QVd7WzeM <= 0) {
                        int i13 = qilmalm72.HFMOOd6dn;
                        while (i13 < qilmalm72.pCMOplmOO) {
                            int i14 = i13 * 5;
                            int i15 = iArr[i14];
                            Object K9OlLG = qilmalm72.K9OlLG(i13, iArr);
                            int i16 = iArr[i14 + 1];
                            if ((i16 & 1073741824) != 0) {
                                z2 = Ads_z4;
                                Ads_i8 = 1;
                            } else {
                                z2 = Ads_z4;
                                Ads_i8 = i16 & 67108863;
                            }
                            arrayList.add(new MLE8Ncm5(K9OlLG, i15, i13, Ads_i8));
                            i13 += iArr[i14 + 3];
                            Ads_z4 = z2;
                        }
                    }
                    Ads_z = Ads_z4;
                    this.AAWjF6fH = new CJPjc(this.QVd7WzeM, arrayList);
                    cJPjc = this.AAWjF6fH;
                    if (cJPjc != null) {
                        ArrayList arrayList2 = cJPjc.ul9uLJUM;
                        Gd97N gd97N = cJPjc.l844Z;
                        int i17 = cJPjc.whjgU;
                        Object xczx9co = obj3 != null ? new xczX9cO(Integer.valueOf(i), obj3) : Integer.valueOf(i);
                        J0ipPBO j0ipPBO = ((pJCdOy) cJPjc.UgSSdblux.getValue()).f6rOkeW;
                        Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(xczx9co);
                        if (HFMOOd6dn2 == null) {
                            HFMOOd6dn2 = null;
                        } else if (HFMOOd6dn2 instanceof V4v3QFHZ) {
                            V4v3QFHZ v4v3QFHZ = (V4v3QFHZ) HFMOOd6dn2;
                            Object AAWjF6fH = v4v3QFHZ.AAWjF6fH(0);
                            if (v4v3QFHZ.HFMOOd6dn()) {
                                j0ipPBO.QVd7WzeM(xczx9co);
                            }
                            if (v4v3QFHZ.whjgU == 1) {
                                j0ipPBO.yzolvGg(xczx9co, v4v3QFHZ.ul9uLJUM());
                            }
                            HFMOOd6dn2 = AAWjF6fH;
                        } else {
                            j0ipPBO.QVd7WzeM(xczx9co);
                        }
                        MLE8Ncm5 mLE8Ncm52 = (MLE8Ncm5) HFMOOd6dn2;
                        if (Ads_z || mLE8Ncm52 == null) {
                            this.lfEweIeJ.QVd7WzeM++;
                            this.w1oFEcp8 = true;
                            this.BeCsUfuE = null;
                            if (this.Nz1TwXGk.LjzdkTaiR) {
                                yCstJF ETXmI = this.j8bBm6Bc.ETXmI();
                                this.Nz1TwXGk = ETXmI;
                                ETXmI.jFnKp();
                                this.IexGxNR = false;
                                this.BeCsUfuE = null;
                            }
                            this.Nz1TwXGk.ul9uLJUM();
                            yCstJF ycstjf2 = this.Nz1TwXGk;
                            int i18 = ycstjf2.rGxYDgGQl;
                            if (z3) {
                                ycstjf2.vnhhF08tq(obj4, obj4, true, i);
                                i3 = 0;
                            } else if (obj2 != null) {
                                if (obj != null) {
                                    obj4 = obj;
                                }
                                i3 = 0;
                                ycstjf2.vnhhF08tq(obj4, obj2, false, i);
                            } else {
                                i3 = 0;
                                ycstjf2.vnhhF08tq(obj == null ? obj4 : obj, obj4, false, i);
                            }
                            this.DeqBrqJkz = this.Nz1TwXGk.whjgU(i18);
                            int i19 = (-2) - i18;
                            MLE8Ncm5 mLE8Ncm53 = new MLE8Ncm5(-1, i, i19, -1);
                            gd97N.pCMOplmOO(i19, new pL3VOzk6u(-1, this.QVd7WzeM - i17, i3));
                            arrayList2.add(mLE8Ncm53);
                            cJPjc2 = new CJPjc(z3 ? i3 : this.QVd7WzeM, new ArrayList());
                            u7AVZt5(z3, cJPjc2);
                            return;
                        }
                        int i20 = mLE8Ncm52.ezDzCv6;
                        arrayList2.add(mLE8Ncm52);
                        pL3VOzk6u pl3vozk6u = (pL3VOzk6u) gd97N.whjgU(i20);
                        this.QVd7WzeM = (pl3vozk6u != null ? pl3vozk6u.whjgU : -1) + i17;
                        pL3VOzk6u pl3vozk6u2 = (pL3VOzk6u) gd97N.whjgU(i20);
                        int DataModel_i21 = pl3vozk6u2 != null ? pl3vozk6u2.f6rOkeW : -1;
                        int i22 = cJPjc.ezDzCv6;
                        int i23 = DataModel_i21 - i22;
                        int i24 = 8;
                        if (DataModel_i21 > i22) {
                            Object[] objArr3 = gd97N.ezDzCv6;
                            long[] jArr = gd97N.f6rOkeW;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i25 = 0;
                                while (true) {
                                    long j = jArr[i25];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i26 = 8 - ((~(i25 - length)) >>> 31);
                                        int i27 = 0;
                                        while (i27 < i26) {
                                            if ((j & 255) < 128) {
                                                i7 = i24;
                                                pL3VOzk6u pl3vozk6u3 = (pL3VOzk6u) objArr3[(i25 << 3) + i27];
                                                i6 = i23;
                                                int i28 = pl3vozk6u3.f6rOkeW;
                                                if (i28 == DataModel_i21) {
                                                    pl3vozk6u3.f6rOkeW = i22;
                                                } else if (i22 <= i28 && i28 < DataModel_i21) {
                                                    pl3vozk6u3.f6rOkeW = i28 + 1;
                                                }
                                            } else {
                                                i6 = i23;
                                                i7 = i24;
                                            }
                                            j >>= i7;
                                            i27++;
                                            i24 = i7;
                                            i23 = i6;
                                        }
                                        i4 = i23;
                                        if (i26 != i24) {
                                            break;
                                        }
                                    } else {
                                        i4 = i23;
                                    }
                                    if (i25 == length) {
                                        break;
                                    }
                                    i25++;
                                    i23 = i4;
                                    i24 = 8;
                                }
                            } else {
                                i4 = i23;
                            }
                        } else {
                            i4 = i23;
                            if (i22 > DataModel_i21) {
                                Object[] objArr4 = gd97N.ezDzCv6;
                                long[] jArr2 = gd97N.f6rOkeW;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i29 = 0;
                                    while (true) {
                                        long j2 = jArr2[i29];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i30 = 8 - ((~(i29 - length2)) >>> 31);
                                            int i31 = 0;
                                            while (i31 < i30) {
                                                if ((j2 & 255) < 128) {
                                                    pL3VOzk6u pl3vozk6u4 = (pL3VOzk6u) objArr4[(i29 << 3) + i31];
                                                    int i32 = pl3vozk6u4.f6rOkeW;
                                                    if (i32 == DataModel_i21) {
                                                        pl3vozk6u4.f6rOkeW = i22;
                                                    } else {
                                                        objArr2 = objArr4;
                                                        if (DataModel_i21 + 1 <= i32 && i32 < i22) {
                                                            pl3vozk6u4.f6rOkeW = i32 - 1;
                                                        }
                                                        j2 >>= 8;
                                                        i31++;
                                                        objArr4 = objArr2;
                                                    }
                                                }
                                                objArr2 = objArr4;
                                                j2 >>= 8;
                                                i31++;
                                                objArr4 = objArr2;
                                            }
                                            objArr = objArr4;
                                            if (i30 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr4;
                                        }
                                        if (i29 == length2) {
                                            break;
                                        }
                                        i29++;
                                        objArr4 = objArr;
                                    }
                                }
                            }
                        }
                        GjotN gjotN = this.HyZdy;
                        int i33 = gjotN.UgSSdblux;
                        PoseTrack_A9wpCYS a9wpCYS = gjotN.f6rOkeW;
                        gjotN.UgSSdblux = (i20 - a9wpCYS.lfEweIeJ.HFMOOd6dn) + i33;
                        this.lfEweIeJ.qLct9R1Ik(i20);
                        if (i4 > 0) {
                            gjotN.ul9uLJUM(false);
                            lPmhInb lpmhinb = gjotN.ul9uLJUM;
                            qilMAlM7 qilmalm73 = a9wpCYS.lfEweIeJ;
                            if (qilmalm73.ezDzCv6 > 0 && lpmhinb.f6rOkeW(-2) != (i5 = qilmalm73.ADIKda)) {
                                if (!gjotN.ezDzCv6 && gjotN.l844Z) {
                                    gjotN.ul9uLJUM(false);
                                    gjotN.whjgU.rGxYDgGQl.hRCPsn(NcSMuwyhq.ezDzCv6);
                                    gjotN.ezDzCv6 = true;
                                }
                                if (i5 > 0) {
                                    mZqYa7MrZ f6rOkeW = qilmalm73.f6rOkeW(i5);
                                    lpmhinb.ul9uLJUM(i5);
                                    gjotN.ul9uLJUM(false);
                                    GtD5mWqR gtD5mWqR = gjotN.whjgU.rGxYDgGQl;
                                    gtD5mWqR.hRCPsn(oZc3IO.ezDzCv6);
                                    Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, f6rOkeW);
                                    gjotN.ezDzCv6 = true;
                                }
                            }
                            GtD5mWqR gtD5mWqR2 = gjotN.whjgU.rGxYDgGQl;
                            gtD5mWqR2.hRCPsn(ZZLxom2HT.ezDzCv6);
                            gtD5mWqR2.v1apS[gtD5mWqR2.LjzdkTaiR - gtD5mWqR2.rGxYDgGQl[gtD5mWqR2.O6GpiiET - 1].f6rOkeW] = i4;
                        }
                        CaRhJh1(obj2, z3);
                    }
                    cJPjc2 = null;
                    u7AVZt5(z3, cJPjc2);
                    return;
                }
                Ads_z = Ads_z4;
                cJPjc = this.AAWjF6fH;
                if (cJPjc != null) {
                }
                cJPjc2 = null;
                u7AVZt5(z3, cJPjc2);
                return;
            }
            rotateLeft = Long.rotateLeft(Long.rotateLeft(this.UhKhm3qDn, 3) ^ i, 3) ^ UI_i9;
        }
        this.UhKhm3qDn = rotateLeft;
        if (obj3 == null) {
        }
        if (i2 == 0) {
        }
        if (!this.w1oFEcp8) {
        }
    }

    public final void K9OlLG(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        K9OlLG(this.lfEweIeJ.VqSO4Lt(i), i2);
        if (this.lfEweIeJ.ETXmI(i)) {
            Object LyrUgTu = this.lfEweIeJ.LyrUgTu(i);
            GjotN gjotN = this.HyZdy;
            gjotN.ezDzCv6();
            gjotN.pCMOplmOO.add(LyrUgTu);
        }
    }

    public final void LjzdkTaiR() {
        if (this.rDKpR1 || this.nccOKIk2y != 100) {
            brlA9J.f6rOkeW("Cannot disable reuse from root if it was caused by other groups");
        }
        this.nccOKIk2y = -1;
        this.u7AVZt5 = false;
    }

    public final List LyrUgTu() {
        boolean Ads_z = this.YjE2wtb2;
        List list = iSrlW8ZYG.ADIKda;
        if (!Ads_z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        yCstJF ycstjf = this.Nz1TwXGk;
        arrayList.addAll(ModelVideoImportPipeline.wG8XtF(ycstjf, null, ycstjf.rGxYDgGQl, null));
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        if (!qilmalm7.UgSSdblux && qilmalm7.ezDzCv6 != 0) {
            DAKSJc dAKSJc = new DAKSJc(qilmalm7);
            int i = qilmalm7.ADIKda;
            Object valueOf = Integer.valueOf(qilmalm7.ETXmI - KP7JerG8.whjgU(i, qilmalm7.whjgU));
            while (i >= 0) {
                dAKSJc.xiLTFQbO(qilmalm7.f6rOkeW.LyrUgTu(i), valueOf);
                valueOf = qilmalm7.f6rOkeW(i);
                i = qilmalm7.VqSO4Lt(i);
            }
            list = (ArrayList) dAKSJc.ADIKda;
        }
        arrayList.addAll(list);
        arrayList.addAll(BeCsUfuE());
        return arrayList;
    }

    public final void M2b6zB(Object obj) {
        if (!this.w1oFEcp8 && this.lfEweIeJ.HFMOOd6dn() == 207 && !EffectDef_kpF3wsvz.efpUr(this.lfEweIeJ.UgSSdblux(), obj) && this.nccOKIk2y < 0) {
            this.nccOKIk2y = this.lfEweIeJ.HFMOOd6dn;
            this.u7AVZt5 = true;
        }
        Je7HgT(207, null, obj, 0);
    }

    public final Object NypfFTf() {
        boolean Ads_z = this.w1oFEcp8;
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (!Ads_z) {
            Object yzolvGg = this.lfEweIeJ.yzolvGg();
            if (!this.u7AVZt5 || (yzolvGg instanceof yuTZcCm)) {
                return yzolvGg instanceof SAcSWdf ? ((SAcSWdf) yzolvGg).f6rOkeW : yzolvGg;
            }
        } else if (this.qLct9R1Ik) {
            PoseTrack_ozfQRXd.ezDzCv6("A call to createNode(), emitNode() or useNode() expected");
            return ss1Var;
        }
        return ss1Var;
    }

    public final Object Nz1TwXGk(Object obj, Object obj2) {
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        int i = qilmalm7.HFMOOd6dn;
        Object UgSSdblux = PoseTrack_ozfQRXd.UgSSdblux(i < qilmalm7.pCMOplmOO ? qilmalm7.K9OlLG(i, qilmalm7.whjgU) : null, obj, obj2);
        return UgSSdblux == null ? new xczX9cO(obj, obj2) : UgSSdblux;
    }

    public final void O6GpiiET() {
        VqSO4Lt(false);
    }

    public final boolean OR3ZV9Ue(d1j8kzvbl d1j8kzvblVar, Object obj) {
        mZqYa7MrZ mzqya7mrz = d1j8kzvblVar.ezDzCv6;
        if (mzqya7mrz == null) {
            return false;
        }
        int l844Z = this.lfEweIeJ.f6rOkeW.l844Z(mzqya7mrz);
        if (!this.rDKpR1 || l844Z < this.lfEweIeJ.HFMOOd6dn) {
            return false;
        }
        ArrayList arrayList = this.rj2oTU;
        int l844Z2 = PoseTrack_ozfQRXd.l844Z(arrayList, l844Z);
        if (l844Z2 < 0) {
            int i = -(l844Z2 + 1);
            if (!(obj instanceof RYpepIW)) {
                obj = null;
            }
            arrayList.add(i, new txfTIJ(d1j8kzvblVar, l844Z, obj));
            return true;
        }
        txfTIJ txftij = (txfTIJ) arrayList.get(l844Z2);
        if (!(obj instanceof RYpepIW)) {
            txftij.ezDzCv6 = null;
            return true;
        }
        Object obj2 = txftij.ezDzCv6;
        if (obj2 == null) {
            txftij.ezDzCv6 = obj;
            return true;
        }
        if (obj2 instanceof Kbp5XgXS7) {
            ((Kbp5XgXS7) obj2).f6rOkeW(obj);
            return true;
        }
        Kbp5XgXS7 kbp5XgXS7 = CftwEg.f6rOkeW;
        Kbp5XgXS7 kbp5XgXS72 = new Kbp5XgXS7(2);
        kbp5XgXS72.QVd7WzeM(obj2);
        kbp5XgXS72.QVd7WzeM(obj);
        txftij.ezDzCv6 = kbp5XgXS72;
        return true;
    }

    public final Object QVd7WzeM(GYt7G gYt7G) {
        return EffectDef_IbZHUkiv.WfEYtijf(yzolvGg(), gYt7G);
    }

    public final void QsFrG(int i, Object obj) {
        Je7HgT(i, obj, null, 0);
    }

    public final void RJNeFuOXC(int i, int i2) {
        if (ICM9sxe(i) != i2) {
            if (i < 0) {
                aWTqYk awtqyk = this.K9OlLG;
                if (awtqyk == null) {
                    awtqyk = new aWTqYk();
                    this.K9OlLG = awtqyk;
                }
                awtqyk.UgSSdblux(i, i2);
                return;
            }
            int[] iArr = this.wZgCypW;
            if (iArr == null) {
                int i3 = this.lfEweIeJ.ezDzCv6;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.wZgCypW = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final boolean UgSSdblux(long j) {
        Object IexGxNR = IexGxNR();
        if ((IexGxNR instanceof Long) && j == ((Number) IexGxNR).longValue()) {
            return false;
        }
        bZnQgG(Long.valueOf(j));
        return true;
    }

    public final void VIhQS3() {
        if (this.ETXmI != 0) {
            PoseTrack_ozfQRXd.ezDzCv6("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.w1oFEcp8) {
            return;
        }
        d1j8kzvbl wG8XtF = wG8XtF();
        if (wG8XtF != null) {
            int i = wG8XtF.whjgU;
            if ((i & Token.CATCH) == 0) {
                wG8XtF.whjgU = i | 16;
            }
        }
        if (this.rj2oTU.isEmpty()) {
            A05T2PMh();
        } else {
            DeqBrqJkz();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05b3  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void VqSO4Lt(boolean Ads_z) {
        long rotateRight;
        lPmhInb lpmhinb;
        ArrayList arrayList;
        int i;
        boolean z2;
        int i2;
        qilMAlM7 qilmalm7;
        CJPjc cJPjc;
        ?? r3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        lPmhInb lpmhinb2;
        int Ads_i8;
        int UI_i9;
        ArrayList arrayList2;
        LinkedHashSet linkedHashSet;
        int i10;
        int i11;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashSet hashSet;
        int i12;
        CJPjc cJPjc2;
        int i13;
        Object[] objArr;
        long[] jArr;
        int i14;
        Object[] objArr2;
        long[] jArr2;
        int i15;
        Object[] objArr3;
        long[] jArr3;
        int i16;
        Object[] objArr4;
        long[] jArr4;
        long rotateRight2;
        lPmhInb lpmhinb3 = this.LyrUgTu;
        int i17 = lpmhinb3.whjgU[lpmhinb3.ezDzCv6 - 2] - 1;
        boolean z3 = this.w1oFEcp8;
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (z3) {
            yCstJF ycstjf = this.Nz1TwXGk;
            int i18 = ycstjf.v1apS;
            int i19 = ycstjf.whjgU[ycstjf.qLct9R1Ik(i18) * 5];
            Object rj2oTU = this.Nz1TwXGk.rj2oTU(i18);
            Object VqSO4Lt = this.Nz1TwXGk.VqSO4Lt(i18);
            if (rj2oTU != null) {
                rotateRight2 = Long.rotateRight(this.UhKhm3qDn, 3) ^ (rj2oTU instanceof Enum ? ((Enum) rj2oTU).ordinal() : rj2oTU.hashCode());
            } else if (VqSO4Lt == null || i19 != 207 || VqSO4Lt.equals(ss1Var)) {
                rotateRight2 = Long.rotateRight(this.UhKhm3qDn ^ i17, 3) ^ i19;
            } else {
                this.UhKhm3qDn = Long.rotateRight(Long.rotateRight(this.UhKhm3qDn ^ i17, 3) ^ VqSO4Lt.hashCode(), 3);
            }
            this.UhKhm3qDn = Long.rotateRight(rotateRight2, 3);
        } else {
            qilMAlM7 qilmalm72 = this.lfEweIeJ;
            int i20 = qilmalm72.ADIKda;
            int ADIKda = qilmalm72.ADIKda(i20);
            qilMAlM7 qilmalm73 = this.lfEweIeJ;
            Object K9OlLG = qilmalm73.K9OlLG(i20, qilmalm73.whjgU);
            qilMAlM7 qilmalm74 = this.lfEweIeJ;
            Object whjgU = qilmalm74.whjgU(i20, qilmalm74.whjgU);
            if (K9OlLG != null) {
                rotateRight = Long.rotateRight(this.UhKhm3qDn, 3) ^ (K9OlLG instanceof Enum ? ((Enum) K9OlLG).ordinal() : K9OlLG.hashCode());
            } else if (whjgU == null || ADIKda != 207 || whjgU.equals(ss1Var)) {
                rotateRight = Long.rotateRight(this.UhKhm3qDn ^ i17, 3) ^ ADIKda;
            } else {
                this.UhKhm3qDn = Long.rotateRight(Long.rotateRight(this.UhKhm3qDn ^ i17, 3) ^ whjgU.hashCode(), 3);
            }
            this.UhKhm3qDn = Long.rotateRight(rotateRight, 3);
        }
        int DataModel_i21 = this.ETXmI;
        CJPjc cJPjc3 = this.AAWjF6fH;
        ArrayList arrayList5 = this.rj2oTU;
        GjotN gjotN = this.HyZdy;
        if (cJPjc3 != null) {
            Gd97N gd97N = cJPjc3.l844Z;
            int i22 = cJPjc3.whjgU;
            ArrayList arrayList6 = cJPjc3.f6rOkeW;
            if (arrayList6.size() > 0) {
                ArrayList arrayList7 = cJPjc3.ul9uLJUM;
                HashSet hashSet2 = new HashSet(arrayList7.size());
                int size = arrayList7.size();
                for (int i23 = 0; i23 < size; i23++) {
                    hashSet2.add(arrayList7.get(i23));
                }
                i = -1;
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList7.size();
                int size3 = arrayList6.size();
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (i24 < size3) {
                    MLE8Ncm5 mLE8Ncm5 = (MLE8Ncm5) arrayList6.get(i24);
                    if (hashSet2.contains(mLE8Ncm5)) {
                        lpmhinb2 = lpmhinb3;
                        Ads_i8 = i24;
                        if (!linkedHashSet2.contains(mLE8Ncm5)) {
                            int i27 = i25;
                            if (i27 < size2) {
                                MLE8Ncm5 mLE8Ncm52 = (MLE8Ncm5) arrayList7.get(i27);
                                if (mLE8Ncm52 != mLE8Ncm5) {
                                    pL3VOzk6u pl3vozk6u = (pL3VOzk6u) gd97N.whjgU(mLE8Ncm52.ezDzCv6);
                                    int i28 = pl3vozk6u != null ? pl3vozk6u.whjgU : -1;
                                    linkedHashSet2.add(mLE8Ncm52);
                                    UI_i9 = i27;
                                    i12 = i26;
                                    cJPjc2 = cJPjc3;
                                    if (i28 != i12) {
                                        pL3VOzk6u pl3vozk6u2 = (pL3VOzk6u) gd97N.whjgU(mLE8Ncm52.ezDzCv6);
                                        int i29 = pl3vozk6u2 != null ? pl3vozk6u2.ezDzCv6 : mLE8Ncm52.ul9uLJUM;
                                        linkedHashSet = linkedHashSet2;
                                        int i30 = i28 + i22;
                                        i10 = size2;
                                        int i31 = i12 + i22;
                                        if (i29 > 0) {
                                            i11 = i22;
                                            int i32 = gjotN.ETXmI;
                                            if (i32 > 0) {
                                                arrayList3 = arrayList6;
                                                if (gjotN.AAWjF6fH == i30 - i32 && gjotN.QVd7WzeM == i31 - i32) {
                                                    gjotN.ETXmI = i32 + i29;
                                                }
                                            } else {
                                                arrayList3 = arrayList6;
                                            }
                                            gjotN.ezDzCv6();
                                            gjotN.AAWjF6fH = i30;
                                            gjotN.QVd7WzeM = i31;
                                            gjotN.ETXmI = i29;
                                        } else {
                                            i11 = i22;
                                            arrayList3 = arrayList6;
                                            gjotN.getClass();
                                        }
                                        if (i28 > i12) {
                                            Object[] objArr5 = gd97N.ezDzCv6;
                                            long[] jArr5 = gd97N.f6rOkeW;
                                            int length = jArr5.length - 2;
                                            if (length >= 0) {
                                                arrayList4 = arrayList7;
                                                hashSet = hashSet2;
                                                int i33 = 0;
                                                while (true) {
                                                    long j = jArr5[i33];
                                                    int i34 = i29;
                                                    arrayList2 = arrayList5;
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i35 = 8 - ((~(i33 - length)) >>> 31);
                                                        int i36 = 0;
                                                        while (i36 < i35) {
                                                            if ((j & 255) < 128) {
                                                                i16 = i36;
                                                                pL3VOzk6u pl3vozk6u3 = (pL3VOzk6u) objArr5[(i33 << 3) + i36];
                                                                objArr4 = objArr5;
                                                                int i37 = pl3vozk6u3.whjgU;
                                                                jArr4 = jArr5;
                                                                if (i28 <= i37 && i37 < i28 + i34) {
                                                                    pl3vozk6u3.whjgU = (i37 - i28) + i12;
                                                                } else if (i12 <= i37 && i37 < i28) {
                                                                    pl3vozk6u3.whjgU = i37 + i34;
                                                                }
                                                            } else {
                                                                i16 = i36;
                                                                objArr4 = objArr5;
                                                                jArr4 = jArr5;
                                                            }
                                                            j >>= 8;
                                                            i36 = i16 + 1;
                                                            objArr5 = objArr4;
                                                            jArr5 = jArr4;
                                                        }
                                                        objArr3 = objArr5;
                                                        jArr3 = jArr5;
                                                        if (i35 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr5;
                                                        jArr3 = jArr5;
                                                    }
                                                    if (i33 == length) {
                                                        break;
                                                    }
                                                    i33++;
                                                    arrayList5 = arrayList2;
                                                    i29 = i34;
                                                    objArr5 = objArr3;
                                                    jArr5 = jArr3;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                        } else {
                                            int i38 = i29;
                                            arrayList2 = arrayList5;
                                            arrayList4 = arrayList7;
                                            hashSet = hashSet2;
                                            if (i12 > i28) {
                                                Object[] objArr6 = gd97N.ezDzCv6;
                                                long[] jArr6 = gd97N.f6rOkeW;
                                                int length2 = jArr6.length - 2;
                                                if (length2 >= 0) {
                                                    int i39 = 0;
                                                    while (true) {
                                                        long j2 = jArr6[i39];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i40 = 8 - ((~(i39 - length2)) >>> 31);
                                                            int i41 = 0;
                                                            while (i41 < i40) {
                                                                if ((j2 & 255) < 128) {
                                                                    objArr2 = objArr6;
                                                                    pL3VOzk6u pl3vozk6u4 = (pL3VOzk6u) objArr6[(i39 << 3) + i41];
                                                                    jArr2 = jArr6;
                                                                    int i42 = pl3vozk6u4.whjgU;
                                                                    i15 = i28;
                                                                    if (i28 <= i42 && i42 < i15 + i38) {
                                                                        pl3vozk6u4.whjgU = (i42 - i15) + i12;
                                                                    } else if (i15 + 1 <= i42 && i42 < i12) {
                                                                        pl3vozk6u4.whjgU = i42 - i38;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr6;
                                                                    jArr2 = jArr6;
                                                                    i15 = i28;
                                                                }
                                                                j2 >>= 8;
                                                                i41++;
                                                                jArr6 = jArr2;
                                                                objArr6 = objArr2;
                                                                i28 = i15;
                                                            }
                                                            objArr = objArr6;
                                                            jArr = jArr6;
                                                            i14 = i28;
                                                            if (i40 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr6;
                                                            jArr = jArr6;
                                                            i14 = i28;
                                                        }
                                                        if (i39 == length2) {
                                                            break;
                                                        }
                                                        i39++;
                                                        jArr6 = jArr;
                                                        objArr6 = objArr;
                                                        i28 = i14;
                                                    }
                                                }
                                            }
                                        }
                                        i13 = Ads_i8;
                                    } else {
                                        arrayList2 = arrayList5;
                                        linkedHashSet = linkedHashSet2;
                                        i10 = size2;
                                        i11 = i22;
                                        arrayList3 = arrayList6;
                                    }
                                    arrayList4 = arrayList7;
                                    hashSet = hashSet2;
                                    i13 = Ads_i8;
                                } else {
                                    UI_i9 = i27;
                                    arrayList2 = arrayList5;
                                    linkedHashSet = linkedHashSet2;
                                    i10 = size2;
                                    i11 = i22;
                                    arrayList3 = arrayList6;
                                    arrayList4 = arrayList7;
                                    hashSet = hashSet2;
                                    i12 = i26;
                                    cJPjc2 = cJPjc3;
                                    i13 = Ads_i8 + 1;
                                }
                                i25 = UI_i9 + 1;
                                pL3VOzk6u pl3vozk6u5 = (pL3VOzk6u) gd97N.whjgU(mLE8Ncm52.ezDzCv6);
                                int i43 = i12 + (pl3vozk6u5 != null ? pl3vozk6u5.ezDzCv6 : mLE8Ncm52.ul9uLJUM);
                                i24 = i13;
                                cJPjc3 = cJPjc2;
                                linkedHashSet2 = linkedHashSet;
                                size2 = i10;
                                i22 = i11;
                                arrayList6 = arrayList3;
                                arrayList7 = arrayList4;
                                hashSet2 = hashSet;
                                arrayList5 = arrayList2;
                                i26 = i43;
                                lpmhinb3 = lpmhinb2;
                            } else {
                                i25 = i27;
                                lpmhinb3 = lpmhinb2;
                                i24 = Ads_i8;
                            }
                        }
                    } else {
                        lpmhinb2 = lpmhinb3;
                        pL3VOzk6u pl3vozk6u6 = (pL3VOzk6u) gd97N.whjgU(mLE8Ncm5.ezDzCv6);
                        int i44 = pl3vozk6u6 != null ? pl3vozk6u6.whjgU : -1;
                        int i45 = mLE8Ncm5.ezDzCv6;
                        Ads_i8 = i24;
                        gjotN.l844Z(i44 + i22, mLE8Ncm5.ul9uLJUM);
                        cJPjc3.f6rOkeW(i45, 0);
                        gjotN.UgSSdblux = (i45 - gjotN.f6rOkeW.lfEweIeJ.HFMOOd6dn) + gjotN.UgSSdblux;
                        this.lfEweIeJ.qLct9R1Ik(i45);
                        nxY6Wnl();
                        this.lfEweIeJ.rj2oTU();
                        PoseTrack_ozfQRXd.f6rOkeW(i45, arrayList5, this.lfEweIeJ.whjgU[(i45 * 5) + 3] + i45);
                    }
                    i24 = Ads_i8 + 1;
                    lpmhinb3 = lpmhinb2;
                }
                lpmhinb = lpmhinb3;
                arrayList = arrayList5;
                gjotN.ezDzCv6();
                if (arrayList6.size() > 0) {
                    qilMAlM7 qilmalm75 = this.lfEweIeJ;
                    gjotN.UgSSdblux = (qilmalm75.pCMOplmOO - gjotN.f6rOkeW.lfEweIeJ.HFMOOd6dn) + gjotN.UgSSdblux;
                    qilmalm75.rGxYDgGQl();
                }
                z2 = this.w1oFEcp8;
                if (!z2) {
                    qilMAlM7 qilmalm76 = this.lfEweIeJ;
                    int i46 = qilmalm76.yzolvGg - qilmalm76.ETXmI;
                    if (i46 > 0) {
                        if (i46 > 0) {
                            gjotN.ul9uLJUM(false);
                            lPmhInb lpmhinb4 = gjotN.ul9uLJUM;
                            qilMAlM7 qilmalm77 = gjotN.f6rOkeW.lfEweIeJ;
                            if (qilmalm77.ezDzCv6 > 0 && lpmhinb4.f6rOkeW(-2) != (i7 = qilmalm77.ADIKda)) {
                                if (!gjotN.ezDzCv6 && gjotN.l844Z) {
                                    gjotN.ul9uLJUM(false);
                                    gjotN.whjgU.rGxYDgGQl.hRCPsn(NcSMuwyhq.ezDzCv6);
                                    gjotN.ezDzCv6 = true;
                                }
                                if (i7 > 0) {
                                    mZqYa7MrZ f6rOkeW = qilmalm77.f6rOkeW(i7);
                                    lpmhinb4.ul9uLJUM(i7);
                                    gjotN.ul9uLJUM(false);
                                    GtD5mWqR gtD5mWqR = gjotN.whjgU.rGxYDgGQl;
                                    gtD5mWqR.hRCPsn(oZc3IO.ezDzCv6);
                                    Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, f6rOkeW);
                                    gjotN.ezDzCv6 = true;
                                }
                            }
                            GtD5mWqR gtD5mWqR2 = gjotN.whjgU.rGxYDgGQl;
                            gtD5mWqR2.hRCPsn(x6pNU2.ezDzCv6);
                            gtD5mWqR2.v1apS[gtD5mWqR2.LjzdkTaiR - gtD5mWqR2.rGxYDgGQl[gtD5mWqR2.O6GpiiET - 1].f6rOkeW] = i46;
                        } else {
                            gjotN.getClass();
                        }
                    }
                }
                i2 = this.QVd7WzeM;
                while (true) {
                    qilmalm7 = this.lfEweIeJ;
                    if (qilmalm7.QVd7WzeM > 0 && (i6 = qilmalm7.HFMOOd6dn) != qilmalm7.pCMOplmOO) {
                        nxY6Wnl();
                        gjotN.l844Z(i2, this.lfEweIeJ.rj2oTU());
                        PoseTrack_ozfQRXd.f6rOkeW(i6, arrayList, this.lfEweIeJ.HFMOOd6dn);
                    }
                }
                if (z2) {
                    if (Ads_z) {
                        gjotN.f6rOkeW();
                    }
                    int i47 = gjotN.f6rOkeW.lfEweIeJ.ADIKda;
                    lPmhInb lpmhinb5 = gjotN.ul9uLJUM;
                    int i48 = i;
                    if (lpmhinb5.f6rOkeW(i48) > i47) {
                        PoseTrack_ozfQRXd.ezDzCv6("Missed recording an endGroup");
                    }
                    if (lpmhinb5.f6rOkeW(i48) == i47) {
                        gjotN.ul9uLJUM(false);
                        lpmhinb5.ezDzCv6();
                        gjotN.whjgU.rGxYDgGQl.hRCPsn(z4Nq7Qu.ezDzCv6);
                    }
                    int i49 = this.lfEweIeJ.ADIKda;
                    if (DataModel_i21 != ICM9sxe(i49)) {
                        krCyMP(i49, DataModel_i21);
                    }
                    if (Ads_z) {
                        DataModel_i21 = 1;
                    }
                    this.lfEweIeJ.l844Z();
                    gjotN.ezDzCv6();
                } else {
                    if (Ads_z) {
                        S34mh1JZj s34mh1JZj = this.nxY6Wnl;
                        GtD5mWqR gtD5mWqR3 = s34mh1JZj.O6GpiiET;
                        if (!gtD5mWqR3.KGq6Kc274()) {
                            PoseTrack_ozfQRXd.ezDzCv6("Cannot end node insertion, there are Ads_no pending operations that can be realized.");
                        }
                        GtD5mWqR gtD5mWqR4 = s34mh1JZj.rGxYDgGQl;
                        IXGHJBu[] iXGHJBuArr = gtD5mWqR3.rGxYDgGQl;
                        int i50 = gtD5mWqR3.O6GpiiET - 1;
                        gtD5mWqR3.O6GpiiET = i50;
                        IXGHJBu iXGHJBu = iXGHJBuArr[i50];
                        iXGHJBuArr[i50] = null;
                        gtD5mWqR4.hRCPsn(iXGHJBu);
                        Object[] objArr7 = gtD5mWqR3.kYyJL6z;
                        Object[] objArr8 = gtD5mWqR4.kYyJL6z;
                        int DataModel_i51 = gtD5mWqR4.u7AVZt5;
                        int UI_i52 = iXGHJBu.whjgU;
                        int i53 = gtD5mWqR3.u7AVZt5;
                        int i54 = i53 - UI_i52;
                        System.arraycopy(objArr7, i54, objArr8, DataModel_i51 - UI_i52, i53 - i54);
                        Object[] objArr9 = gtD5mWqR3.kYyJL6z;
                        int i55 = gtD5mWqR3.u7AVZt5;
                        Arrays.fill(objArr9, i55 - UI_i52, i55, (Object) null);
                        int[] iArr = gtD5mWqR3.v1apS;
                        int[] iArr2 = gtD5mWqR4.v1apS;
                        int i56 = gtD5mWqR4.LjzdkTaiR;
                        int i57 = iXGHJBu.f6rOkeW;
                        int i58 = gtD5mWqR3.LjzdkTaiR;
                        vgE25n5N.EdgpIq(i56 - i57, i58 - i57, i58, iArr, iArr2);
                        gtD5mWqR3.u7AVZt5 -= UI_i52;
                        gtD5mWqR3.LjzdkTaiR -= i57;
                        DataModel_i21 = 1;
                    }
                    if (this.lfEweIeJ.QVd7WzeM <= 0) {
                        brlA9J.f6rOkeW("Unbalanced begin/end empty");
                    }
                    r4.QVd7WzeM--;
                    yCstJF ycstjf2 = this.Nz1TwXGk;
                    int i59 = ycstjf2.v1apS;
                    ycstjf2.AAWjF6fH();
                    if (this.lfEweIeJ.QVd7WzeM <= 0) {
                        int i60 = (-2) - i59;
                        this.Nz1TwXGk.QVd7WzeM();
                        this.Nz1TwXGk.l844Z(true);
                        mZqYa7MrZ mzqya7mrz = this.DeqBrqJkz;
                        boolean DVehOvVpO = this.nxY6Wnl.rGxYDgGQl.DVehOvVpO();
                        C5oBVE c5oBVE = this.j8bBm6Bc;
                        if (DVehOvVpO) {
                            gjotN.whjgU();
                            gjotN.ul9uLJUM(false);
                            lPmhInb lpmhinb6 = gjotN.ul9uLJUM;
                            qilMAlM7 qilmalm78 = gjotN.f6rOkeW.lfEweIeJ;
                            if (qilmalm78.ezDzCv6 > 0 && lpmhinb6.f6rOkeW(-2) != (i5 = qilmalm78.ADIKda)) {
                                if (!gjotN.ezDzCv6 && gjotN.l844Z) {
                                    gjotN.ul9uLJUM(false);
                                    gjotN.whjgU.rGxYDgGQl.hRCPsn(NcSMuwyhq.ezDzCv6);
                                    gjotN.ezDzCv6 = true;
                                }
                                if (i5 > 0) {
                                    mZqYa7MrZ f6rOkeW2 = qilmalm78.f6rOkeW(i5);
                                    lpmhinb6.ul9uLJUM(i5);
                                    gjotN.ul9uLJUM(false);
                                    GtD5mWqR gtD5mWqR5 = gjotN.whjgU.rGxYDgGQl;
                                    gtD5mWqR5.hRCPsn(oZc3IO.ezDzCv6);
                                    Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR5, 0, f6rOkeW2);
                                    i4 = 1;
                                    gjotN.ezDzCv6 = true;
                                    gjotN.ezDzCv6();
                                    GtD5mWqR gtD5mWqR6 = gjotN.whjgU.rGxYDgGQl;
                                    gtD5mWqR6.hRCPsn(XPKMwR.ezDzCv6);
                                    Timeline_lEaEuxc.udFZ2CUi(gtD5mWqR6, 0, mzqya7mrz, i4, c5oBVE);
                                    r3 = 0;
                                }
                            }
                            i4 = 1;
                            gjotN.ezDzCv6();
                            GtD5mWqR gtD5mWqR62 = gjotN.whjgU.rGxYDgGQl;
                            gtD5mWqR62.hRCPsn(XPKMwR.ezDzCv6);
                            Timeline_lEaEuxc.udFZ2CUi(gtD5mWqR62, 0, mzqya7mrz, i4, c5oBVE);
                            r3 = 0;
                        } else {
                            S34mh1JZj s34mh1JZj2 = this.nxY6Wnl;
                            gjotN.whjgU();
                            gjotN.ul9uLJUM(false);
                            lPmhInb lpmhinb7 = gjotN.ul9uLJUM;
                            qilMAlM7 qilmalm79 = gjotN.f6rOkeW.lfEweIeJ;
                            if (qilmalm79.ezDzCv6 > 0 && lpmhinb7.f6rOkeW(-2) != (i3 = qilmalm79.ADIKda)) {
                                if (!gjotN.ezDzCv6 && gjotN.l844Z) {
                                    gjotN.ul9uLJUM(false);
                                    gjotN.whjgU.rGxYDgGQl.hRCPsn(NcSMuwyhq.ezDzCv6);
                                    gjotN.ezDzCv6 = true;
                                }
                                if (i3 > 0) {
                                    mZqYa7MrZ f6rOkeW3 = qilmalm79.f6rOkeW(i3);
                                    lpmhinb7.ul9uLJUM(i3);
                                    gjotN.ul9uLJUM(false);
                                    GtD5mWqR gtD5mWqR7 = gjotN.whjgU.rGxYDgGQl;
                                    gtD5mWqR7.hRCPsn(oZc3IO.ezDzCv6);
                                    Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR7, 0, f6rOkeW3);
                                    gjotN.ezDzCv6 = true;
                                }
                            }
                            gjotN.ezDzCv6();
                            GtD5mWqR gtD5mWqR8 = gjotN.whjgU.rGxYDgGQl;
                            gtD5mWqR8.hRCPsn(fWQrr9jAa.ezDzCv6);
                            int i61 = gtD5mWqR8.u7AVZt5 - gtD5mWqR8.rGxYDgGQl[gtD5mWqR8.O6GpiiET - 1].whjgU;
                            Object[] objArr10 = gtD5mWqR8.kYyJL6z;
                            objArr10[i61] = mzqya7mrz;
                            objArr10[i61 + 1] = c5oBVE;
                            objArr10[i61 + 2] = s34mh1JZj2;
                            this.nxY6Wnl = new S34mh1JZj();
                            r3 = 0;
                        }
                        this.w1oFEcp8 = r3;
                        if (this.ezDzCv6.AAWjF6fH != 0) {
                            RJNeFuOXC(i60, r3);
                            krCyMP(i60, DataModel_i21);
                        }
                    }
                }
                cJPjc = (CJPjc) this.ADIKda.remove(r3.size() - 1);
                if (cJPjc != null && !z2) {
                    cJPjc.ezDzCv6++;
                }
                this.AAWjF6fH = cJPjc;
                this.QVd7WzeM = lpmhinb.ezDzCv6() + DataModel_i21;
                this.yzolvGg = lpmhinb.ezDzCv6();
                this.ETXmI = lpmhinb.ezDzCv6() + DataModel_i21;
            }
        }
        lpmhinb = lpmhinb3;
        arrayList = arrayList5;
        i = -1;
        z2 = this.w1oFEcp8;
        if (!z2) {
        }
        i2 = this.QVd7WzeM;
        while (true) {
            qilmalm7 = this.lfEweIeJ;
            if (qilmalm7.QVd7WzeM > 0) {
                break;
            }
            nxY6Wnl();
            gjotN.l844Z(i2, this.lfEweIeJ.rj2oTU());
            PoseTrack_ozfQRXd.f6rOkeW(i6, arrayList, this.lfEweIeJ.HFMOOd6dn);
        }
        if (z2) {
        }
        cJPjc = (CJPjc) this.ADIKda.remove(r3.size() - 1);
        if (cJPjc != null) {
            cJPjc.ezDzCv6++;
        }
        this.AAWjF6fH = cJPjc;
        this.QVd7WzeM = lpmhinb.ezDzCv6() + DataModel_i21;
        this.yzolvGg = lpmhinb.ezDzCv6();
        this.ETXmI = lpmhinb.ezDzCv6() + DataModel_i21;
    }

    public final void WfEYtijf() {
        Je7HgT(Token.CONTINUE, null, null, 2);
        this.qLct9R1Ik = true;
    }

    public final boolean YjE2wtb2() {
        if (!rDKpR1() || this.LjzdkTaiR) {
            return true;
        }
        d1j8kzvbl wG8XtF = wG8XtF();
        return (wG8XtF == null || (wG8XtF.whjgU & 4) == 0) ? false : true;
    }

    public final void bZnQgG(Object obj) {
        if (this.w1oFEcp8) {
            yCstJF ycstjf = this.Nz1TwXGk;
            if (ycstjf.LyrUgTu <= 0 || ycstjf.ADIKda == ycstjf.QVd7WzeM) {
                ycstjf.JDp16(obj);
                return;
            }
            Gd97N gd97N = ycstjf.rj2oTU;
            if (gd97N == null) {
                gd97N = new Gd97N();
            }
            ycstjf.rj2oTU = gd97N;
            int i = ycstjf.v1apS;
            Object whjgU = gd97N.whjgU(i);
            if (whjgU == null) {
                whjgU = new V4v3QFHZ();
                gd97N.pCMOplmOO(i, whjgU);
            }
            ((V4v3QFHZ) whjgU).f6rOkeW(obj);
            return;
        }
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        boolean Ads_z = qilmalm7.LyrUgTu;
        GjotN gjotN = this.HyZdy;
        if (!Ads_z) {
            mZqYa7MrZ f6rOkeW = qilmalm7.f6rOkeW(qilmalm7.ADIKda);
            GtD5mWqR gtD5mWqR = gjotN.whjgU.rGxYDgGQl;
            gtD5mWqR.hRCPsn(wMmfDL.ezDzCv6);
            Timeline_lEaEuxc.udFZ2CUi(gtD5mWqR, 0, f6rOkeW, 1, obj);
            return;
        }
        int whjgU2 = (qilmalm7.ETXmI - KP7JerG8.whjgU(qilmalm7.ADIKda, qilmalm7.whjgU)) - 1;
        if (gjotN.f6rOkeW.lfEweIeJ.ADIKda - gjotN.UgSSdblux >= 0) {
            gjotN.ul9uLJUM(true);
            GtD5mWqR gtD5mWqR2 = gjotN.whjgU.rGxYDgGQl;
            gtD5mWqR2.hRCPsn(VaHlXa.HFMOOd6dn);
            Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR2, 0, obj);
            gtD5mWqR2.v1apS[gtD5mWqR2.LjzdkTaiR - gtD5mWqR2.rGxYDgGQl[gtD5mWqR2.O6GpiiET - 1].f6rOkeW] = whjgU2;
            return;
        }
        qilMAlM7 qilmalm72 = this.lfEweIeJ;
        mZqYa7MrZ f6rOkeW2 = qilmalm72.f6rOkeW(qilmalm72.ADIKda);
        GtD5mWqR gtD5mWqR3 = gjotN.whjgU.rGxYDgGQl;
        gtD5mWqR3.hRCPsn(VaHlXa.UgSSdblux);
        Timeline_lEaEuxc.udFZ2CUi(gtD5mWqR3, 0, obj, 1, f6rOkeW2);
        gtD5mWqR3.v1apS[gtD5mWqR3.LjzdkTaiR - gtD5mWqR3.rGxYDgGQl[gtD5mWqR3.O6GpiiET - 1].f6rOkeW] = whjgU2;
    }

    public final SLvc5Mh efpUr() {
        return yzolvGg();
    }

    public final boolean ezDzCv6(double d) {
        Object IexGxNR = IexGxNR();
        if ((IexGxNR instanceof Double) && d == ((Number) IexGxNR).doubleValue()) {
            return false;
        }
        bZnQgG(Double.valueOf(d));
        return true;
    }

    public final void f6rOkeW() {
        AAWjF6fH();
        this.ADIKda.clear();
        this.LyrUgTu.ezDzCv6 = 0;
        this.rGxYDgGQl.ezDzCv6 = 0;
        this.kYyJL6z.ezDzCv6 = 0;
        this.v1apS = null;
        S34mh1JZj s34mh1JZj = this.nxY6Wnl;
        s34mh1JZj.O6GpiiET.Kw4VCW3();
        s34mh1JZj.rGxYDgGQl.Kw4VCW3();
        this.UhKhm3qDn = 0L;
        this.efpUr = 0;
        this.qLct9R1Ik = false;
        this.w1oFEcp8 = false;
        this.u7AVZt5 = false;
        this.rDKpR1 = false;
        this.nccOKIk2y = -1;
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        if (!qilmalm7.UgSSdblux) {
            qilmalm7.ezDzCv6();
        }
        if (this.Nz1TwXGk.LjzdkTaiR) {
            return;
        }
        nccOKIk2y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j8bBm6Bc(SLvc5Mh sLvc5Mh, Object obj) {
        QsFrG(126665345, null);
        IexGxNR();
        bZnQgG(obj);
        long j = this.UhKhm3qDn;
        boolean Ads_z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean Ads_z4 = false;
        try {
            this.UhKhm3qDn = 126665345L;
            if (this.w1oFEcp8) {
                yCstJF.u7AVZt5(this.Nz1TwXGk);
            }
            boolean z5 = (this.w1oFEcp8 || EffectDef_kpF3wsvz.efpUr(this.lfEweIeJ.UgSSdblux(), sLvc5Mh)) ? false : true;
            if (z5) {
                vnhhF08tq(sLvc5Mh);
            }
            Je7HgT(202, PoseTrack_ozfQRXd.ezDzCv6, sLvc5Mh, 0);
            this.BeCsUfuE = null;
            boolean z6 = this.LjzdkTaiR;
            this.LjzdkTaiR = z5;
            Timeline_vOY1MgJ.wDcZsq(this, new PoseTrack_I5TUgJER(new PoseTrack_hMEUaPL4p(objArr2 == true ? 1 : 0, obj), true, 316014703));
            this.LjzdkTaiR = z6;
        } finally {
        }
    }

    public final int jFnKp(int i) {
        int VqSO4Lt = this.lfEweIeJ.VqSO4Lt(i) + 1;
        int i2 = 0;
        while (VqSO4Lt < i) {
            if (!this.lfEweIeJ.QVd7WzeM(VqSO4Lt)) {
                i2++;
            }
            VqSO4Lt += this.lfEweIeJ.whjgU[(VqSO4Lt * 5) + 3];
        }
        return i2;
    }

    public final void kYyJL6z() {
        VqSO4Lt(false);
        this.whjgU.ezDzCv6();
        VqSO4Lt(false);
        GjotN gjotN = this.HyZdy;
        if (gjotN.ezDzCv6) {
            gjotN.ul9uLJUM(false);
            gjotN.ul9uLJUM(false);
            gjotN.whjgU.rGxYDgGQl.hRCPsn(z4Nq7Qu.ezDzCv6);
            gjotN.ezDzCv6 = false;
        }
        gjotN.whjgU();
        if (gjotN.ul9uLJUM.ezDzCv6 != 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Missed recording an endGroup()");
        }
        if (!this.ADIKda.isEmpty()) {
            PoseTrack_ozfQRXd.ezDzCv6("Start/end imbalance");
        }
        AAWjF6fH();
        this.lfEweIeJ.ezDzCv6();
        this.LjzdkTaiR = this.kYyJL6z.ezDzCv6() != 0;
    }

    public final void krCyMP(int i, int i2) {
        int ICM9sxe = ICM9sxe(i);
        if (ICM9sxe != i2) {
            int i3 = i2 - ICM9sxe;
            ArrayList arrayList = this.ADIKda;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int ICM9sxe2 = ICM9sxe(i) + i3;
                RJNeFuOXC(i, ICM9sxe2);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        CJPjc cJPjc = (CJPjc) arrayList.get(i4);
                        if (cJPjc != null && cJPjc.f6rOkeW(i, ICM9sxe2)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                qilMAlM7 qilmalm7 = this.lfEweIeJ;
                if (i < 0) {
                    i = qilmalm7.ADIKda;
                } else if (qilmalm7.ETXmI(i)) {
                    return;
                } else {
                    i = this.lfEweIeJ.VqSO4Lt(i);
                }
            }
        }
    }

    public final boolean l844Z(int i) {
        Object IexGxNR = IexGxNR();
        if ((IexGxNR instanceof Integer) && i == ((Number) IexGxNR).intValue()) {
            return false;
        }
        bZnQgG(Integer.valueOf(i));
        return true;
    }

    public final void lfEweIeJ(ArrayList arrayList) {
        H96bl9DI0 h96bl9DI0 = this.UgSSdblux;
        GjotN gjotN = this.HyZdy;
        H96bl9DI0 h96bl9DI02 = gjotN.whjgU;
        try {
            gjotN.whjgU = h96bl9DI0;
            h96bl9DI0.rGxYDgGQl.hRCPsn(mMzlf.ezDzCv6);
            if (arrayList.size() <= 0) {
                gjotN.whjgU.rGxYDgGQl.hRCPsn(I398X.ezDzCv6);
                gjotN.UgSSdblux = 0;
            } else {
                DataModel_yluye yluyeVar = (DataModel_yluye) arrayList.get(0);
                duCqq6jce ducqq6jce = (duCqq6jce) yluyeVar.ADIKda;
                ducqq6jce.getClass();
                throw null;
            }
        } finally {
            gjotN.whjgU = h96bl9DI02;
        }
    }

    public final void nATouEU() {
        this.yzolvGg = 0;
        this.lfEweIeJ = this.ezDzCv6.pCMOplmOO();
        Je7HgT(100, null, null, 0);
        jzU7eHT jzu7eht = this.whjgU;
        jzu7eht.qLct9R1Ik();
        SLvc5Mh ADIKda = jzu7eht.ADIKda();
        this.kYyJL6z.ul9uLJUM(this.LjzdkTaiR ? 1 : 0);
        this.LjzdkTaiR = HFMOOd6dn(ADIKda);
        this.BeCsUfuE = null;
        if (!this.VqSO4Lt) {
            this.VqSO4Lt = jzu7eht.l844Z();
        }
        if (!this.YjE2wtb2) {
            this.YjE2wtb2 = jzu7eht.UgSSdblux();
        }
        if (this.YjE2wtb2) {
            jKCVpB2J jkcvpb2j = IrXkZgOb.f6rOkeW;
            jkcvpb2j.getClass();
            ADIKda = ADIKda.pCMOplmOO(jkcvpb2j, new Utno4k(wDcZsq()));
        }
        this.O6GpiiET = ADIKda;
        Set set = (Set) EffectDef_IbZHUkiv.WfEYtijf(ADIKda, ASzoc.f6rOkeW);
        if (set != null) {
            ffmSgA9Py ffmsga9py = this.EdgpIq;
            if (ffmsga9py == null) {
                ffmsga9py = new ffmSgA9Py(this.pCMOplmOO);
                this.EdgpIq = ffmsga9py;
            }
            set.add(ffmsga9py);
            jzu7eht.LyrUgTu(set);
        }
        Je7HgT(Long.hashCode(jzu7eht.HFMOOd6dn()), null, null, 0);
    }

    public final void nRQYckxJL() {
        Je7HgT(-127, null, null, 0);
    }

    public final void nccOKIk2y() {
        C5oBVE c5oBVE = new C5oBVE();
        if (this.YjE2wtb2) {
            c5oBVE.UgSSdblux();
        }
        if (this.whjgU.ul9uLJUM()) {
            c5oBVE.rj2oTU = new Gd97N();
        }
        this.j8bBm6Bc = c5oBVE;
        yCstJF ETXmI = c5oBVE.ETXmI();
        ETXmI.l844Z(true);
        this.Nz1TwXGk = ETXmI;
    }

    public final void nxY6Wnl() {
        int i;
        w1oFEcp8(this.lfEweIeJ.HFMOOd6dn);
        GjotN gjotN = this.HyZdy;
        gjotN.ul9uLJUM(false);
        lPmhInb lpmhinb = gjotN.ul9uLJUM;
        PoseTrack_A9wpCYS a9wpCYS = gjotN.f6rOkeW;
        qilMAlM7 qilmalm7 = a9wpCYS.lfEweIeJ;
        if (qilmalm7.ezDzCv6 > 0 && lpmhinb.f6rOkeW(-2) != (i = qilmalm7.ADIKda)) {
            if (!gjotN.ezDzCv6 && gjotN.l844Z) {
                gjotN.ul9uLJUM(false);
                gjotN.whjgU.rGxYDgGQl.hRCPsn(NcSMuwyhq.ezDzCv6);
                gjotN.ezDzCv6 = true;
            }
            if (i > 0) {
                mZqYa7MrZ f6rOkeW = qilmalm7.f6rOkeW(i);
                lpmhinb.ul9uLJUM(i);
                gjotN.ul9uLJUM(false);
                GtD5mWqR gtD5mWqR = gjotN.whjgU.rGxYDgGQl;
                gtD5mWqR.hRCPsn(oZc3IO.ezDzCv6);
                Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, f6rOkeW);
                gjotN.ezDzCv6 = true;
            }
        }
        gjotN.whjgU.rGxYDgGQl.hRCPsn(YpAudg7E.ezDzCv6);
        int i2 = gjotN.UgSSdblux;
        qilMAlM7 qilmalm72 = a9wpCYS.lfEweIeJ;
        gjotN.UgSSdblux = qilmalm72.whjgU[(qilmalm72.HFMOOd6dn * 5) + 3] + i2;
    }

    public final void oi1me3gJ(int i) {
        Je7HgT(i, null, null, 0);
    }

    public final boolean pCMOplmOO(boolean Ads_z) {
        Object IexGxNR = IexGxNR();
        if ((IexGxNR instanceof Boolean) && Ads_z == ((Boolean) IexGxNR).booleanValue()) {
            return false;
        }
        bZnQgG(Boolean.valueOf(Ads_z));
        return true;
    }

    public final void qLct9R1Ik() {
        VqSO4Lt(false);
        d1j8kzvbl wG8XtF = wG8XtF();
        if (wG8XtF != null) {
            int i = wG8XtF.whjgU;
            if ((i & 1) != 0) {
                wG8XtF.whjgU = i | 2;
            }
        }
    }

    public final boolean rDKpR1() {
        d1j8kzvbl wG8XtF;
        return (this.w1oFEcp8 || this.u7AVZt5 || this.LjzdkTaiR || (wG8XtF = wG8XtF()) == null || (wG8XtF.whjgU & 8) != 0) ? false : true;
    }

    public final void rGxYDgGQl() {
        VqSO4Lt(true);
    }

    public final void rinpGNjq6(int i) {
        int i2;
        int i3;
        if (this.AAWjF6fH != null) {
            Je7HgT(i, null, null, 0);
            return;
        }
        if (this.qLct9R1Ik) {
            PoseTrack_ozfQRXd.ezDzCv6("A call to createNode(), emitNode() or useNode() expected");
        }
        this.UhKhm3qDn = Long.rotateLeft(Long.rotateLeft(this.UhKhm3qDn, 3) ^ i, 3) ^ this.yzolvGg;
        this.yzolvGg++;
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        boolean Ads_z = this.w1oFEcp8;
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (Ads_z) {
            qilmalm7.QVd7WzeM++;
            this.Nz1TwXGk.vnhhF08tq(ss1Var, ss1Var, false, i);
            u7AVZt5(false, null);
            return;
        }
        if (qilmalm7.HFMOOd6dn() == i && ((i3 = qilmalm7.HFMOOd6dn) >= qilmalm7.pCMOplmOO || (qilmalm7.whjgU[(i3 * 5) + 1] & 536870912) == 0)) {
            qilmalm7.O6GpiiET();
            u7AVZt5(false, null);
            return;
        }
        if (qilmalm7.QVd7WzeM <= 0 && (i2 = qilmalm7.HFMOOd6dn) != qilmalm7.pCMOplmOO) {
            int i4 = this.QVd7WzeM;
            nxY6Wnl();
            this.HyZdy.l844Z(i4, qilmalm7.rj2oTU());
            PoseTrack_ozfQRXd.f6rOkeW(i2, this.rj2oTU, qilmalm7.HFMOOd6dn);
        }
        qilmalm7.QVd7WzeM++;
        this.w1oFEcp8 = true;
        this.BeCsUfuE = null;
        if (this.Nz1TwXGk.LjzdkTaiR) {
            yCstJF ETXmI = this.j8bBm6Bc.ETXmI();
            this.Nz1TwXGk = ETXmI;
            ETXmI.jFnKp();
            this.IexGxNR = false;
            this.BeCsUfuE = null;
        }
        yCstJF ycstjf = this.Nz1TwXGk;
        ycstjf.ul9uLJUM();
        int i5 = ycstjf.rGxYDgGQl;
        ycstjf.vnhhF08tq(ss1Var, ss1Var, false, i);
        this.DeqBrqJkz = ycstjf.whjgU(i5);
        u7AVZt5(false, null);
    }

    public final void rj2oTU() {
        VqSO4Lt(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PoseTrack_A9wpCYS tGbU5au(int i) {
        d1j8kzvbl d1j8kzvblVar;
        boolean Ads_z;
        int i2;
        rinpGNjq6(i);
        boolean z2 = this.w1oFEcp8;
        WorkMgr_ODfsaj oDfsaj = this.HFMOOd6dn;
        ArrayList arrayList = this.JDp16;
        PoseTrack_tjtcvTYgF tjtcvtygf = this.pCMOplmOO;
        if (z2) {
            d1j8kzvbl d1j8kzvblVar2 = new d1j8kzvbl(tjtcvtygf);
            arrayList.add(d1j8kzvblVar2);
            bZnQgG(d1j8kzvblVar2);
            d1j8kzvblVar2.l844Z = this.wG8XtF;
            d1j8kzvblVar2.whjgU &= -17;
            oDfsaj.AAWjF6fH();
            return this;
        }
        int i3 = this.lfEweIeJ.ADIKda;
        ArrayList arrayList2 = this.rj2oTU;
        int l844Z = PoseTrack_ozfQRXd.l844Z(arrayList2, i3);
        txfTIJ txftij = l844Z >= 0 ? (txfTIJ) arrayList2.remove(l844Z) : null;
        Object yzolvGg = this.lfEweIeJ.yzolvGg();
        if (EffectDef_kpF3wsvz.efpUr(yzolvGg, FIgRr.f6rOkeW)) {
            d1j8kzvblVar = new d1j8kzvbl(tjtcvtygf);
            bZnQgG(d1j8kzvblVar);
        } else {
            yzolvGg.getClass();
            d1j8kzvblVar = (d1j8kzvbl) yzolvGg;
        }
        if (txftij == null) {
            int i4 = d1j8kzvblVar.whjgU;
            boolean z3 = (i4 & 64) != 0;
            if (z3) {
                d1j8kzvblVar.whjgU = i4 & (-65);
            }
            if (!z3) {
                Ads_z = false;
                int i5 = d1j8kzvblVar.whjgU;
                d1j8kzvblVar.whjgU = !Ads_z ? i5 | 8 : i5 & (-9);
                arrayList.add(d1j8kzvblVar);
                d1j8kzvblVar.l844Z = this.wG8XtF;
                d1j8kzvblVar.whjgU &= -17;
                oDfsaj.AAWjF6fH();
                i2 = d1j8kzvblVar.whjgU;
                if ((i2 & 256) != 0) {
                    d1j8kzvblVar.whjgU = (i2 & (-257)) | 512;
                    GtD5mWqR gtD5mWqR = this.HyZdy.whjgU.rGxYDgGQl;
                    gtD5mWqR.hRCPsn(b5wd1h.ezDzCv6);
                    Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, d1j8kzvblVar);
                    if (!this.u7AVZt5) {
                        int i6 = d1j8kzvblVar.whjgU;
                        if ((i6 & Token.CATCH) != 0) {
                            this.u7AVZt5 = true;
                            d1j8kzvblVar.whjgU = i6 | 1024;
                        }
                    }
                }
                return this;
            }
        }
        Ads_z = true;
        int UI_i52 = d1j8kzvblVar.whjgU;
        d1j8kzvblVar.whjgU = !Ads_z ? UI_i52 | 8 : UI_i52 & (-9);
        arrayList.add(d1j8kzvblVar);
        d1j8kzvblVar.l844Z = this.wG8XtF;
        d1j8kzvblVar.whjgU &= -17;
        oDfsaj.AAWjF6fH();
        i2 = d1j8kzvblVar.whjgU;
        if ((i2 & 256) != 0) {
        }
        return this;
    }

    public final void tbvUv() {
        if (!this.qLct9R1Ik) {
            PoseTrack_ozfQRXd.ezDzCv6("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.qLct9R1Ik = false;
        if (this.w1oFEcp8) {
            PoseTrack_ozfQRXd.ezDzCv6("useNode() called while inserting");
        }
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        Object LyrUgTu = qilmalm7.LyrUgTu(qilmalm7.ADIKda);
        GjotN gjotN = this.HyZdy;
        gjotN.ezDzCv6();
        gjotN.pCMOplmOO.add(LyrUgTu);
        if (this.u7AVZt5 && (LyrUgTu instanceof bnLQp8dAu)) {
            gjotN.whjgU();
            gjotN.whjgU.rGxYDgGQl.hRCPsn(tb4oXZm.ezDzCv6);
        }
    }

    public final void u7AVZt5(boolean Ads_z, CJPjc cJPjc) {
        this.ADIKda.add(this.AAWjF6fH);
        this.AAWjF6fH = cJPjc;
        int i = this.ETXmI;
        lPmhInb lpmhinb = this.LyrUgTu;
        lpmhinb.ul9uLJUM(i);
        lpmhinb.ul9uLJUM(this.yzolvGg);
        lpmhinb.ul9uLJUM(this.QVd7WzeM);
        if (Ads_z) {
            this.QVd7WzeM = 0;
        }
        this.ETXmI = 0;
        this.yzolvGg = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void udFZ2CUi(int i, int i2, int i3) {
        qilMAlM7 qilmalm7 = this.lfEweIeJ;
        if (i != i2) {
            if (i != i3 && i2 != i3) {
                if (qilmalm7.VqSO4Lt(i) == i2) {
                    i3 = i2;
                } else if (qilmalm7.VqSO4Lt(i2) != i) {
                    if (qilmalm7.VqSO4Lt(i) == qilmalm7.VqSO4Lt(i2)) {
                        i3 = qilmalm7.VqSO4Lt(i);
                    } else {
                        int i4 = i;
                        int i5 = 0;
                        while (i4 > 0 && i4 != i3) {
                            i4 = qilmalm7.VqSO4Lt(i4);
                            i5++;
                        }
                        int i6 = i2;
                        int i7 = 0;
                        while (i6 > 0 && i6 != i3) {
                            i6 = qilmalm7.VqSO4Lt(i6);
                            i7++;
                        }
                        int Ads_i8 = i5 - i7;
                        int UI_i9 = i;
                        for (int i10 = 0; i10 < Ads_i8; i10++) {
                            UI_i9 = qilmalm7.VqSO4Lt(UI_i9);
                        }
                        int i11 = i7 - i5;
                        int i12 = i2;
                        for (int i13 = 0; i13 < i11; i13++) {
                            i12 = qilmalm7.VqSO4Lt(i12);
                        }
                        i3 = UI_i9;
                        for (int i14 = i12; i3 != i14; i14 = qilmalm7.VqSO4Lt(i14)) {
                            i3 = qilmalm7.VqSO4Lt(i3);
                        }
                    }
                }
            }
            while (i > 0 && i != i3) {
                if (!qilmalm7.ETXmI(i)) {
                    this.HyZdy.f6rOkeW();
                }
                i = qilmalm7.VqSO4Lt(i);
            }
            K9OlLG(i2, i3);
        }
        i3 = i;
        while (i > 0) {
            if (!qilmalm7.ETXmI(i)) {
            }
            i = qilmalm7.VqSO4Lt(i);
        }
        K9OlLG(i2, i3);
    }

    public final boolean ul9uLJUM(float f) {
        Object IexGxNR = IexGxNR();
        if ((IexGxNR instanceof Float) && f == ((Number) IexGxNR).floatValue()) {
            return false;
        }
        bZnQgG(Float.valueOf(f));
        return true;
    }

    public final d1j8kzvbl v1apS() {
        d1j8kzvbl d1j8kzvblVar;
        mZqYa7MrZ f6rOkeW;
        wN5Uvs wn5uvs;
        ArrayList arrayList = this.JDp16;
        int i = 1;
        d1j8kzvbl d1j8kzvblVar2 = !arrayList.isEmpty() ? (d1j8kzvbl) arrayList.remove(arrayList.size() - 1) : null;
        if (d1j8kzvblVar2 != null) {
            d1j8kzvblVar2.whjgU &= -9;
            this.HFMOOd6dn.AAWjF6fH();
            int i2 = this.wG8XtF;
            MnV6U717 mnV6U717 = d1j8kzvblVar2.UgSSdblux;
            if (mnV6U717 != null && (d1j8kzvblVar2.whjgU & 16) == 0) {
                Object[] objArr = mnV6U717.whjgU;
                int[] iArr = mnV6U717.ezDzCv6;
                long[] jArr = mnV6U717.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    loop0: while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j & 255) < 128) {
                                    int i6 = (i3 << 3) + i5;
                                    Object obj = objArr[i6];
                                    if (iArr[i6] != i2) {
                                        wn5uvs = new wN5Uvs(d1j8kzvblVar2, i2, mnV6U717, i);
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                        }
                        if (i3 == length) {
                            break;
                        }
                        i3++;
                    }
                }
            }
            wn5uvs = null;
            GjotN gjotN = this.HyZdy;
            if (wn5uvs != null) {
                GtD5mWqR gtD5mWqR = gjotN.whjgU.rGxYDgGQl;
                gtD5mWqR.hRCPsn(awvqLi78.ezDzCv6);
                Timeline_lEaEuxc.udFZ2CUi(gtD5mWqR, 0, wn5uvs, 1, this.pCMOplmOO);
            }
            int i7 = d1j8kzvblVar2.whjgU;
            if ((i7 & 512) != 0) {
                d1j8kzvblVar2.whjgU = i7 & (-513);
                GtD5mWqR gtD5mWqR2 = gjotN.whjgU.rGxYDgGQl;
                gtD5mWqR2.hRCPsn(e38oe.ezDzCv6);
                Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR2, 0, d1j8kzvblVar2);
                int Ads_i8 = d1j8kzvblVar2.whjgU;
                d1j8kzvblVar2.whjgU = Ads_i8 & (-129);
                if ((Ads_i8 & 1024) != 0) {
                    d1j8kzvblVar2.whjgU = Ads_i8 & (-1153);
                    this.u7AVZt5 = false;
                }
            }
        }
        if (d1j8kzvblVar2 != null) {
            int UI_i9 = d1j8kzvblVar2.whjgU;
            if ((UI_i9 & 16) == 0 && ((UI_i9 & 1) != 0 || this.VqSO4Lt)) {
                if (d1j8kzvblVar2.ezDzCv6 == null) {
                    if (this.w1oFEcp8) {
                        yCstJF ycstjf = this.Nz1TwXGk;
                        f6rOkeW = ycstjf.whjgU(ycstjf.v1apS);
                    } else {
                        qilMAlM7 qilmalm7 = this.lfEweIeJ;
                        f6rOkeW = qilmalm7.f6rOkeW(qilmalm7.ADIKda);
                    }
                    d1j8kzvblVar2.ezDzCv6 = f6rOkeW;
                }
                d1j8kzvblVar2.whjgU &= -5;
                d1j8kzvblVar = d1j8kzvblVar2;
                VqSO4Lt(false);
                return d1j8kzvblVar;
            }
        }
        d1j8kzvblVar = null;
        VqSO4Lt(false);
        return d1j8kzvblVar;
    }

    public final void vm8bbaTX(int i, sxNddG sxnddg) {
        Je7HgT(i, sxnddg, null, 0);
    }

    public final void vnhhF08tq(SLvc5Mh sLvc5Mh) {
        Gd97N gd97N = this.v1apS;
        if (gd97N == null) {
            gd97N = new Gd97N();
            this.v1apS = gd97N;
        }
        gd97N.pCMOplmOO(this.lfEweIeJ.HFMOOd6dn, sLvc5Mh);
    }

    public final void w1oFEcp8(int i) {
        boolean ETXmI = this.lfEweIeJ.ETXmI(i);
        GjotN gjotN = this.HyZdy;
        if (ETXmI) {
            gjotN.ezDzCv6();
            Object LyrUgTu = this.lfEweIeJ.LyrUgTu(i);
            gjotN.ezDzCv6();
            gjotN.pCMOplmOO.add(LyrUgTu);
        }
        UhKhm3qDn(this, i, ETXmI, 0);
        gjotN.ezDzCv6();
        if (ETXmI) {
            gjotN.f6rOkeW();
        }
    }

    public final WIsvMq74b wDcZsq() {
        if (this.YjE2wtb2) {
            return this.udFZ2CUi;
        }
        return null;
    }

    public final d1j8kzvbl wG8XtF() {
        if (this.efpUr != 0) {
            return null;
        }
        ArrayList arrayList = this.JDp16;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (d1j8kzvbl) arrayList.get(arrayList.size() - 1);
    }

    public final void wZgCypW(J0ipPBO j0ipPBO, HZG6iE9 hZG6iE9) {
        ArrayList arrayList = this.rj2oTU;
        if (this.rDKpR1) {
            PoseTrack_ozfQRXd.ezDzCv6("Reentrant composition Net_is not supported");
        }
        this.HFMOOd6dn.AAWjF6fH();
        Trace.beginSection("Compose:recompose");
        try {
            this.wG8XtF = Long.hashCode(PoseTrack_ZdhyOTyW9.QVd7WzeM().HFMOOd6dn());
            this.v1apS = null;
            JYycKj(j0ipPBO);
            this.QVd7WzeM = 0;
            this.rDKpR1 = true;
            try {
                nATouEU();
                Object IexGxNR = IexGxNR();
                if (IexGxNR != hZG6iE9 && hZG6iE9 != null) {
                    bZnQgG(hZG6iE9);
                }
                sIBPr sibpr = this.wDcZsq;
                vu2EyTO qLct9R1Ik = EffectDef_lpDEzQ097.qLct9R1Ik();
                try {
                    qLct9R1Ik.ezDzCv6(sibpr);
                    sxNddG sxnddg = PoseTrack_ozfQRXd.f6rOkeW;
                    if (hZG6iE9 != null) {
                        vm8bbaTX(Context.VERSION_ES6, sxnddg);
                        Timeline_vOY1MgJ.wDcZsq(this, hZG6iE9);
                        VqSO4Lt(false);
                    } else if (!this.LjzdkTaiR || IexGxNR == null || IexGxNR.equals(FIgRr.f6rOkeW)) {
                        ABtCvv();
                    } else {
                        vm8bbaTX(Context.VERSION_ES6, sxnddg);
                        GLRender_Nah0nt.QVd7WzeM(2, IexGxNR);
                        Timeline_vOY1MgJ.wDcZsq(this, (HZG6iE9) IexGxNR);
                        VqSO4Lt(false);
                    }
                    qLct9R1Ik.yzolvGg(qLct9R1Ik.QVd7WzeM - 1);
                    kYyJL6z();
                    this.rDKpR1 = false;
                    arrayList.clear();
                    if (!this.Nz1TwXGk.LjzdkTaiR) {
                        PoseTrack_ozfQRXd.ezDzCv6("Check failed");
                    }
                    nccOKIk2y();
                } catch (Throwable th) {
                    qLct9R1Ik.yzolvGg(qLct9R1Ik.QVd7WzeM - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void whjgU(HZG6iE9 hZG6iE9, Object obj) {
        if (this.w1oFEcp8) {
            GtD5mWqR gtD5mWqR = this.nxY6Wnl.rGxYDgGQl;
            gtD5mWqR.hRCPsn(R8Bx9AKaz.ezDzCv6);
            Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 0, obj);
            hZG6iE9.getClass();
            GLRender_Nah0nt.QVd7WzeM(2, hZG6iE9);
            Timeline_lEaEuxc.vnhhF08tq(gtD5mWqR, 1, hZG6iE9);
            return;
        }
        GjotN gjotN = this.HyZdy;
        gjotN.whjgU();
        GtD5mWqR gtD5mWqR2 = gjotN.whjgU.rGxYDgGQl;
        gtD5mWqR2.hRCPsn(R8Bx9AKaz.ezDzCv6);
        hZG6iE9.getClass();
        GLRender_Nah0nt.QVd7WzeM(2, hZG6iE9);
        Timeline_lEaEuxc.udFZ2CUi(gtD5mWqR2, 0, obj, 1, hZG6iE9);
    }

    public final SLvc5Mh yzolvGg() {
        SLvc5Mh sLvc5Mh;
        SLvc5Mh sLvc5Mh2 = this.BeCsUfuE;
        if (sLvc5Mh2 != null) {
            return sLvc5Mh2;
        }
        int i = this.lfEweIeJ.ADIKda;
        boolean Ads_z = this.w1oFEcp8;
        sxNddG sxnddg = PoseTrack_ozfQRXd.ezDzCv6;
        if (Ads_z && this.IexGxNR) {
            int i2 = this.Nz1TwXGk.v1apS;
            while (i2 > 0) {
                yCstJF ycstjf = this.Nz1TwXGk;
                if (ycstjf.whjgU[ycstjf.qLct9R1Ik(i2) * 5] == 202 && EffectDef_kpF3wsvz.efpUr(this.Nz1TwXGk.rj2oTU(i2), sxnddg)) {
                    Object VqSO4Lt = this.Nz1TwXGk.VqSO4Lt(i2);
                    VqSO4Lt.getClass();
                    SLvc5Mh sLvc5Mh3 = (SLvc5Mh) VqSO4Lt;
                    this.BeCsUfuE = sLvc5Mh3;
                    return sLvc5Mh3;
                }
                yCstJF ycstjf2 = this.Nz1TwXGk;
                i2 = ycstjf2.wDcZsq(i2, ycstjf2.whjgU);
            }
        }
        if (this.lfEweIeJ.ezDzCv6 > 0) {
            while (i > 0) {
                if (this.lfEweIeJ.ADIKda(i) == 202) {
                    qilMAlM7 qilmalm7 = this.lfEweIeJ;
                    if (EffectDef_kpF3wsvz.efpUr(qilmalm7.K9OlLG(i, qilmalm7.whjgU), sxnddg)) {
                        Gd97N gd97N = this.v1apS;
                        if (gd97N == null || (sLvc5Mh = (SLvc5Mh) gd97N.whjgU(i)) == null) {
                            qilMAlM7 qilmalm72 = this.lfEweIeJ;
                            Object whjgU = qilmalm72.whjgU(i, qilmalm72.whjgU);
                            whjgU.getClass();
                            sLvc5Mh = (SLvc5Mh) whjgU;
                        }
                        this.BeCsUfuE = sLvc5Mh;
                        return sLvc5Mh;
                    }
                }
                i = this.lfEweIeJ.VqSO4Lt(i);
            }
        }
        SLvc5Mh sLvc5Mh4 = this.O6GpiiET;
        this.BeCsUfuE = sLvc5Mh4;
        return sLvc5Mh4;
    }
}
