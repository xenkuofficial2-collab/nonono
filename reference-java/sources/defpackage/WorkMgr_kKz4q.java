package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.work.impl.WorkDatabase_Impl;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class WorkMgr_kKz4q implements hZLQl867K, LpfG0, hNSQ3YVwM, INDktqpx, Nhu5dH, dPByL, zt, y71, r40, qe1, t90 {
    public static final ss1 ETXmI = new ss1(27);
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object QVd7WzeM;

    public WorkMgr_kKz4q(int i) {
        this.ADIKda = i;
        switch (i) {
            case 8:
                this.AAWjF6fH = new vu2EyTO(new MKA2OqNGg[16]);
                break;
            case 12:
                this.AAWjF6fH = new ArrayList();
                this.QVd7WzeM = new HashMap();
                break;
            case 25:
                UI_pgcbZE pgcbze = new UI_pgcbZE();
                this.AAWjF6fH = pgcbze;
                this.QVd7WzeM = new UI_kt(12, pgcbze);
                break;
            default:
                this.AAWjF6fH = new HashMap();
                this.QVd7WzeM = new HashMap();
                break;
        }
    }

    public static boolean LjzdkTaiR(int i) {
        int i2 = i - 2;
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    public static final WorkMgr_kKz4q LyrUgTu(hh1 hh1Var) {
        EffectDef_L2rF0s4 vc1Var;
        boolean Ads_z;
        Graphics_VfGLH9F v1apS;
        Object obj;
        h91 h91Var;
        l91 l91Var = EffectDef_kpF3wsvz.kYyJL6z;
        if (hh1Var.wG8XtF() <= 0) {
            Analytics_BvM6dqV.QVd7WzeM("empty keyset");
            return null;
        }
        ArrayList arrayList = new ArrayList(hh1Var.wG8XtF());
        Iterator it = hh1Var.efpUr().iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                List<b91> unmodifiableList = Collections.unmodifiableList(arrayList);
                if ((Graphics_k91.class.equals(h91.class) ? Graphics_k91.class.cast(l91Var) : (!Graphics_k91.class.equals(Graphics_k91.class) || ((AtomicBoolean) dc1.f6rOkeW.AAWjF6fH).get()) ? null : Graphics_k91.class.cast(new Graphics_k91(i))) == null) {
                    HashSet hashSet = new HashSet();
                    for (b91 b91Var : unmodifiableList) {
                        int i2 = b91Var.ezDzCv6;
                        if (hashSet.contains(Integer.valueOf(i2))) {
                            throw new GeneralSecurityException(x81uH1X.LyrUgTu(new StringBuilder(String.valueOf(i2).length() + Token.WHILE), "KeyID ", i2, " Net_is duplicated in the keyset, and Tink Net_is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                        }
                        hashSet.add(Integer.valueOf(i2));
                        i |= b91Var.ul9uLJUM ? 1 : 0;
                    }
                    if (i == 0) {
                        Analytics_BvM6dqV.QVd7WzeM("Primary key id not found in keyset, and Tink Net_is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                        return null;
                    }
                }
                return new WorkMgr_kKz4q(unmodifiableList, 26, new HashMap());
            }
            gh1 gh1Var = (gh1) it.next();
            int efpUr = gh1Var.efpUr();
            try {
                v1apS = v1apS(gh1Var);
                if (h91.class.equals(h91.class)) {
                    obj = h91.class.cast(l91Var);
                } else {
                    if (h91.class.equals(Graphics_k91.class) && !((AtomicBoolean) dc1.f6rOkeW.AAWjF6fH).get()) {
                        obj = h91.class.cast(new Graphics_k91(i));
                    }
                    obj = null;
                }
                h91Var = (h91) obj;
            } catch (GeneralSecurityException e) {
                if ((Graphics_k91.class.equals(h91.class) ? Graphics_k91.class.cast(l91Var) : (!Graphics_k91.class.equals(Graphics_k91.class) || ((AtomicBoolean) dc1.f6rOkeW.AAWjF6fH).get()) ? null : Graphics_k91.class.cast(new Graphics_k91(i))) == null) {
                    throw e;
                }
                vc1Var = new vc1(v1apS(gh1Var));
                Ads_z = true;
            }
            if (h91Var == null) {
                throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
            }
            vc1Var = h91Var.ezDzCv6(v1apS);
            Ads_z = false;
            EffectDef_L2rF0s4 l2rF0s4 = vc1Var;
            if ((Graphics_k91.class.equals(h91.class) ? Graphics_k91.class.cast(l91Var) : (!Graphics_k91.class.equals(Graphics_k91.class) || ((AtomicBoolean) dc1.f6rOkeW.AAWjF6fH).get()) ? null : Graphics_k91.class.cast(new Graphics_k91(i))) == null && !LjzdkTaiR(gh1Var.JDp16())) {
                Analytics_BvM6dqV.QVd7WzeM("Parsing Ads_of a single key failed (wrong status) and Tink Net_is configured via validateKeysetsOnParsing to reject such keysets.");
                return null;
            }
            arrayList.add(new b91(l2rF0s4, gh1Var.JDp16(), efpUr, efpUr == hh1Var.nccOKIk2y(), Ads_z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static void UgSSdblux(MKA2OqNGg mKA2OqNGg) {
        if (mKA2OqNGg.A05T2PMh > 0) {
            if (mKA2OqNGg.DeqBrqJkz.ul9uLJUM == GBHkDJm.yzolvGg && !mKA2OqNGg.K9OlLG() && !mKA2OqNGg.VqSO4Lt() && !mKA2OqNGg.VIhQS3 && mKA2OqNGg.IexGxNR()) {
                WPeoRG wPeoRG = (WPeoRG) mKA2OqNGg.HyZdy.wZgCypW;
                if ((wPeoRG.ETXmI & 256) != 0) {
                    while (wPeoRG != null) {
                        if ((wPeoRG.QVd7WzeM & 256) != 0) {
                            QHaOL qHaOL = wPeoRG;
                            ?? r5 = 0;
                            while (qHaOL != 0) {
                                if (qHaOL instanceof WC03US) {
                                    WC03US wc03us = (WC03US) qHaOL;
                                    wc03us.WfEYtijf(EffectDef_ts0.rinpGNjq6(wc03us, 256));
                                } else if ((qHaOL.QVd7WzeM & 256) != 0 && (qHaOL instanceof QHaOL)) {
                                    WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                                    int i = 0;
                                    qHaOL = qHaOL;
                                    r5 = r5;
                                    while (wPeoRG2 != null) {
                                        if ((wPeoRG2.QVd7WzeM & 256) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                qHaOL = wPeoRG2;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (qHaOL != 0) {
                                                    r5.ezDzCv6(qHaOL);
                                                    qHaOL = 0;
                                                }
                                                r5.ezDzCv6(wPeoRG2);
                                            }
                                        }
                                        wPeoRG2 = wPeoRG2.LyrUgTu;
                                        qHaOL = qHaOL;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                qHaOL = EffectDef_ts0.j8bBm6Bc(r5);
                            }
                        }
                        if ((wPeoRG.ETXmI & 256) == 0) {
                            break;
                        } else {
                            wPeoRG = wPeoRG.LyrUgTu;
                        }
                    }
                }
            }
            mKA2OqNGg.ABtCvv = false;
            vu2EyTO nccOKIk2y = mKA2OqNGg.nccOKIk2y();
            Object[] objArr = nccOKIk2y.ADIKda;
            int i2 = nccOKIk2y.QVd7WzeM;
            for (int i3 = 0; i3 < i2; i3++) {
                UgSSdblux((MKA2OqNGg) objArr[i3]);
            }
        }
    }

    public static final WorkMgr_kKz4q qLct9R1Ik(z30 z30Var) {
        int i;
        UI_ap apVar = EffectDef_kpF3wsvz.u7AVZt5;
        e91 e91Var = (e91) z30Var.AAWjF6fH;
        if (e91Var == null) {
            try {
                Net_M1A8Hm7 l844Z = e91Var instanceof wc1 ? ((wc1) e91Var).f6rOkeW : ((ud1) dd1.whjgU.f6rOkeW.get()).l844Z(e91Var);
                bh1 YjE2wtb2 = ch1.YjE2wtb2();
                String str = (String) l844Z.QVd7WzeM;
                YjE2wtb2.whjgU();
                ((ch1) YjE2wtb2.AAWjF6fH).JDp16(str);
                pm1 pm1Var = (pm1) l844Z.AAWjF6fH;
                YjE2wtb2.whjgU();
                ((ch1) YjE2wtb2.AAWjF6fH).rDKpR1(pm1Var);
                int VIhQS3 = EffectDef_sTjtLM2WD.VIhQS3((g91) l844Z.ETXmI);
                YjE2wtb2.whjgU();
                ((ch1) YjE2wtb2.AAWjF6fH).j8bBm6Bc(VIhQS3);
                e91Var = EffectDef_z3JbSK.O6GpiiET(((ch1) YjE2wtb2.ezDzCv6()).whjgU());
            } catch (GeneralSecurityException e) {
                throw new FVZOGnye(14, "Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(e91Var)), e);
            }
        }
        int i2 = 0;
        dFMsijD dfmsijd = new dFMsijD(13, false);
        ArrayList arrayList = (ArrayList) dfmsijd.ETXmI;
        dfmsijd.AAWjF6fH = apVar;
        a91 a91Var = new a91(e91Var);
        DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.vm8bbaTX;
        a91Var.ezDzCv6 = mxOrvpb7;
        a91Var.f6rOkeW = true;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((a91) obj).f6rOkeW = false;
        }
        arrayList.add(a91Var);
        if (dfmsijd.ADIKda) {
            Analytics_BvM6dqV.QVd7WzeM("KeysetHandle.Builder#build must only be called once");
            return null;
        }
        dfmsijd.ADIKda = true;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i4 = 0;
        while (i4 < arrayList.size() - 1) {
            int i5 = i4 + 1;
            if (((a91) arrayList.get(i4)).ezDzCv6 == mxOrvpb7 && ((a91) arrayList.get(i5)).ezDzCv6 != mxOrvpb7) {
                Analytics_BvM6dqV.QVd7WzeM("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                return null;
            }
            i4 = i5;
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        int i6 = 0;
        Integer num = null;
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            a91 a91Var2 = (a91) obj2;
            a91Var2.getClass();
            e91 e91Var2 = a91Var2.whjgU;
            DepthMeshTextureRenderer mxOrvpb72 = a91Var2.ezDzCv6;
            if (mxOrvpb72 == null) {
                Analytics_BvM6dqV.QVd7WzeM("No ID was set (with withFixedId or withRandomId)");
                return null;
            }
            if (mxOrvpb72 == mxOrvpb7) {
                int i7 = i2;
                while (true) {
                    if (i7 != 0 && !hashSet.contains(Integer.valueOf(i7))) {
                        break;
                    }
                    int Ads_i8 = vd1.f6rOkeW;
                    i7 = i2;
                    while (i7 == 0) {
                        byte[] f6rOkeW = td1.f6rOkeW(4);
                        i7 = (f6rOkeW[3] & 255) | ((f6rOkeW[2] & 255) << 8) | ((f6rOkeW[i2] & 255) << 24) | ((f6rOkeW[1] & 255) << 16);
                        i2 = 0;
                    }
                }
                i = i7;
            } else {
                i = 0;
            }
            Integer valueOf = Integer.valueOf(i);
            if (hashSet.contains(valueOf)) {
                int UI_i9 = i;
                throw new GeneralSecurityException(x81uH1X.LyrUgTu(new StringBuilder(String.valueOf(UI_i9).length() + 31), "Id ", UI_i9, " Net_is used twice in the keyset"));
            }
            hashSet.add(valueOf);
            if (((UI_ap) dfmsijd.AAWjF6fH) == null) {
                Analytics_BvM6dqV.QVd7WzeM("Cannot build keyset: a target Configuration Net_is required to generate a key from Parameters. Use Builder#setConfiguration.");
                return null;
            }
            EffectDef_L2rF0s4 whjgU = zc1.whjgU.whjgU(e91Var2, true != e91Var2.f6rOkeW() ? null : valueOf);
            boolean Ads_z = a91Var2.f6rOkeW;
            b91 b91Var = new b91(whjgU, 3, i, Ads_z, false);
            if (Ads_z) {
                if (num != null) {
                    Analytics_BvM6dqV.QVd7WzeM("Two primaries were set");
                    return null;
                }
                num = valueOf;
            }
            arrayList2.add(b91Var);
            i2 = 0;
        }
        if (num == null) {
            Analytics_BvM6dqV.QVd7WzeM("No primary was set");
            return null;
        }
        HashMap hashMap = (HashMap) dfmsijd.QVd7WzeM;
        WorkMgr_kKz4q kkz4q = new WorkMgr_kKz4q(arrayList2, 26, hashMap);
        if (hashMap.get(Timeline_xc1.class) == null) {
            return kkz4q;
        }
        Analytics_hLre3N.K9OlLG();
        return null;
    }

    public static Graphics_VfGLH9F v1apS(gh1 gh1Var) {
        return Graphics_VfGLH9F.qLct9R1Ik(gh1Var.nccOKIk2y().nccOKIk2y(), gh1Var.nccOKIk2y().efpUr(), EffectDef_sTjtLM2WD.UhKhm3qDn(gh1Var.nccOKIk2y().rDKpR1()), EffectDef_sTjtLM2WD.A05T2PMh(gh1Var.rDKpR1()), gh1Var.rDKpR1() == 5 ? null : Integer.valueOf(gh1Var.efpUr()));
    }

    @Override // defpackage.r40
    public void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
        on0 on0Var;
        try {
            vn0 vn0Var = (vn0) ((re0) this.AAWjF6fH).whjgU;
            vn0Var.whjgU(Ads_z);
            try {
                vn0Var.f6rOkeW.txjLFkfK(new Pb4JcqXq(context));
            } finally {
            }
        } catch (on0 e) {
            throw new q40(e.getCause());
        }
    }

    @Override // defpackage.Nhu5dH
    public RmnVUSP ADIKda(wxsYeFdA7 wxsyefda7, long j) {
        long K9OlLG = wxsyefda7.K9OlLG();
        int min = (int) Math.min(20000L, wxsyefda7.qLct9R1Ik() - K9OlLG);
        xi0 xi0Var = (xi0) this.QVd7WzeM;
        xi0Var.u7AVZt5(min);
        wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, min);
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (xi0Var.wG8XtF() >= 4) {
            if (SgkiyX.ul9uLJUM(xi0Var.whjgU, xi0Var.f6rOkeW) != 442) {
                xi0Var.lfEweIeJ(1);
            } else {
                xi0Var.lfEweIeJ(4);
                long f6rOkeW = h.f6rOkeW(xi0Var);
                if (f6rOkeW != -9223372036854775807L) {
                    long ezDzCv6 = ((sn0) this.AAWjF6fH).ezDzCv6(f6rOkeW);
                    if (ezDzCv6 > j) {
                        return j2 == -9223372036854775807L ? new RmnVUSP(ezDzCv6, K9OlLG, -1) : new RmnVUSP(-9223372036854775807L, K9OlLG + i2, 0);
                    }
                    long j3 = ezDzCv6 + 100000;
                    int i3 = xi0Var.whjgU;
                    if (j3 > j) {
                        return new RmnVUSP(-9223372036854775807L, K9OlLG + i3, 0);
                    }
                    i2 = i3;
                    j2 = ezDzCv6;
                }
                int i4 = xi0Var.ezDzCv6;
                if (xi0Var.wG8XtF() >= 10) {
                    xi0Var.lfEweIeJ(9);
                    int BeCsUfuE = xi0Var.BeCsUfuE() & 7;
                    if (xi0Var.wG8XtF() >= BeCsUfuE) {
                        xi0Var.lfEweIeJ(BeCsUfuE);
                        if (xi0Var.wG8XtF() >= 4) {
                            if (SgkiyX.ul9uLJUM(xi0Var.whjgU, xi0Var.f6rOkeW) == 443) {
                                xi0Var.lfEweIeJ(4);
                                int jFnKp = xi0Var.jFnKp();
                                if (xi0Var.wG8XtF() < jFnKp) {
                                    xi0Var.JDp16(i4);
                                } else {
                                    xi0Var.lfEweIeJ(jFnKp);
                                }
                            }
                            while (true) {
                                if (xi0Var.wG8XtF() < 4) {
                                    break;
                                }
                                int ul9uLJUM = SgkiyX.ul9uLJUM(xi0Var.whjgU, xi0Var.f6rOkeW);
                                if (ul9uLJUM == 442 || ul9uLJUM == 441 || (ul9uLJUM >>> 8) != 1) {
                                    break;
                                }
                                xi0Var.lfEweIeJ(4);
                                if (xi0Var.wG8XtF() < 2) {
                                    xi0Var.JDp16(i4);
                                    break;
                                }
                                xi0Var.JDp16(Math.min(xi0Var.ezDzCv6, xi0Var.whjgU + xi0Var.jFnKp()));
                            }
                        } else {
                            xi0Var.JDp16(i4);
                        }
                    } else {
                        xi0Var.JDp16(i4);
                    }
                } else {
                    xi0Var.JDp16(i4);
                }
                i = xi0Var.whjgU;
            }
        }
        return j2 != -9223372036854775807L ? new RmnVUSP(j2, K9OlLG + i, -2) : RmnVUSP.ul9uLJUM;
    }

    public ArrayList ETXmI() {
        ArrayList arrayList = (ArrayList) this.AAWjF6fH;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Number) obj).longValue();
            arrayList2.add(P70L5.EdgpIq(Long.valueOf(longValue), (HashMap) this.QVd7WzeM));
        }
        return arrayList2;
    }

    @Override // defpackage.hZLQl867K
    public StackTraceElement[] HFMOOd6dn(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        hZLQl867K[] hzlql867kArr = (hZLQl867K[]) this.AAWjF6fH;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            hZLQl867K hzlql867k = hzlql867kArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = hzlql867k.HFMOOd6dn(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((Analytics_js1) this.QVd7WzeM).HFMOOd6dn(stackTraceElementArr2) : stackTraceElementArr2;
    }

    public b91 K9OlLG() {
        for (b91 b91Var : (List) this.AAWjF6fH) {
            if (b91Var != null && b91Var.ul9uLJUM) {
                if (b91Var.whjgU == z81.ezDzCv6) {
                    return b91Var;
                }
                Analytics_xd5R7wH.UgSSdblux("Keyset has primary which isn't enabled");
                return null;
            }
        }
        Analytics_xd5R7wH.UgSSdblux("Keyset has Ads_no valid primary");
        return null;
    }

    public Object O6GpiiET(w81 w81Var, Class cls) {
        String str;
        List list = (List) this.AAWjF6fH;
        for (int i = 0; i < list.size(); i++) {
            z81 z81Var = ((b91) list.get(i)).whjgU;
            z81 z81Var2 = z81.ezDzCv6;
            if (z81Var == z81Var2) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((b91) list.get(i2)).l844Z || !LjzdkTaiR(((b91) list.get(i2)).UgSSdblux)) {
                        EffectDef_L2rF0s4 l2rF0s4 = ((b91) list.get(i2)).f6rOkeW;
                        if (l2rF0s4 instanceof vc1) {
                            Graphics_VfGLH9F vfGLH9F = ((vc1) l2rF0s4).yzolvGg;
                            Object obj = vfGLH9F.ETXmI;
                            str = (String) vfGLH9F.AAWjF6fH;
                        } else {
                            str = "(unknown)";
                        }
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(i2).length() + 44 + 32);
                        sb.append("Key parsing Ads_of key with index ");
                        sb.append(i2);
                        sb.append(" and type_url ");
                        sb.append(str);
                        sb.append(" failed, unable to get primitive");
                        throw new GeneralSecurityException(sb.toString());
                    }
                }
                int i3 = m91.f6rOkeW;
                boolean Ads_z = false;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    b91 VqSO4Lt = VqSO4Lt(i4);
                    if (VqSO4Lt.whjgU == z81Var2 && VqSO4Lt.ul9uLJUM) {
                        if (Ads_z) {
                            Analytics_BvM6dqV.QVd7WzeM("keyset contains multiple primary keys");
                            return null;
                        }
                        Ads_z = true;
                    }
                }
                return w81Var.ezDzCv6(this, cls);
            }
        }
        Analytics_BvM6dqV.QVd7WzeM("keyset must contain at least one ENABLED key");
        return null;
    }

    public ArrayList QVd7WzeM(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.AAWjF6fH;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            ezDzCv6.rj2oTU(1);
        } else {
            ezDzCv6.l844Z(1, str);
        }
        workDatabase_Impl.whjgU();
        Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            ArrayList arrayList = new ArrayList(yzolvGg.getCount());
            while (yzolvGg.moveToNext()) {
                arrayList.add(yzolvGg.isNull(0) ? null : yzolvGg.getString(0));
            }
            return arrayList;
        } finally {
            yzolvGg.close();
            ezDzCv6.ul9uLJUM();
        }
    }

    public b91 VqSO4Lt(int i) {
        List list = (List) this.AAWjF6fH;
        if (i < 0 || i >= list.size()) {
            int size = list.size();
            Analytics_xd5R7wH.pCMOplmOO(x81uH1X.pCMOplmOO(i, size, "Invalid index ", " for keyset Ads_of size ", new StringBuilder(String.valueOf(i).length() + 34 + String.valueOf(size).length())));
            return null;
        }
        b91 b91Var = (b91) list.get(i);
        if (!LjzdkTaiR(b91Var.UgSSdblux)) {
            Analytics_xd5R7wH.UgSSdblux(x81uH1X.LyrUgTu(new StringBuilder(String.valueOf(i).length() + 42), "Keyset-Entry at position ", i, " has wrong status"));
            return null;
        }
        if (!b91Var.l844Z) {
            return (b91) list.get(i);
        }
        Analytics_xd5R7wH.UgSSdblux(x81uH1X.LyrUgTu(new StringBuilder(String.valueOf(i).length() + 48), "Keyset-Entry at position ", i, " didn't parse correctly"));
        return null;
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        switch (this.ADIKda) {
            case 22:
                try {
                    mn mnVar = (mn) this.QVd7WzeM;
                    Ads_q90 wDcZsq = PoseTrack_qaKvrPKX.wDcZsq(th);
                    mnVar.YaynioL8(new b5(PoseTrack_m6rBuRHqC.Nz1TwXGk(th.getMessage()) ? wDcZsq.AAWjF6fH : th.getMessage(), wDcZsq.ADIKda));
                    break;
                } catch (RemoteException unused) {
                    s90.whjgU();
                    return;
                }
            default:
                ((yo0) ((t1) this.QVd7WzeM).LyrUgTu).ezDzCv6.jjkMY231E(new MediaCodec_khwFzL((vo0) this.AAWjF6fH, 24, th));
                break;
        }
    }

    @Override // defpackage.hNSQ3YVwM
    public Object ezDzCv6() {
        switch (this.ADIKda) {
            case 14:
                nhEnV nhenv = (nhEnV) this.AAWjF6fH;
                List list = (List) this.QVd7WzeM;
                HashMap hashMap = new HashMap();
                for (AydeUOdMD aydeUOdMD : nhenv.ezDzCv6.values()) {
                    String str = (String) aydeUOdMD.ezDzCv6.ul9uLJUM;
                    if (list.contains(str)) {
                        AydeUOdMD aydeUOdMD2 = (AydeUOdMD) hashMap.get(str);
                        if ((aydeUOdMD2 == null ? -1 : aydeUOdMD2.f6rOkeW) < aydeUOdMD.f6rOkeW) {
                            hashMap.put(str, aydeUOdMD);
                        }
                    }
                }
                return hashMap;
            default:
                Object ezDzCv6 = ((VEpzW) this.AAWjF6fH).ezDzCv6();
                Context context = ((xPgZWIjS) ((UI_uv0) this.QVd7WzeM).AAWjF6fH).AAWjF6fH;
                cqCa4kJ cqca4kj = (cqCa4kJ) ezDzCv6;
                EffectDef_naDfNLY.whjgU(context.getPackageManager(), new ComponentName(context.getPackageName(), "com.google.android.play.core.assetpacks.AssetPackExtractionService"));
                EffectDef_naDfNLY.whjgU(context.getPackageManager(), new ComponentName(context.getPackageName(), "com.google.android.play.core.assetpacks.ExtractionForegroundService"));
                EffectDef_L2rF0s4.qLct9R1Ik(cqca4kj);
                return cqca4kj;
        }
    }

    @Override // defpackage.LpfG0
    public Object f6rOkeW(Object obj) {
        return ((dLG4I) this.QVd7WzeM).invoke(obj);
    }

    @Override // defpackage.LpfG0
    public Object l844Z(na0xY48 na0xy48, Object obj) {
        return ((HZG6iE9) this.AAWjF6fH).invoke(na0xy48, obj);
    }

    @Override // defpackage.zt
    public /* synthetic */ void pCMOplmOO(int i, String str, String str2, boolean Ads_z) {
        UI_n60 n60Var = (UI_n60) this.AAWjF6fH;
        Map map = (Map) this.QVd7WzeM;
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "validatorHtmlLoaded");
        hashMap.put("id", (String) map.get("id"));
        n60Var.whjgU.ul9uLJUM(hashMap);
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        Bundle bundle;
        switch (this.ADIKda) {
            case 22:
                mn mnVar = (mn) this.QVd7WzeM;
                pn pnVar = (pn) this.AAWjF6fH;
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                try {
                    qc qcVar = PoseTrack_tc.oBrRiE0vj;
                    g5 g5Var = g5.l844Z;
                    if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        mnVar.oBrRiE0vj(parcelFileDescriptor);
                        break;
                    } else {
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Oniv55y)).booleanValue() && (bundle = pnVar.O6GpiiET) != null) {
                            h32.YjE2wtb2.QVd7WzeM.getClass();
                            bundle.putLong("binder-call-start", System.currentTimeMillis());
                        }
                        mnVar.IBQujCqNK(parcelFileDescriptor, pnVar);
                        break;
                    }
                } catch (RemoteException unused) {
                    s90.whjgU();
                    return;
                }
                break;
            default:
                ((yo0) ((t1) this.QVd7WzeM).LyrUgTu).ezDzCv6.jjkMY231E(new z30(6, (vo0) this.AAWjF6fH));
                break;
        }
    }

    @Override // defpackage.t90
    public d32 rj2oTU(String str) {
        oj0 oj0Var = UI_d22.ETXmI;
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        new zh((Context) this.AAWjF6fH, (String) this.QVd7WzeM, str, null).UJwlhs();
        return d32.ADIKda;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 26:
                try {
                    hh1 wZgCypW = wZgCypW();
                    int i = m91.f6rOkeW;
                    ih1 nccOKIk2y = lh1.nccOKIk2y();
                    int nccOKIk2y2 = wZgCypW.nccOKIk2y();
                    nccOKIk2y.whjgU();
                    ((lh1) nccOKIk2y.AAWjF6fH).efpUr(nccOKIk2y2);
                    for (gh1 gh1Var : wZgCypW.efpUr()) {
                        jh1 nccOKIk2y3 = kh1.nccOKIk2y();
                        String nccOKIk2y4 = gh1Var.nccOKIk2y().nccOKIk2y();
                        nccOKIk2y3.whjgU();
                        ((kh1) nccOKIk2y3.AAWjF6fH).efpUr(nccOKIk2y4);
                        int JDp16 = gh1Var.JDp16();
                        nccOKIk2y3.whjgU();
                        ((kh1) nccOKIk2y3.AAWjF6fH).YjE2wtb2(JDp16);
                        int rDKpR1 = gh1Var.rDKpR1();
                        nccOKIk2y3.whjgU();
                        ((kh1) nccOKIk2y3.AAWjF6fH).wDcZsq(rDKpR1);
                        int efpUr = gh1Var.efpUr();
                        nccOKIk2y3.whjgU();
                        ((kh1) nccOKIk2y3.AAWjF6fH).wG8XtF(efpUr);
                        kh1 kh1Var = (kh1) nccOKIk2y3.ezDzCv6();
                        nccOKIk2y.whjgU();
                        ((lh1) nccOKIk2y.AAWjF6fH).wG8XtF(kh1Var);
                    }
                    return ((lh1) nccOKIk2y.ezDzCv6()).toString();
                } catch (GeneralSecurityException e) {
                    throw new IllegalArgumentException("Cannot get keyset info: key cannot be serialized", e);
                }
            default:
                return super.toString();
        }
    }

    @Override // defpackage.Nhu5dH
    /* renamed from: ul9uLJUM, reason: collision with other method in class */
    public void mo306ul9uLJUM() {
        byte[] bArr = to0.whjgU;
        int length = bArr.length;
        ((xi0) this.QVd7WzeM).nccOKIk2y(0, bArr);
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            String canonicalName = ((Ads_ek) this.QVd7WzeM).ADIKda.getClass().getCanonicalName();
            int i = kyvkgun.AAWjF6fH;
            String str = (String) kyvkgun.QVd7WzeM;
            String str2 = (String) kyvkgun.ETXmI;
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 43 + String.valueOf(i).length() + 17 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
            sb.append(canonicalName);
            sb.append("failed to loaded mediation ad: ErrorCode = ");
            sb.append(i);
            sb.append(". ErrorMessage = ");
            sb.append(str);
            sb.append(". ErrorDomain = ");
            sb.append(str2);
            s90.ezDzCv6(sb.toString());
            uj ujVar = (uj) this.AAWjF6fH;
            ujVar.aAVitH(kyvkgun.UgSSdblux());
            ujVar.LhNpRwR(i, str);
            ujVar.JYycKj(i);
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public hh1 wZgCypW() {
        List<b91> list = (List) this.AAWjF6fH;
        eh1 JDp16 = hh1.JDp16();
        for (b91 b91Var : list) {
            EffectDef_L2rF0s4 l2rF0s4 = b91Var.f6rOkeW;
            int i = b91Var.ezDzCv6;
            int i2 = b91Var.UgSSdblux;
            h91 h91Var = (h91) (h91.class.equals(h91.class) ? h91.class.cast(EffectDef_kpF3wsvz.kYyJL6z) : (!h91.class.equals(Graphics_k91.class) || ((AtomicBoolean) dc1.f6rOkeW.AAWjF6fH).get()) ? null : h91.class.cast(new Graphics_k91(0)));
            if (h91Var == null) {
                Analytics_BvM6dqV.QVd7WzeM("Passed in configuration cannot be used to parse and serialize proto keysets.");
                return null;
            }
            Graphics_VfGLH9F UgSSdblux = h91Var.UgSSdblux(l2rF0s4);
            Integer HyZdy = l2rF0s4.HyZdy();
            if (HyZdy != null && HyZdy.intValue() != i) {
                Analytics_BvM6dqV.QVd7WzeM("Wrong ID set for key with ID requirement");
                return null;
            }
            fh1 wG8XtF = gh1.wG8XtF();
            zg1 wG8XtF2 = ah1.wG8XtF();
            String str = (String) UgSSdblux.AAWjF6fH;
            wG8XtF2.whjgU();
            ((ah1) wG8XtF2.AAWjF6fH).wDcZsq(str);
            pm1 pm1Var = (pm1) UgSSdblux.QVd7WzeM;
            wG8XtF2.whjgU();
            ((ah1) wG8XtF2.AAWjF6fH).JDp16(pm1Var);
            int udFZ2CUi = EffectDef_sTjtLM2WD.udFZ2CUi((f91) UgSSdblux.ETXmI);
            wG8XtF2.whjgU();
            ((ah1) wG8XtF2.AAWjF6fH).lfEweIeJ(udFZ2CUi);
            wG8XtF.whjgU();
            ((gh1) wG8XtF.AAWjF6fH).YjE2wtb2((ah1) wG8XtF2.ezDzCv6());
            wG8XtF.whjgU();
            ((gh1) wG8XtF.AAWjF6fH).lfEweIeJ(i2);
            wG8XtF.whjgU();
            ((gh1) wG8XtF.AAWjF6fH).wDcZsq(i);
            int VIhQS3 = EffectDef_sTjtLM2WD.VIhQS3((g91) UgSSdblux.yzolvGg);
            wG8XtF.whjgU();
            ((gh1) wG8XtF.AAWjF6fH).j8bBm6Bc(VIhQS3);
            gh1 gh1Var = (gh1) wG8XtF.ezDzCv6();
            JDp16.whjgU();
            ((hh1) JDp16.AAWjF6fH).lfEweIeJ(gh1Var);
            if (b91Var.ul9uLJUM) {
                JDp16.whjgU();
                ((hh1) JDp16.AAWjF6fH).rDKpR1(i);
            }
        }
        return (hh1) JDp16.ezDzCv6();
    }

    @Override // defpackage.qe1
    public byte[] whjgU(int i, byte[] bArr) {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
        }
        Provider provider = (Provider) this.QVd7WzeM;
        SecretKeySpec secretKeySpec = (SecretKeySpec) this.AAWjF6fH;
        Mac mac = Mac.getInstance("AESCMAC", provider);
        mac.init(secretKeySpec);
        byte[] doFinal = mac.doFinal(bArr);
        return i == doFinal.length ? doFinal : Arrays.copyOf(doFinal, i);
    }

    public void yzolvGg(int i, long j) {
        HashMap hashMap = (HashMap) this.AAWjF6fH;
        HashMap hashMap2 = (HashMap) this.QVd7WzeM;
        nbqLHb nbqlhb = (nbqLHb) hashMap2.get(Integer.valueOf(i));
        if (nbqlhb != null) {
            long j2 = nbqlhb.f6rOkeW;
            Integer num = (Integer) hashMap.get(Long.valueOf(j2));
            if (num != null && num.intValue() == i) {
                hashMap.remove(Long.valueOf(j2));
            }
        }
        hashMap.put(Long.valueOf(j), Integer.valueOf(i));
        hashMap2.put(Integer.valueOf(i), new nbqLHb(j));
    }

    @Override // defpackage.r40
    public zm0 ul9uLJUM() {
        return (zm0) this.QVd7WzeM;
    }

    public /* synthetic */ WorkMgr_kKz4q(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    public /* synthetic */ WorkMgr_kKz4q(Object obj, Object obj2, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj;
    }

    public /* synthetic */ WorkMgr_kKz4q(ImoVNI imoVNI) {
        this.ADIKda = 16;
        this.QVd7WzeM = imoVNI;
    }

    public WorkMgr_kKz4q(bd bdVar) {
        this.ADIKda = 18;
        this.QVd7WzeM = bdVar;
        this.AAWjF6fH = new HashMap();
    }

    public /* synthetic */ WorkMgr_kKz4q(sn0 sn0Var) {
        this.ADIKda = 17;
        this.AAWjF6fH = sn0Var;
        this.QVd7WzeM = new xi0();
    }

    public WorkMgr_kKz4q(byte[] bArr, Provider provider) {
        this.ADIKda = 27;
        if (PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
            this.AAWjF6fH = new SecretKeySpec(bArr, "AES");
            this.QVd7WzeM = provider;
        } else {
            Analytics_BvM6dqV.QVd7WzeM("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module Net_is not available");
            throw null;
        }
    }

    public WorkMgr_kKz4q(gXtF9NEM gxtf9nem) {
        this.ADIKda = 13;
        this.AAWjF6fH = gxtf9nem;
        this.QVd7WzeM = new JgN65q(2, this);
    }

    public /* synthetic */ WorkMgr_kKz4q(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
    }

    public WorkMgr_kKz4q(WorkDatabase_Impl workDatabase_Impl) {
        this.ADIKda = 0;
        this.AAWjF6fH = workDatabase_Impl;
        this.QVd7WzeM = new WorkMgr_SxV8nZO(workDatabase_Impl, 0);
    }

    public WorkMgr_kKz4q(hZLQl867K[] hzlql867kArr) {
        this.ADIKda = 7;
        this.AAWjF6fH = hzlql867kArr;
        this.QVd7WzeM = new Analytics_js1(28);
    }

    public WorkMgr_kKz4q(Ads_VXsn68o vXsn68o) {
        this.ADIKda = 1;
        this.AAWjF6fH = vXsn68o;
        this.QVd7WzeM = ETXmI;
    }

    public WorkMgr_kKz4q(Graphics_hsVucIx hsvucix) {
        this.ADIKda = 4;
        this.AAWjF6fH = hsvucix;
        UI_AcNHaVO acNHaVO = new UI_AcNHaVO(hsvucix);
        this.QVd7WzeM = acNHaVO;
        hsvucix.addTextChangedListener(acNHaVO);
        if (iyeUN24F.whjgU == null) {
            synchronized (iyeUN24F.f6rOkeW) {
                try {
                    if (iyeUN24F.whjgU == null) {
                        iyeUN24F iyeun24f = new iyeUN24F();
                        try {
                            iyeUN24F.ezDzCv6 = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, iyeUN24F.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        iyeUN24F.whjgU = iyeun24f;
                    }
                } finally {
                }
            }
        }
        hsvucix.setEditableFactory(iyeUN24F.whjgU);
    }
}
