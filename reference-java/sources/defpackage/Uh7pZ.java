package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class Uh7pZ extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object K9OlLG;
    public Object LyrUgTu;
    public /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Uh7pZ(tVNqZI tvnqzi, MLInfer_qojzka qojzkaVar, String str, PoseTrack_gUo9vfan guo9vfan, LwZVNYDJ8 lwZVNYDJ8, DataModel_yluye yluyeVar, H2ruV h2ruV, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 0;
        this.ETXmI = tvnqzi;
        this.yzolvGg = qojzkaVar;
        this.LyrUgTu = str;
        this.wZgCypW = guo9vfan;
        this.K9OlLG = lwZVNYDJ8;
        this.QVd7WzeM = yluyeVar;
        this.VqSO4Lt = h2ruV;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.VqSO4Lt;
        switch (i) {
            case 0:
                return new Uh7pZ((tVNqZI) this.ETXmI, (MLInfer_qojzka) this.yzolvGg, (String) this.LyrUgTu, (PoseTrack_gUo9vfan) this.wZgCypW, (LwZVNYDJ8) this.K9OlLG, (DataModel_yluye) this.QVd7WzeM, (H2ruV) obj2, skjdi);
            case 1:
                return new Uh7pZ((Context) this.ETXmI, (Uri) this.yzolvGg, (DataModel_yluye) this.QVd7WzeM, (clnTCv2M) this.LyrUgTu, (bcOBOeMNL) this.wZgCypW, (bcOBOeMNL) this.K9OlLG, (bcOBOeMNL) obj2, skjdi);
            case 2:
                return new Uh7pZ(2, skjdi, (bcOBOeMNL) this.wZgCypW, (bcOBOeMNL) this.K9OlLG, (bcOBOeMNL) this.QVd7WzeM, (x1tKun) this.yzolvGg, (Context) this.LyrUgTu, (bcOBOeMNL) obj2);
            case 3:
                return new Uh7pZ(3, skjdi, (bcOBOeMNL) this.wZgCypW, (bcOBOeMNL) this.K9OlLG, (bcOBOeMNL) this.QVd7WzeM, (bcOBOeMNL) this.yzolvGg, (bcOBOeMNL) this.LyrUgTu, (Context) obj2);
            case 4:
                Uh7pZ uh7pZ = new Uh7pZ((ThEksu) this.K9OlLG, (yfLoAoYqJ) this.QVd7WzeM, (dLG4I) obj2, skjdi, 4);
                uh7pZ.wZgCypW = obj;
                return uh7pZ;
            case 5:
                return new Uh7pZ((String) this.LyrUgTu, (Context) this.ETXmI, (String) this.yzolvGg, (bcOBOeMNL) this.wZgCypW, (bcOBOeMNL) this.K9OlLG, (bcOBOeMNL) this.QVd7WzeM, (bcOBOeMNL) obj2, skjdi);
            case 6:
                Uh7pZ uh7pZ2 = new Uh7pZ((ThEksu) this.K9OlLG, (LhQ5LrUVs) this.QVd7WzeM, (dLG4I) obj2, skjdi, 6);
                uh7pZ2.wZgCypW = obj;
                return uh7pZ2;
            case 7:
                Uh7pZ uh7pZ3 = new Uh7pZ((Long) this.LyrUgTu, (wrznDVW) this.wZgCypW, (l7wYZH) this.K9OlLG, (EXaioM) this.QVd7WzeM, (k2Ltq) obj2, skjdi, 7);
                uh7pZ3.yzolvGg = obj;
                return uh7pZ3;
            case 8:
                Uh7pZ uh7pZ4 = new Uh7pZ((OeH2scV0n) obj2, skjdi);
                uh7pZ4.QVd7WzeM = obj;
                return uh7pZ4;
            default:
                Uh7pZ uh7pZ5 = new Uh7pZ((ContentResolver) this.LyrUgTu, (Uri) this.wZgCypW, (uBWdrgA) this.K9OlLG, (aUIWPV) this.QVd7WzeM, (Context) obj2, skjdi, 9);
                uh7pZ5.yzolvGg = obj;
                return uh7pZ5;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((Uh7pZ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((Uh7pZ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 2:
                return ((Uh7pZ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 3:
                return ((Uh7pZ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 4:
                return ((Uh7pZ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 5:
                return ((Uh7pZ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 6:
                return ((Uh7pZ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 7:
                return ((Uh7pZ) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 8:
                ((Uh7pZ) create((YwNa7r) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return cHVQD.ADIKda;
            default:
                return ((Uh7pZ) create((YwNa7r) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x0340, code lost:
    
        if (r3.l844Z(r25) == r2) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0090, code lost:
    
        if (r5.ul9uLJUM(r9, r25) == r7) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0484, code lost:
    
        if (r3.l844Z(r25) == r2) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x07b5, code lost:
    
        if (r11 == null) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0237, code lost:
    
        r8 = r26;
        r2 = 3;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #10 {all -> 0x002a, blocks: (B:9:0x0025, B:11:0x0059, B:17:0x0066, B:19:0x006e, B:27:0x003b, B:30:0x0050), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018d A[Catch: all -> 0x00c7, TryCatch #7 {all -> 0x00c7, blocks: (B:41:0x00c1, B:44:0x0172, B:49:0x0188, B:51:0x018d, B:53:0x0195, B:55:0x01aa, B:57:0x01b8, B:59:0x01c2, B:64:0x01eb, B:69:0x01fa, B:75:0x0214, B:77:0x021d, B:87:0x0248, B:88:0x024b, B:91:0x01d3, B:100:0x01de, B:107:0x00e7, B:110:0x0104, B:117:0x0141, B:123:0x0158, B:132:0x025b, B:133:0x025e, B:71:0x0209, B:74:0x0211, B:83:0x0244, B:84:0x0247, B:73:0x020d, B:119:0x014d, B:122:0x0155, B:129:0x0257, B:130:0x025a), top: B:35:0x00a3, inners: #0, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x024c A[LOOP:0: B:50:0x018b->B:66:0x024c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v31, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v39, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v46, types: [int] */
    /* JADX WARN: Type inference failed for: r6v47, types: [Net_UkNN4wF] */
    /* JADX WARN: Type inference failed for: r6v53, types: [Net_UkNN4wF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v54, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v62, types: [Net_UkNN4wF] */
    /* JADX WARN: Type inference failed for: r6v68 */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0090 -> B:11:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0236 -> B:41:0x0237). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean Ads_z;
        Object K54fJgGL;
        float f;
        String str;
        List w1oFEcp8;
        DataModel_yluye yluyeVar;
        Object K54fJgGL2;
        Object K54fJgGL3;
        bcOBOeMNL bcoboemnl;
        Object K54fJgGL4;
        GF520cF gF520cF;
        GF520cF gF520cF2;
        IIKfq5vsI iIKfq5vsI;
        dLG4I dlg4i;
        GF520cF gF520cF3;
        Object invoke;
        Mutex mutex;
        Object K54fJgGL5;
        yx2laf yx2lafVar;
        IIKfq5vsI iIKfq5vsI2;
        dLG4I dlg4i2;
        yx2laf yx2lafVar2;
        Object invoke2;
        Mutex mutex2;
        Object K54fJgGL6;
        YwNa7r ywNa7r;
        Kbp5XgXS7 kbp5XgXS7;
        dLG4I xWtVkYo;
        A9rhusi3U whjgU;
        Object obj2;
        Object obj3;
        Set set;
        int i;
        A9rhusi3U a9rhusi3U;
        char c;
        pXEiAqk O6GpiiET;
        long j;
        Net_UkNN4wF ukNN4wF;
        YwNa7r ywNa7r2;
        HbTBl hbTBl;
        Object obj4;
        int i2 = 0;
        int i3 = 2;
        int i4 = 1;
        Skjdi skjdi = null;
        switch (this.ADIKda) {
            case 0:
                MLInfer_qojzka qojzkaVar = (MLInfer_qojzka) this.yzolvGg;
                String str2 = (String) this.LyrUgTu;
                tVNqZI tvnqzi = (tVNqZI) this.ETXmI;
                cHVQD chvqd = cHVQD.ADIKda;
                int i5 = this.AAWjF6fH;
                String str3 = null;
                boolean z2 = false;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc(this.K9OlLG, this.QVd7WzeM, this.VqSO4Lt, (Skjdi) (z2 ? 1 : 0), 4);
                    Ads_z = true;
                    this.AAWjF6fH = 1;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, ryQn1YFc, this);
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
                    Ads_z = true;
                }
                H2ruV h2ruV = (H2ruV) K54fJgGL;
                if (h2ruV != null && tvnqzi.l844Z() == qojzkaVar && !tvnqzi.ul9uLJUM() && EffectDef_kpF3wsvz.efpUr(tvnqzi.UgSSdblux(), str2) && qojzkaVar != null) {
                    boolean booleanValue = ((Boolean) tvnqzi.ul9uLJUM.getValue()).booleanValue();
                    float f2 = ((PoseTrack_gUo9vfan) this.wZgCypW).HFMOOd6dn / 2.0f;
                    float f3 = h2ruV.f6rOkeW;
                    List list = qojzkaVar.f6rOkeW;
                    if (list.size() >= 128) {
                        yluyeVar = new DataModel_yluye(qojzkaVar, null);
                    } else {
                        if (str2 != null) {
                            if (!list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (EffectDef_kpF3wsvz.efpUr(((nQ7HfUn) it.next()).f6rOkeW, str2)) {
                                    }
                                }
                            }
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return null;
                        }
                        boolean z3 = (!booleanValue || Math.abs(f3 - f2) <= 1.0E-4f) ? false : Ads_z;
                        if (!z3 || list.size() + 2 <= 128) {
                            int i6 = qojzkaVar.whjgU;
                            if (i6 > 2147483645) {
                                yluyeVar = new DataModel_yluye(qojzkaVar, null);
                            } else {
                                String pCMOplmOO = lwH0w.pCMOplmOO(i6, "Joint");
                                String str4 = f3 > f2 ? "_L" : "_R";
                                String valueOf = String.valueOf(i6);
                                if (z3) {
                                    f = 2.0f;
                                    str = str4;
                                } else {
                                    f = 2.0f;
                                    str = "";
                                }
                                nQ7HfUn nq7hfun = new nQ7HfUn(valueOf, pCMOplmOO.concat(str), str2, h2ruV);
                                if (z3) {
                                    if (str2 != null) {
                                        Ary37 ary37 = (Ary37) qojzkaVar.whjgU().whjgU.get(str2);
                                        if (ary37 != null) {
                                            str3 = ary37.l844Z;
                                            break;
                                        }
                                    }
                                    str3 = str2;
                                    w1oFEcp8 = oq9Xze3p.w1oFEcp8(nq7hfun, new nQ7HfUn(String.valueOf(i6 + 1), pCMOplmOO.concat(str4.equals("_L") ? "_R" : "_L"), str3, new H2ruV((f2 * f) - f3, h2ruV.whjgU, h2ruV.ezDzCv6)));
                                } else {
                                    w1oFEcp8 = Timeline_xc1.LjzdkTaiR(nq7hfun);
                                }
                                yluyeVar = new DataModel_yluye(new MLInfer_qojzka(BVWVeKmIb.UwABhz(w1oFEcp8, list), w1oFEcp8.size() + i6), valueOf);
                            }
                        } else {
                            yluyeVar = new DataModel_yluye(qojzkaVar, null);
                        }
                    }
                    MLInfer_qojzka qojzkaVar2 = (MLInfer_qojzka) yluyeVar.ADIKda;
                    String str5 = (String) yluyeVar.AAWjF6fH;
                    tvnqzi.AAWjF6fH(qojzkaVar2);
                    if (str5 != null) {
                        str2 = str5;
                    }
                    tvnqzi.QVd7WzeM(str2);
                }
                return RHta768t.f6rOkeW;
            case 1:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                DataModel_yluye yluyeVar2 = (DataModel_yluye) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.wZgCypW;
                Context context = (Context) this.ETXmI;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.VqSO4Lt;
                cHVQD chvqd2 = cHVQD.ADIKda;
                int i7 = this.AAWjF6fH;
                try {
                    if (i7 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        this.AAWjF6fH = 1;
                        NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                        K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new Graphics_bJWLYsao(context, (Uri) this.yzolvGg, skjdi, 1), this);
                        if (K54fJgGL2 == chvqd2) {
                            return chvqd2;
                        }
                    } else {
                        if (i7 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        K54fJgGL2 = obj;
                    }
                    tvAmOQAiJ tvamoqaij = (tvAmOQAiJ) K54fJgGL2;
                    if (((Model3D_eCfmV) bcoboemnl2.getValue()).VqSO4Lt.equals(yluyeVar2.ADIKda)) {
                        if (tvamoqaij == null) {
                            UI_exqX7Ra.whjgU(context, ((clnTCv2M) this.LyrUgTu).yAUw8y4(), true);
                        } else {
                            ((dLG4I) ((bcOBOeMNL) this.K9OlLG).getValue()).invoke(((Model3D_eCfmV) bcoboemnl2.getValue()).kpJ6UDC((String) yluyeVar2.AAWjF6fH, tvamoqaij));
                        }
                    }
                    bcoboemnl3.setValue(Boolean.FALSE);
                    return rHta768t;
                } catch (Throwable th) {
                    bcoboemnl3.setValue(Boolean.FALSE);
                    throw th;
                }
            case 2:
                x1tKun x1tkun = (x1tKun) this.yzolvGg;
                cHVQD chvqd3 = cHVQD.ADIKda;
                int Ads_i8 = this.AAWjF6fH;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    String str6 = x1tkun.f6rOkeW;
                    str6.getClass();
                    String obj5 = FrFCZD.KGq6Kc274(str6).toString();
                    Pattern compile = Pattern.compile("[^A-Za-z0-9 _-]");
                    compile.getClass();
                    obj5.getClass();
                    String replaceAll = compile.matcher(obj5).replaceAll(" ");
                    replaceAll.getClass();
                    Pattern compile2 = Pattern.compile("\\s+");
                    compile2.getClass();
                    String replaceAll2 = compile2.matcher(replaceAll).replaceAll(" ");
                    replaceAll2.getClass();
                    String DVehOvVpO = FrFCZD.DVehOvVpO(40, FrFCZD.KGq6Kc274(replaceAll2).toString());
                    if (DVehOvVpO.length() == 0) {
                        DVehOvVpO = "Project";
                    }
                    String concat = DVehOvVpO.concat(".kf");
                    bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.QVd7WzeM;
                    NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    UylqocfV uylqocfV = new UylqocfV((Context) this.LyrUgTu, concat, x1tkun, (bcOBOeMNL) this.wZgCypW, (bcOBOeMNL) this.K9OlLG, null, 8);
                    this.ETXmI = bcoboemnl4;
                    this.AAWjF6fH = 1;
                    K54fJgGL3 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, uylqocfV, this);
                    if (K54fJgGL3 == chvqd3) {
                        return chvqd3;
                    }
                    bcoboemnl = bcoboemnl4;
                } else {
                    if (Ads_i8 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bcoboemnl = (bcOBOeMNL) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL3 = obj;
                }
                bcoboemnl.setValue((Pa2MyEa) K54fJgGL3);
                ((bcOBOeMNL) this.VqSO4Lt).setValue(Boolean.FALSE);
                return RHta768t.f6rOkeW;
            case 3:
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.K9OlLG;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) this.LyrUgTu;
                RHta768t rHta768t2 = RHta768t.f6rOkeW;
                cHVQD chvqd4 = cHVQD.ADIKda;
                int UI_i9 = this.AAWjF6fH;
                if (UI_i9 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) this.yzolvGg;
                    String[] strArr = PoseTrack_NsY7FF5b.l844Z;
                    if (((Number) bcoboemnl7.getValue()).intValue() != 2) {
                        bcoboemnl6.setValue(iSrlW8ZYG.ADIKda);
                    } else if (((Boolean) ((bcOBOeMNL) this.wZgCypW).getValue()).booleanValue()) {
                        bcoboemnl5.setValue(Boolean.TRUE);
                        ((bcOBOeMNL) this.QVd7WzeM).setValue(null);
                        NYQxJsd nYQxJsd4 = c3510L.f6rOkeW;
                        Mw1GEbyG mw1GEbyG2 = Mw1GEbyG.QVd7WzeM;
                        tfBHJ tfbhj = new tfBHJ((Context) this.VqSO4Lt, skjdi, 1);
                        this.ETXmI = bcoboemnl6;
                        this.AAWjF6fH = 1;
                        K54fJgGL4 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG2, tfbhj, this);
                        if (K54fJgGL4 == chvqd4) {
                            return chvqd4;
                        }
                    }
                    return rHta768t2;
                }
                if (UI_i9 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bcoboemnl6 = (bcOBOeMNL) this.ETXmI;
                UI_s6jImW7A.rGxYDgGQl(obj);
                K54fJgGL4 = obj;
                String[] strArr2 = PoseTrack_NsY7FF5b.l844Z;
                bcoboemnl6.setValue((List) K54fJgGL4);
                bcoboemnl5.setValue(Boolean.FALSE);
                return rHta768t2;
            case 4:
                yfLoAoYqJ yfloaoyqj = (yfLoAoYqJ) this.QVd7WzeM;
                Object obj6 = cHVQD.ADIKda;
                int i10 = this.AAWjF6fH;
                try {
                    try {
                        if (i10 == 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            umLoksz umloksz = (umLoksz) this.wZgCypW;
                            ThEksu thEksu = (ThEksu) this.K9OlLG;
                            qXZ6b O6GpiiET2 = umloksz.wZgCypW().O6GpiiET(Graphics_k91.VqSO4Lt);
                            O6GpiiET2.getClass();
                            gF520cF = new GF520cF(thEksu, (lbPc7RGt0) O6GpiiET2);
                            AtomicReference atomicReference = yfloaoyqj.f6rOkeW;
                            do {
                                gF520cF2 = (GF520cF) atomicReference.get();
                                if (gF520cF2 != null && gF520cF.f6rOkeW.compareTo(gF520cF2.f6rOkeW) < 0) {
                                    throw new CancellationException("Current mutation had a higher priority");
                                }
                            } while (!lwH0w.u7AVZt5(atomicReference, gF520cF2, gF520cF));
                            if (gF520cF2 != null) {
                                gF520cF2.whjgU.f6rOkeW(null);
                            }
                            iIKfq5vsI = yfloaoyqj.whjgU;
                            dlg4i = (dLG4I) this.VqSO4Lt;
                            this.wZgCypW = gF520cF;
                            this.ETXmI = iIKfq5vsI;
                            this.yzolvGg = dlg4i;
                            this.LyrUgTu = yfloaoyqj;
                            this.AAWjF6fH = 1;
                            break;
                        } else {
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                yfloaoyqj = (yfLoAoYqJ) this.yzolvGg;
                                mutex = (Mutex) this.ETXmI;
                                gF520cF3 = (GF520cF) this.wZgCypW;
                                try {
                                    UI_s6jImW7A.rGxYDgGQl(obj);
                                    invoke = obj;
                                    lwH0w.u7AVZt5(yfloaoyqj.f6rOkeW, gF520cF3, null);
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    return invoke;
                                } catch (Throwable th2) {
                                    th = th2;
                                    lwH0w.u7AVZt5(yfloaoyqj.f6rOkeW, gF520cF3, null);
                                    throw th;
                                }
                            }
                            yfloaoyqj = (yfLoAoYqJ) this.LyrUgTu;
                            dLG4I dlg4i3 = (dLG4I) this.yzolvGg;
                            ?? r4 = (Mutex) this.ETXmI;
                            GF520cF gF520cF4 = (GF520cF) this.wZgCypW;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            dlg4i = dlg4i3;
                            iIKfq5vsI = r4;
                            gF520cF = gF520cF4;
                        }
                        this.wZgCypW = gF520cF;
                        this.ETXmI = iIKfq5vsI;
                        this.yzolvGg = yfloaoyqj;
                        this.LyrUgTu = null;
                        this.AAWjF6fH = 2;
                        invoke = dlg4i.invoke(this);
                        if (invoke != obj6) {
                            mutex = iIKfq5vsI;
                            gF520cF3 = gF520cF;
                            lwH0w.u7AVZt5(yfloaoyqj.f6rOkeW, gF520cF3, null);
                            ((IIKfq5vsI) mutex).pCMOplmOO(null);
                            return invoke;
                        }
                        return obj6;
                    } catch (Throwable th3) {
                        th = th3;
                        gF520cF3 = gF520cF;
                        lwH0w.u7AVZt5(yfloaoyqj.f6rOkeW, gF520cF3, null);
                        throw th;
                    }
                } finally {
                }
            case 5:
                String str7 = (String) this.LyrUgTu;
                cHVQD chvqd5 = cHVQD.ADIKda;
                int i11 = this.AAWjF6fH;
                Skjdi skjdi2 = null;
                if (i11 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd5 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG3 = Mw1GEbyG.QVd7WzeM;
                    F0i9Ax f0i9Ax = new F0i9Ax((Context) this.ETXmI, str7, (String) this.yzolvGg, skjdi2, 2);
                    this.AAWjF6fH = 1;
                    K54fJgGL5 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG3, f0i9Ax, this);
                    if (K54fJgGL5 == chvqd5) {
                        return chvqd5;
                    }
                } else {
                    if (i11 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL5 = obj;
                }
                Timeline_CIEeezFy cIEeezFy = (Timeline_CIEeezFy) K54fJgGL5;
                ((bcOBOeMNL) this.wZgCypW).setValue(cIEeezFy != null ? new DataModel_yluye(str7, cIEeezFy) : null);
                ((bcOBOeMNL) this.K9OlLG).setValue(str7);
                ((bcOBOeMNL) this.QVd7WzeM).setValue(W9XynOIJ.AAWjF6fH);
                ((bcOBOeMNL) this.VqSO4Lt).setValue(null);
                return RHta768t.f6rOkeW;
            case 6:
                LhQ5LrUVs lhQ5LrUVs = (LhQ5LrUVs) this.QVd7WzeM;
                Object obj7 = cHVQD.ADIKda;
                int i12 = this.AAWjF6fH;
                try {
                    try {
                        if (i12 == 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            umLoksz umloksz2 = (umLoksz) this.wZgCypW;
                            ThEksu thEksu2 = (ThEksu) this.K9OlLG;
                            qXZ6b O6GpiiET3 = umloksz2.wZgCypW().O6GpiiET(Graphics_k91.VqSO4Lt);
                            O6GpiiET3.getClass();
                            yx2lafVar = new yx2laf(thEksu2, (lbPc7RGt0) O6GpiiET3);
                            LhQ5LrUVs.f6rOkeW(lhQ5LrUVs, yx2lafVar);
                            iIKfq5vsI2 = lhQ5LrUVs.whjgU;
                            dlg4i2 = (dLG4I) this.VqSO4Lt;
                            this.wZgCypW = yx2lafVar;
                            this.ETXmI = iIKfq5vsI2;
                            this.yzolvGg = dlg4i2;
                            this.LyrUgTu = lhQ5LrUVs;
                            this.AAWjF6fH = 1;
                            break;
                        } else {
                            if (i12 != 1) {
                                if (i12 != 2) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                lhQ5LrUVs = (LhQ5LrUVs) this.yzolvGg;
                                mutex2 = (Mutex) this.ETXmI;
                                yx2lafVar2 = (yx2laf) this.wZgCypW;
                                try {
                                    UI_s6jImW7A.rGxYDgGQl(obj);
                                    invoke2 = obj;
                                    lwH0w.u7AVZt5(lhQ5LrUVs.f6rOkeW, yx2lafVar2, null);
                                    ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                                    return invoke2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    lwH0w.u7AVZt5(lhQ5LrUVs.f6rOkeW, yx2lafVar2, null);
                                    throw th;
                                }
                            }
                            lhQ5LrUVs = (LhQ5LrUVs) this.LyrUgTu;
                            dLG4I dlg4i4 = (dLG4I) this.yzolvGg;
                            ?? MediaCodec_r42 = (Mutex) this.ETXmI;
                            yx2laf yx2lafVar3 = (yx2laf) this.wZgCypW;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            dlg4i2 = dlg4i4;
                            iIKfq5vsI2 = MediaCodec_r42;
                            yx2lafVar = yx2lafVar3;
                        }
                        this.wZgCypW = yx2lafVar;
                        this.ETXmI = iIKfq5vsI2;
                        this.yzolvGg = lhQ5LrUVs;
                        this.LyrUgTu = null;
                        this.AAWjF6fH = 2;
                        invoke2 = dlg4i2.invoke(this);
                        if (invoke2 != obj7) {
                            mutex2 = iIKfq5vsI2;
                            yx2lafVar2 = yx2lafVar;
                            lwH0w.u7AVZt5(lhQ5LrUVs.f6rOkeW, yx2lafVar2, null);
                            ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                            return invoke2;
                        }
                        return obj7;
                    } catch (Throwable th5) {
                        th = th5;
                        yx2lafVar2 = yx2lafVar;
                        lwH0w.u7AVZt5(lhQ5LrUVs.f6rOkeW, yx2lafVar2, null);
                        throw th;
                    }
                } finally {
                }
            case 7:
                zmkw5BaB zmkw5bab = (zmkw5BaB) this.yzolvGg;
                cHVQD chvqd6 = cHVQD.ADIKda;
                int i13 = this.AAWjF6fH;
                if (i13 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd6 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG4 = Mw1GEbyG.QVd7WzeM;
                    UylqocfV uylqocfV2 = new UylqocfV((Long) this.LyrUgTu, (wrznDVW) this.wZgCypW, (l7wYZH) this.K9OlLG, (EXaioM) this.QVd7WzeM, (k2Ltq) this.VqSO4Lt, null, 11);
                    this.yzolvGg = null;
                    this.ETXmI = zmkw5bab;
                    this.AAWjF6fH = 1;
                    K54fJgGL6 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG4, uylqocfV2, this);
                    if (K54fJgGL6 == chvqd6) {
                        return chvqd6;
                    }
                } else {
                    if (i13 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zmkw5bab = (zmkw5BaB) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL6 = obj;
                }
                zmkw5bab.setValue(K54fJgGL6);
                return RHta768t.f6rOkeW;
            case 8:
                cHVQD chvqd7 = cHVQD.ADIKda;
                ?? UI_r6 = this.AAWjF6fH;
                try {
                    if (UI_r6 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        ywNa7r = (YwNa7r) this.QVd7WzeM;
                        kbp5XgXS7 = new Kbp5XgXS7();
                        xWtVkYo = new PoseTrack_XWtVkYo(25, kbp5XgXS7);
                        whjgU = EffectDef_kpF3wsvz.whjgU(Integer.MAX_VALUE, 6, null);
                        PoseTrack_QEu4ziTZ qEu4ziTZ = new PoseTrack_QEu4ziTZ(i4, whjgU);
                        PoseTrack_ZdhyOTyW9.UgSSdblux(PoseTrack_ZdhyOTyW9.f6rOkeW);
                        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                            PoseTrack_ZdhyOTyW9.pCMOplmOO = BVWVeKmIb.Iae6nVod2(PoseTrack_ZdhyOTyW9.pCMOplmOO, qEu4ziTZ);
                        }
                        UI_r6 = new Net_UkNN4wF(12, qEu4ziTZ);
                        pXEiAqk O6GpiiET4 = PoseTrack_ZdhyOTyW9.QVd7WzeM().O6GpiiET(xWtVkYo);
                        OeH2scV0n oeH2scV0n = (OeH2scV0n) this.VqSO4Lt;
                        try {
                            pXEiAqk AAWjF6fH = O6GpiiET4.AAWjF6fH();
                            try {
                                Object f6rOkeW = oeH2scV0n.f6rOkeW();
                                O6GpiiET4.ezDzCv6();
                                this.QVd7WzeM = ywNa7r;
                                this.ETXmI = kbp5XgXS7;
                                this.yzolvGg = xWtVkYo;
                                this.LyrUgTu = whjgU;
                                this.wZgCypW = UI_r6;
                                this.K9OlLG = f6rOkeW;
                                this.AAWjF6fH = 1;
                                if (ywNa7r.ul9uLJUM(f6rOkeW, this) == chvqd7) {
                                    return chvqd7;
                                }
                                obj2 = f6rOkeW;
                                ukNN4wF = UI_r6;
                            } finally {
                                pXEiAqk.VqSO4Lt(AAWjF6fH);
                            }
                        } finally {
                        }
                    } else if (UI_r6 == 1) {
                        obj2 = this.K9OlLG;
                        Net_UkNN4wF ukNN4wF2 = (Net_UkNN4wF) this.wZgCypW;
                        whjgU = (A9rhusi3U) this.LyrUgTu;
                        xWtVkYo = (dLG4I) this.yzolvGg;
                        kbp5XgXS7 = (Kbp5XgXS7) this.ETXmI;
                        ywNa7r = (YwNa7r) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        ukNN4wF = ukNN4wF2;
                    } else if (UI_r6 == 2) {
                        obj2 = this.K9OlLG;
                        Net_UkNN4wF ukNN4wF3 = (Net_UkNN4wF) this.wZgCypW;
                        whjgU = (A9rhusi3U) this.LyrUgTu;
                        xWtVkYo = (dLG4I) this.yzolvGg;
                        kbp5XgXS7 = (Kbp5XgXS7) this.ETXmI;
                        ywNa7r = (YwNa7r) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        obj3 = obj;
                        UI_r6 = ukNN4wF3;
                        set = (Set) obj3;
                        i = i2;
                        while (true) {
                            if (i != 0) {
                                Object[] objArr = kbp5XgXS7.whjgU;
                                long[] jArr = kbp5XgXS7.f6rOkeW;
                                int length = jArr.length - i3;
                                if (length >= 0) {
                                    while (true) {
                                        long j2 = jArr[i2];
                                        a9rhusi3U = whjgU;
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i14 = 8 - ((~(i2 - length)) >>> 31);
                                            for (int i15 = 0; i15 < i14; i15++) {
                                                if ((j2 & 255) < 128) {
                                                    j = j2;
                                                    if (set.contains(objArr[(i2 << 3) + i15])) {
                                                    }
                                                } else {
                                                    j = j2;
                                                }
                                                j2 = j >> 8;
                                            }
                                            if (i14 != 8) {
                                            }
                                        }
                                        if (i2 != length) {
                                            i2++;
                                            whjgU = a9rhusi3U;
                                        }
                                    }
                                } else {
                                    a9rhusi3U = whjgU;
                                }
                                i = 0;
                                set = (Set) HE9oo0.f6rOkeW(a9rhusi3U.l844Z());
                                if (set != null) {
                                    whjgU = a9rhusi3U;
                                    i2 = 0;
                                    i3 = 2;
                                } else {
                                    if (i != 0) {
                                        try {
                                            kbp5XgXS7.whjgU();
                                            O6GpiiET = PoseTrack_ZdhyOTyW9.QVd7WzeM().O6GpiiET(xWtVkYo);
                                            OeH2scV0n oeH2scV0n2 = (OeH2scV0n) this.VqSO4Lt;
                                            try {
                                                Object f6rOkeW2 = oeH2scV0n2.f6rOkeW();
                                                O6GpiiET.ezDzCv6();
                                                if (!EffectDef_kpF3wsvz.efpUr(f6rOkeW2, obj2)) {
                                                    this.QVd7WzeM = ywNa7r;
                                                    this.ETXmI = kbp5XgXS7;
                                                    this.yzolvGg = xWtVkYo;
                                                    whjgU = a9rhusi3U;
                                                    this.LyrUgTu = whjgU;
                                                    this.wZgCypW = UI_r6;
                                                    this.K9OlLG = f6rOkeW2;
                                                    c = 3;
                                                    this.AAWjF6fH = 3;
                                                    if (ywNa7r.ul9uLJUM(f6rOkeW2, this) != chvqd7) {
                                                        obj2 = f6rOkeW2;
                                                    }
                                                    return chvqd7;
                                                }
                                                i2 = 0;
                                                i3 = 2;
                                                ukNN4wF = UI_r6;
                                            } finally {
                                            }
                                        } catch (Throwable th6) {
                                            throw th6;
                                        }
                                        pXEiAqk AAWjF6fH2 = O6GpiiET.AAWjF6fH();
                                    }
                                    whjgU = a9rhusi3U;
                                    c = 3;
                                    i2 = 0;
                                    i3 = 2;
                                    ukNN4wF = UI_r6;
                                }
                            } else {
                                a9rhusi3U = whjgU;
                            }
                            i = 1;
                            set = (Set) HE9oo0.f6rOkeW(a9rhusi3U.l844Z());
                            if (set != null) {
                            }
                        }
                    } else {
                        if (UI_r6 != 3) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.K9OlLG;
                        UI_r6 = (Net_UkNN4wF) this.wZgCypW;
                        whjgU = (A9rhusi3U) this.LyrUgTu;
                        xWtVkYo = (dLG4I) this.yzolvGg;
                        kbp5XgXS7 = (Kbp5XgXS7) this.ETXmI;
                        ywNa7r = (YwNa7r) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        c = 3;
                        i2 = 0;
                        i3 = 2;
                        ukNN4wF = UI_r6;
                    }
                    this.QVd7WzeM = ywNa7r;
                    this.ETXmI = kbp5XgXS7;
                    this.yzolvGg = xWtVkYo;
                    this.LyrUgTu = whjgU;
                    this.wZgCypW = ukNN4wF;
                    this.K9OlLG = obj2;
                    this.AAWjF6fH = i3;
                    obj3 = whjgU.VqSO4Lt(this);
                    UI_r6 = ukNN4wF;
                    if (obj3 == chvqd7) {
                        return chvqd7;
                    }
                    set = (Set) obj3;
                    i = i2;
                    while (true) {
                        if (i != 0) {
                        }
                        i = 1;
                        set = (Set) HE9oo0.f6rOkeW(a9rhusi3U.l844Z());
                        if (set != null) {
                        }
                        whjgU = a9rhusi3U;
                        i2 = 0;
                        i3 = 2;
                    }
                } catch (Throwable th7) {
                    UI_r6.ADIKda();
                    throw th7;
                }
                break;
            default:
                uBWdrgA ubwdrga = (uBWdrgA) this.K9OlLG;
                ContentResolver contentResolver = (ContentResolver) this.LyrUgTu;
                cHVQD chvqd8 = cHVQD.ADIKda;
                int i16 = this.AAWjF6fH;
                try {
                    if (i16 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        ywNa7r2 = (YwNa7r) this.yzolvGg;
                        contentResolver.registerContentObserver((Uri) this.wZgCypW, false, ubwdrga);
                        hbTBl = new HbTBl((aUIWPV) this.QVd7WzeM);
                    } else if (i16 == 1) {
                        HbTBl hbTBl2 = (HbTBl) this.ETXmI;
                        ywNa7r2 = (YwNa7r) this.yzolvGg;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        hbTBl = hbTBl2;
                        obj4 = obj;
                        if (((Boolean) obj4).booleanValue()) {
                            contentResolver.unregisterContentObserver(ubwdrga);
                            return RHta768t.f6rOkeW;
                        }
                        hbTBl.ezDzCv6();
                        Float f4 = new Float(Settings.Global.getFloat(((Context) this.VqSO4Lt).getContentResolver(), "animator_duration_scale", 1.0f));
                        this.yzolvGg = ywNa7r2;
                        this.ETXmI = hbTBl;
                        this.AAWjF6fH = 2;
                        break;
                    } else {
                        if (i16 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        HbTBl hbTBl3 = (HbTBl) this.ETXmI;
                        ywNa7r2 = (YwNa7r) this.yzolvGg;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        hbTBl = hbTBl3;
                    }
                    this.yzolvGg = ywNa7r2;
                    this.ETXmI = hbTBl;
                    this.AAWjF6fH = 1;
                    obj4 = hbTBl.whjgU(this);
                    if (obj4 == chvqd8) {
                        return chvqd8;
                    }
                    if (((Boolean) obj4).booleanValue()) {
                    }
                } catch (Throwable th8) {
                    contentResolver.unregisterContentObserver(ubwdrga);
                    throw th8;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Uh7pZ(int i, Skjdi skjdi, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Object obj, Object obj2, Object obj3) {
        super(2, skjdi);
        this.ADIKda = i;
        this.yzolvGg = obj;
        this.LyrUgTu = obj2;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.QVd7WzeM = bcoboemnl3;
        this.VqSO4Lt = obj3;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Uh7pZ(OeH2scV0n oeH2scV0n, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 8;
        this.VqSO4Lt = oeH2scV0n;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Uh7pZ(ThEksu thEksu, Object obj, dLG4I dlg4i, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.K9OlLG = thEksu;
        this.QVd7WzeM = obj;
        this.VqSO4Lt = dlg4i;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Uh7pZ(Context context, Uri uri, DataModel_yluye yluyeVar, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 1;
        this.ETXmI = context;
        this.yzolvGg = uri;
        this.QVd7WzeM = yluyeVar;
        this.LyrUgTu = clntcv2m;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.VqSO4Lt = bcoboemnl3;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Uh7pZ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.LyrUgTu = obj;
        this.wZgCypW = obj2;
        this.K9OlLG = obj3;
        this.QVd7WzeM = obj4;
        this.VqSO4Lt = obj5;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Uh7pZ(String str, Context context, String str2, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 5;
        this.LyrUgTu = str;
        this.ETXmI = context;
        this.yzolvGg = str2;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.QVd7WzeM = bcoboemnl3;
        this.VqSO4Lt = bcoboemnl4;
    }
}
