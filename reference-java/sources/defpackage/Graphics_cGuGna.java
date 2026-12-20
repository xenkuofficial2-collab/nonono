package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.textclassifier.TextClassifier;
import com.eureka.keytools.R;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Graphics_cGuGna extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_cGuGna(Context context, dxk4a dxk4aVar, int i, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 1;
        this.QVd7WzeM = context;
        this.ETXmI = dxk4aVar;
        this.AAWjF6fH = i;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.ETXmI;
        switch (i) {
            case 0:
                return new Graphics_cGuGna((qx9TyZzY) this.QVd7WzeM, (Uri) obj2, skjdi, 0);
            case 1:
                return new Graphics_cGuGna((Context) this.QVd7WzeM, (dxk4a) obj2, this.AAWjF6fH, skjdi);
            case 2:
                Graphics_cGuGna cgugna = new Graphics_cGuGna((A9rhusi3U) obj2, skjdi, 2);
                cgugna.QVd7WzeM = obj;
                return cgugna;
            case 3:
                Graphics_cGuGna cgugna2 = new Graphics_cGuGna((BpNwn) obj2, skjdi, 3);
                cgugna2.QVd7WzeM = obj;
                return cgugna2;
            case 4:
                return new Graphics_cGuGna((PoseTrack_J2kBrMUc2) this.QVd7WzeM, (HZG6iE9) obj2, skjdi, 4);
            case 5:
                return new Graphics_cGuGna((uHflR) this.QVd7WzeM, (bcOBOeMNL) obj2, skjdi, 5);
            case 6:
                return new Graphics_cGuGna((DiUbf) this.QVd7WzeM, (trRDpaY) obj2, skjdi, 6);
            case 7:
                return new Graphics_cGuGna((TextClassifier) this.QVd7WzeM, (HZG6iE9) obj2, skjdi, 7);
            case 8:
                Graphics_cGuGna cgugna3 = new Graphics_cGuGna((HZG6iE9) obj2, skjdi, 8);
                cgugna3.QVd7WzeM = obj;
                return cgugna3;
            case 9:
                Graphics_cGuGna cgugna4 = new Graphics_cGuGna((Graphics_Xh2PCzxk) obj2, skjdi, 9);
                cgugna4.QVd7WzeM = obj;
                return cgugna4;
            case 10:
                Graphics_cGuGna cgugna5 = new Graphics_cGuGna((Analytics_UYw0d) obj2, skjdi, 10);
                cgugna5.QVd7WzeM = obj;
                return cgugna5;
            case 11:
                return new Graphics_cGuGna((so) this.QVd7WzeM, (Activity) obj2, skjdi, 11);
            case 12:
                return new Graphics_cGuGna((bcOBOeMNL) this.QVd7WzeM, (vGids) obj2, skjdi, 12);
            case 13:
                Graphics_cGuGna cgugna6 = new Graphics_cGuGna((PoseTrack_G7Hn2) obj2, skjdi, 13);
                cgugna6.QVd7WzeM = obj;
                return cgugna6;
            case 14:
                return new Graphics_cGuGna((FffiRVf) this.QVd7WzeM, (ZRybOs) obj2, skjdi, 14);
            case 15:
                return new Graphics_cGuGna((Graphics_hp) obj2, skjdi, 15);
            case 16:
                return new Graphics_cGuGna((jQluvKfRB) this.QVd7WzeM, (WorkMgr_AkL4EL2G4) obj2, skjdi, 16);
            case 17:
                return new Graphics_cGuGna((xwLV3Abo9) this.QVd7WzeM, (Roocg8w2) obj2, skjdi, 17);
            case 18:
                return new Graphics_cGuGna((nioH8zx) this.QVd7WzeM, (zmkw5BaB) obj2, skjdi, 18);
            case 19:
                return new Graphics_cGuGna((UI_iu0) this.QVd7WzeM, (OKFRHO) obj2, skjdi, 19);
            case 20:
                return new Graphics_cGuGna((lbPc7RGt0) this.QVd7WzeM, (X6v89H4g) obj2, skjdi, 20);
            case 21:
                return new Graphics_cGuGna((hVEMrCbq) this.QVd7WzeM, (Ads_BbVaFAT7z) obj2, skjdi, 21);
            case 22:
                Graphics_cGuGna cgugna7 = new Graphics_cGuGna((YwNa7r) obj2, skjdi, 22);
                cgugna7.QVd7WzeM = obj;
                return cgugna7;
            case 23:
                return new Graphics_cGuGna((PoseTrack_FyL4l) this.QVd7WzeM, (View) obj2, skjdi, 23);
            case 24:
                return new Graphics_cGuGna((w53NJuo74) this.QVd7WzeM, (YNVL1) obj2, skjdi, 24);
            default:
                return new Graphics_cGuGna((pv0) this.QVd7WzeM, (String) obj2, skjdi, 25);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 2:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 3:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 4:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 5:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 6:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 7:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 8:
                return ((Graphics_cGuGna) create((wcMtE16) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 9:
                return ((Graphics_cGuGna) create((wcMtE16) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 10:
                return ((Graphics_cGuGna) create((JSONObject) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 11:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 12:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 13:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 14:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 15:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 16:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 17:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 18:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 19:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 20:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 21:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 22:
                return ((Graphics_cGuGna) create(obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 23:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 24:
                ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return cHVQD.ADIKda;
            default:
                return ((Graphics_cGuGna) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x0273, code lost:
    
        if (r1 != r10) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x027e, code lost:
    
        if (r0.invoke(r1, r4) == r10) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0536, code lost:
    
        if (r1.l844Z(r4, r0) == r10) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0620, code lost:
    
        if (defpackage.BpNwn.f6rOkeW(r1, UI_r6, r3, r2, r5, EffectDef_r20) != r10) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x010b, code lost:
    
        if (r0.v1apS(r4) == r10) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0443  */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v12, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r13v0, types: [Skjdi, java.lang.Object, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [lbPc7RGt0] */
    /* JADX WARN: Type inference failed for: r1v5, types: [lbPc7RGt0] */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v20, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22, types: [AW1fgN, umLoksz] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x027e -> B:138:0x0282). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:329:0x0620 -> B:320:0x05dc). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ?? loadThumbnail;
        Object VqSO4Lt;
        umLoksz umloksz;
        Object obj2;
        Object invoke;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        Object obj3;
        YxwFqnhGZ yxwFqnhGZ;
        long j;
        PoseTrack_fPHcPXCO fphcpxco;
        Graphics_cGuGna cgugna = this;
        int i = cgugna.ADIKda;
        ?? r1 = 29;
        ?? r3 = 4;
        r3 = 4;
        r3 = 4;
        int i2 = 2;
        Object obj4 = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj5 = cgugna.ETXmI;
        int i3 = 1;
        ?? r13 = 0;
        Bitmap bitmap = null;
        r13 = null;
        Integer num3 = null;
        switch (i) {
            case 0:
                int i4 = cgugna.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    cgugna.AAWjF6fH = 1;
                    return ((qx9TyZzY) cgugna.QVd7WzeM).f6rOkeW.ul9uLJUM((Uri) obj5, cgugna) == chvqd ? chvqd : obj4;
                }
                if (i4 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return obj4;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                Context context = (Context) cgugna.QVd7WzeM;
                int i5 = cgugna.AAWjF6fH;
                dxk4a dxk4aVar = (dxk4a) obj5;
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            loadThumbnail = context.getContentResolver().loadThumbnail(dxk4aVar.f6rOkeW, new Size(i5, i5), null);
                            context = loadThumbnail;
                        } else {
                            context = Graphics_Zhxy6.whjgU(context, dxk4aVar, i5);
                        }
                        return context;
                    } catch (Exception unused) {
                        bitmap = Graphics_Zhxy6.whjgU(context, dxk4aVar, i5);
                        return bitmap;
                    }
                } catch (Exception unused2) {
                    return bitmap;
                }
            case 2:
                int i6 = cgugna.AAWjF6fH;
                try {
                    if (i6 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        gmEdy1 udFZ2CUi = EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) cgugna.QVd7WzeM, null, null, new lftEh3x2(i2, r13, i3), 3);
                        cgugna.QVd7WzeM = udFZ2CUi;
                        cgugna.AAWjF6fH = 1;
                        VqSO4Lt = ((A9rhusi3U) obj5).VqSO4Lt(cgugna);
                        r1 = udFZ2CUi;
                        if (VqSO4Lt == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i6 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) cgugna.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        VqSO4Lt = obj;
                        r1 = lbpc7rgt0;
                    }
                    return (ywhgh) VqSO4Lt;
                } finally {
                    r1.f6rOkeW(null);
                }
            case 3:
                BpNwn bpNwn = (BpNwn) obj5;
                int i7 = cgugna.AAWjF6fH;
                try {
                    if (i7 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        umloksz = (umLoksz) cgugna.QVd7WzeM;
                    } else if (i7 == 1) {
                        umloksz = (umLoksz) cgugna.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        obj2 = obj;
                        ywhgh ywhghVar = (ywhgh) obj2;
                        float JYycKj = ((RIs4oPKOG) bpNwn.l844Z).JYycKj(6.0f);
                        float JYycKj2 = ((RIs4oPKOG) bpNwn.l844Z).JYycKj(1.0f);
                        PoseTrack_J2kBrMUc2 j2kBrMUc2 = (PoseTrack_J2kBrMUc2) bpNwn.whjgU;
                        cgugna.QVd7WzeM = umloksz;
                        cgugna.AAWjF6fH = 2;
                        Graphics_cGuGna cgugna2 = cgugna;
                        cgugna = cgugna2;
                        break;
                    } else {
                        if (i7 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        umloksz = (umLoksz) cgugna.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    if (!EffectDef_gFtJR2g0.nRQYckxJL(umloksz.wZgCypW())) {
                        return obj4;
                    }
                    aUIWPV auiwpv = (aUIWPV) bpNwn.UgSSdblux;
                    cgugna.QVd7WzeM = umloksz;
                    cgugna.AAWjF6fH = 1;
                    auiwpv.getClass();
                    obj2 = aUIWPV.lfEweIeJ(auiwpv, cgugna);
                    if (obj2 == chvqd) {
                        return chvqd;
                    }
                    ywhgh ywhghVar2 = (ywhgh) obj2;
                    float JYycKj3 = ((RIs4oPKOG) bpNwn.l844Z).JYycKj(6.0f);
                    float JYycKj22 = ((RIs4oPKOG) bpNwn.l844Z).JYycKj(1.0f);
                    PoseTrack_J2kBrMUc2 j2kBrMUc22 = (PoseTrack_J2kBrMUc2) bpNwn.whjgU;
                    cgugna.QVd7WzeM = umloksz;
                    cgugna.AAWjF6fH = 2;
                    Graphics_cGuGna cgugna22 = cgugna;
                    cgugna = cgugna22;
                } finally {
                    bpNwn.HFMOOd6dn = null;
                }
            case 4:
                int Ads_i8 = cgugna.AAWjF6fH;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    cgugna.AAWjF6fH = 1;
                    return ((PoseTrack_J2kBrMUc2) cgugna.QVd7WzeM).UgSSdblux(ThEksu.AAWjF6fH, (HZG6iE9) obj5, cgugna) == chvqd ? chvqd : obj4;
                }
                if (Ads_i8 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return obj4;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                int UI_i9 = cgugna.AAWjF6fH;
                if (UI_i9 != 0) {
                    if (UI_i9 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj4;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                uHflR uhflr = (uHflR) cgugna.QVd7WzeM;
                UeIFbT8 ueIFbT8 = new UeIFbT8((bcOBOeMNL) obj5, 22);
                cgugna.AAWjF6fH = 1;
                return uhflr.l844Z(ueIFbT8, cgugna) == chvqd ? chvqd : obj4;
            case 6:
                int i10 = cgugna.AAWjF6fH;
                if (i10 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    trRDpaY trrdpay = (trRDpaY) obj5;
                    if (((JUSbAW) ((DiUbf) cgugna.QVd7WzeM).AAWjF6fH.getValue()) == JUSbAW.AAWjF6fH) {
                        Float f = new Float(TimelineKeyframeEngine.ezDzCv6);
                        cgugna.AAWjF6fH = 1;
                        break;
                    } else {
                        Float f2 = new Float(TimelineKeyframeEngine.ezDzCv6);
                        cgugna.AAWjF6fH = 3;
                        if (trrdpay.l844Z(cgugna, f2) != chvqd) {
                            return obj4;
                        }
                    }
                    return chvqd;
                }
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj4;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                Float f3 = new Float(1.0f);
                vMk1WY JYycKj4 = EffectDef_vg0.JYycKj(400, 2, LYqOGN.ezDzCv6);
                cgugna.AAWjF6fH = 2;
                if (trRDpaY.ezDzCv6((trRDpaY) obj5, f3, JYycKj4, null, cgugna, 12) != chvqd) {
                    return obj4;
                }
                return chvqd;
            case 7:
                int i11 = cgugna.AAWjF6fH;
                if (i11 != 0) {
                    if (i11 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                TextClassifier textClassifier = (TextClassifier) cgugna.QVd7WzeM;
                if (textClassifier == null) {
                    return null;
                }
                cgugna.AAWjF6fH = 1;
                Object invoke2 = ((HZG6iE9) obj5).invoke(textClassifier, cgugna);
                return invoke2 == chvqd ? chvqd : invoke2;
            case 8:
                int i12 = cgugna.AAWjF6fH;
                if (i12 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    wcMtE16 wcmte16 = (wcMtE16) cgugna.QVd7WzeM;
                    cgugna.AAWjF6fH = 1;
                    invoke = ((HZG6iE9) obj5).invoke(wcmte16, cgugna);
                    if (invoke == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i12 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    invoke = obj;
                }
                wcMtE16 wcmte162 = (wcMtE16) invoke;
                wcmte162.getClass();
                wcmte162.whjgU.f6rOkeW.set(true);
                return wcmte162;
            case 9:
                int i13 = cgugna.AAWjF6fH;
                if (i13 != 0) {
                    if (i13 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wcMtE16 wcmte163 = (wcMtE16) cgugna.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return wcmte163;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                wcMtE16 wcmte164 = new wcMtE16(new LinkedHashMap(((wcMtE16) cgugna.QVd7WzeM).f6rOkeW()), false);
                cgugna.QVd7WzeM = wcmte164;
                cgugna.AAWjF6fH = 1;
                ((Graphics_Xh2PCzxk) obj5).invoke(wcmte164, cgugna);
                return obj4 == chvqd ? chvqd : wcmte164;
            case 10:
                Analytics_UYw0d uYw0d = (Analytics_UYw0d) obj5;
                int i14 = cgugna.AAWjF6fH;
                if (i14 != 0) {
                    if (i14 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj4;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                JSONObject jSONObject = (JSONObject) cgugna.QVd7WzeM;
                Objects.toString(jSONObject);
                if (jSONObject.has("app_quality")) {
                    Object obj6 = jSONObject.get("app_quality");
                    obj6.getClass();
                    JSONObject jSONObject2 = (JSONObject) obj6;
                    try {
                        bool2 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            d2 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                            try {
                                num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                            } catch (JSONException e) {
                                e = e;
                                num2 = null;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            num2 = null;
                            d2 = null;
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        num2 = null;
                        d2 = null;
                        bool2 = null;
                    }
                    try {
                        if (jSONObject2.has("cache_duration")) {
                            num3 = (Integer) jSONObject2.get("cache_duration");
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        new Integer(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                        num = num2;
                        d = d2;
                        bool = bool2;
                        r13 = num3;
                        TvLxgeYn tvLxgeYn = uYw0d.l844Z;
                        if (r13 == 0) {
                        }
                        uYw0d.f6rOkeW.getClass();
                        vIVJbt2 vivjbt2 = new vIVJbt2(bool, d, num, new Integer(r1), new Long(XtwijCz6z.f6rOkeW().ezDzCv6));
                        cgugna.AAWjF6fH = 1;
                        if (tvLxgeYn.ezDzCv6(vivjbt2, cgugna) != chvqd) {
                        }
                    }
                    num = num2;
                    d = d2;
                    bool = bool2;
                    r13 = num3;
                } else {
                    bool = null;
                    d = null;
                    num = null;
                }
                TvLxgeYn tvLxgeYn2 = uYw0d.l844Z;
                int intValue = r13 == 0 ? r13.intValue() : Analytics_UYw0d.HFMOOd6dn;
                uYw0d.f6rOkeW.getClass();
                vIVJbt2 vivjbt22 = new vIVJbt2(bool, d, num, new Integer(intValue), new Long(XtwijCz6z.f6rOkeW().ezDzCv6));
                cgugna.AAWjF6fH = 1;
                return tvLxgeYn2.ezDzCv6(vivjbt22, cgugna) != chvqd ? chvqd : obj4;
            case 11:
                int i15 = cgugna.AAWjF6fH;
                if (i15 != 0) {
                    if (i15 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                so soVar = (so) cgugna.QVd7WzeM;
                Activity activity = (Activity) obj5;
                cgugna.AAWjF6fH = 1;
                PoseTrack_fPHcPXCO fphcpxco2 = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(cgugna));
                fphcpxco2.rj2oTU();
                DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
                soVar.ezDzCv6.ADIKda = new BVZJuT(fphcpxco2, tXEfk3);
                soVar.whjgU(activity, new v01(tXEfk3, 9, activity));
                Object VqSO4Lt2 = fphcpxco2.VqSO4Lt();
                return VqSO4Lt2 == chvqd ? chvqd : VqSO4Lt2;
            case 12:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) cgugna.QVd7WzeM;
                int i16 = cgugna.AAWjF6fH;
                if (i16 != 0) {
                    if (i16 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj4;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                NkUGF udFZ2CUi2 = EffectDef_lpDEzQ097.udFZ2CUi(new WLwdfdEN(bcoboemnl, 12));
                be7B4w be7b4w = new be7B4w((vGids) obj5, 5, bcoboemnl);
                cgugna.AAWjF6fH = 1;
                return udFZ2CUi2.f6rOkeW(be7b4w, cgugna) == chvqd ? chvqd : obj4;
            case 13:
                int i17 = cgugna.AAWjF6fH;
                if (i17 != 0) {
                    if (i17 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj4;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                umLoksz umloksz2 = (umLoksz) cgugna.QVd7WzeM;
                PoseTrack_G7Hn2 g7Hn2 = (PoseTrack_G7Hn2) obj5;
                cTdogJy ctdogjy = g7Hn2.LjzdkTaiR.f6rOkeW;
                be7B4w be7b4w2 = new be7B4w(g7Hn2, 6, umloksz2);
                cgugna.AAWjF6fH = 1;
                ctdogjy.getClass();
                cTdogJy.QVd7WzeM(ctdogjy, be7b4w2, cgugna);
                return chvqd;
            case 14:
                ZRybOs zRybOs = (ZRybOs) obj5;
                FffiRVf fffiRVf = (FffiRVf) cgugna.QVd7WzeM;
                int i18 = cgugna.AAWjF6fH;
                try {
                } catch (Exception e5) {
                    e5.getMessage();
                    if (!fffiRVf.l844Z(zRybOs)) {
                        return obj4;
                    }
                    NmB4VKq f6rOkeW = fffiRVf.whjgU.f6rOkeW(zRybOs.f6rOkeW);
                    fffiRVf.pCMOplmOO = ZRybOs.f6rOkeW(zRybOs, f6rOkeW, null, null, r3);
                    NamvrZPeG namvrZPeG = fffiRVf.ezDzCv6;
                    r3 = EffectDef_VVuLd.whjgU(namvrZPeG.l844Z);
                    EffectDef_kpF3wsvz.udFZ2CUi(r3, null, null, new n6zBHg6D(namvrZPeG, f6rOkeW, null), 3);
                    String str = f6rOkeW.f6rOkeW;
                    cgugna.AAWjF6fH = 2;
                    if (FffiRVf.f6rOkeW(fffiRVf, str, BLhEzjRR.AAWjF6fH, cgugna) != chvqd) {
                        return obj4;
                    }
                    obj4 = chvqd;
                }
                if (i18 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    GyiDYV3 gyiDYV3 = fffiRVf.l844Z;
                    EqtmUa eqtmUa = new EqtmUa(fffiRVf, r13, i3);
                    cgugna.AAWjF6fH = 1;
                    if (gyiDYV3.f6rOkeW(eqtmUa, cgugna) != chvqd) {
                        obj4 = chvqd;
                    }
                    obj4 = chvqd;
                } else {
                    if (i18 != 1) {
                        if (i18 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return obj4;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return obj4;
            case 15:
                Graphics_hp hpVar = (Graphics_hp) obj5;
                int i19 = cgugna.AAWjF6fH;
                if (i19 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (((AtomicInteger) ((g6) hpVar.yzolvGg).AAWjF6fH).get() <= 0) {
                        Analytics_xd5R7wH.UgSSdblux("Check failed.");
                    }
                    EffectDef_gFtJR2g0.DeqBrqJkz(((umLoksz) hpVar.AAWjF6fH).wZgCypW());
                    yxwFqnhGZ = (YxwFqnhGZ) hpVar.QVd7WzeM;
                    aUIWPV auiwpv2 = (aUIWPV) hpVar.ETXmI;
                    cgugna.QVd7WzeM = yxwFqnhGZ;
                    cgugna.AAWjF6fH = 1;
                    auiwpv2.getClass();
                    obj3 = aUIWPV.lfEweIeJ(auiwpv2, cgugna);
                } else if (i19 == 1) {
                    yxwFqnhGZ = (YxwFqnhGZ) cgugna.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    obj3 = obj;
                    cgugna.QVd7WzeM = null;
                    cgugna.AAWjF6fH = 2;
                    break;
                } else if (i19 == 2) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (((AtomicInteger) ((g6) hpVar.yzolvGg).AAWjF6fH).decrementAndGet() == 0) {
                        return obj4;
                    }
                    EffectDef_gFtJR2g0.DeqBrqJkz(((umLoksz) hpVar.AAWjF6fH).wZgCypW());
                    yxwFqnhGZ = (YxwFqnhGZ) hpVar.QVd7WzeM;
                    aUIWPV auiwpv22 = (aUIWPV) hpVar.ETXmI;
                    cgugna.QVd7WzeM = yxwFqnhGZ;
                    cgugna.AAWjF6fH = 1;
                    auiwpv22.getClass();
                    obj3 = aUIWPV.lfEweIeJ(auiwpv22, cgugna);
                    break;
                } else {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 16:
                jQluvKfRB jqluvkfrb = (jQluvKfRB) cgugna.QVd7WzeM;
                DataModel_V5wTnZ v5wTnZ = jqluvkfrb.LyrUgTu;
                int i20 = cgugna.AAWjF6fH;
                if (i20 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    v5wTnZ.setValue(Boolean.TRUE);
                    LhQ5LrUVs lhQ5LrUVs = jqluvkfrb.rj2oTU;
                    DXIEHE dxiehe = jqluvkfrb.qLct9R1Ik;
                    cgugna.AAWjF6fH = 1;
                    lhQ5LrUVs.getClass();
                    if (EffectDef_VVuLd.AAWjF6fH(new HGtiPmD5Y(ThEksu.AAWjF6fH, lhQ5LrUVs, (WorkMgr_AkL4EL2G4) obj5, dxiehe, null), cgugna) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i20 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                v5wTnZ.setValue(Boolean.FALSE);
                return obj4;
            case 17:
                xwLV3Abo9 xwlv3abo9 = (xwLV3Abo9) cgugna.QVd7WzeM;
                int DataModel_i21 = cgugna.AAWjF6fH;
                if (DataModel_i21 != 0) {
                    if (DataModel_i21 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    fphcpxco = xwlv3abo9.whjgU;
                    if (!(fphcpxco.qLct9R1Ik() instanceof xOWCxum)) {
                        return obj4;
                    }
                    fphcpxco.resumeWith(lrIgohtC.ADIKda);
                    return obj4;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (xwlv3abo9 == null) {
                    return obj4;
                }
                Roocg8w2 roocg8w2 = (Roocg8w2) obj5;
                int ordinal = xwlv3abo9.f6rOkeW.whjgU.ordinal();
                long j2 = Long.MAX_VALUE;
                if (ordinal == 0) {
                    j = 4000;
                } else if (ordinal == 1) {
                    j = 10000;
                } else {
                    if (ordinal != 2) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    j = Long.MAX_VALUE;
                }
                if (roocg8w2 != null) {
                    AccessibilityManager accessibilityManager = ((XbjdZCYsk) roocg8w2).f6rOkeW;
                    if (j < 2147483647L && Build.VERSION.SDK_INT >= 29) {
                        int whjgU = UI_AbvFo.whjgU(accessibilityManager, (int) j, 3);
                        if (whjgU != Integer.MAX_VALUE) {
                            j2 = whjgU;
                        }
                        cgugna.AAWjF6fH = 1;
                        if (EffectDef_vg0.nccOKIk2y(j2, cgugna) == chvqd) {
                            return chvqd;
                        }
                        fphcpxco = xwlv3abo9.whjgU;
                        if (!(fphcpxco.qLct9R1Ik() instanceof xOWCxum)) {
                        }
                    }
                }
                j2 = j;
                cgugna.AAWjF6fH = 1;
                if (EffectDef_vg0.nccOKIk2y(j2, cgugna) == chvqd) {
                }
                fphcpxco = xwlv3abo9.whjgU;
                if (!(fphcpxco.qLct9R1Ik() instanceof xOWCxum)) {
                }
                break;
            case 18:
                int i22 = cgugna.AAWjF6fH;
                if (i22 != 0) {
                    if (i22 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj4;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                nioH8zx nioh8zx = (nioH8zx) cgugna.QVd7WzeM;
                YcMXh4ghx ycMXh4ghx = new YcMXh4ghx((zmkw5BaB) obj5, 1);
                cgugna.AAWjF6fH = 1;
                return nioh8zx.f6rOkeW(ycMXh4ghx, cgugna) == chvqd ? chvqd : obj4;
            case 19:
                int i23 = cgugna.AAWjF6fH;
                if (i23 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    cgugna.AAWjF6fH = 1;
                    return trRDpaY.ezDzCv6((trRDpaY) ((UI_iu0) cgugna.QVd7WzeM).QVd7WzeM, new Float(TimelineKeyframeEngine.ezDzCv6), (OKFRHO) obj5, null, cgugna, 12) == chvqd ? chvqd : obj4;
                }
                if (i23 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return obj4;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                int i24 = cgugna.AAWjF6fH;
                if (i24 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    lbPc7RGt0 lbpc7rgt02 = (lbPc7RGt0) cgugna.QVd7WzeM;
                    cgugna.AAWjF6fH = 1;
                    break;
                } else {
                    if (i24 != 1) {
                        if (i24 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return obj4;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                cgugna.AAWjF6fH = 2;
                if (((X6v89H4g) obj5).ul9uLJUM(cgugna) != chvqd) {
                    return obj4;
                }
                return chvqd;
            case 21:
                int i25 = cgugna.AAWjF6fH;
                if (i25 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    cgugna.AAWjF6fH = 1;
                    Object whjgU2 = ((hVEMrCbq) cgugna.QVd7WzeM).f6rOkeW.whjgU((Ads_BbVaFAT7z) obj5, cgugna);
                    return whjgU2 == chvqd ? chvqd : whjgU2;
                }
                if (i25 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return obj;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                int i26 = cgugna.AAWjF6fH;
                if (i26 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Object obj7 = cgugna.QVd7WzeM;
                    cgugna.AAWjF6fH = 1;
                    return ((YwNa7r) obj5).ul9uLJUM(obj7, cgugna) == chvqd ? chvqd : obj4;
                }
                if (i26 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return obj4;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                PoseTrack_FyL4l fyL4l = (PoseTrack_FyL4l) cgugna.QVd7WzeM;
                View view = (View) obj5;
                int i27 = cgugna.AAWjF6fH;
                try {
                    if (i27 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        cgugna.AAWjF6fH = 1;
                        Object HyZdy = ModelVideoImportPipeline.HyZdy(fyL4l.rGxYDgGQl, new QNWcsaL3(i2, r13, i3), cgugna);
                        if (HyZdy != chvqd) {
                            HyZdy = obj4;
                        }
                        if (HyZdy == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i27 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    if (PoseTrack_LJ0aewi8N.whjgU(view) != fyL4l) {
                        return obj4;
                    }
                    view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    return obj4;
                } finally {
                    if (PoseTrack_LJ0aewi8N.whjgU(view) == fyL4l) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                }
            case 24:
                int i28 = cgugna.AAWjF6fH;
                if (i28 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    w53NJuo74 w53njuo74 = (w53NJuo74) cgugna.QVd7WzeM;
                    UI_lpzfKCIx lpzfkcix = new UI_lpzfKCIx(4, (YNVL1) obj5);
                    cgugna.AAWjF6fH = 1;
                    if (w53njuo74.f6rOkeW(lpzfkcix, cgugna) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i28 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Analytics_xd5R7wH.AAWjF6fH();
                return null;
            default:
                int i29 = cgugna.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (i29 != 0) {
                    return obj4;
                }
                cgugna.AAWjF6fH = 1;
                return pv0.l844Z((pv0) cgugna.QVd7WzeM, (String) obj5, cgugna) == chvqd ? chvqd : obj4;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Graphics_cGuGna(Object obj, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Graphics_cGuGna(Object obj, Object obj2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
    }
}
