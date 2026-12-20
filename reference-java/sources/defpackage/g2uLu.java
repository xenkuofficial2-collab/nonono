package defpackage;

import android.view.textclassifier.TextClassifier;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class g2uLu extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public /* synthetic */ Object LyrUgTu;
    public long QVd7WzeM;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ g2uLu(Object obj, long j, Object obj2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.LyrUgTu = obj;
        this.QVd7WzeM = j;
        this.ETXmI = obj2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.ETXmI;
        switch (i) {
            case 0:
                return new g2uLu((PoseTrack_uuDgVx) this.LyrUgTu, this.QVd7WzeM, (fz3a4) obj2, skjdi, 0);
            case 1:
                return new g2uLu((iFEmFFnd6) this.LyrUgTu, this.QVd7WzeM, (fz3a4) obj2, skjdi, 1);
            case 2:
                g2uLu g2ulu = new g2uLu((BRbRmh4) obj2, skjdi);
                g2ulu.LyrUgTu = obj;
                return g2ulu;
            case 3:
                g2uLu g2ulu2 = new g2uLu((J6Ksu1) this.LyrUgTu, (CharSequence) obj2, this.QVd7WzeM, skjdi, 3);
                g2ulu2.yzolvGg = obj;
                return g2ulu2;
            case 4:
                return new g2uLu((Graphics_uIY5Upc) this.LyrUgTu, (String) obj2, this.QVd7WzeM, skjdi, 4);
            case 5:
                g2uLu g2ulu3 = new g2uLu((PoseTrack_J2kBrMUc2) this.LyrUgTu, this.QVd7WzeM, (DataModel_aPtHE) obj2, skjdi, 5);
                g2ulu3.yzolvGg = obj;
                return g2ulu3;
            default:
                return new g2uLu((bcOBOeMNL) this.LyrUgTu, this.QVd7WzeM, (fz3a4) obj2, skjdi, 6);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((g2uLu) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((g2uLu) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 2:
                return ((g2uLu) create((DataModel_yluye) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 3:
                return ((g2uLu) create((TextClassifier) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 4:
                return ((g2uLu) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 5:
                return ((g2uLu) create((UI_bo0vakW6) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((g2uLu) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0257, code lost:
    
        if (defpackage.EffectDef_gFtJR2g0.LjzdkTaiR(r0, r25) == r8) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02ac, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(r9, r25) == r8) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004f, code lost:
    
        if (r5.f6rOkeW(r9, r25) == r8) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Vn6PGL vn6PGL;
        RGoCLKT rGoCLKT;
        List list;
        long j;
        long j2;
        DataModel_EyVXRY eyVXRY;
        Long l;
        bcOBOeMNL bcoboemnl;
        Vn6PGL vn6PGL2;
        Vn6PGL vn6PGL3;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj2 = this.ETXmI;
        Object obj3 = null;
        switch (i) {
            case 0:
                PoseTrack_uuDgVx uudgvx = (PoseTrack_uuDgVx) this.LyrUgTu;
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (uudgvx.eqTAAq9U7()) {
                        long j3 = eLDVFXS.f6rOkeW;
                        this.AAWjF6fH = 1;
                        break;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        vn6PGL = (Vn6PGL) this.yzolvGg;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        uudgvx.IexGxNR = vn6PGL;
                        return rHta768t;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Vn6PGL vn6PGL4 = new Vn6PGL(this.QVd7WzeM);
                this.yzolvGg = vn6PGL4;
                this.AAWjF6fH = 2;
                if (((fz3a4) obj2).f6rOkeW(vn6PGL4, this) != chvqd) {
                    vn6PGL = vn6PGL4;
                    uudgvx.IexGxNR = vn6PGL;
                    return rHta768t;
                }
                return chvqd;
            case 1:
                fz3a4 fz3a4Var = (fz3a4) obj2;
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    gmEdy1 gmedy1 = ((iFEmFFnd6) this.LyrUgTu).vnhhF08tq;
                    if (gmedy1 != null) {
                        this.AAWjF6fH = 1;
                        break;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                return rHta768t;
                            }
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        rGoCLKT = (RGoCLKT) this.yzolvGg;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        this.yzolvGg = null;
                        this.AAWjF6fH = 3;
                        if (fz3a4Var.f6rOkeW(rGoCLKT, this) != chvqd) {
                            return rHta768t;
                        }
                        return chvqd;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Vn6PGL vn6PGL5 = new Vn6PGL(this.QVd7WzeM);
                RGoCLKT rGoCLKT2 = new RGoCLKT(vn6PGL5);
                this.yzolvGg = rGoCLKT2;
                this.AAWjF6fH = 2;
                if (fz3a4Var.f6rOkeW(vn6PGL5, this) != chvqd) {
                    rGoCLKT = rGoCLKT2;
                    this.yzolvGg = null;
                    this.AAWjF6fH = 3;
                    if (fz3a4Var.f6rOkeW(rGoCLKT, this) != chvqd) {
                    }
                }
                return chvqd;
            case 2:
                DataModel_yluye yluyeVar = (DataModel_yluye) this.LyrUgTu;
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    long longValue = ((Number) yluyeVar.ADIKda).longValue();
                    List list2 = (List) yluyeVar.AAWjF6fH;
                    this.LyrUgTu = null;
                    this.yzolvGg = list2;
                    this.QVd7WzeM = longValue;
                    this.AAWjF6fH = 1;
                    if (EffectDef_vg0.nccOKIk2y(40L, this) == chvqd) {
                        return chvqd;
                    }
                    list = list2;
                    j = longValue;
                } else {
                    if (i4 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j4 = this.QVd7WzeM;
                    List list3 = (List) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j = j4;
                    list = list3;
                }
                ((BRbRmh4) obj2).UgSSdblux(list, j, false, System.nanoTime());
                return rHta768t;
            case 3:
                int i5 = this.AAWjF6fH;
                if (i5 != 0) {
                    if (i5 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                TextClassifier textClassifier = (TextClassifier) this.yzolvGg;
                long j5 = this.QVd7WzeM;
                this.AAWjF6fH = 1;
                return J6Ksu1.f6rOkeW((J6Ksu1) this.LyrUgTu, (CharSequence) obj2, j5, textClassifier, this) == chvqd ? chvqd : rHta768t;
            case 4:
                String str = (String) obj2;
                long j6 = this.QVd7WzeM;
                Graphics_uIY5Upc uiy5upc = (Graphics_uIY5Upc) this.LyrUgTu;
                LinkedHashMap linkedHashMap = uiy5upc.l844Z;
                int i6 = this.AAWjF6fH;
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (EffectDef_kpF3wsvz.efpUr(uiy5upc.whjgU, str) && (l = uiy5upc.ezDzCv6) != null && l.longValue() == j6 && linkedHashMap.containsKey(uiy5upc.ul9uLJUM)) {
                        Long l2 = uiy5upc.ul9uLJUM;
                        l2.getClass();
                        return l2;
                    }
                    if (EffectDef_kpF3wsvz.efpUr(uiy5upc.whjgU, str)) {
                        Set keySet = linkedHashMap.keySet();
                        keySet.getClass();
                        Iterator it = keySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                Long l3 = (Long) next;
                                l3.getClass();
                                j2 = 0;
                                long j7 = -l3.longValue();
                                long j8 = j7 / 1000;
                                if (j7 % 1000 != 0 && (j7 ^ 1000) < 0) {
                                    j8--;
                                }
                                if ((-j8) == j6) {
                                    obj3 = next;
                                }
                            } else {
                                j2 = 0;
                            }
                        }
                        Long l4 = (Long) obj3;
                        if (l4 != null) {
                            return new Long(l4.longValue());
                        }
                    } else {
                        j2 = 0;
                    }
                    DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                    String str2 = (String) obj2;
                    long j9 = this.QVd7WzeM;
                    long j10 = ((j9 - 1) * 1000) + 1;
                    if (j10 >= j2) {
                        j2 = j10;
                    }
                    PC0W88 pc0w88 = new PC0W88(uiy5upc, str2, j9, eyVXRY2, (Skjdi) null);
                    this.yzolvGg = eyVXRY2;
                    this.AAWjF6fH = 1;
                    if (uiy5upc.l844Z(str2, j2, (1000 * j9) + 2000000, pc0w88, this) == chvqd) {
                        return chvqd;
                    }
                    eyVXRY = eyVXRY2;
                } else {
                    if (i6 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eyVXRY = (DataModel_EyVXRY) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Long l5 = (Long) eyVXRY.ADIKda;
                if (l5 == null) {
                    throw new PTAhI();
                }
                long longValue2 = l5.longValue();
                uiy5upc.ezDzCv6 = new Long(j6);
                uiy5upc.ul9uLJUM = new Long(longValue2);
                return new Long(longValue2);
            case 5:
                PoseTrack_J2kBrMUc2 j2kBrMUc2 = (PoseTrack_J2kBrMUc2) this.LyrUgTu;
                int i7 = this.AAWjF6fH;
                if (i7 != 0) {
                    if (i7 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                UI_bo0vakW6 bo0vakw6 = (UI_bo0vakW6) this.yzolvGg;
                float HFMOOd6dn = j2kBrMUc2.HFMOOd6dn(this.QVd7WzeM);
                envckJ envckj = new envckJ(5, (DataModel_aPtHE) obj2, j2kBrMUc2, bo0vakw6);
                this.AAWjF6fH = 1;
                return EffectDef_L2rF0s4.v1apS(TimelineKeyframeEngine.ezDzCv6, HFMOOd6dn, null, envckj, this, 12) == chvqd ? chvqd : rHta768t;
            default:
                fz3a4 fz3a4Var2 = (fz3a4) obj2;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.LyrUgTu;
                int Ads_i8 = this.AAWjF6fH;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Vn6PGL vn6PGL6 = (Vn6PGL) bcoboemnl2.getValue();
                    if (vn6PGL6 != null) {
                        PHSQKfgDR pHSQKfgDR = new PHSQKfgDR(vn6PGL6);
                        if (fz3a4Var2 != null) {
                            this.yzolvGg = bcoboemnl2;
                            this.AAWjF6fH = 1;
                            break;
                        }
                        bcoboemnl = bcoboemnl2;
                    }
                    vn6PGL2 = new Vn6PGL(this.QVd7WzeM);
                    if (fz3a4Var2 != null) {
                        this.yzolvGg = vn6PGL2;
                        this.AAWjF6fH = 2;
                        if (fz3a4Var2.f6rOkeW(vn6PGL2, this) != chvqd) {
                            vn6PGL3 = vn6PGL2;
                            vn6PGL2 = vn6PGL3;
                        }
                        return chvqd;
                    }
                    bcoboemnl2.setValue(vn6PGL2);
                    return rHta768t;
                }
                if (Ads_i8 != 1) {
                    if (Ads_i8 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vn6PGL3 = (Vn6PGL) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    vn6PGL2 = vn6PGL3;
                    bcoboemnl2.setValue(vn6PGL2);
                    return rHta768t;
                }
                bcoboemnl = (bcOBOeMNL) this.yzolvGg;
                UI_s6jImW7A.rGxYDgGQl(obj);
                bcoboemnl.setValue(null);
                vn6PGL2 = new Vn6PGL(this.QVd7WzeM);
                if (fz3a4Var2 != null) {
                }
                bcoboemnl2.setValue(vn6PGL2);
                return rHta768t;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public g2uLu(BRbRmh4 bRbRmh4, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 2;
        this.ETXmI = bRbRmh4;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ g2uLu(Object obj, CharSequence charSequence, long j, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.LyrUgTu = obj;
        this.ETXmI = charSequence;
        this.QVd7WzeM = j;
    }
}
