package defpackage;

import android.content.Context;
import androidx.work.CoroutineWorker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class WorkMgr_AkL4EL2G4 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public /* synthetic */ Object ETXmI;
    public Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public WorkMgr_AkL4EL2G4(bcOBOeMNL bcoboemnl, ArrayList arrayList, dLG4I dlg4i, int i, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 28;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = arrayList;
        this.yzolvGg = dlg4i;
        this.AAWjF6fH = i;
    }

    private final Object ETXmI(Object obj) {
        Object obj2;
        UI_s6jImW7A.rGxYDgGQl(obj);
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.QVd7WzeM;
        List<Object> list = (List) bcoboemnl.getValue();
        ArrayList arrayList = (ArrayList) this.ETXmI;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (Object obj3 : list) {
            if (obj3 instanceof up247) {
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i);
                    i++;
                    if (EffectDef_kpF3wsvz.efpUr(((Fqod6) obj2).f6rOkeW, ((up247) obj3).f6rOkeW)) {
                        break;
                    }
                }
                Fqod6 fqod6 = (Fqod6) obj2;
                if (fqod6 != null) {
                    up247 up247Var = (up247) obj3;
                    Fqod6 fqod62 = EffectDef_kpF3wsvz.efpUr(fqod6.whjgU, up247Var.whjgU) ? null : fqod6;
                    if (fqod62 != null) {
                        obj3 = up247.whjgU(up247Var, null, fqod62.whjgU, null, null, 0, 0.0d, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, false, 0.0d, false, 32765);
                    }
                }
                obj3 = (up247) obj3;
            }
            arrayList2.add(obj3);
        }
        if (!arrayList2.equals((List) bcoboemnl.getValue())) {
            EffectDef_s4.wZgCypW((dLG4I) this.yzolvGg, this.AAWjF6fH, bcoboemnl, arrayList2);
        }
        return RHta768t.f6rOkeW;
    }

    private final Object QVd7WzeM(Object obj) {
        zmkw5BaB zmkw5bab = (zmkw5BaB) this.ETXmI;
        int i = this.AAWjF6fH;
        Skjdi skjdi = null;
        int i2 = 1;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
            Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
            Graphics_CmFSidgo cmFSidgo = new Graphics_CmFSidgo((String) this.yzolvGg, skjdi, i2);
            this.ETXmI = null;
            this.QVd7WzeM = zmkw5bab;
            this.AAWjF6fH = 1;
            obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, cmFSidgo, this);
            cHVQD chvqd = cHVQD.ADIKda;
            if (obj == chvqd) {
                return chvqd;
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zmkw5bab = (zmkw5BaB) this.QVd7WzeM;
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        zmkw5bab.setValue(obj);
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.yzolvGg;
        switch (i) {
            case 0:
                return new WorkMgr_AkL4EL2G4((fz3a4) this.QVd7WzeM, (Vn6PGL) this.ETXmI, (iFEmFFnd6) obj2, skjdi, 0);
            case 1:
                return new WorkMgr_AkL4EL2G4((HZG6iE9) this.QVd7WzeM, this.ETXmI, (umLoksz) obj2, skjdi, 1);
            case 2:
                WorkMgr_AkL4EL2G4 akL4EL2G4 = new WorkMgr_AkL4EL2G4((OeH2scV0n) this.ETXmI, (HZG6iE9) obj2, skjdi, 2);
                akL4EL2G4.QVd7WzeM = obj;
                return akL4EL2G4;
            case 3:
                WorkMgr_AkL4EL2G4 akL4EL2G42 = new WorkMgr_AkL4EL2G4((GDlMcAC) this.ETXmI, (WorkMgr_xPpWBp) obj2, skjdi, 3);
                akL4EL2G42.QVd7WzeM = obj;
                return akL4EL2G42;
            case 4:
                WorkMgr_AkL4EL2G4 akL4EL2G43 = new WorkMgr_AkL4EL2G4((vcdmTr) this.ETXmI, (WorkMgr_xPpWBp) obj2, skjdi, 4);
                akL4EL2G43.QVd7WzeM = obj;
                return akL4EL2G43;
            case 5:
                WorkMgr_AkL4EL2G4 akL4EL2G44 = new WorkMgr_AkL4EL2G4((makpzB) this.ETXmI, (bcOBOeMNL) obj2, skjdi, 5);
                akL4EL2G44.QVd7WzeM = obj;
                return akL4EL2G44;
            case 6:
                return new WorkMgr_AkL4EL2G4((bW8tfPp) this.ETXmI, (Y1pAmPwcu) obj2, skjdi, 6);
            case 7:
                return new WorkMgr_AkL4EL2G4((zLHhCh0Gf) this.QVd7WzeM, (S5IhT) this.ETXmI, (Ws0Rd) obj2, skjdi, 7);
            case 8:
                WorkMgr_AkL4EL2G4 akL4EL2G45 = new WorkMgr_AkL4EL2G4((YwNa7r) this.ETXmI, (VXViUb9b7) obj2, skjdi, 8);
                akL4EL2G45.QVd7WzeM = obj;
                return akL4EL2G45;
            case 9:
                return new WorkMgr_AkL4EL2G4((EkjNyEuO) this.ETXmI, (CoroutineWorker) obj2, skjdi, 9);
            case 10:
                WorkMgr_AkL4EL2G4 akL4EL2G46 = new WorkMgr_AkL4EL2G4((gJtZui6) obj2, skjdi, 10);
                akL4EL2G46.ETXmI = obj;
                return akL4EL2G46;
            case 11:
                WorkMgr_AkL4EL2G4 akL4EL2G47 = new WorkMgr_AkL4EL2G4((gJtZui6) this.ETXmI, (HZG6iE9) obj2, skjdi, 11);
                akL4EL2G47.QVd7WzeM = obj;
                return akL4EL2G47;
            case 12:
                WorkMgr_AkL4EL2G4 akL4EL2G48 = new WorkMgr_AkL4EL2G4((R7rNW) this.ETXmI, (HZG6iE9) obj2, skjdi, 12);
                akL4EL2G48.QVd7WzeM = obj;
                return akL4EL2G48;
            case 13:
                return new WorkMgr_AkL4EL2G4((R7rNW) this.QVd7WzeM, (ThEksu) this.ETXmI, (HZG6iE9) obj2, skjdi, 13);
            case 14:
                WorkMgr_AkL4EL2G4 akL4EL2G49 = new WorkMgr_AkL4EL2G4((cHE35Yq3) this.ETXmI, (M0XVtR) obj2, skjdi, 14);
                akL4EL2G49.QVd7WzeM = obj;
                return akL4EL2G49;
            case 15:
                WorkMgr_AkL4EL2G4 akL4EL2G410 = new WorkMgr_AkL4EL2G4((AQxJ86p36) this.ETXmI, (clnTCv2M) obj2, skjdi, 15);
                akL4EL2G410.QVd7WzeM = obj;
                return akL4EL2G410;
            case 16:
                WorkMgr_AkL4EL2G4 akL4EL2G411 = new WorkMgr_AkL4EL2G4((ziZyFV) this.ETXmI, (AQxJ86p36) obj2, skjdi, 16);
                akL4EL2G411.QVd7WzeM = obj;
                return akL4EL2G411;
            case 17:
                WorkMgr_AkL4EL2G4 akL4EL2G412 = new WorkMgr_AkL4EL2G4((AQxJ86p36) obj2, skjdi, 17);
                akL4EL2G412.ETXmI = obj;
                return akL4EL2G412;
            case 18:
                WorkMgr_AkL4EL2G4 akL4EL2G413 = new WorkMgr_AkL4EL2G4((HZG6iE9) this.ETXmI, (Model3D_eCfmV) obj2, skjdi, 18);
                akL4EL2G413.QVd7WzeM = obj;
                return akL4EL2G413;
            case 19:
                return new WorkMgr_AkL4EL2G4((ArrayList) this.QVd7WzeM, (PoseTrack_PGGFC5a1) this.ETXmI, (String) obj2, skjdi, 19);
            case 20:
                WorkMgr_AkL4EL2G4 akL4EL2G414 = new WorkMgr_AkL4EL2G4((bcOBOeMNL) obj2, skjdi, 20);
                akL4EL2G414.ETXmI = obj;
                return akL4EL2G414;
            case 21:
                return new WorkMgr_AkL4EL2G4((Model3D_eCfmV) this.QVd7WzeM, (dLG4I) this.ETXmI, (bcOBOeMNL) obj2, skjdi, 21);
            case 22:
                return new WorkMgr_AkL4EL2G4((Model3D_eCfmV) this.ETXmI, (qkDvyY) obj2, skjdi, 22);
            case 23:
                WorkMgr_AkL4EL2G4 akL4EL2G415 = new WorkMgr_AkL4EL2G4((qkDvyY) obj2, skjdi, 23);
                akL4EL2G415.ETXmI = obj;
                return akL4EL2G415;
            case 24:
                return new WorkMgr_AkL4EL2G4((Model3D_eCfmV) this.QVd7WzeM, (A77b6Fzh) this.ETXmI, (wipCQj) obj2, skjdi, 24);
            case 25:
                return new WorkMgr_AkL4EL2G4((Context) this.QVd7WzeM, (INj0gv) this.ETXmI, (clnTCv2M) obj2, skjdi, 25);
            case 26:
                return new WorkMgr_AkL4EL2G4((LZbDahwo4) this.QVd7WzeM, (List) this.ETXmI, (String) obj2, skjdi, 26);
            case 27:
                WorkMgr_AkL4EL2G4 akL4EL2G416 = new WorkMgr_AkL4EL2G4((String) obj2, skjdi, 27);
                akL4EL2G416.ETXmI = obj;
                return akL4EL2G416;
            case 28:
                return new WorkMgr_AkL4EL2G4((bcOBOeMNL) this.QVd7WzeM, (ArrayList) this.ETXmI, (dLG4I) obj2, this.AAWjF6fH, skjdi);
            default:
                return new WorkMgr_AkL4EL2G4((fz3a4) this.QVd7WzeM, (iUNvx) this.ETXmI, (rdD7DNZX7) obj2, skjdi, 29);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 2:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 3:
                return ((WorkMgr_AkL4EL2G4) create((jwwjB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 4:
                return ((WorkMgr_AkL4EL2G4) create((DataModel_yluye) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 5:
                return ((WorkMgr_AkL4EL2G4) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 6:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 7:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 8:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 9:
                ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return rHta768t;
            case 10:
                return ((WorkMgr_AkL4EL2G4) create((YwNa7r) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 11:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 12:
                return ((WorkMgr_AkL4EL2G4) create((LFbKM) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 13:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 14:
                return ((WorkMgr_AkL4EL2G4) create((DXIEHE) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 15:
                return ((WorkMgr_AkL4EL2G4) create((Model3D_eCfmV) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 16:
                return ((WorkMgr_AkL4EL2G4) create((Model3D_eCfmV) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 17:
                return ((WorkMgr_AkL4EL2G4) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 18:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 19:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 20:
                return ((WorkMgr_AkL4EL2G4) create((Model3D_eCfmV) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 21:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 22:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 23:
                return ((WorkMgr_AkL4EL2G4) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 24:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 25:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 26:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 27:
                return ((WorkMgr_AkL4EL2G4) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 28:
                ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return rHta768t;
            default:
                return ((WorkMgr_AkL4EL2G4) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:178:0x03df, code lost:
    
        if (r3 == r1) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x040a, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(100, r33) == r1) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0772, code lost:
    
        if (r1 == r3) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0729, code lost:
    
        if ((r9 instanceof defpackage.Ykf7z) != false) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x06f8, code lost:
    
        if (r9 == r3) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x08e9, code lost:
    
        if (r1 == r4) goto L427;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x094b, code lost:
    
        if (defpackage.ModelVideoImportPipeline.JDp16(r1, r0, r33) == UI_r6) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0968, code lost:
    
        return UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x0936, code lost:
    
        if (r3.ezDzCv6(r0, r33) == UI_r6) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b7, code lost:
    
        if (r4 == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x0aca, code lost:
    
        if (r2.f6rOkeW(r0, r33) == r1) goto L523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x0abd, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(r2, r33) == r1) goto L523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ac, code lost:
    
        if (r4.l844Z(r2, r33) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0143, code lost:
    
        if (defpackage.wipCQj.f6rOkeW(r1, r2, r33) == r0) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:361:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0776  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:165:0x040a -> B:160:0x03cc). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        YwNa7r ywNa7r;
        Object K54fJgGL;
        D7zN8 d7zN8;
        YwNa7r ywNa7r2;
        D7zN8 d7zN82;
        Object K54fJgGL2;
        Object qTFpCLH;
        Object invoke;
        PoseTrack_gUo9vfan ICM9sxe;
        Object obj3;
        Object K54fJgGL3;
        vIMA6 vima6;
        qkDvyY qkdvyy;
        Object K54fJgGL4;
        Object obj4;
        z55NQeg z55nqeg;
        Object K54fJgGL5;
        Object K54fJgGL6;
        Object f6rOkeW;
        String hpecdqBCZ;
        Object UgSSdblux;
        int i = 6;
        int i2 = 5;
        int i3 = 8;
        int i4 = 3;
        int i5 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        boolean Ads_z = false;
        int i6 = 2;
        Skjdi skjdi = null;
        switch (this.ADIKda) {
            case 0:
                Vn6PGL vn6PGL = (Vn6PGL) this.ETXmI;
                cHVQD chvqd = cHVQD.ADIKda;
                int i7 = this.AAWjF6fH;
                if (i7 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    long j = eLDVFXS.f6rOkeW;
                    this.AAWjF6fH = 1;
                    break;
                } else {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        ((iFEmFFnd6) this.yzolvGg).IexGxNR = vn6PGL;
                        return RHta768t.f6rOkeW;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                fz3a4 fz3a4Var = (fz3a4) this.QVd7WzeM;
                this.AAWjF6fH = 2;
                break;
            case 1:
                cHVQD chvqd2 = cHVQD.ADIKda;
                int Ads_i8 = this.AAWjF6fH;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    HZG6iE9 hZG6iE9 = (HZG6iE9) this.QVd7WzeM;
                    Object obj5 = this.ETXmI;
                    this.AAWjF6fH = 1;
                    if (hZG6iE9.invoke(obj5, this) == chvqd2) {
                        return chvqd2;
                    }
                } else {
                    if (Ads_i8 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                EffectDef_VVuLd.pCMOplmOO((umLoksz) this.yzolvGg, new ydZglyZfz());
                return RHta768t.f6rOkeW;
            case 2:
                cHVQD chvqd3 = cHVQD.ADIKda;
                int UI_i9 = this.AAWjF6fH;
                if (UI_i9 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umLoksz umloksz = (umLoksz) this.QVd7WzeM;
                    DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                    NkUGF udFZ2CUi = EffectDef_lpDEzQ097.udFZ2CUi((OeH2scV0n) this.ETXmI);
                    DHu6aAlt dHu6aAlt = new DHu6aAlt(objArr == true ? 1 : 0, eyVXRY, umloksz, (HZG6iE9) this.yzolvGg);
                    this.AAWjF6fH = 1;
                    if (udFZ2CUi.f6rOkeW(dHu6aAlt, this) == chvqd3) {
                        return chvqd3;
                    }
                } else {
                    if (UI_i9 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 3:
                cHVQD chvqd4 = cHVQD.ADIKda;
                int i10 = this.AAWjF6fH;
                if (i10 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    jwwjB jwwjb = (jwwjB) this.QVd7WzeM;
                    GDlMcAC gDlMcAC = (GDlMcAC) this.ETXmI;
                    QG0kz0 qG0kz0 = (QG0kz0) ((WorkMgr_xPpWBp) this.yzolvGg).LyrUgTu;
                    this.AAWjF6fH = 1;
                    if (gDlMcAC.whjgU(qG0kz0, jwwjb, this) == chvqd4) {
                        return chvqd4;
                    }
                } else {
                    if (i10 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 4:
                cHVQD chvqd5 = cHVQD.ADIKda;
                int i11 = this.AAWjF6fH;
                if (i11 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_yluye yluyeVar = (DataModel_yluye) this.QVd7WzeM;
                    jwwjB jwwjb2 = (jwwjB) yluyeVar.ADIKda;
                    Object obj6 = yluyeVar.AAWjF6fH;
                    vcdmTr vcdmtr = (vcdmTr) this.ETXmI;
                    QG0kz0 qG0kz02 = (QG0kz0) ((WorkMgr_xPpWBp) this.yzolvGg).LyrUgTu;
                    this.AAWjF6fH = 1;
                    if (vcdmtr.l844Z(qG0kz02, jwwjb2, obj6, this) == chvqd5) {
                        return chvqd5;
                    }
                } else {
                    if (i11 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 5:
                makpzB makpzb = (makpzB) this.ETXmI;
                cHVQD chvqd6 = cHVQD.ADIKda;
                int i12 = this.AAWjF6fH;
                if (i12 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    zmkw5BaB zmkw5bab = (zmkw5BaB) this.QVd7WzeM;
                    NkUGF udFZ2CUi2 = EffectDef_lpDEzQ097.udFZ2CUi(new UI_XLz1l(i6, makpzb));
                    DHu6aAlt dHu6aAlt2 = new DHu6aAlt(1, zmkw5bab, makpzb, (bcOBOeMNL) this.yzolvGg);
                    this.AAWjF6fH = 1;
                    if (udFZ2CUi2.f6rOkeW(dHu6aAlt2, this) == chvqd6) {
                        return chvqd6;
                    }
                } else {
                    if (i12 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 6:
                bW8tfPp bw8tfpp = (bW8tfPp) this.ETXmI;
                Y1pAmPwcu y1pAmPwcu = (Y1pAmPwcu) this.yzolvGg;
                cHVQD chvqd7 = cHVQD.ADIKda;
                int i13 = this.AAWjF6fH;
                try {
                    if (i13 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Boolean bool = Boolean.TRUE;
                        bw8tfpp.getClass();
                        bw8tfpp.AAWjF6fH(null, bool);
                        ThEksu thEksu = ThEksu.QVd7WzeM;
                        this.AAWjF6fH = 1;
                        break;
                    } else {
                        if (i13 != 1) {
                            if (i13 == 2) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                return RHta768t.f6rOkeW;
                            }
                            if (i13 != 3) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Throwable th = (Throwable) this.QVd7WzeM;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            throw th;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    if (y1pAmPwcu.whjgU()) {
                        YirOGeqL yirOGeqL = new YirOGeqL(y1pAmPwcu, null);
                        this.AAWjF6fH = 2;
                        break;
                    }
                    return RHta768t.f6rOkeW;
                } catch (Throwable th2) {
                    if (!y1pAmPwcu.whjgU()) {
                        throw th2;
                    }
                    YirOGeqL yirOGeqL2 = new YirOGeqL(y1pAmPwcu, null);
                    this.QVd7WzeM = th2;
                    this.AAWjF6fH = 3;
                    if (ModelVideoImportPipeline.JDp16(bw8tfpp, yirOGeqL2, this) != chvqd7) {
                        throw th2;
                    }
                }
                break;
            case 7:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                zLHhCh0Gf zlhhch0gf = (zLHhCh0Gf) this.QVd7WzeM;
                cHVQD chvqd8 = cHVQD.ADIKda;
                int i14 = this.AAWjF6fH;
                if (i14 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PgWMtC pgWMtC = zlhhch0gf.LjzdkTaiR;
                    PoseTrack_FINwG00 fINwG00 = new PoseTrack_FINwG00(zlhhch0gf, (S5IhT) this.ETXmI, (Ws0Rd) this.yzolvGg);
                    this.AAWjF6fH = 1;
                    pgWMtC.getClass();
                    G47j96X g47j96X = (G47j96X) fINwG00.f6rOkeW();
                    if (g47j96X != null && !pgWMtC.MknLd6D(g47j96X, pgWMtC.JDp16)) {
                        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(this));
                        fphcpxco.rj2oTU();
                        uwbHlO uwbhlo = new uwbHlO(fINwG00, fphcpxco);
                        g6 g6Var = pgWMtC.efpUr;
                        vu2EyTO vu2eyto = (vu2EyTO) g6Var.AAWjF6fH;
                        G47j96X g47j96X2 = (G47j96X) fINwG00.f6rOkeW();
                        if (g47j96X2 == null) {
                            fphcpxco.resumeWith(rHta768t);
                        } else {
                            fphcpxco.O6GpiiET(new MediaCodec_HyCS97(g6Var, i, uwbhlo));
                            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, vu2eyto.QVd7WzeM);
                            int i15 = rinpGNjq6.ADIKda;
                            int i16 = rinpGNjq6.AAWjF6fH;
                            if (i15 <= i16) {
                                while (true) {
                                    G47j96X g47j96X3 = (G47j96X) ((uwbHlO) vu2eyto.ADIKda[i16]).f6rOkeW.f6rOkeW();
                                    if (g47j96X3 != null) {
                                        G47j96X l844Z = g47j96X2.l844Z(g47j96X3);
                                        if (l844Z.equals(g47j96X2)) {
                                            vu2eyto.f6rOkeW(i16 + 1, uwbhlo);
                                        } else if (!l844Z.equals(g47j96X3)) {
                                            CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                            int i17 = vu2eyto.QVd7WzeM - 1;
                                            if (i17 <= i16) {
                                                while (true) {
                                                    ((uwbHlO) vu2eyto.ADIKda[i16]).whjgU.K9OlLG(cancellationException);
                                                    if (i17 != i16) {
                                                        i17++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (i16 != i15) {
                                        i16--;
                                    }
                                }
                            }
                            vu2eyto.f6rOkeW(0, uwbhlo);
                            if (!pgWMtC.rDKpR1) {
                                pgWMtC.GzHHoVv();
                            }
                        }
                        obj2 = fphcpxco.VqSO4Lt();
                        break;
                    }
                    obj2 = rHta768t;
                    if (obj2 == chvqd8) {
                        return chvqd8;
                    }
                } else {
                    if (i14 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return rHta768t;
            case 8:
                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                cHVQD chvqd9 = cHVQD.ADIKda;
                int i18 = this.AAWjF6fH;
                if (i18 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umLoksz umloksz2 = (umLoksz) this.QVd7WzeM;
                    YwNa7r ywNa7r3 = (YwNa7r) this.ETXmI;
                    VXViUb9b7 vXViUb9b7 = (VXViUb9b7) this.yzolvGg;
                    URTwCe9Pt uRTwCe9Pt = vXViUb9b7.ADIKda;
                    int i19 = vXViUb9b7.AAWjF6fH;
                    if (i19 == -3) {
                        i19 = -2;
                    }
                    cLucnww clucnww = vXViUb9b7.QVd7WzeM;
                    Pi26iq7t pi26iq7t = Pi26iq7t.QVd7WzeM;
                    HZG6iE9 yxwFqnhGZ = new YxwFqnhGZ(vXViUb9b7, null, i3);
                    j02jqM j02jqm = new j02jqM(EffectDef_kg2B870dM.u7AVZt5(umloksz2, uRTwCe9Pt), EffectDef_kpF3wsvz.whjgU(i19, 4, clucnww));
                    j02jqm.nATouEU(pi26iq7t, j02jqm, yxwFqnhGZ);
                    this.AAWjF6fH = 1;
                    Object qLct9R1Ik = EffectDef_q6Jrxn.qLct9R1Ik(ywNa7r3, j02jqm, true, this);
                    if (qLct9R1Ik != chvqd9) {
                        qLct9R1Ik = rHta768t2;
                    }
                    if (qLct9R1Ik == chvqd9) {
                        return chvqd9;
                    }
                } else {
                    if (i18 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return rHta768t2;
            case 9:
                int i20 = this.AAWjF6fH;
                if (i20 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.QVd7WzeM = (EkjNyEuO) this.ETXmI;
                    this.AAWjF6fH = 1;
                    Analytics_xd5R7wH.UgSSdblux("Not implemented");
                } else {
                    if (i20 == 1) {
                        EkjNyEuO ekjNyEuO = (EkjNyEuO) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        ekjNyEuO.ADIKda.AAWjF6fH(obj);
                        return RHta768t.f6rOkeW;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 10:
                RHta768t rHta768t3 = RHta768t.f6rOkeW;
                gJtZui6 gjtzui6 = (gJtZui6) this.yzolvGg;
                cHVQD chvqd10 = cHVQD.ADIKda;
                int DataModel_i21 = this.AAWjF6fH;
                if (DataModel_i21 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ywNa7r = (YwNa7r) this.ETXmI;
                    this.ETXmI = ywNa7r;
                    this.AAWjF6fH = 1;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(gjtzui6.ezDzCv6.wZgCypW(), new QyKIc(gjtzui6, null, i6), this);
                    break;
                } else if (DataModel_i21 == 1) {
                    ywNa7r = (YwNa7r) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL = obj;
                } else {
                    if (DataModel_i21 != 2) {
                        if (DataModel_i21 == 3) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t3;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d7zN82 = (r2SHe6) this.QVd7WzeM;
                    ywNa7r2 = (YwNa7r) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    YwNa7r ywNa7r4 = ywNa7r2;
                    d7zN8 = d7zN82;
                    ywNa7r = ywNa7r4;
                    Skjdi skjdi2 = null;
                    clTOxrN cltoxrn = new clTOxrN(new NkUGF(objArr2 == true ? 1 : 0, new DZageedPZ(new DZageedPZ(new DZageedPZ((Object) new QyKIc(gjtzui6, skjdi2, objArr5 == true ? 1 : 0), (int) (objArr4 == true ? 1 : 0), gjtzui6.pCMOplmOO.AAWjF6fH), i4, new QNWcsaL3(i6, skjdi2, objArr3 == true ? 1 : 0)), new Graphics_Xh2PCzxk(d7zN8, skjdi2, i2), i6)), new LEH56G(gjtzui6, (Skjdi) null));
                    this.ETXmI = null;
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = 3;
                    if (!(ywNa7r instanceof OxXHWrK)) {
                        throw ((OxXHWrK) ywNa7r).ADIKda;
                    }
                    Object f6rOkeW2 = cltoxrn.f6rOkeW(ywNa7r, this);
                    if (f6rOkeW2 != chvqd10) {
                        f6rOkeW2 = rHta768t3;
                        break;
                    }
                }
                d7zN8 = (D7zN8) K54fJgGL;
                if (d7zN8 instanceof r2SHe6) {
                    r2SHe6 r2she6 = (r2SHe6) d7zN8;
                    Object obj7 = r2she6.whjgU;
                    this.ETXmI = ywNa7r;
                    this.QVd7WzeM = r2she6;
                    this.AAWjF6fH = 2;
                    if (ywNa7r.ul9uLJUM(obj7, this) != chvqd10) {
                        ywNa7r2 = ywNa7r;
                        d7zN82 = d7zN8;
                        YwNa7r ywNa7r42 = ywNa7r2;
                        d7zN8 = d7zN82;
                        ywNa7r = ywNa7r42;
                        Skjdi skjdi22 = null;
                        clTOxrN cltoxrn2 = new clTOxrN(new NkUGF(objArr2 == true ? 1 : 0, new DZageedPZ(new DZageedPZ(new DZageedPZ((Object) new QyKIc(gjtzui6, skjdi22, objArr5 == true ? 1 : 0), (int) (objArr4 == true ? 1 : 0), gjtzui6.pCMOplmOO.AAWjF6fH), i4, new QNWcsaL3(i6, skjdi22, objArr3 == true ? 1 : 0)), new Graphics_Xh2PCzxk(d7zN8, skjdi22, i2), i6)), new LEH56G(gjtzui6, (Skjdi) null));
                        this.ETXmI = null;
                        this.QVd7WzeM = null;
                        this.AAWjF6fH = 3;
                        if (!(ywNa7r instanceof OxXHWrK)) {
                        }
                    }
                    return chvqd10;
                }
                if (d7zN8 instanceof adqUYg) {
                    Analytics_xd5R7wH.UgSSdblux("This Net_is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return null;
                }
                if (!(d7zN8 instanceof a0bKh)) {
                    break;
                } else {
                    throw ((a0bKh) d7zN8).whjgU;
                }
            case 11:
                gJtZui6 gjtzui62 = (gJtZui6) this.ETXmI;
                cHVQD chvqd11 = cHVQD.ADIKda;
                int i22 = this.AAWjF6fH;
                if (i22 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umLoksz umloksz3 = (umLoksz) this.QVd7WzeM;
                    HCQru4 f6rOkeW3 = EffectDef_VVuLd.f6rOkeW();
                    IC8O9 ic8o9 = new IC8O9((HZG6iE9) this.yzolvGg, f6rOkeW3, gjtzui62.pCMOplmOO.ETXmI(), umloksz3.wZgCypW());
                    Graphics_hp hpVar = gjtzui62.ETXmI;
                    Object qLct9R1Ik2 = ((aUIWPV) hpVar.ETXmI).qLct9R1Ik(ic8o9);
                    if (qLct9R1Ik2 instanceof yRTrTC) {
                        Throwable th3 = ((yRTrTC) qLct9R1Ik2).f6rOkeW;
                        if (th3 == null) {
                            throw new s7BUR("Channel was closed normally");
                        }
                        throw th3;
                    }
                    if (!(qLct9R1Ik2 instanceof pwbvDoc)) {
                        if (((AtomicInteger) ((g6) hpVar.yzolvGg).AAWjF6fH).getAndIncrement() == 0) {
                            EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) hpVar.AAWjF6fH, null, null, new Graphics_cGuGna(hpVar, null, 15), 3);
                        }
                        this.AAWjF6fH = 1;
                        Object M2b6zB = f6rOkeW3.M2b6zB(this);
                        return M2b6zB == chvqd11 ? chvqd11 : M2b6zB;
                    }
                    Analytics_xd5R7wH.UgSSdblux("Check failed.");
                } else {
                    if (i22 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 12:
                DataModel_V5wTnZ v5wTnZ = ((R7rNW) this.ETXmI).ul9uLJUM;
                cHVQD chvqd12 = cHVQD.ADIKda;
                int i23 = this.AAWjF6fH;
                try {
                    if (i23 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        LFbKM lFbKM = (LFbKM) this.QVd7WzeM;
                        v5wTnZ.setValue(Boolean.TRUE);
                        HZG6iE9 hZG6iE92 = (HZG6iE9) this.yzolvGg;
                        this.AAWjF6fH = 1;
                        if (hZG6iE92.invoke(lFbKM, this) == chvqd12) {
                            return chvqd12;
                        }
                    } else {
                        if (i23 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    v5wTnZ.setValue(Boolean.FALSE);
                    return RHta768t.f6rOkeW;
                } catch (Throwable th4) {
                    v5wTnZ.setValue(Boolean.FALSE);
                    throw th4;
                }
            case 13:
                cHVQD chvqd13 = cHVQD.ADIKda;
                int i24 = this.AAWjF6fH;
                if (i24 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    R7rNW r7rNW = (R7rNW) this.QVd7WzeM;
                    LhQ5LrUVs lhQ5LrUVs = r7rNW.ezDzCv6;
                    RnsX1Q rnsX1Q = r7rNW.whjgU;
                    ThEksu thEksu2 = (ThEksu) this.ETXmI;
                    WorkMgr_AkL4EL2G4 akL4EL2G4 = new WorkMgr_AkL4EL2G4(r7rNW, (HZG6iE9) this.yzolvGg, null, 12);
                    this.AAWjF6fH = 1;
                    lhQ5LrUVs.getClass();
                    if (EffectDef_VVuLd.AAWjF6fH(new HGtiPmD5Y(thEksu2, lhQ5LrUVs, akL4EL2G4, rnsX1Q, null), this) == chvqd13) {
                        return chvqd13;
                    }
                } else {
                    if (i24 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 14:
                cHVQD chvqd14 = cHVQD.ADIKda;
                int i25 = this.AAWjF6fH;
                if (i25 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DXIEHE dxiehe = (DXIEHE) this.QVd7WzeM;
                    cHE35Yq3 che35yq3 = (cHE35Yq3) this.ETXmI;
                    MediaCodec_HyCS97 hyCS97 = new MediaCodec_HyCS97(dxiehe, i3, (M0XVtR) this.yzolvGg);
                    this.AAWjF6fH = 1;
                    if (che35yq3.invoke(hyCS97, this) == chvqd14) {
                        return chvqd14;
                    }
                } else {
                    if (i25 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 15:
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.QVd7WzeM;
                cHVQD chvqd15 = cHVQD.ADIKda;
                int i26 = this.AAWjF6fH;
                if (i26 != 0) {
                    if (i26 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                AQxJ86p36 aQxJ86p36 = (AQxJ86p36) this.ETXmI;
                clnTCv2M clntcv2m = (clnTCv2M) this.yzolvGg;
                ROs9uS2J rOs9uS2J = new ROs9uS2J(i2, clntcv2m);
                ROs9uS2J rOs9uS2J2 = new ROs9uS2J(i, clntcv2m);
                this.QVd7WzeM = null;
                this.AAWjF6fH = 1;
                Object LyrUgTu = ecfmv.LyrUgTu(aQxJ86p36, rOs9uS2J, rOs9uS2J2, Ac1xaIjt9.f6rOkeW, this);
                return LyrUgTu == chvqd15 ? chvqd15 : LyrUgTu;
            case 16:
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) this.QVd7WzeM;
                cHVQD chvqd16 = cHVQD.ADIKda;
                int i27 = this.AAWjF6fH;
                if (i27 != 0) {
                    if (i27 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                String str = ((ziZyFV) this.ETXmI).f6rOkeW;
                AQxJ86p36 aQxJ86p362 = (AQxJ86p36) this.yzolvGg;
                this.QVd7WzeM = null;
                this.AAWjF6fH = 1;
                Object bZnQgG = ecfmv2.bZnQgG(str, aQxJ86p362, Ac1xaIjt9.f6rOkeW, this);
                return bZnQgG == chvqd16 ? chvqd16 : bZnQgG;
            case 17:
                zmkw5BaB zmkw5bab2 = (zmkw5BaB) this.ETXmI;
                cHVQD chvqd17 = cHVQD.ADIKda;
                int i28 = this.AAWjF6fH;
                if (i28 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    YI9iFzkso yI9iFzkso = new YI9iFzkso((AQxJ86p36) this.yzolvGg, null, i6);
                    this.ETXmI = null;
                    this.QVd7WzeM = zmkw5bab2;
                    this.AAWjF6fH = 1;
                    K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, yI9iFzkso, this);
                    if (K54fJgGL2 == chvqd17) {
                        return chvqd17;
                    }
                } else {
                    if (i28 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zmkw5bab2 = (zmkw5BaB) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL2 = obj;
                }
                zmkw5bab2.setValue(K54fJgGL2);
                return RHta768t.f6rOkeW;
            case 18:
                cHVQD chvqd18 = cHVQD.ADIKda;
                int i29 = this.AAWjF6fH;
                try {
                } catch (Throwable th5) {
                    qTFpCLH = new DataModel_QTFpCLH(th5);
                }
                if (i29 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    HZG6iE9 hZG6iE93 = (HZG6iE9) this.ETXmI;
                    Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) this.yzolvGg;
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = 1;
                    invoke = hZG6iE93.invoke(ecfmv3, this);
                    if (invoke == chvqd18) {
                        return chvqd18;
                    }
                } else {
                    if (i29 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    invoke = obj;
                }
                qTFpCLH = (Model3D_eCfmV) invoke;
                if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
                    return qTFpCLH;
                }
                return null;
            case 19:
                cHVQD chvqd19 = cHVQD.ADIKda;
                int i30 = this.AAWjF6fH;
                if (i30 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ArrayList arrayList = (ArrayList) this.QVd7WzeM;
                    String str2 = (String) this.yzolvGg;
                    int size = arrayList.size();
                    int i31 = 0;
                    while (true) {
                        if (i31 < size) {
                            Object obj8 = arrayList.get(i31);
                            i31++;
                            if (!((OSGXH0Fd6) obj8).f6rOkeW.equals(str2)) {
                                i5++;
                            }
                        } else {
                            i5 = -1;
                        }
                    }
                    if (i5 >= 0) {
                        PoseTrack_PGGFC5a1 pGGFC5a1 = (PoseTrack_PGGFC5a1) this.ETXmI;
                        this.AAWjF6fH = 1;
                        if (PoseTrack_PGGFC5a1.UgSSdblux(pGGFC5a1, i5, this) == chvqd19) {
                            return chvqd19;
                        }
                    }
                } else {
                    if (i30 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 20:
                Model3D_eCfmV ecfmv4 = (Model3D_eCfmV) this.ETXmI;
                cHVQD chvqd20 = cHVQD.ADIKda;
                int i32 = this.AAWjF6fH;
                if (i32 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ICM9sxe = ecfmv4.ICM9sxe();
                } else if (i32 == 1) {
                    ICM9sxe = (PoseTrack_gUo9vfan) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    obj3 = obj;
                    DataModel_yluye yluyeVar2 = (DataModel_yluye) obj3;
                    PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) yluyeVar2.ADIKda;
                    boolean booleanValue = ((Boolean) yluyeVar2.AAWjF6fH).booleanValue();
                    ((bcOBOeMNL) this.yzolvGg).setValue(new Lq4ABli(guo9vfan, booleanValue));
                    if (!booleanValue) {
                        this.ETXmI = ecfmv4;
                        this.QVd7WzeM = ICM9sxe;
                        this.AAWjF6fH = 2;
                        break;
                    } else {
                        return RHta768t.f6rOkeW;
                    }
                } else {
                    if (i32 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ICM9sxe = (PoseTrack_gUo9vfan) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc(ecfmv4, ICM9sxe, null, objArr6 == true ? 1 : 0);
                this.ETXmI = ecfmv4;
                this.QVd7WzeM = ICM9sxe;
                this.AAWjF6fH = 1;
                obj3 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd2, ryQn1YFc, this);
                break;
            case 21:
                RHta768t rHta768t4 = RHta768t.f6rOkeW;
                Model3D_eCfmV ecfmv5 = (Model3D_eCfmV) this.QVd7WzeM;
                PoseTrack_gUo9vfan guo9vfan2 = ecfmv5.ul9uLJUM;
                cHVQD chvqd21 = cHVQD.ADIKda;
                int i33 = this.AAWjF6fH;
                if (i33 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (EffectDef_kpF3wsvz.efpUr(guo9vfan2.ezDzCv6, "glb") && guo9vfan2.VqSO4Lt.isEmpty()) {
                        NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
                        Graphics_Xh2PCzxk xh2PCzxk = new Graphics_Xh2PCzxk(ecfmv5, null, 9);
                        this.AAWjF6fH = 1;
                        K54fJgGL3 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd3, xh2PCzxk, this);
                        if (K54fJgGL3 == chvqd21) {
                            return chvqd21;
                        }
                    }
                    return rHta768t4;
                }
                if (i33 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                K54fJgGL3 = obj;
                List list = (List) K54fJgGL3;
                if (!list.isEmpty()) {
                    dLG4I dlg4i = (dLG4I) this.ETXmI;
                    Model3D_eCfmV ecfmv6 = (Model3D_eCfmV) ((bcOBOeMNL) this.yzolvGg).getValue();
                    ecfmv6.getClass();
                    if (!list.equals(ecfmv6.ul9uLJUM.VqSO4Lt)) {
                        ecfmv6 = Model3D_eCfmV.YjE2wtb2(ecfmv6, 0L, PoseTrack_gUo9vfan.f6rOkeW(ecfmv6.ul9uLJUM, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, list, null, null, null, null, null, null, null, null, null, null, 134152191), null, null, null, null, null, null, null, false, 131063);
                    }
                    dlg4i.invoke(ecfmv6);
                }
                return rHta768t4;
            case 22:
                qkDvyY qkdvyy2 = (qkDvyY) this.yzolvGg;
                Model3D_eCfmV ecfmv7 = (Model3D_eCfmV) this.ETXmI;
                Set set = ecfmv7.UgSSdblux;
                Map map = ecfmv7.l844Z;
                PoseTrack_gUo9vfan guo9vfan3 = ecfmv7.ul9uLJUM;
                cHVQD chvqd22 = cHVQD.ADIKda;
                int i34 = this.AAWjF6fH;
                if (i34 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    vima6 = guo9vfan3.v1apS;
                    if (vima6 != null && (qkdvyy = vima6.wZgCypW) != null && EffectDef_kpF3wsvz.efpUr(qkdvyy2.f6rOkeW, qkdvyy.f6rOkeW) && guo9vfan3.O6GpiiET == null) {
                        String str3 = qkdvyy2.f6rOkeW;
                        this.QVd7WzeM = vima6;
                        this.AAWjF6fH = 1;
                        NYQxJsd nYQxJsd4 = c3510L.f6rOkeW;
                        K54fJgGL4 = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new Graphics_CmFSidgo(str3, skjdi, i4), this);
                        if (K54fJgGL4 == chvqd22) {
                            return chvqd22;
                        }
                    }
                    return null;
                }
                if (i34 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                vIMA6 vima62 = (vIMA6) this.QVd7WzeM;
                UI_s6jImW7A.rGxYDgGQl(obj);
                vima6 = vima62;
                K54fJgGL4 = obj;
                N0EFTfx n0EFTfx = (N0EFTfx) K54fJgGL4;
                if (n0EFTfx != null) {
                    EffectDef_gFtJR2g0.DeqBrqJkz(getContext());
                    List DeqBrqJkz = EffectDef_s4.DeqBrqJkz(qkdvyy2, n0EFTfx, vima6.f6rOkeW, vima6.whjgU);
                    if (DeqBrqJkz != null) {
                        JVpAf jVpAf = JVpAf.AAWjF6fH;
                        qkDvyY qkdvyy3 = (qkDvyY) this.yzolvGg;
                        float f = vima6.f6rOkeW;
                        float f2 = vima6.whjgU;
                        float f3 = vima6.ul9uLJUM;
                        float f4 = vima6.l844Z;
                        float min = Math.min(f, f2) * 0.06f;
                        PoseTrack_gUo9vfan WfEYtijf = Timeline_an1.WfEYtijf(guo9vfan3, new vIMA6(DeqBrqJkz, f, f2, jVpAf, f3, f4 > min ? min : f4, vima6.UgSSdblux, vima6.HFMOOd6dn, vima6.pCMOplmOO, vima6.ADIKda, vima6.AAWjF6fH, vima6.QVd7WzeM, vima6.ETXmI, vima6.yzolvGg, vima6.LyrUgTu, qkdvyy3));
                        List list2 = Model3D_mH4x0fxI.f6rOkeW;
                        Iterator it = Model3D_mH4x0fxI.l844Z(WfEYtijf).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (EffectDef_kpF3wsvz.efpUr(((byduVZTB) next).f6rOkeW, "shape:relief")) {
                                    obj4 = next;
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        byduVZTB byduvztb = (byduVZTB) obj4;
                        if (byduvztb != null && !ecfmv7.l844Z.containsKey("shape:relief")) {
                            String str4 = byduvztb.f6rOkeW;
                            List list3 = Model3D_mH4x0fxI.f6rOkeW;
                            map = H6OWkXZ5h.u7AVZt5(str4, new Float(Model3D_mH4x0fxI.pCMOplmOO(ecfmv7.wDcZsq(), ecfmv7.whjgU, byduvztb, ecfmv7.yzolvGg, ecfmv7.K9OlLG)), map);
                        }
                        Map map2 = map;
                        Map map3 = (Map) ecfmv7.f6rOkeW.nccOKIk2y.get("shape:relief");
                        if (map3 != null && (z55nqeg = (z55NQeg) map3.get(ecfmv7.whjgU)) != null && z55nqeg.ezDzCv6()) {
                            set = MediaCodec_L8WylxF6.QVd7WzeM(set, "shape:relief");
                        }
                        return Model3D_eCfmV.YjE2wtb2(ecfmv7, 0L, WfEYtijf, map2, set, null, null, null, null, null, false, 131015);
                    }
                }
                return null;
            case 23:
                zmkw5BaB zmkw5bab3 = (zmkw5BaB) this.ETXmI;
                cHVQD chvqd23 = cHVQD.ADIKda;
                int i35 = this.AAWjF6fH;
                if (i35 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd5 = c3510L.f6rOkeW;
                    YxwFqnhGZ yxwFqnhGZ2 = new YxwFqnhGZ((qkDvyY) this.yzolvGg, skjdi, 21);
                    this.ETXmI = null;
                    this.QVd7WzeM = zmkw5bab3;
                    this.AAWjF6fH = 1;
                    K54fJgGL5 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd5, yxwFqnhGZ2, this);
                    if (K54fJgGL5 == chvqd23) {
                        return chvqd23;
                    }
                } else {
                    if (i35 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zmkw5bab3 = (zmkw5BaB) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL5 = obj;
                }
                zmkw5bab3.setValue(K54fJgGL5);
                return RHta768t.f6rOkeW;
            case 24:
                Model3D_eCfmV ecfmv8 = (Model3D_eCfmV) this.QVd7WzeM;
                wipCQj wipcqj = (wipCQj) this.yzolvGg;
                cHVQD chvqd24 = cHVQD.ADIKda;
                int i36 = this.AAWjF6fH;
                Float f5 = null;
                Object[] objArr7 = 0;
                try {
                    try {
                    } finally {
                        wipcqj.pCMOplmOO(false);
                        wipcqj.AAWjF6fH(null);
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    wipcqj.ADIKda(true);
                }
                if (i36 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    A77b6Fzh a77b6Fzh = (A77b6Fzh) this.ETXmI;
                    JXaGP jXaGP = new JXaGP(wipcqj, i3);
                    this.AAWjF6fH = 1;
                    K54fJgGL6 = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new Graphics_RyQn1YFc(ecfmv8, a77b6Fzh, jXaGP, objArr7 == true ? 1 : 0, 10, false), this);
                    if (K54fJgGL6 == chvqd24) {
                        return chvqd24;
                    }
                } else {
                    if (i36 != 1) {
                        if (i36 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL6 = obj;
                }
                ZWIqQ zWIqQ = (ZWIqQ) K54fJgGL6;
                wipcqj.whjgU.setValue(zWIqQ);
                String str5 = ecfmv8.VqSO4Lt;
                wipcqj.rGxYDgGQl = str5;
                gUgBW1mY gugbw1my = I07yPI.f6rOkeW;
                I07yPI.f6rOkeW(zWIqQ.f6rOkeW, str5);
                this.AAWjF6fH = 2;
                break;
            case 25:
                clnTCv2M clntcv2m2 = (clnTCv2M) this.yzolvGg;
                INj0gv iNj0gv = (INj0gv) this.ETXmI;
                Context context = (Context) this.QVd7WzeM;
                cHVQD chvqd25 = cHVQD.ADIKda;
                int i37 = this.AAWjF6fH;
                if (i37 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    oEHRlpc oehrlpc = oEHRlpc.f6rOkeW;
                    this.AAWjF6fH = 1;
                    break;
                } else {
                    if (i37 != 1) {
                        if (i37 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        f6rOkeW = obj;
                        boolean booleanValue2 = ((Boolean) f6rOkeW).booleanValue();
                        if (booleanValue2) {
                            hpecdqBCZ = clntcv2m2.mN2S8r5E8(iNj0gv.whjgU);
                        } else {
                            oEHRlpc oehrlpc2 = oEHRlpc.f6rOkeW;
                            hpecdqBCZ = !oEHRlpc.UgSSdblux() ? clntcv2m2.hpecdqBCZ() : clntcv2m2.K54fJgGL();
                        }
                        UI_exqX7Ra.whjgU(context, hpecdqBCZ, !booleanValue2);
                        return RHta768t.f6rOkeW;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                oEHRlpc oehrlpc3 = oEHRlpc.f6rOkeW;
                this.AAWjF6fH = 2;
                f6rOkeW = oehrlpc3.f6rOkeW(context, iNj0gv, this);
                break;
            case 26:
                cHVQD chvqd26 = cHVQD.ADIKda;
                int i38 = this.AAWjF6fH;
                if (i38 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    LZbDahwo4 lZbDahwo4 = (LZbDahwo4) this.QVd7WzeM;
                    int indexOf = ((List) this.ETXmI).indexOf((String) this.yzolvGg);
                    this.AAWjF6fH = 1;
                    UgSSdblux = lZbDahwo4.UgSSdblux(indexOf, EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7, null), this);
                    if (UgSSdblux == chvqd26) {
                        return chvqd26;
                    }
                } else {
                    if (i38 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 27:
                return QVd7WzeM(obj);
            case 28:
                return ETXmI(obj);
            default:
                cHVQD chvqd27 = cHVQD.ADIKda;
                int i39 = this.AAWjF6fH;
                if (i39 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    fz3a4 fz3a4Var2 = (fz3a4) this.QVd7WzeM;
                    iUNvx iunvx = (iUNvx) this.ETXmI;
                    this.AAWjF6fH = 1;
                    if (fz3a4Var2.f6rOkeW(iunvx, this) == chvqd27) {
                        return chvqd27;
                    }
                } else {
                    if (i39 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                rdD7DNZX7 rdd7dnzx7 = (rdD7DNZX7) this.yzolvGg;
                if (rdd7dnzx7 != null) {
                    rdd7dnzx7.f6rOkeW();
                }
                return RHta768t.f6rOkeW;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ WorkMgr_AkL4EL2G4(Object obj, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.yzolvGg = obj;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ WorkMgr_AkL4EL2G4(Object obj, Object obj2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.yzolvGg = obj2;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ WorkMgr_AkL4EL2G4(Object obj, Object obj2, Object obj3, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
    }
}
