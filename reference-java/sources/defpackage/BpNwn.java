package defpackage;

import java.Ads_io.Serializable;
import java.lang.annotation.Annotation;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class BpNwn {
    public Object HFMOOd6dn;
    public final Object UgSSdblux;
    public final Object ezDzCv6;
    public boolean f6rOkeW;
    public Object l844Z;
    public Object pCMOplmOO;
    public final Serializable ul9uLJUM;
    public final Object whjgU;

    public BpNwn(GLRender_NOXDWhz nOXDWhz, BIDjF bIDjF, mD2eyLa0 md2eyla0, BpNwn[] bpNwnArr) {
        nOXDWhz.getClass();
        this.whjgU = nOXDWhz;
        this.ezDzCv6 = bIDjF;
        this.ul9uLJUM = md2eyla0;
        this.l844Z = bpNwnArr;
        this.UgSSdblux = bIDjF.f6rOkeW;
        int ordinal = md2eyla0.ordinal();
        if (bpNwnArr != null) {
            BpNwn bpNwn = bpNwnArr[ordinal];
            if (bpNwn == null && bpNwn == this) {
                return;
            }
            bpNwnArr[ordinal] = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ywhgh K9OlLG(aUIWPV auiwpv) {
        ywhgh ywhghVar = null;
        ju7kUcQ nccOKIk2y = EffectDef_swMCD5Wa.nccOKIk2y(new uzSc443m(new GLRender_N2FX9(13, auiwpv), 0 == true ? 1 : 0, 2));
        while (nccOKIk2y.hasNext()) {
            ywhgh ywhghVar2 = (ywhgh) nccOKIk2y.next();
            if (ywhghVar != null) {
                ywhghVar2 = ywhghVar.f6rOkeW(ywhghVar2);
            }
            ywhghVar = ywhghVar2;
        }
        return ywhghVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(BpNwn bpNwn, PoseTrack_J2kBrMUc2 j2kBrMUc2, ywhgh ywhghVar, float f, float f2, ZoQjxgQI zoQjxgQI) {
        gKG7st gkg7st;
        int i;
        DataModel_aPtHE apthe;
        float f3;
        PoseTrack_J2kBrMUc2 j2kBrMUc22;
        long ADIKda;
        bpNwn.getClass();
        if (zoQjxgQI instanceof gKG7st) {
            gkg7st = (gKG7st) zoQjxgQI;
            int i2 = gkg7st.LyrUgTu;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gkg7st.LyrUgTu = i2 - Integer.MIN_VALUE;
                gKG7st gkg7st2 = gkg7st;
                Object obj = gkg7st2.ETXmI;
                i = gkg7st2.LyrUgTu;
                Object obj2 = RHta768t.f6rOkeW;
                Object obj3 = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                    eyVXRY.ADIKda = ywhghVar;
                    bpNwn.VqSO4Lt(ywhghVar);
                    ywhgh K9OlLG = K9OlLG((aUIWPV) bpNwn.UgSSdblux);
                    if (K9OlLG != null) {
                        bpNwn.VqSO4Lt(K9OlLG);
                        eyVXRY.ADIKda = ((ywhgh) eyVXRY.ADIKda).f6rOkeW(K9OlLG);
                    }
                    DataModel_aPtHE apthe2 = new DataModel_aPtHE();
                    float HFMOOd6dn = j2kBrMUc2.HFMOOd6dn(j2kBrMUc2.l844Z(((ywhgh) eyVXRY.ADIKda).f6rOkeW));
                    apthe2.ADIKda = HFMOOd6dn;
                    if (!EffectDef_lr.AAWjF6fH(HFMOOd6dn)) {
                        DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                        eyVXRY2.ADIKda = EffectDef_ts0.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 30);
                        ONnj95W oNnj95W = new ONnj95W(apthe2, eyVXRY2, eyVXRY, f, bpNwn, f2, j2kBrMUc2, null);
                        gkg7st2.ADIKda = j2kBrMUc2;
                        gkg7st2.AAWjF6fH = apthe2;
                        gkg7st2.QVd7WzeM = f2;
                        gkg7st2.LyrUgTu = 1;
                        if (bpNwn.qLct9R1Ik(j2kBrMUc2, oNnj95W, gkg7st2) != obj3) {
                            apthe = apthe2;
                            f3 = f2;
                            j2kBrMUc22 = j2kBrMUc2;
                        }
                    }
                }
                if (i != 1) {
                    if (i == 2) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj2;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f3 = gkg7st2.QVd7WzeM;
                apthe = gkg7st2.AAWjF6fH;
                j2kBrMUc22 = gkg7st2.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                WorkMgr_UtE8I3HR0 utE8I3HR0 = (WorkMgr_UtE8I3HR0) bpNwn.pCMOplmOO;
                ADIKda = PoseTrack_m6rBuRHqC.ADIKda(((yhE6U) utE8I3HR0.AAWjF6fH).whjgU(Float.MAX_VALUE), ((yhE6U) utE8I3HR0.QVd7WzeM).whjgU(Float.MAX_VALUE));
                if (ADIKda == 0) {
                    float ul9uLJUM = j2kBrMUc22.ul9uLJUM(Math.signum(apthe.ADIKda)) * Math.min(Math.abs(apthe.ADIKda) / 100.0f, f3) * 1000.0f;
                    if (ul9uLJUM == TimelineKeyframeEngine.ezDzCv6) {
                        ADIKda = 0;
                    } else {
                        ADIKda = j2kBrMUc22.ul9uLJUM == m2OfPOg7.AAWjF6fH ? PoseTrack_m6rBuRHqC.ADIKda(ul9uLJUM, TimelineKeyframeEngine.ezDzCv6) : PoseTrack_m6rBuRHqC.ADIKda(TimelineKeyframeEngine.ezDzCv6, ul9uLJUM);
                    }
                }
                kd8oJ kd8oj = (kd8oJ) bpNwn.ul9uLJUM;
                gkg7st2.ADIKda = null;
                gkg7st2.AAWjF6fH = null;
                gkg7st2.LyrUgTu = 2;
                PoseTrack_LdR6VJ ldR6VJ = (PoseTrack_LdR6VJ) kd8oj.ADIKda;
                EffectDef_kpF3wsvz.udFZ2CUi(ldR6VJ.IexGxNR.ezDzCv6(), null, null, new PoseTrack_cLhcjQNKX(ldR6VJ, ADIKda, null, 2), 3);
                return obj2 != obj3 ? obj3 : obj2;
            }
        }
        gkg7st = new gKG7st(bpNwn, zoQjxgQI);
        gKG7st gkg7st22 = gkg7st;
        Object obj4 = gkg7st22.ETXmI;
        i = gkg7st22.LyrUgTu;
        Object obj22 = RHta768t.f6rOkeW;
        Object obj32 = cHVQD.ADIKda;
        if (i != 0) {
        }
        WorkMgr_UtE8I3HR0 utE8I3HR02 = (WorkMgr_UtE8I3HR0) bpNwn.pCMOplmOO;
        ADIKda = PoseTrack_m6rBuRHqC.ADIKda(((yhE6U) utE8I3HR02.AAWjF6fH).whjgU(Float.MAX_VALUE), ((yhE6U) utE8I3HR02.QVd7WzeM).whjgU(Float.MAX_VALUE));
        if (ADIKda == 0) {
        }
        kd8oJ kd8oj2 = (kd8oJ) bpNwn.ul9uLJUM;
        gkg7st22.ADIKda = null;
        gkg7st22.AAWjF6fH = null;
        gkg7st22.LyrUgTu = 2;
        PoseTrack_LdR6VJ ldR6VJ2 = (PoseTrack_LdR6VJ) kd8oj2.ADIKda;
        EffectDef_kpF3wsvz.udFZ2CUi(ldR6VJ2.IexGxNR.ezDzCv6(), null, null, new PoseTrack_cLhcjQNKX(ldR6VJ2, ADIKda, null, 2), 3);
        if (obj22 != obj32) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object whjgU(BpNwn bpNwn, DataModel_EyVXRY eyVXRY, DataModel_aPtHE apthe, PoseTrack_J2kBrMUc2 j2kBrMUc2, DataModel_EyVXRY eyVXRY2, long j, ZoQjxgQI zoQjxgQI) {
        rp9d8 rp9d8Var;
        int i;
        DataModel_aPtHE apthe2;
        PoseTrack_J2kBrMUc2 j2kBrMUc22;
        DataModel_EyVXRY eyVXRY3;
        ywhgh ywhghVar;
        boolean Ads_z;
        if (zoQjxgQI instanceof rp9d8) {
            rp9d8Var = (rp9d8) zoQjxgQI;
            int i2 = rp9d8Var.wZgCypW;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rp9d8Var.wZgCypW = i2 - Integer.MIN_VALUE;
                Object obj = rp9d8Var.LyrUgTu;
                i = rp9d8Var.wZgCypW;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (j < 0) {
                        return Boolean.FALSE;
                    }
                    WorkMgr_EZX81a eZX81a = new WorkMgr_EZX81a(bpNwn, skjdi, 14);
                    rp9d8Var.ADIKda = bpNwn;
                    rp9d8Var.AAWjF6fH = eyVXRY;
                    rp9d8Var.QVd7WzeM = apthe;
                    rp9d8Var.ETXmI = j2kBrMUc2;
                    rp9d8Var.yzolvGg = eyVXRY2;
                    rp9d8Var.wZgCypW = 1;
                    obj = UI_s6jImW7A.O6GpiiET(j, eZX81a, rp9d8Var);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                    apthe2 = apthe;
                    j2kBrMUc22 = j2kBrMUc2;
                    eyVXRY3 = eyVXRY2;
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    DataModel_EyVXRY eyVXRY4 = rp9d8Var.yzolvGg;
                    PoseTrack_J2kBrMUc2 j2kBrMUc23 = rp9d8Var.ETXmI;
                    apthe2 = rp9d8Var.QVd7WzeM;
                    DataModel_EyVXRY eyVXRY5 = rp9d8Var.AAWjF6fH;
                    BpNwn bpNwn2 = rp9d8Var.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    eyVXRY3 = eyVXRY4;
                    j2kBrMUc22 = j2kBrMUc23;
                    eyVXRY = eyVXRY5;
                    bpNwn = bpNwn2;
                }
                ywhghVar = (ywhgh) obj;
                if (ywhghVar == null) {
                    boolean z2 = ((ywhgh) eyVXRY.ADIKda).ezDzCv6;
                    long j2 = ywhghVar.f6rOkeW;
                    eyVXRY.ADIKda = new ywhgh(j2, ywhghVar.whjgU, z2);
                    apthe2.ADIKda = j2kBrMUc22.HFMOOd6dn(j2kBrMUc22.l844Z(j2));
                    eyVXRY3.ADIKda = EffectDef_ts0.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 30);
                    bpNwn.VqSO4Lt(ywhghVar);
                    Ads_z = !EffectDef_lr.AAWjF6fH(apthe2.ADIKda);
                } else {
                    Ads_z = false;
                }
                return Boolean.valueOf(Ads_z);
            }
        }
        rp9d8Var = new rp9d8(zoQjxgQI);
        Object obj2 = rp9d8Var.LyrUgTu;
        i = rp9d8Var.wZgCypW;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        ywhghVar = (ywhgh) obj2;
        if (ywhghVar == null) {
        }
        return Boolean.valueOf(Ads_z);
    }

    public void AAWjF6fH(f84bunf f84bunfVar, int i, mcuUQ mcuuq, Object obj) {
        f84bunfVar.getClass();
        mcuuq.getClass();
        if (obj != null || ((ss89Nh) this.UgSSdblux).QVd7WzeM) {
            f84bunfVar.getClass();
            mcuuq.getClass();
            l844Z(f84bunfVar, i);
            if (mcuuq.ul9uLJUM().ezDzCv6()) {
                ETXmI(mcuuq, obj);
            } else if (obj == null) {
                ADIKda();
            } else {
                ETXmI(mcuuq, obj);
            }
        }
    }

    public void ADIKda() {
        GLRender_NOXDWhz nOXDWhz = (GLRender_NOXDWhz) this.whjgU;
        nOXDWhz.getClass();
        ((pv) nOXDWhz.AAWjF6fH).ADIKda("null");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ETXmI(mcuUQ mcuuq, Object obj) {
        String str;
        mcuuq.getClass();
        ss89Nh ss89nh = ((BIDjF) this.ezDzCv6).f6rOkeW;
        ss89nh.getClass();
        int ordinal = ((FvSUJk) ss89nh.LyrUgTu).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                EffectDef_t4HKSl2w l844Z = mcuuq.ul9uLJUM().l844Z();
                if (EffectDef_kpF3wsvz.efpUr(l844Z, nFoYqD.l844Z) || EffectDef_kpF3wsvz.efpUr(l844Z, nFoYqD.pCMOplmOO)) {
                    f84bunf ul9uLJUM = mcuuq.ul9uLJUM();
                    ul9uLJUM.getClass();
                    Iterator it = ul9uLJUM.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) ss89nh.yzolvGg;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof mmF7H) {
                            str = ((mmF7H) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String f6rOkeW = mcuuq.ul9uLJUM().f6rOkeW();
                        this.HFMOOd6dn = str;
                        this.pCMOplmOO = f6rOkeW;
                    }
                    mcuuq.whjgU(this, obj);
                }
            } else if (ordinal != 2) {
                Analytics_hLre3N.ADIKda();
                return;
            }
        }
        str = null;
        if (str != null) {
        }
        mcuuq.whjgU(this, obj);
    }

    public void HFMOOd6dn(long j) {
        if (this.f6rOkeW) {
            yzolvGg(String.valueOf(j));
        } else {
            ((pv) ((GLRender_NOXDWhz) this.whjgU).AAWjF6fH).ADIKda(String.valueOf(j));
        }
    }

    public void LyrUgTu(f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        mD2eyLa0 md2eyla0 = (mD2eyLa0) this.ul9uLJUM;
        GLRender_NOXDWhz nOXDWhz = (GLRender_NOXDWhz) this.whjgU;
        nOXDWhz.getClass();
        nOXDWhz.ADIKda = false;
        nOXDWhz.ETXmI(md2eyla0.AAWjF6fH);
    }

    public void QVd7WzeM(f84bunf f84bunfVar, int i, mcuUQ mcuuq, Object obj) {
        f84bunfVar.getClass();
        mcuuq.getClass();
        l844Z(f84bunfVar, i);
        ETXmI(mcuuq, obj);
    }

    public void UgSSdblux(int i) {
        if (this.f6rOkeW) {
            yzolvGg(String.valueOf(i));
        } else {
            ((pv) ((GLRender_NOXDWhz) this.whjgU).AAWjF6fH).ADIKda(String.valueOf(i));
        }
    }

    public void VqSO4Lt(ywhgh ywhghVar) {
        WorkMgr_UtE8I3HR0 utE8I3HR0 = (WorkMgr_UtE8I3HR0) this.pCMOplmOO;
        long j = ywhghVar.whjgU;
        long j2 = ywhghVar.f6rOkeW;
        ((yhE6U) utE8I3HR0.AAWjF6fH).f6rOkeW(j, Float.intBitsToFloat((int) (j2 >> 32)));
        ((yhE6U) utE8I3HR0.QVd7WzeM).f6rOkeW(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public BpNwn ezDzCv6(f84bunf f84bunfVar) {
        BpNwn bpNwn;
        BpNwn[] bpNwnArr = (BpNwn[]) this.l844Z;
        f84bunfVar.getClass();
        BIDjF bIDjF = (BIDjF) this.ezDzCv6;
        mD2eyLa0 LjzdkTaiR = PoseTrack_qaKvrPKX.LjzdkTaiR(bIDjF, f84bunfVar);
        char c = LjzdkTaiR.ADIKda;
        GLRender_NOXDWhz nOXDWhz = (GLRender_NOXDWhz) this.whjgU;
        nOXDWhz.ETXmI(c);
        nOXDWhz.ADIKda = true;
        String str = (String) this.HFMOOd6dn;
        if (str != null) {
            String str2 = (String) this.pCMOplmOO;
            if (str2 == null) {
                str2 = f84bunfVar.f6rOkeW();
            }
            nOXDWhz.QVd7WzeM();
            nOXDWhz.yzolvGg(str);
            nOXDWhz.ETXmI(':');
            yzolvGg(str2);
            this.HFMOOd6dn = null;
            this.pCMOplmOO = null;
        }
        return ((mD2eyLa0) this.ul9uLJUM) == LjzdkTaiR ? this : (bpNwnArr == null || (bpNwn = bpNwnArr[LjzdkTaiR.ordinal()]) == null) ? new BpNwn(nOXDWhz, bIDjF, LjzdkTaiR, bpNwnArr) : bpNwn;
    }

    public void l844Z(f84bunf f84bunfVar, int i) {
        GLRender_NOXDWhz nOXDWhz = (GLRender_NOXDWhz) this.whjgU;
        f84bunfVar.getClass();
        int ordinal = ((mD2eyLa0) this.ul9uLJUM).ordinal();
        boolean Ads_z = true;
        if (ordinal == 1) {
            if (!nOXDWhz.ADIKda) {
                nOXDWhz.ETXmI(',');
            }
            nOXDWhz.QVd7WzeM();
            return;
        }
        if (ordinal == 2) {
            if (nOXDWhz.ADIKda) {
                this.f6rOkeW = true;
                nOXDWhz.QVd7WzeM();
                return;
            }
            if (i % 2 == 0) {
                nOXDWhz.ETXmI(',');
                nOXDWhz.QVd7WzeM();
            } else {
                nOXDWhz.ETXmI(':');
                nOXDWhz.VqSO4Lt();
                Ads_z = false;
            }
            this.f6rOkeW = Ads_z;
            return;
        }
        if (ordinal != 3) {
            if (!nOXDWhz.ADIKda) {
                nOXDWhz.ETXmI(',');
            }
            nOXDWhz.QVd7WzeM();
            Timeline_lw0.NypfFTf((BIDjF) this.ezDzCv6, f84bunfVar);
            yzolvGg(f84bunfVar.HFMOOd6dn(i));
            nOXDWhz.ETXmI(':');
            nOXDWhz.VqSO4Lt();
            return;
        }
        if (i == 0) {
            this.f6rOkeW = true;
        }
        if (i == 1) {
            nOXDWhz.ETXmI(',');
            nOXDWhz.VqSO4Lt();
            this.f6rOkeW = false;
        }
    }

    public void pCMOplmOO(f84bunf f84bunfVar, int i, long j) {
        f84bunfVar.getClass();
        l844Z(f84bunfVar, i);
        HFMOOd6dn(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object qLct9R1Ik(PoseTrack_J2kBrMUc2 j2kBrMUc2, ONnj95W oNnj95W, ZoQjxgQI zoQjxgQI) {
        fxpfwYE55 fxpfwye55;
        int i;
        if (zoQjxgQI instanceof fxpfwYE55) {
            fxpfwye55 = (fxpfwYE55) zoQjxgQI;
            int i2 = fxpfwye55.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fxpfwye55.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = fxpfwye55.ADIKda;
                i = fxpfwye55.QVd7WzeM;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.f6rOkeW = true;
                    Graphics_cGuGna cgugna = new Graphics_cGuGna(j2kBrMUc2, oNnj95W, skjdi, 4);
                    fxpfwye55.QVd7WzeM = 1;
                    sIYlFu12H siylfu12h = new sIYlFu12H(fxpfwye55, fxpfwye55.getContext());
                    Object YjE2wtb2 = EffectDef_b7.YjE2wtb2(siylfu12h, siylfu12h, cgugna);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (YjE2wtb2 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                this.f6rOkeW = false;
                return RHta768t.f6rOkeW;
            }
        }
        fxpfwye55 = new fxpfwYE55(this, zoQjxgQI);
        Object obj2 = fxpfwye55.ADIKda;
        i = fxpfwye55.QVd7WzeM;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        this.f6rOkeW = false;
        return RHta768t.f6rOkeW;
    }

    public float ul9uLJUM(UI_bo0vakW6 bo0vakw6, float f) {
        PoseTrack_J2kBrMUc2 j2kBrMUc2 = (PoseTrack_J2kBrMUc2) this.whjgU;
        long pCMOplmOO = j2kBrMUc2.pCMOplmOO(j2kBrMUc2.ul9uLJUM(f));
        PoseTrack_J2kBrMUc2 j2kBrMUc22 = bo0vakw6.f6rOkeW;
        return j2kBrMUc2.HFMOOd6dn(j2kBrMUc2.l844Z(j2kBrMUc22.ezDzCv6(j2kBrMUc22.QVd7WzeM, pCMOplmOO, 1)));
    }

    public boolean wZgCypW(f84bunf f84bunfVar) {
        ((ss89Nh) this.UgSSdblux).getClass();
        return false;
    }

    public void yzolvGg(String str) {
        str.getClass();
        ((GLRender_NOXDWhz) this.whjgU).yzolvGg(str);
    }

    public BpNwn(PoseTrack_J2kBrMUc2 j2kBrMUc2, WorkMgr_ODfsaj oDfsaj, kd8oJ kd8oj, RIs4oPKOG rIs4oPKOG) {
        this.whjgU = j2kBrMUc2;
        this.ezDzCv6 = oDfsaj;
        this.ul9uLJUM = kd8oj;
        this.l844Z = rIs4oPKOG;
        this.UgSSdblux = EffectDef_kpF3wsvz.whjgU(Integer.MAX_VALUE, 6, null);
        this.pCMOplmOO = new WorkMgr_UtE8I3HR0(7);
    }
}
