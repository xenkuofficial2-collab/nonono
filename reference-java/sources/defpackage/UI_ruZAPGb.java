package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.View;
import android.widget.VideoView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class UI_ruZAPGb extends ml5g8EE implements HZG6iE9 {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public UI_ruZAPGb(clnTCv2M clntcv2m, String str, Context context, List list, AQxJ86p36 aQxJ86p36, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 7;
        this.ETXmI = clntcv2m;
        this.AAWjF6fH = str;
        this.yzolvGg = context;
        this.LyrUgTu = list;
        this.K9OlLG = aQxJ86p36;
        this.wZgCypW = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.K9OlLG;
        Object obj3 = this.wZgCypW;
        switch (i) {
            case 0:
                UI_ruZAPGb ruzapgb = new UI_ruZAPGb((A9rhusi3U) this.yzolvGg, (trRDpaY) this.LyrUgTu, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 0);
                ruzapgb.AAWjF6fH = obj;
                return ruzapgb;
            case 1:
                UI_ruZAPGb ruzapgb2 = new UI_ruZAPGb((List) obj3, (ArrayList) obj2, skjdi, 1);
                ruzapgb2.LyrUgTu = obj;
                return ruzapgb2;
            case 2:
                return new UI_ruZAPGb(2, skjdi, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) this.LyrUgTu, (Context) this.ETXmI, (Uri) this.AAWjF6fH, (clnTCv2M) this.yzolvGg);
            case 3:
                UI_ruZAPGb ruzapgb3 = new UI_ruZAPGb((j3Y7HY) this.yzolvGg, (PoseTrack_gUo9vfan) this.LyrUgTu, (Float) obj3, (String) obj2, skjdi, 3);
                ruzapgb3.AAWjF6fH = obj;
                return ruzapgb3;
            case 4:
                UI_ruZAPGb ruzapgb4 = new UI_ruZAPGb((j3Y7HY) this.yzolvGg, (PoseTrack_gUo9vfan) this.LyrUgTu, (Float) obj3, (String) obj2, skjdi, 4);
                ruzapgb4.AAWjF6fH = obj;
                return ruzapgb4;
            case 5:
                return new UI_ruZAPGb(5, skjdi, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) this.LyrUgTu, (PoseTrack_gUo9vfan) this.ETXmI, (AQxJ86p36) this.AAWjF6fH, (clnTCv2M) this.yzolvGg);
            case 6:
                return new UI_ruZAPGb((clnTCv2M) this.ETXmI, (Context) this.AAWjF6fH, (String) this.yzolvGg, (AQxJ86p36) this.LyrUgTu, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 6);
            case 7:
                return new UI_ruZAPGb((clnTCv2M) this.ETXmI, (String) this.AAWjF6fH, (Context) this.yzolvGg, (List) this.LyrUgTu, (AQxJ86p36) obj2, (bcOBOeMNL) obj3, skjdi);
            case 8:
                return new UI_ruZAPGb((bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) this.AAWjF6fH, (DataModel_rDGEZzxE) this.yzolvGg, (DataModel_rDGEZzxE) this.LyrUgTu, skjdi);
            case 9:
                return new UI_ruZAPGb(9, skjdi, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) this.LyrUgTu, (Context) this.ETXmI, (String) this.AAWjF6fH, (String) this.yzolvGg);
            case 10:
                UI_ruZAPGb ruzapgb5 = new UI_ruZAPGb((HENuYcHf) obj3, (dLG4I) obj2, skjdi, 10);
                ruzapgb5.LyrUgTu = obj;
                return ruzapgb5;
            case 11:
                return new UI_ruZAPGb((RbHtkTk) this.ETXmI, (clnTCv2M) this.AAWjF6fH, (Context) this.yzolvGg, (Rz1sug) this.LyrUgTu, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 11);
            case 12:
                return new UI_ruZAPGb((RbHtkTk) this.ETXmI, (Context) this.AAWjF6fH, (Uri) this.yzolvGg, (clnTCv2M) this.LyrUgTu, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 12);
            case 13:
                return new UI_ruZAPGb((Context) this.yzolvGg, (INj0gv) this.LyrUgTu, (String) obj3, (clnTCv2M) obj2, skjdi, 13);
            case 14:
                UI_ruZAPGb ruzapgb6 = new UI_ruZAPGb((XNqlM46) this.ETXmI, (GDlMcAC) this.yzolvGg, (dLG4I) this.LyrUgTu, (dLG4I) obj3, (dLG4I) obj2, skjdi, 14);
                ruzapgb6.AAWjF6fH = obj;
                return ruzapgb6;
            default:
                UI_ruZAPGb ruzapgb7 = new UI_ruZAPGb((DataModel_EyVXRY) this.ETXmI, (PoseTrack_FyL4l) this.yzolvGg, (fQrfCTWK) this.LyrUgTu, (UI_DMjHHT) obj3, (View) obj2, skjdi, 15);
                ruzapgb7.AAWjF6fH = obj;
                return ruzapgb7;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
        }
        return ((UI_ruZAPGb) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x01fe, code lost:
    
        if (r1 == r8) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0199, code lost:
    
        if (r1 == r8) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:335:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:364:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v50, types: [int] */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92, types: [lbPc7RGt0] */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v97, types: [lbPc7RGt0] */
    /* JADX WARN: Type inference failed for: r2v99, types: [lbPc7RGt0] */
    /* JADX WARN: Type inference failed for: r4v31, types: [Skjdi] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:290:0x0688 -> B:285:0x0665). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:292:0x06b1 -> B:285:0x0665). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:309:0x06ed -> B:302:0x06f1). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        umLoksz umloksz;
        HbTBl it;
        Object whjgU;
        Object obj2;
        List list;
        Iterator it2;
        Object obj3;
        O3SdHx o3SdHx;
        Object K54fJgGL;
        Object qTFpCLH;
        String str;
        Object ul9uLJUM;
        Object K54fJgGL2;
        Object K54fJgGL3;
        Object K54fJgGL4;
        Object K54fJgGL5;
        VideoView videoView;
        Object K54fJgGL6;
        xs1PEnk xs1penk;
        Mutex mutex;
        dLG4I dlg4i;
        xs1PEnk xs1penk2;
        xs1PEnk xs1penk3;
        Object invoke;
        Mutex mutex2;
        Object K54fJgGL7;
        Object K54fJgGL8;
        Context context;
        clnTCv2M clntcv2m;
        Object HFMOOd6dn;
        PoseTrack_FyL4l fyL4l;
        int i = this.ADIKda;
        ?? r2 = 3;
        boolean Ads_z = false;
        boolean z2 = false;
        boolean z3 = false;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.K9OlLG;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj5 = this.wZgCypW;
        int i2 = 1;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                A9rhusi3U a9rhusi3U = (A9rhusi3U) this.yzolvGg;
                int i3 = this.QVd7WzeM;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umloksz = (umLoksz) this.AAWjF6fH;
                    it = a9rhusi3U.iterator();
                    this.AAWjF6fH = umloksz;
                    this.ETXmI = it;
                    this.QVd7WzeM = 1;
                    whjgU = it.whjgU(this);
                    if (whjgU == chvqd) {
                    }
                    if (((Boolean) whjgU).booleanValue()) {
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (HbTBl) this.ETXmI;
                    umloksz = (umLoksz) this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    whjgU = obj;
                    if (((Boolean) whjgU).booleanValue()) {
                        Object ezDzCv6 = it.ezDzCv6();
                        Object f6rOkeW = HE9oo0.f6rOkeW(a9rhusi3U.l844Z());
                        EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new S0zrp61M(f6rOkeW == null ? ezDzCv6 : f6rOkeW, (trRDpaY) this.LyrUgTu, (bcOBOeMNL) obj5, (bcOBOeMNL) obj4, null, 1), 3);
                        this.AAWjF6fH = umloksz;
                        this.ETXmI = it;
                        this.QVd7WzeM = 1;
                        whjgU = it.whjgU(this);
                        if (whjgU == chvqd) {
                            return chvqd;
                        }
                        if (((Boolean) whjgU).booleanValue()) {
                            return rHta768t;
                        }
                    }
                }
            case 1:
                int i4 = this.QVd7WzeM;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    obj2 = this.LyrUgTu;
                    list = (ArrayList) obj4;
                    it2 = ((List) obj5).iterator();
                } else if (i4 == 1) {
                    obj2 = this.AAWjF6fH;
                    O3SdHx o3SdHx2 = (O3SdHx) this.yzolvGg;
                    Iterator it3 = (Iterator) this.ETXmI;
                    list = (List) this.LyrUgTu;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    o3SdHx = o3SdHx2;
                    it2 = it3;
                    obj3 = obj;
                    if (((Boolean) obj3).booleanValue()) {
                        list.add(new TNtcjhSZ(o3SdHx, skjdi, Ads_z ? 1 : 0));
                        this.LyrUgTu = list;
                        this.ETXmI = it2;
                        this.yzolvGg = null;
                        this.AAWjF6fH = null;
                        this.QVd7WzeM = 2;
                        obj2 = o3SdHx.whjgU.whjgU(new fe9b40M((SharedPreferences) o3SdHx.l844Z.getValue(), o3SdHx.UgSSdblux), obj2, this);
                        if (obj2 == chvqd) {
                            return chvqd;
                        }
                    }
                } else {
                    if (i4 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Iterator it4 = (Iterator) this.ETXmI;
                    List list2 = (List) this.LyrUgTu;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    list = list2;
                    it2 = it4;
                    obj2 = obj;
                }
                if (!it2.hasNext()) {
                    o3SdHx = (O3SdHx) it2.next();
                    this.LyrUgTu = list;
                    this.ETXmI = it2;
                    this.yzolvGg = o3SdHx;
                    this.AAWjF6fH = obj2;
                    this.QVd7WzeM = 1;
                    obj3 = o3SdHx.f6rOkeW(obj2, this);
                    if (obj3 == chvqd) {
                        return chvqd;
                    }
                    if (((Boolean) obj3).booleanValue()) {
                    }
                    if (!it2.hasNext()) {
                        return obj2;
                    }
                }
            case 2:
                Context context2 = (Context) this.ETXmI;
                int i5 = this.QVd7WzeM;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Uri uri = (Uri) this.AAWjF6fH;
                    this.QVd7WzeM = 1;
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new Graphics_bJWLYsao(context2, uri, skjdi, z2 ? 1 : 0), this);
                    if (K54fJgGL == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i5 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL = obj;
                }
                moqyAYg moqyayg = (moqyAYg) K54fJgGL;
                ((bcOBOeMNL) obj5).setValue(Boolean.FALSE);
                if (moqyayg == null) {
                    UI_exqX7Ra.whjgU(context2, ((clnTCv2M) this.yzolvGg).cdbqM(), true);
                    return rHta768t;
                }
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) ((bcOBOeMNL) obj4).getValue();
                moqyAYg moqyayg2 = ecfmv.ul9uLJUM.ETXmI.l844Z;
                dLG4I dlg4i2 = (dLG4I) ((bcOBOeMNL) this.LyrUgTu).getValue();
                if (moqyayg2 != null) {
                    moqyayg = moqyAYg.f6rOkeW(moqyayg, ecfmv.Wfzx5PyIL(EffectDef_a21.vm8bbaTX("environment", "intensity")), ecfmv.Wfzx5PyIL(EffectDef_a21.vm8bbaTX("environment", "rotation")), 3);
                }
                dlg4i2.invoke(ecfmv.jdqpC(moqyayg));
                return rHta768t;
            case 3:
                int i6 = this.QVd7WzeM;
                try {
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j3Y7HY j3y7hy = (j3Y7HY) this.yzolvGg;
                    PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) this.LyrUgTu;
                    Float f = (Float) obj5;
                    str = (String) obj4;
                    this.AAWjF6fH = null;
                    this.ETXmI = str;
                    this.QVd7WzeM = 1;
                    ul9uLJUM = j3y7hy.ul9uLJUM(guo9vfan, f, this);
                    if (ul9uLJUM == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i6 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str2 = (String) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    str = str2;
                    ul9uLJUM = obj;
                }
                qTFpCLH = (Float) ((Map) ul9uLJUM).get(str);
                if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
                    return qTFpCLH;
                }
                return null;
            case 4:
                zmkw5BaB zmkw5bab = (zmkw5BaB) this.AAWjF6fH;
                int i7 = this.QVd7WzeM;
                if (i7 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                    UI_ruZAPGb ruzapgb = new UI_ruZAPGb((j3Y7HY) this.yzolvGg, (PoseTrack_gUo9vfan) this.LyrUgTu, (Float) obj5, (String) obj4, (Skjdi) null, 3);
                    this.AAWjF6fH = null;
                    this.ETXmI = zmkw5bab;
                    this.QVd7WzeM = 1;
                    K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd2, ruzapgb, this);
                    if (K54fJgGL2 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i7 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zmkw5bab = (zmkw5BaB) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL2 = obj;
                }
                zmkw5bab.setValue(K54fJgGL2);
                return rHta768t;
            case 5:
                clnTCv2M clntcv2m2 = (clnTCv2M) this.yzolvGg;
                int Ads_i8 = this.QVd7WzeM;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) this.ETXmI;
                    AQxJ86p36 aQxJ86p36 = (AQxJ86p36) this.AAWjF6fH;
                    ROs9uS2J rOs9uS2J = new ROs9uS2J(17, clntcv2m2);
                    this.QVd7WzeM = 1;
                    K54fJgGL3 = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new UylqocfV(Ac1xaIjt9.f6rOkeW, guo9vfan2, aQxJ86p36, rOs9uS2J, null, 9), this);
                    if (K54fJgGL3 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (Ads_i8 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL3 = obj;
                }
                List list3 = (List) K54fJgGL3;
                List list4 = EffectDef_NDs8Sf.f6rOkeW;
                ((bcOBOeMNL) obj5).setValue(Boolean.FALSE);
                if (list3 == null || list3.isEmpty()) {
                    ((bcOBOeMNL) obj4).setValue(clntcv2m2.h4X02());
                    return rHta768t;
                }
                ((dLG4I) ((bcOBOeMNL) this.LyrUgTu).getValue()).invoke(new pck673Gn(list3, z3 ? 1 : 0));
                return rHta768t;
            case 6:
                int UI_i9 = this.QVd7WzeM;
                if (UI_i9 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
                    JmGljJ jmGljJ = new JmGljJ((Context) this.AAWjF6fH, (String) this.yzolvGg, (AQxJ86p36) this.LyrUgTu, null, 3);
                    this.QVd7WzeM = 1;
                    K54fJgGL4 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd3, jmGljJ, this);
                    if (K54fJgGL4 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (UI_i9 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL4 = obj;
                }
                List list5 = (List) K54fJgGL4;
                if (list5 != null && !list5.isEmpty()) {
                    List list6 = EffectDef_NDs8Sf.f6rOkeW;
                    ((dLG4I) ((bcOBOeMNL) obj4).getValue()).invoke(new pck673Gn(list5, i2));
                    return rHta768t;
                }
                String J92e0 = ((clnTCv2M) this.ETXmI).J92e0();
                List list7 = EffectDef_NDs8Sf.f6rOkeW;
                ((bcOBOeMNL) obj5).setValue(J92e0);
                return rHta768t;
            case 7:
                int i10 = this.QVd7WzeM;
                if (i10 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd4 = c3510L.f6rOkeW;
                    UylqocfV uylqocfV = new UylqocfV((Context) this.yzolvGg, (String) this.AAWjF6fH, (List) this.LyrUgTu, (AQxJ86p36) obj4, null, 2);
                    this.QVd7WzeM = 1;
                    K54fJgGL5 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd4, uylqocfV, this);
                    if (K54fJgGL5 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i10 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL5 = obj;
                }
                boolean booleanValue = ((Boolean) K54fJgGL5).booleanValue();
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
                clnTCv2M clntcv2m3 = (clnTCv2M) this.ETXmI;
                String DlTIRa = booleanValue ? clntcv2m3.DlTIRa((String) this.AAWjF6fH) : clntcv2m3.ESM3nLVWx();
                List list8 = EffectDef_NDs8Sf.f6rOkeW;
                bcoboemnl.setValue(DlTIRa);
                return rHta768t;
            case 8:
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) this.LyrUgTu;
                int i11 = this.QVd7WzeM;
                if (i11 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    videoView = (VideoView) ((bcOBOeMNL) obj5).getValue();
                    if (videoView == null) {
                        return rHta768t;
                    }
                } else {
                    if (i11 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    videoView = (VideoView) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                while (((Boolean) ((bcOBOeMNL) obj4).getValue()).booleanValue() && ((Integer) ((bcOBOeMNL) this.AAWjF6fH).getValue()) == null) {
                    ((DataModel_rDGEZzxE) this.yzolvGg).ADIKda(videoView.getCurrentPosition());
                    if (rdgezzxe.HFMOOd6dn() <= 0) {
                        int duration = videoView.getDuration();
                        if (duration < 0) {
                            duration = 0;
                        }
                        rdgezzxe.ADIKda(duration);
                    }
                    this.ETXmI = videoView;
                    this.QVd7WzeM = 1;
                    if (EffectDef_vg0.nccOKIk2y(60L, this) == chvqd) {
                        return chvqd;
                    }
                }
                return rHta768t;
            case 9:
                int i12 = this.QVd7WzeM;
                boolean Ads_z4 = false;
                if (i12 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd5 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    F0i9Ax f0i9Ax = new F0i9Ax((Context) this.ETXmI, (String) this.AAWjF6fH, (String) this.yzolvGg, Ads_z4 ? 1 : 0, 1);
                    this.QVd7WzeM = 1;
                    K54fJgGL6 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, f0i9Ax, this);
                    if (K54fJgGL6 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i12 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL6 = obj;
                }
                DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) K54fJgGL6;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj5;
                List list9 = ghiqyibc != null ? (List) ghiqyibc.ADIKda : null;
                if (list9 == null) {
                    list9 = iSrlW8ZYG.ADIKda;
                }
                bcoboemnl2.setValue(list9);
                ((bcOBOeMNL) obj4).setValue(ghiqyibc != null ? (Long) ghiqyibc.AAWjF6fH : null);
                ((bcOBOeMNL) this.LyrUgTu).setValue(Boolean.valueOf(ghiqyibc != null ? ((Boolean) ghiqyibc.QVd7WzeM).booleanValue() : false));
                return rHta768t;
            case 10:
                HENuYcHf hENuYcHf = (HENuYcHf) obj5;
                ?? r22 = this.QVd7WzeM;
                try {
                    try {
                        if (r22 == 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            qXZ6b O6GpiiET = ((umLoksz) this.LyrUgTu).wZgCypW().O6GpiiET(Graphics_k91.VqSO4Lt);
                            O6GpiiET.getClass();
                            xs1PEnk xs1penk4 = new xs1PEnk((lbPc7RGt0) O6GpiiET);
                            AtomicReference atomicReference = hENuYcHf.f6rOkeW;
                            do {
                                xs1penk = (xs1PEnk) atomicReference.get();
                                if (xs1penk != null) {
                                    kmMbNhk kmmbnhk = kmMbNhk.ADIKda;
                                    if (kmmbnhk.compareTo(kmmbnhk) < 0) {
                                        throw new CancellationException("Current mutation had a higher priority");
                                    }
                                }
                            } while (!lwH0w.u7AVZt5(atomicReference, xs1penk, xs1penk4));
                            if (xs1penk != null) {
                                xs1penk.f6rOkeW.f6rOkeW(new vRRS15("Mutation interrupted"));
                            }
                            IIKfq5vsI iIKfq5vsI = hENuYcHf.whjgU;
                            dLG4I dlg4i3 = (dLG4I) obj4;
                            this.LyrUgTu = xs1penk4;
                            this.ETXmI = iIKfq5vsI;
                            this.AAWjF6fH = dlg4i3;
                            this.yzolvGg = hENuYcHf;
                            this.QVd7WzeM = 1;
                            if (iIKfq5vsI.l844Z(this) == chvqd) {
                                return chvqd;
                            }
                            mutex = iIKfq5vsI;
                            dlg4i = dlg4i3;
                            xs1penk2 = xs1penk4;
                        } else {
                            if (r22 != 1) {
                                if (r22 != 2) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                hENuYcHf = (HENuYcHf) this.AAWjF6fH;
                                mutex2 = (Mutex) this.ETXmI;
                                xs1penk3 = (xs1PEnk) this.LyrUgTu;
                                try {
                                    UI_s6jImW7A.rGxYDgGQl(obj);
                                    invoke = obj;
                                    lwH0w.u7AVZt5(hENuYcHf.f6rOkeW, xs1penk3, null);
                                    ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                                    return invoke;
                                } catch (Throwable th2) {
                                    th = th2;
                                    lwH0w.u7AVZt5(hENuYcHf.f6rOkeW, xs1penk3, null);
                                    throw th;
                                }
                            }
                            hENuYcHf = (HENuYcHf) this.yzolvGg;
                            dlg4i = (dLG4I) this.AAWjF6fH;
                            mutex = (Mutex) this.ETXmI;
                            xs1penk2 = (xs1PEnk) this.LyrUgTu;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        }
                        this.LyrUgTu = xs1penk2;
                        this.ETXmI = mutex;
                        this.AAWjF6fH = hENuYcHf;
                        this.yzolvGg = null;
                        this.QVd7WzeM = 2;
                        invoke = dlg4i.invoke(this);
                        if (invoke == chvqd) {
                            return chvqd;
                        }
                        mutex2 = mutex;
                        xs1penk3 = xs1penk2;
                        lwH0w.u7AVZt5(hENuYcHf.f6rOkeW, xs1penk3, null);
                        ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                        return invoke;
                    } catch (Throwable th3) {
                        th = th3;
                        xs1penk3 = xs1penk2;
                        lwH0w.u7AVZt5(hENuYcHf.f6rOkeW, xs1penk3, null);
                        throw th;
                    }
                } catch (Throwable th4) {
                    ((IIKfq5vsI) r22).pCMOplmOO(null);
                    throw th4;
                }
            case 11:
                int i13 = this.QVd7WzeM;
                if (i13 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd6 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG2 = Mw1GEbyG.QVd7WzeM;
                    Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc((Context) this.yzolvGg, (Rz1sug) this.LyrUgTu, (bcOBOeMNL) obj5, (Skjdi) null, 23);
                    this.QVd7WzeM = 1;
                    K54fJgGL7 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG2, ryQn1YFc, this);
                    break;
                } else {
                    if (i13 != 1) {
                        if (i13 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL7 = obj;
                }
                String str3 = (String) K54fJgGL7;
                ((bcOBOeMNL) obj4).setValue(Boolean.FALSE);
                RbHtkTk rbHtkTk = (RbHtkTk) this.ETXmI;
                clnTCv2M clntcv2m4 = (clnTCv2M) this.AAWjF6fH;
                String m7Td3MS0 = str3 != null ? clntcv2m4.m7Td3MS0(str3) : clntcv2m4.FmY8vzddI();
                this.QVd7WzeM = 2;
                if (RbHtkTk.whjgU(rbHtkTk, m7Td3MS0, this) != chvqd) {
                    return rHta768t;
                }
                return chvqd;
            case 12:
                int i14 = this.QVd7WzeM;
                if (i14 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd7 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG3 = Mw1GEbyG.QVd7WzeM;
                    JmGljJ jmGljJ2 = new JmGljJ((Context) this.AAWjF6fH, (Uri) this.yzolvGg, (clnTCv2M) this.LyrUgTu, null, 12);
                    this.QVd7WzeM = 1;
                    K54fJgGL8 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG3, jmGljJ2, this);
                    break;
                } else {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL8 = obj;
                }
                tjvwl tjvwlVar = PoseTrack_DlZn4.f6rOkeW;
                ((bcOBOeMNL) obj5).setValue(Boolean.FALSE);
                if (K54fJgGL8 instanceof RVgEy8L) {
                    ((bcOBOeMNL) obj4).setValue((RVgEy8L) K54fJgGL8);
                    return rHta768t;
                }
                if (!(K54fJgGL8 instanceof String)) {
                    return rHta768t;
                }
                this.QVd7WzeM = 2;
                if (RbHtkTk.whjgU((RbHtkTk) this.ETXmI, (String) K54fJgGL8, this) != chvqd) {
                    return rHta768t;
                }
                return chvqd;
            case 13:
                int i15 = this.QVd7WzeM;
                if (i15 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    context = (Context) this.yzolvGg;
                    clntcv2m = (clnTCv2M) obj4;
                    this.ETXmI = context;
                    this.AAWjF6fH = clntcv2m;
                    this.QVd7WzeM = 1;
                    HFMOOd6dn = oEHRlpc.f6rOkeW.HFMOOd6dn(context, ((INj0gv) this.LyrUgTu).f6rOkeW, (String) obj5, this);
                    if (HFMOOd6dn == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i15 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    clnTCv2M clntcv2m5 = (clnTCv2M) this.AAWjF6fH;
                    Context context3 = (Context) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    clntcv2m = clntcv2m5;
                    context = context3;
                    HFMOOd6dn = obj;
                }
                if (((Boolean) HFMOOd6dn).booleanValue()) {
                    return rHta768t;
                }
                UI_exqX7Ra.whjgU(context, !oEHRlpc.UgSSdblux() ? clntcv2m.hpecdqBCZ() : clntcv2m.K54fJgGL(), true);
                return rHta768t;
            case 14:
                XNqlM46 xNqlM46 = (XNqlM46) this.ETXmI;
                int i16 = this.QVd7WzeM;
                if (i16 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    rJLQppS60 rjlqpps60 = new rJLQppS60((umLoksz) this.AAWjF6fH, (GDlMcAC) this.yzolvGg, (dLG4I) this.LyrUgTu, (dLG4I) obj5, (dLG4I) obj4, new X6v89H4g(xNqlM46), null);
                    this.QVd7WzeM = 1;
                    return EffectDef_a21.j8bBm6Bc(xNqlM46, rjlqpps60, this) == chvqd ? chvqd : rHta768t;
                }
                if (i16 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return rHta768t;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                UI_DMjHHT dMjHHT = (UI_DMjHHT) obj5;
                fQrfCTWK fqrfctwk = (fQrfCTWK) this.LyrUgTu;
                int i17 = this.QVd7WzeM;
                ?? r4 = 0;
                r4 = 0;
                try {
                    if (i17 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        umLoksz umloksz2 = (umLoksz) this.AAWjF6fH;
                        try {
                            YNVL1 ynvl1 = (YNVL1) ((DataModel_EyVXRY) this.ETXmI).ADIKda;
                            if (ynvl1 != null) {
                                w53NJuo74 f6rOkeW2 = PoseTrack_LJ0aewi8N.f6rOkeW(((View) obj4).getContext().getApplicationContext());
                                ynvl1.ADIKda.ADIKda(((Number) f6rOkeW2.getValue()).floatValue());
                                r2 = EffectDef_kpF3wsvz.udFZ2CUi(umloksz2, null, null, new Graphics_cGuGna(f6rOkeW2, ynvl1, (Skjdi) r4, 24), 3);
                            } else {
                                r2 = 0;
                            }
                            fyL4l = (PoseTrack_FyL4l) this.yzolvGg;
                            this.AAWjF6fH = r2;
                            this.QVd7WzeM = 1;
                        } catch (Throwable th5) {
                            th = th5;
                            r2 = 0;
                        }
                        try {
                            Object K54fJgGL9 = EffectDef_kpF3wsvz.K54fJgGL(fyL4l.f6rOkeW, new PoseTrack_qenqFZ4(fyL4l, new duc929Evb(fyL4l, null), EffectDef_gFtJR2g0.A05T2PMh(getContext()), (Skjdi) r4, 12), this);
                            if (K54fJgGL9 != chvqd) {
                                K54fJgGL9 = rHta768t;
                            }
                            if (K54fJgGL9 != chvqd) {
                                K54fJgGL9 = rHta768t;
                            }
                            if (K54fJgGL9 == chvqd) {
                                return chvqd;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            r4 = 0;
                            if (r2 != 0) {
                                r2.f6rOkeW(r4);
                            }
                            fqrfctwk.HFMOOd6dn().UgSSdblux(dMjHHT);
                            throw th;
                        }
                    } else {
                        if (i17 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        r2 = (lbPc7RGt0) this.AAWjF6fH;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    if (r2 != 0) {
                        r2.f6rOkeW(null);
                    }
                    fqrfctwk.HFMOOd6dn().UgSSdblux(dMjHHT);
                    return rHta768t;
                } catch (Throwable th7) {
                    th = th7;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public UI_ruZAPGb(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, DataModel_rDGEZzxE rdgezzxe, DataModel_rDGEZzxE rdgezzxe2, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 8;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.AAWjF6fH = bcoboemnl3;
        this.yzolvGg = rdgezzxe;
        this.LyrUgTu = rdgezzxe2;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_ruZAPGb(int i, Skjdi skjdi, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Object obj, Object obj2, Object obj3) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.AAWjF6fH = obj2;
        this.yzolvGg = obj3;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.LyrUgTu = bcoboemnl3;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_ruZAPGb(Object obj, Object obj2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.wZgCypW = obj;
        this.K9OlLG = obj2;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_ruZAPGb(Object obj, Object obj2, Object obj3, Object obj4, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.yzolvGg = obj;
        this.LyrUgTu = obj2;
        this.wZgCypW = obj3;
        this.K9OlLG = obj4;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_ruZAPGb(Object obj, Object obj2, Object obj3, Object obj4, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.AAWjF6fH = obj2;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_ruZAPGb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.yzolvGg = obj2;
        this.LyrUgTu = obj3;
        this.wZgCypW = obj4;
        this.K9OlLG = obj5;
    }
}
