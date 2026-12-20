package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.HandwritingGesture;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.MediaCodec_X5PRUel;
import androidx.work.impl.WorkDatabase;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.style.LayerStyleManager;
import com.alluka.keyflawx.ui.LandscapeIdlePanel;
import com.eureka.keytools.R;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_gFtJR2g0 {
    public static PKZt48 HFMOOd6dn;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new EffectDef_bnwYWoiN(7, 0), false, -604329139);
    public static final Analytics_js1 whjgU = new Analytics_js1(21);
    public static final StackTraceElement[] ezDzCv6 = new StackTraceElement[0];
    public static final Graphics_gYOzq72AO ul9uLJUM = new Graphics_gYOzq72AO(10);
    public static final Graphics_eUIIUBuip l844Z = new Graphics_eUIIUBuip(27);
    public static final MLInfer_p40 UgSSdblux = new MLInfer_p40(25);

    public static final Mxjmjm2sz A05T2PMh(URTwCe9Pt uRTwCe9Pt) {
        Mxjmjm2sz mxjmjm2sz = (Mxjmjm2sz) uRTwCe9Pt.O6GpiiET(Timeline_t78RT.wZgCypW);
        if (mxjmjm2sz != null) {
            return mxjmjm2sz;
        }
        Analytics_xd5R7wH.UgSSdblux("A MonotonicFrameClock Net_is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static ZArS6CTfJ AAWjF6fH() {
        return new ZArS6CTfJ(null);
    }

    public static final lbPc7RGt0 ABtCvv(URTwCe9Pt uRTwCe9Pt) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) uRTwCe9Pt.O6GpiiET(Graphics_k91.VqSO4Lt);
        if (lbpc7rgt0 != null) {
            return lbpc7rgt0;
        }
        Analytics_hLre3N.QVd7WzeM(uRTwCe9Pt, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final void ADIKda(final List list, final LinkedHashMap linkedHashMap, final jAL4kp1Rj jal4kp1rj, final long j, final long j2, final xIoW1C xiow1c, final boolean Ads_z, final float f, final float f2, final long j3, final Map map, final dLG4I dlg4i, final Set set, final float f3, final long j4, final dLG4I dlg4i2, final dLG4I dlg4i3, final HZG6iE9 hZG6iE9, final int i, final HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, final dLG4I dlg4i4, final HZG6iE9 hZG6iE94, final HZG6iE9 hZG6iE95, final HZG6iE9 hZG6iE96, final HZG6iE9 hZG6iE97, final int i2, final int i3, final ixiNe ixine, final dLG4I dlg4i5, final OeH2scV0n oeH2scV0n, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i4, final int i5, final int i6) {
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        bcOBOeMNL bcoboemnl;
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj;
        a9wpCYS.tGbU5au(-390773639);
        if ((i4 & 6) == 0) {
            i7 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= a9wpCYS.ADIKda(linkedHashMap) ? 32 : 16;
        }
        int i11 = i4 & 384;
        int i12 = Token.CATCH;
        if (i11 == 0) {
            i7 |= a9wpCYS.ADIKda(jal4kp1rj) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i7 |= a9wpCYS.UgSSdblux(j) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= a9wpCYS.UgSSdblux(j2) ? 16384 : 8192;
        }
        int i13 = i4 & 196608;
        int i14 = Parser.ARGC_LIMIT;
        if (i13 == 0) {
            Ads_i8 = 196608;
            i7 |= a9wpCYS.HFMOOd6dn(xiow1c) ? 131072 : 65536;
        } else {
            Ads_i8 = 196608;
        }
        if ((i4 & 1572864) == 0) {
            i7 |= a9wpCYS.pCMOplmOO(Ads_z) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i7 |= a9wpCYS.ul9uLJUM(f) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i7 |= a9wpCYS.ul9uLJUM(f2) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i7 |= a9wpCYS.UgSSdblux(j3) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            UI_i9 = i5 | (a9wpCYS.ADIKda(map) ? 4 : 2);
        } else {
            UI_i9 = i5;
        }
        if ((i5 & 48) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(set) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            UI_i9 |= a9wpCYS.ul9uLJUM(f3) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            UI_i9 |= a9wpCYS.UgSSdblux(j4) ? 16384 : 8192;
        }
        if ((i5 & Ads_i8) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(dlg4i2) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(dlg4i3) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(hZG6iE9) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            UI_i9 |= a9wpCYS.l844Z(i) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(hZG6iE92) ? 536870912 : 268435456;
        }
        int i15 = UI_i9;
        if ((i6 & 6) == 0) {
            i10 = i6 | (a9wpCYS.ADIKda(hZG6iE93) ? 4 : 2);
        } else {
            i10 = i6;
        }
        if ((i6 & 48) == 0) {
            i10 |= a9wpCYS.ADIKda(dlg4i4) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            if (a9wpCYS.ADIKda(hZG6iE94)) {
                i12 = 256;
            }
            i10 |= i12;
        }
        if ((i6 & 3072) == 0) {
            i10 |= a9wpCYS.ADIKda(hZG6iE95) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i10 |= a9wpCYS.ADIKda(hZG6iE96) ? 16384 : 8192;
        }
        if ((i6 & Ads_i8) == 0) {
            if (a9wpCYS.ADIKda(hZG6iE97)) {
                i14 = 131072;
            }
            i10 |= i14;
        }
        if ((i6 & 1572864) == 0) {
            i10 |= a9wpCYS.l844Z(i2) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i10 |= a9wpCYS.l844Z(i3) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i10 |= a9wpCYS.HFMOOd6dn(ixine) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i10 |= a9wpCYS.ADIKda(dlg4i5) ? 536870912 : 268435456;
        }
        int i16 = i10;
        if (a9wpCYS.EdgpIq(i7 & 1, ((i7 & 306783379) == 306783378 && (i15 & 306783379) == 306783378 && (i16 & 306783379) == 306783378 && ((('0' | (a9wpCYS.ADIKda(oeH2scV0n) ? (char) 4 : (char) 2)) == true ? 1 : 0) & 19) == 18) ? false : true)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            Object obj2 = NypfFTf;
            if (NypfFTf == ss1Var) {
                GxOwWoJU gxOwWoJU = new GxOwWoJU();
                a9wpCYS.IlzY9q(gxOwWoJU);
                obj2 = gxOwWoJU;
            }
            final GxOwWoJU gxOwWoJU2 = (GxOwWoJU) obj2;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Object obj3 = NypfFTf2;
            if (NypfFTf2 == ss1Var) {
                VLibvLcJ vLibvLcJ = new VLibvLcJ(55, new WIt8xfo(gxOwWoJU2, 1));
                a9wpCYS.IlzY9q(vLibvLcJ);
                obj3 = vLibvLcJ;
            }
            final VLibvLcJ vLibvLcJ2 = (VLibvLcJ) obj3;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(oeH2scV0n, a9wpCYS);
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            Object obj4 = NypfFTf3;
            if (NypfFTf3 == ss1Var) {
                DataModel_V5wTnZ Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(Nz1TwXGk);
                obj4 = Nz1TwXGk;
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj4;
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(-1871125866);
                Object NypfFTf4 = a9wpCYS.NypfFTf();
                Object obj5 = NypfFTf4;
                if (NypfFTf4 == ss1Var) {
                    c6RPsOJ c6rpsoj = new c6RPsOJ(bcoboemnl2, 24);
                    a9wpCYS.IlzY9q(c6rpsoj);
                    obj5 = c6rpsoj;
                }
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) obj5;
                boolean ADIKda = a9wpCYS.ADIKda(gxOwWoJU2);
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (ADIKda || NypfFTf5 == ss1Var) {
                    z2 = false;
                    Billing_d7QC5z58 d7qc5z58 = new Billing_d7QC5z58(gxOwWoJU2, false ? 1 : 0, bcoboemnl2);
                    a9wpCYS.IlzY9q(d7qc5z58);
                    obj = d7qc5z58;
                } else {
                    z2 = false;
                    obj = NypfFTf5;
                }
                bcoboemnl = bcoboemnl2;
                yzolvGg(oeH2scV0n2, (OeH2scV0n) obj, a9wpCYS, 6);
            } else {
                bcoboemnl = bcoboemnl2;
                z2 = false;
                a9wpCYS.rinpGNjq6(2117148809);
            }
            a9wpCYS.VqSO4Lt(z2);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            Object obj6 = NypfFTf6;
            if (NypfFTf6 == ss1Var) {
                Handler handler = new Handler(Looper.getMainLooper());
                a9wpCYS.IlzY9q(handler);
                obj6 = handler;
            }
            Handler handler2 = (Handler) obj6;
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            Object obj7 = NypfFTf7;
            if (NypfFTf7 == ss1Var) {
                ArrayList arrayList = new ArrayList();
                a9wpCYS.IlzY9q(arrayList);
                obj7 = arrayList;
            }
            List list2 = (List) obj7;
            list2.clear();
            list2.add(dlg4i5);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(context);
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            Object obj8 = NypfFTf8;
            if (HFMOOd6dn2 || NypfFTf8 == ss1Var) {
                context.getClass();
                VflyhM vflyhM = new VflyhM(EffectDef_uz.LyrUgTu(context), EffectDef_lr.HFMOOd6dn, bf7HG.ADIKda);
                a9wpCYS.IlzY9q(vflyhM);
                obj8 = vflyhM;
            }
            VflyhM vflyhM2 = (VflyhM) obj8;
            boolean ADIKda2 = a9wpCYS.ADIKda(gxOwWoJU2) | a9wpCYS.ADIKda(context);
            Object NypfFTf9 = a9wpCYS.NypfFTf();
            Object obj9 = NypfFTf9;
            if (ADIKda2 || NypfFTf9 == ss1Var) {
                Graphics_LOUczobE lOUczobE = new Graphics_LOUczobE(context, 18, gxOwWoJU2);
                a9wpCYS.IlzY9q(lOUczobE);
                obj9 = lOUczobE;
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(gxOwWoJU2, (dLG4I) obj9, a9wpCYS);
            boolean ADIKda3 = a9wpCYS.ADIKda(gxOwWoJU2) | a9wpCYS.HFMOOd6dn(vflyhM2) | a9wpCYS.ADIKda(handler2) | a9wpCYS.ADIKda(list2) | a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf10 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf10 == ss1Var) {
                NypfFTf10 = new Graphics_In05yeQw((Object) gxOwWoJU2, (Object) vflyhM2, (Object) handler2, list2, (Object) bcoboemnl, (Object) nxY6Wnl, 7);
                a9wpCYS.IlzY9q(NypfFTf10);
            }
            dLG4I dlg4i6 = (dLG4I) NypfFTf10;
            boolean ADIKda4 = a9wpCYS.ADIKda(gxOwWoJU2);
            Object NypfFTf11 = a9wpCYS.NypfFTf();
            Object obj10 = NypfFTf11;
            if (ADIKda4 || NypfFTf11 == ss1Var) {
                knpFlr2 knpflr2 = new knpFlr2(6, gxOwWoJU2);
                a9wpCYS.IlzY9q(knpflr2);
                obj10 = knpflr2;
            }
            dLG4I dlg4i7 = (dLG4I) obj10;
            boolean ADIKda5 = ((i16 & 234881024) == 67108864) | ((i15 & 234881024) == 67108864) | a9wpCYS.ADIKda(gxOwWoJU2) | ((i7 & 1879048192) == 536870912) | ((i15 & 458752) == 131072) | ((i15 & 3670016) == 1048576) | ((i15 & 29360128) == 8388608) | ((i15 & Token.DOT) == 32) | ((i15 & 1879048192) == 536870912) | ((i16 & Token.DOT) == 32) | ((i16 & 14) == 4) | a9wpCYS.ADIKda(vLibvLcJ2) | a9wpCYS.ADIKda(list) | ((i16 & 896) == 256) | ((i16 & 7168) == 2048) | ((i16 & 57344) == 16384) | ((i16 & 458752) == 131072) | ((i16 & 3670016) == 1048576) | ((i7 & 3670016) == 1048576) | ((i7 & 7168) == 2048) | ((i7 & 57344) == 16384) | ((i7 & 458752) == 131072) | a9wpCYS.ADIKda(linkedHashMap) | a9wpCYS.ADIKda(jal4kp1rj) | ((i7 & 234881024) == 67108864) | ((i7 & 29360128) == 8388608) | a9wpCYS.ADIKda(map) | a9wpCYS.ADIKda(set) | ((i15 & 7168) == 2048) | ((57344 & i15) == 16384) | ((i16 & 29360128) == 8388608);
            Object NypfFTf12 = a9wpCYS.NypfFTf();
            if (ADIKda5 || NypfFTf12 == ss1Var) {
                dLG4I dlg4i8 = new dLG4I(i, gxOwWoJU2, j3, dlg4i2, dlg4i3, hZG6iE9, dlg4i, hZG6iE92, dlg4i4, hZG6iE93, vLibvLcJ2, list, hZG6iE94, hZG6iE95, hZG6iE96, hZG6iE97, i2, ixine, Ads_z, j, j2, xiow1c, linkedHashMap, jal4kp1rj, f2, f, map, set, f3, j4, i3) { // from class: GAyepcusd
                    public final /* synthetic */ long AAWjF6fH;
                    public final /* synthetic */ GxOwWoJU ADIKda;
                    public final /* synthetic */ long BeCsUfuE;
                    public final /* synthetic */ dLG4I ETXmI;
                    public final /* synthetic */ float IexGxNR;
                    public final /* synthetic */ jAL4kp1Rj JDp16;
                    public final /* synthetic */ dLG4I K9OlLG;
                    public final /* synthetic */ HZG6iE9 LjzdkTaiR;
                    public final /* synthetic */ dLG4I LyrUgTu;
                    public final /* synthetic */ Set Nz1TwXGk;
                    public final /* synthetic */ HZG6iE9 O6GpiiET;
                    public final /* synthetic */ dLG4I QVd7WzeM;
                    public final /* synthetic */ HZG6iE9 VqSO4Lt;
                    public final /* synthetic */ xIoW1C YjE2wtb2;
                    public final /* synthetic */ long efpUr;
                    public final /* synthetic */ Map j8bBm6Bc;
                    public final /* synthetic */ int jFnKp;
                    public final /* synthetic */ int kYyJL6z;
                    public final /* synthetic */ float lfEweIeJ;
                    public final /* synthetic */ boolean nccOKIk2y;
                    public final /* synthetic */ VLibvLcJ qLct9R1Ik;
                    public final /* synthetic */ float rDKpR1;
                    public final /* synthetic */ HZG6iE9 rGxYDgGQl;
                    public final /* synthetic */ List rj2oTU;
                    public final /* synthetic */ ixiNe u7AVZt5;
                    public final /* synthetic */ HZG6iE9 v1apS;
                    public final /* synthetic */ LinkedHashMap wDcZsq;
                    public final /* synthetic */ long wG8XtF;
                    public final /* synthetic */ HZG6iE9 wZgCypW;
                    public final /* synthetic */ HZG6iE9 yzolvGg;

                    {
                        this.ADIKda = gxOwWoJU2;
                        this.AAWjF6fH = j3;
                        this.QVd7WzeM = dlg4i2;
                        this.ETXmI = dlg4i3;
                        this.yzolvGg = hZG6iE9;
                        this.LyrUgTu = dlg4i;
                        this.wZgCypW = hZG6iE92;
                        this.K9OlLG = dlg4i4;
                        this.VqSO4Lt = hZG6iE93;
                        this.qLct9R1Ik = vLibvLcJ2;
                        this.rj2oTU = list;
                        this.rGxYDgGQl = hZG6iE94;
                        this.O6GpiiET = hZG6iE95;
                        this.v1apS = hZG6iE96;
                        this.LjzdkTaiR = hZG6iE97;
                        this.kYyJL6z = i2;
                        this.u7AVZt5 = ixine;
                        this.nccOKIk2y = Ads_z;
                        this.efpUr = j;
                        this.wG8XtF = j2;
                        this.YjE2wtb2 = xiow1c;
                        this.wDcZsq = linkedHashMap;
                        this.JDp16 = jal4kp1rj;
                        this.rDKpR1 = f2;
                        this.lfEweIeJ = f;
                        this.j8bBm6Bc = map;
                        this.Nz1TwXGk = set;
                        this.IexGxNR = f3;
                        this.BeCsUfuE = j4;
                        this.jFnKp = i3;
                    }

                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj11) {
                        long j5;
                        float f4;
                        long j6;
                        GxOwWoJU gxOwWoJU3 = this.ADIKda;
                        long j7 = this.AAWjF6fH;
                        dLG4I dlg4i9 = this.QVd7WzeM;
                        dLG4I dlg4i10 = this.ETXmI;
                        HZG6iE9 hZG6iE98 = this.yzolvGg;
                        dLG4I dlg4i11 = this.LyrUgTu;
                        HZG6iE9 hZG6iE99 = this.wZgCypW;
                        dLG4I dlg4i12 = this.K9OlLG;
                        HZG6iE9 hZG6iE910 = this.VqSO4Lt;
                        VLibvLcJ vLibvLcJ3 = this.qLct9R1Ik;
                        List list3 = this.rj2oTU;
                        HZG6iE9 hZG6iE911 = this.rGxYDgGQl;
                        HZG6iE9 hZG6iE912 = this.O6GpiiET;
                        HZG6iE9 hZG6iE913 = this.v1apS;
                        HZG6iE9 hZG6iE914 = this.LjzdkTaiR;
                        int i17 = this.kYyJL6z;
                        ixiNe ixine2 = this.u7AVZt5;
                        boolean z3 = this.nccOKIk2y;
                        long j8 = this.efpUr;
                        long j9 = this.wG8XtF;
                        xIoW1C xiow1c2 = this.YjE2wtb2;
                        LinkedHashMap linkedHashMap2 = this.wDcZsq;
                        jAL4kp1Rj jal4kp1rj2 = this.JDp16;
                        float f5 = this.rDKpR1;
                        float f6 = this.lfEweIeJ;
                        Map map2 = this.j8bBm6Bc;
                        Set set2 = this.Nz1TwXGk;
                        float UI_f7 = this.IexGxNR;
                        long j10 = this.BeCsUfuE;
                        int i18 = this.jFnKp;
                        ((TextureView) obj11).getClass();
                        int i19 = gxOwWoJU3.ul9uLJUM;
                        float f8 = TimelineKeyframeEngine.ezDzCv6;
                        if (i19 > 0) {
                            j5 = j10;
                            f4 = Float.intBitsToFloat((int) (j7 >> 32)) / gxOwWoJU3.ul9uLJUM;
                        } else {
                            j5 = j10;
                            f4 = 0.0f;
                        }
                        if (gxOwWoJU3.l844Z > 0) {
                            f8 = Float.intBitsToFloat((int) (j7 & 4294967295L)) / gxOwWoJU3.l844Z;
                        }
                        float Ads_f9 = f8;
                        GLRender_qcMlACWN qcmlacwn = gxOwWoJU3.whjgU;
                        if (qcmlacwn != null) {
                            qcmlacwn.ezDzCv6.LyrUgTu = dlg4i9;
                        }
                        GLRender_qcMlACWN qcmlacwn2 = gxOwWoJU3.whjgU;
                        if (qcmlacwn2 != null) {
                            qcmlacwn2.ezDzCv6.BeCsUfuE = dlg4i10;
                        }
                        GLRender_qcMlACWN qcmlacwn3 = gxOwWoJU3.whjgU;
                        if (qcmlacwn3 != null) {
                            qcmlacwn3.ezDzCv6.jFnKp = hZG6iE98;
                        }
                        GLRender_qcMlACWN qcmlacwn4 = gxOwWoJU3.whjgU;
                        if (qcmlacwn4 != null) {
                            qcmlacwn4.ezDzCv6.f8UnRI8 = dlg4i11;
                        }
                        GLRender_qcMlACWN qcmlacwn5 = gxOwWoJU3.whjgU;
                        if (qcmlacwn5 != null) {
                            qcmlacwn5.ezDzCv6.wZgCypW = hZG6iE99;
                        }
                        GLRender_qcMlACWN qcmlacwn6 = gxOwWoJU3.whjgU;
                        if (qcmlacwn6 != null) {
                            qcmlacwn6.ezDzCv6.UwABhz = dlg4i12;
                        }
                        HZG6iE9 tQYlJ = hZG6iE910 == null ? new TQYlJ(hZG6iE99, 2, (byte) 0) : hZG6iE910;
                        GLRender_qcMlACWN qcmlacwn7 = gxOwWoJU3.whjgU;
                        if (qcmlacwn7 != null) {
                            if (hZG6iE910 == null && hZG6iE99 != null) {
                                tQYlJ = vLibvLcJ3.f6rOkeW(tQYlJ, list3, hZG6iE99);
                            }
                            qcmlacwn7.ul9uLJUM = tQYlJ;
                        }
                        GLRender_qcMlACWN qcmlacwn8 = gxOwWoJU3.whjgU;
                        if (qcmlacwn8 != null) {
                            qcmlacwn8.ezDzCv6.HyZdy = hZG6iE911;
                        }
                        GLRender_qcMlACWN qcmlacwn9 = gxOwWoJU3.whjgU;
                        if (qcmlacwn9 != null) {
                            qcmlacwn9.ezDzCv6.DeqBrqJkz = hZG6iE912;
                        }
                        GLRender_qcMlACWN qcmlacwn10 = gxOwWoJU3.whjgU;
                        if (qcmlacwn10 != null) {
                            qcmlacwn10.ezDzCv6.nxY6Wnl = hZG6iE913;
                        }
                        GLRender_qcMlACWN qcmlacwn11 = gxOwWoJU3.whjgU;
                        if (qcmlacwn11 != null) {
                            qcmlacwn11.ezDzCv6.vnhhF08tq = hZG6iE914;
                        }
                        GLRender_qcMlACWN qcmlacwn12 = gxOwWoJU3.whjgU;
                        if (qcmlacwn12 != null) {
                            qcmlacwn12.wZgCypW.wZgCypW = i17;
                        }
                        GLRender_qcMlACWN qcmlacwn13 = gxOwWoJU3.whjgU;
                        if (qcmlacwn13 != null) {
                            qcmlacwn13.ezDzCv6.M2b6zB = ixine2;
                        }
                        if (!z3 || gxOwWoJU3.ezDzCv6) {
                            j6 = j9;
                            if (!z3 && gxOwWoJU3.ezDzCv6) {
                                gxOwWoJU3.ezDzCv6 = false;
                                GLRender_qcMlACWN qcmlacwn14 = gxOwWoJU3.whjgU;
                                if (qcmlacwn14 != null) {
                                    qcmlacwn14.wZgCypW.whjgU.tGbU5au = false;
                                }
                            }
                        } else {
                            gxOwWoJU3.ezDzCv6 = true;
                            GLRender_qcMlACWN qcmlacwn15 = gxOwWoJU3.whjgU;
                            if (qcmlacwn15 != null) {
                                int i20 = xiow1c2.ezDzCv6;
                                GLRender_Yh9SB1 yh9SB1 = qcmlacwn15.wZgCypW;
                                yh9SB1.getClass();
                                yh9SB1.O6GpiiET = EffectDef_p54LN8d.Nz1TwXGk(i20, 1, 240);
                                yh9SB1.rj2oTU = Math.round((yh9SB1.O6GpiiET * j8) / 1000.0d);
                                wGMl1V wgml1v = yh9SB1.kYyJL6z;
                                if (wgml1v != null) {
                                    if (wgml1v.AAWjF6fH > wgml1v.ADIKda) {
                                        long round = Math.round((r7 * yh9SB1.O6GpiiET) / 1000.0d);
                                        int DataModel_i21 = yh9SB1.O6GpiiET;
                                        double d = round * 1000.0d;
                                        if (DataModel_i21 < 1) {
                                            DataModel_i21 = 1;
                                        }
                                        long floor = (long) Math.floor((d / DataModel_i21) + 0.5d);
                                        j6 = j9;
                                        yh9SB1.rGxYDgGQl = Math.min(floor, j6);
                                        yh9SB1.LjzdkTaiR = round;
                                        yh9SB1.v1apS = yh9SB1.u7AVZt5 ? Math.round((wgml1v.ADIKda * yh9SB1.O6GpiiET) / 1000.0d) : -1L;
                                        yh9SB1.qLct9R1Ik = SystemClock.uptimeMillis();
                                        yh9SB1.whjgU.tGbU5au = true;
                                        yh9SB1.ezDzCv6.ul9uLJUM();
                                    }
                                }
                                j6 = j9;
                                yh9SB1.rGxYDgGQl = j6;
                                yh9SB1.v1apS = -1L;
                                yh9SB1.qLct9R1Ik = SystemClock.uptimeMillis();
                                yh9SB1.whjgU.tGbU5au = true;
                                yh9SB1.ezDzCv6.ul9uLJUM();
                            } else {
                                j6 = j9;
                            }
                        }
                        GLRender_qcMlACWN qcmlacwn16 = gxOwWoJU3.whjgU;
                        if (qcmlacwn16 != null) {
                            set2.getClass();
                            GLRender_Yh9SB1 yh9SB12 = qcmlacwn16.wZgCypW;
                            yh9SB12.getClass();
                            yh9SB12.LjzdkTaiR().ADIKda = j5;
                            yh9SB12.whjgU.K9OlLG = list3;
                            yh9SB12.whjgU.vm8bbaTX = linkedHashMap2;
                            yh9SB12.whjgU.QsFrG = jal4kp1rj2;
                            yh9SB12.whjgU.CaRhJh1 = map2;
                            yh9SB12.whjgU.rinpGNjq6 = j8;
                            yh9SB12.whjgU.oi1me3gJ = j6;
                            yh9SB12.whjgU.f6rOkeW = xiow1c2;
                            yh9SB12.LjzdkTaiR().UgSSdblux = f5;
                            yh9SB12.LjzdkTaiR().HFMOOd6dn = f4;
                            yh9SB12.LjzdkTaiR().pCMOplmOO = Ads_f9;
                            yh9SB12.VqSO4Lt = f6;
                            yh9SB12.whjgU.VqSO4Lt = set2;
                            yh9SB12.whjgU.qLct9R1Ik = MotionBlurLayerManager.beginPreviewFrameShutter(gxOwWoJU3.whjgU, UI_f7, set2, j8);
                            yh9SB12.ezDzCv6.ul9uLJUM();
                        }
                        GLRender_qcMlACWN qcmlacwn17 = gxOwWoJU3.whjgU;
                        if (qcmlacwn17 != null) {
                            qcmlacwn17.wZgCypW.K9OlLG = LayerStyleManager.mergeRenderRevision(i18);
                        }
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.IlzY9q(dlg4i8);
                NypfFTf12 = dlg4i8;
            } else {
                a9wpCYS2 = a9wpCYS;
            }
            MediaCodec_X5PRUel.whjgU(dlg4i6, xxxbs8, dlg4i7, (dLG4I) NypfFTf12, a9wpCYS2, 48);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: osUvgvK
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i4 | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i5);
                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(i6);
                    EffectDef_gFtJR2g0.ADIKda(list, linkedHashMap, jal4kp1rj, j, j2, xiow1c, Ads_z, f, f2, j3, map, dlg4i, set, f3, j4, dlg4i2, dlg4i3, hZG6iE9, i, hZG6iE92, hZG6iE93, dlg4i4, hZG6iE94, hZG6iE95, hZG6iE96, hZG6iE97, i2, i3, ixine, dlg4i5, oeH2scV0n, xxxbs8, (PoseTrack_A9wpCYS) obj11, YjE2wtb2, YjE2wtb22, YjE2wtb23);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static void BeCsUfuE(GH189hEdB gH189hEdB, EffectDef_ZbzY8 zbzY8, long j) {
        boolean Ads_z = zbzY8 instanceof f0T4Eu;
        ytMFren3v ytmfren3v = ytMFren3v.f6rOkeW;
        if (Ads_z) {
            G47j96X g47j96X = ((f0T4Eu) zbzY8).LyrUgTu;
            float f = g47j96X.f6rOkeW;
            float f2 = g47j96X.whjgU;
            gH189hEdB.kYyJL6z(j, (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32), tGbU5au(g47j96X), 1.0f, ytmfren3v, 3);
            return;
        }
        if (!(zbzY8 instanceof C1gnnE)) {
            if (zbzY8 instanceof esWKYGPM) {
                gH189hEdB.yzolvGg(((esWKYGPM) zbzY8).LyrUgTu, j, 1.0f, ytmfren3v, 3);
                return;
            } else {
                Analytics_hLre3N.ADIKda();
                return;
            }
        }
        C1gnnE c1gnnE = (C1gnnE) zbzY8;
        OEaAD oEaAD = c1gnnE.wZgCypW;
        if (oEaAD != null) {
            gH189hEdB.yzolvGg(oEaAD, j, 1.0f, ytmfren3v, 3);
            return;
        }
        BseKmlQs bseKmlQs = c1gnnE.LyrUgTu;
        float f3 = bseKmlQs.whjgU;
        float f4 = bseKmlQs.f6rOkeW;
        float intBitsToFloat = Float.intBitsToFloat((int) (bseKmlQs.pCMOplmOO >> 32));
        float f5 = bseKmlQs.ezDzCv6 - f4;
        float f6 = bseKmlQs.ul9uLJUM - f3;
        gH189hEdB.nATouEU(j, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat)), ytmfren3v, 1.0f);
    }

    public static final void DeqBrqJkz(URTwCe9Pt uRTwCe9Pt) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) uRTwCe9Pt.O6GpiiET(Graphics_k91.VqSO4Lt);
        if (lbpc7rgt0 != null) {
            nxY6Wnl(lbpc7rgt0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(xxxBs8 xxxbs8, PoseTrack_PGGFC5a1 pGGFC5a1, zFzmRRpJ zfzmrrpj, pTHZBN5D pthzbn5d, Rn7KVJ rn7KVJ, dM6j60 dm6j60, boolean Ads_z, UI_VipWXoCM vipWXoCM, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        zFzmRRpJ zfzmrrpj2;
        int i3;
        Rn7KVJ rn7KVJ2;
        int i4;
        dM6j60 dm6j602;
        boolean z2;
        UI_VipWXoCM vipWXoCM2;
        zFzmRRpJ zfzmrrpj3;
        Rn7KVJ rn7KVJ3;
        d1j8kzvbl v1apS;
        int i5;
        UI_VipWXoCM f6rOkeW2;
        Rn7KVJ rn7KVJ4;
        zFzmRRpJ zfzmrrpj4;
        dM6j60 dm6j603;
        boolean z3;
        a9wpCYS.tGbU5au(-1884325601);
        int i6 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(pGGFC5a1) ? 32 : 16);
        int i7 = i2 & 4;
        if (i7 != 0) {
            i6 |= 384;
        } else if ((i & 384) == 0) {
            zfzmrrpj2 = zfzmrrpj;
            i6 |= a9wpCYS.HFMOOd6dn(zfzmrrpj2) ? 256 : Token.CATCH;
            int Ads_i8 = i6 | 3072;
            i3 = i2 & 32;
            if (i3 == 0) {
                Ads_i8 = 199680 | i6;
            } else if ((196608 & i) == 0) {
                rn7KVJ2 = rn7KVJ;
                Ads_i8 |= a9wpCYS.HFMOOd6dn(rn7KVJ2) ? 131072 : Parser.ARGC_LIMIT;
                i4 = Ads_i8 | 46661632 | (a9wpCYS.ADIKda(dlg4i) ? 536870912 : 268435456);
                if (a9wpCYS.EdgpIq(i4 & 1, (306783379 & i4) != 306783378)) {
                    a9wpCYS.nRQYckxJL();
                    if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                        zFzmRRpJ avma1e = i7 != 0 ? new Avma1e(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6) : zfzmrrpj2;
                        if (i3 != 0) {
                            rn7KVJ2 = DepthMeshTextureRenderer.rGxYDgGQl;
                        }
                        httcPZQ f6rOkeW3 = nKjK4vwB.f6rOkeW(a9wpCYS);
                        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(f6rOkeW3);
                        Object NypfFTf = a9wpCYS.NypfFTf();
                        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
                            NypfFTf = new PoseTrack_ij1uMBl(f6rOkeW3);
                            a9wpCYS.IlzY9q(NypfFTf);
                        }
                        i5 = i4 & (-238551041);
                        f6rOkeW2 = PIkosALTu.f6rOkeW(a9wpCYS);
                        rn7KVJ4 = rn7KVJ2;
                        zfzmrrpj4 = avma1e;
                        dm6j603 = (PoseTrack_ij1uMBl) NypfFTf;
                        z3 = true;
                    } else {
                        a9wpCYS.VIhQS3();
                        int UI_i9 = i4 & (-238551041);
                        f6rOkeW2 = vipWXoCM;
                        rn7KVJ4 = rn7KVJ2;
                        i5 = UI_i9;
                        zfzmrrpj4 = zfzmrrpj2;
                        dm6j603 = dm6j60;
                        z3 = Ads_z;
                    }
                    a9wpCYS.qLct9R1Ik();
                    Timeline_xc1.whjgU(xxxbs8, pGGFC5a1, zfzmrrpj4, false, dm6j603, z3, f6rOkeW2, null, null, rn7KVJ4, pthzbn5d, dlg4i, a9wpCYS, (i5 & 14) | 24576 | (i5 & Token.DOT) | (i5 & 896) | 1575936, ((i5 >> 12) & Token.DOT) | 384 | ((i5 >> 18) & 7168), 1792);
                    zfzmrrpj3 = zfzmrrpj4;
                    z2 = z3;
                    vipWXoCM2 = f6rOkeW2;
                    rn7KVJ3 = rn7KVJ4;
                    dm6j602 = dm6j603;
                } else {
                    a9wpCYS.VIhQS3();
                    dm6j602 = dm6j60;
                    z2 = Ads_z;
                    vipWXoCM2 = vipWXoCM;
                    zfzmrrpj3 = zfzmrrpj2;
                    rn7KVJ3 = rn7KVJ2;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new rohfEQ(xxxbs8, pGGFC5a1, zfzmrrpj3, pthzbn5d, rn7KVJ3, dm6j602, z2, vipWXoCM2, dlg4i, i, i2, 2);
                    return;
                }
                return;
            }
            rn7KVJ2 = rn7KVJ;
            i4 = Ads_i8 | 46661632 | (a9wpCYS.ADIKda(dlg4i) ? 536870912 : 268435456);
            if (a9wpCYS.EdgpIq(i4 & 1, (306783379 & i4) != 306783378)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS != null) {
            }
        }
        zfzmrrpj2 = zfzmrrpj;
        int i82 = i6 | 3072;
        i3 = i2 & 32;
        if (i3 == 0) {
        }
        rn7KVJ2 = rn7KVJ;
        i4 = i82 | 46661632 | (a9wpCYS.ADIKda(dlg4i) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i4 & 1, (306783379 & i4) != 306783378)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static final int EdgpIq(Cursor cursor, String str) {
        String str2;
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            columnNames.getClass();
            str2 = vgE25n5N.rhcemTaC(63, columnNames);
        } catch (Exception unused) {
            str2 = "unknown";
        }
        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.rj2oTU("column '", str, "' does not exist. Available columns: ", str2));
        return 0;
    }

    public static final void HFMOOd6dn(jpJVk jpjvk, dLG4I dlg4i, Float f, xxxBs8 xxxbs8, GDlMcAC gDlMcAC, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        GDlMcAC gDlMcAC2;
        String str;
        String str2;
        StringBuilder kYyJL6z;
        String str3;
        boolean Ads_z;
        jpJVk jpjvk2 = jpjvk;
        jpjvk2.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1639901634);
        int i2 = i | (a9wpCYS.HFMOOd6dn(jpjvk2) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(f) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 & 14;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(jpjvk2, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = H6OWkXZ5h.yzolvGg(0, a9wpCYS);
            }
            DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            DataModel_yluye yluyeVar = (DataModel_yluye) bcoboemnl.getValue();
            if (yluyeVar == null) {
                yluyeVar = s8sQG1.whjgU(jpjvk2);
            }
            de0C1i whjgU2 = eg233.whjgU(((Number) yluyeVar.AAWjF6fH).floatValue(), null, "easeYMax", a9wpCYS, 3072, 22);
            de0C1i whjgU3 = eg233.whjgU(((Number) yluyeVar.ADIKda).floatValue(), null, "easeYMin", a9wpCYS, 3072, 22);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(((Number) whjgU3.getValue()).floatValue()), a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(((Number) whjgU2.getValue()).floatValue()), a9wpCYS);
            RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(rIs4oPKOG);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf3 == obj) {
                Object xxiMe7 = new XxiMe7(rIs4oPKOG.RB9Whqf(EffectDef_swMCD5Wa.kYyJL6z(9)));
                a9wpCYS.IlzY9q(xxiMe7);
                NypfFTf3 = xxiMe7;
            }
            XxiMe7 xxiMe72 = (XxiMe7) NypfFTf3;
            VflyhM kYyJL6z2 = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS);
            xxxBs8 whjgU4 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(xxxbs8, kw71SC.whjgU(10.0f)), XcKdE5p6S.AAWjF6fH, EffectDef_vg0.l844Z);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU4);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            xxxBs8 resolveInnerCurveCanvasModifier = LandscapeIdlePanel.resolveInnerCurveCanvasModifier(K1RHrz.ezDzCv6);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl4);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf4 == obj) {
                NypfFTf4 = new PoseTrack_ty4Vh(nxY6Wnl3, nxY6Wnl4, nxY6Wnl, bcoboemnl, rdgezzxe, nxY6Wnl2);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            xxxBs8 f6rOkeW2 = PoseTrack_xSvDYbMr.f6rOkeW(resolveInnerCurveCanvasModifier, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf4);
            boolean HFMOOd6dn4 = (i3 == 4) | a9wpCYS.HFMOOd6dn(whjgU2) | a9wpCYS.HFMOOd6dn(whjgU3) | a9wpCYS.ADIKda(xxiMe72) | ((i2 & 896) == 256) | a9wpCYS.HFMOOd6dn(kYyJL6z2) | a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf5 == obj) {
                a9wpCYS2 = a9wpCYS;
                jpjvk2 = jpjvk;
                Object ug6F1ApM = new Graphics_Ug6F1ApM(jpjvk2, xxiMe72, f, kYyJL6z2, clntcv2m, whjgU2, whjgU3, rdgezzxe);
                a9wpCYS2.IlzY9q(ug6F1ApM);
                NypfFTf5 = ug6F1ApM;
            } else {
                jpjvk2 = jpjvk;
                a9wpCYS2 = a9wpCYS;
            }
            EffectDef_wUzRf.f6rOkeW(f6rOkeW2, (dLG4I) NypfFTf5, a9wpCYS2, 0);
            BJ6if9D7 bJ6if9D7 = BJ6if9D7.f6rOkeW;
            gDlMcAC2 = gDlMcAC;
            gDlMcAC2.whjgU(bJ6if9D7, a9wpCYS2, 54);
            List list = s8sQG1.f6rOkeW;
            str = "";
            if (jpjvk2 instanceof oXd3UsLWG) {
                oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk2;
                eN7m3vlA en7m3vla = oxd3uslwg.ezDzCv6;
                eN7m3vlA en7m3vla2 = oxd3uslwg.whjgU;
                String ezDzCv62 = s8sQG1.ezDzCv6(en7m3vla2.f6rOkeW);
                String ezDzCv63 = s8sQG1.ezDzCv6(en7m3vla2.whjgU);
                String ezDzCv64 = s8sQG1.ezDzCv6(en7m3vla.f6rOkeW);
                String ezDzCv65 = s8sQG1.ezDzCv6(en7m3vla.whjgU);
                int i4 = oxd3uslwg.ul9uLJUM;
                str = i4 > 1 ? lwH0w.pCMOplmOO(i4, " ×") : "";
                StringBuilder kYyJL6z3 = H6OWkXZ5h.kYyJL6z("cubic-bezier(", ezDzCv62, ", ", ezDzCv63, ", ");
                x81uH1X.O6GpiiET(kYyJL6z3, ezDzCv64, ", ", ezDzCv65, ")");
                kYyJL6z3.append(str);
                str3 = kYyJL6z3.toString();
                Ads_z = true;
            } else {
                if (!(jpjvk2 instanceof IUa3s0Q0v)) {
                    Analytics_hLre3N.ADIKda();
                    return;
                }
                List list2 = pZuL4W.f6rOkeW;
                IUa3s0Q0v iUa3s0Q0v = (IUa3s0Q0v) jpjvk2;
                d24Zke d24zke = iUa3s0Q0v.whjgU;
                LGma1wH l844Z2 = pZuL4W.l844Z(d24zke, iUa3s0Q0v.ezDzCv6);
                jveii3 jveii3Var = l844Z2.ul9uLJUM;
                float f2 = l844Z2.whjgU;
                float f3 = l844Z2.f6rOkeW;
                int i5 = KczsITF.whjgU[jveii3Var.ordinal()];
                if (i5 == 1) {
                    str2 = "out";
                } else if (i5 == 2) {
                    str2 = "in";
                } else {
                    if (i5 != 3) {
                        Analytics_hLre3N.ADIKda();
                        return;
                    }
                    str2 = "in-out";
                }
                int i6 = KczsITF.f6rOkeW[d24zke.ordinal()];
                if (i6 != 1) {
                    if (i6 == 2) {
                        int JYycKj = ModelVideoImportPipeline.JYycKj(f3);
                        String ezDzCv66 = s8sQG1.ezDzCv6(f2);
                        StringBuilder sb = new StringBuilder("bounce(");
                        sb.append(JYycKj);
                        sb.append(", ");
                        sb.append(ezDzCv66);
                        sb.append(", ");
                        str = H6OWkXZ5h.rGxYDgGQl(str2, ")", sb);
                    } else if (i6 == 3) {
                        str = x81uH1X.wZgCypW(H6OWkXZ5h.kYyJL6z("wave(", s8sQG1.ezDzCv6(f3), ", ", f2 == ((float) ModelVideoImportPipeline.JYycKj(f2)) ? String.valueOf(ModelVideoImportPipeline.JYycKj(f2)) : AudioDecodeAAC_Merged.v1apS("%.1f", Float.valueOf(f2)), ", "), AudioDecodeAAC_Merged.v1apS("%.1f", Float.valueOf(l844Z2.ezDzCv6)), ", ", str2, ")");
                    } else if (i6 == 4) {
                        kYyJL6z = H6OWkXZ5h.kYyJL6z("wave(", s8sQG1.ezDzCv6(f3), ", ", s8sQG1.ezDzCv6(f2), ", ");
                    } else if (i6 == 5) {
                        str = "steps(" + ModelVideoImportPipeline.JYycKj(f3) + ", " + (l844Z2.ul9uLJUM == jveii3.IN ? "start" : "end") + ")";
                    }
                    str3 = str;
                    Ads_z = true;
                } else {
                    kYyJL6z = H6OWkXZ5h.kYyJL6z("elastic(", s8sQG1.ezDzCv6(f3), ", ", s8sQG1.ezDzCv6(f2), ", ");
                }
                str = H6OWkXZ5h.rGxYDgGQl(str2, ")", kYyJL6z);
                str3 = str;
                Ads_z = true;
            }
            PoseTrack_SOH0xex.whjgU(str3, androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(bJ6if9D7.f6rOkeW(Ag92vGOx1.f6rOkeW, DepthMeshTextureRenderer.yzolvGg), TimelineKeyframeEngine.ezDzCv6, 11.0f, 8.0f, TimelineKeyframeEngine.ezDzCv6, 9), XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS2, 24960, 24576, 245736);
            a9wpCYS2.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS2 = a9wpCYS;
            gDlMcAC2 = gDlMcAC;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_o4Evb(jpjvk2, dlg4i, f, xxxbs8, gDlMcAC2, i);
        }
    }

    public static Gs0LuPN HyZdy(bGT0H10G bgt0h10g) {
        bgt0h10g.getClass();
        if (bgt0h10g.equals(bGT0H10G.ADIKda)) {
            return null;
        }
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        boolean Ads_z = bgt0h10g.f6rOkeW;
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        if (Ads_z) {
            linkedHashMap.put("enabled", Boolean.valueOf(Ads_z));
        }
        String str = bgt0h10g.whjgU;
        if (str != null) {
            gs0LuPN.v1apS(str, "focusLayerId");
        }
        float f = bgt0h10g.ezDzCv6;
        if (f != TimelineKeyframeEngine.ezDzCv6) {
            gs0LuPN.LjzdkTaiR("focusOffset", f);
        }
        float f2 = bgt0h10g.ul9uLJUM;
        if (f2 != 40.0f) {
            gs0LuPN.LjzdkTaiR("aperture", f2);
        }
        int i = bgt0h10g.l844Z;
        if (i != 0) {
            linkedHashMap.put("irisShape", Integer.valueOf(i));
        }
        float f3 = bgt0h10g.UgSSdblux;
        if (f3 != TimelineKeyframeEngine.ezDzCv6) {
            gs0LuPN.LjzdkTaiR("irisRotation", f3);
        }
        float f4 = bgt0h10g.HFMOOd6dn;
        if (f4 != TimelineKeyframeEngine.ezDzCv6) {
            gs0LuPN.LjzdkTaiR("highlightBoost", f4);
        }
        float f5 = bgt0h10g.pCMOplmOO;
        if (f5 == 0.8f) {
            return gs0LuPN;
        }
        gs0LuPN.LjzdkTaiR("highlightThreshold", f5);
        return gs0LuPN;
    }

    public static final void IexGxNR(GH189hEdB gH189hEdB, QM13DLl5f qM13DLl5f, long j) {
        float JYycKj = gH189hEdB.JYycKj(10.0f);
        float JYycKj2 = gH189hEdB.JYycKj(4.0f);
        long j2 = qM13DLl5f.ezDzCv6;
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        int i3 = (int) (j >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i3) + JYycKj;
        float f = i;
        if (intBitsToFloat + f > Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - JYycKj2) {
            intBitsToFloat = (Float.intBitsToFloat(i3) - JYycKj) - f;
        }
        float f2 = i2;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - (f2 / 2.0f);
        float intBitsToFloat3 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - JYycKj2) - f;
        if (intBitsToFloat3 < JYycKj2) {
            intBitsToFloat3 = JYycKj2;
        }
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat, JYycKj2, intBitsToFloat3);
        float intBitsToFloat4 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - JYycKj2) - f2;
        if (intBitsToFloat4 < JYycKj2) {
            intBitsToFloat4 = JYycKj2;
        }
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat2, JYycKj2, intBitsToFloat4);
        EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, 0L, (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(j8bBm6Bc2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
    }

    public static float JDp16(float f) {
        return Math.abs(f) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(f, -2.0f, 2.0f) : TimelineKeyframeEngine.ezDzCv6;
    }

    public static final rdD7DNZX7 Je7HgT(lbPc7RGt0 lbpc7rgt0, boolean Ads_z, Dt3zE4z dt3zE4z) {
        if (lbpc7rgt0 instanceof GrnGlHY1B) {
            return ((GrnGlHY1B) lbpc7rgt0).NypfFTf(Ads_z, dt3zE4z);
        }
        return lbpc7rgt0.LjzdkTaiR(dt3zE4z.VqSO4Lt(), Ads_z, new SLua6ZE(1, dt3zE4z, Dt3zE4z.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0, 17));
    }

    public static final void K9OlLG(xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        a9wpCYS.tGbU5au(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE9) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                xxxbs8 = Ag92vGOx1.f6rOkeW;
            }
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new PoseTrack_dlRYbzBTh(Graphics_k91.O6GpiiET);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            VqSO4Lt((PoseTrack_dlRYbzBTh) NypfFTf, xxxbs8, hZG6iE9, a9wpCYS, (i3 << 3) & 1008);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new J3vXoprd(xxxbs8, hZG6iE9, i, i2);
        }
    }

    public static final Object LjzdkTaiR(lbPc7RGt0 lbpc7rgt0, ml5g8EE ml5g8ee) {
        lbpc7rgt0.f6rOkeW(null);
        Object v1apS = lbpc7rgt0.v1apS(ml5g8ee);
        return v1apS == cHVQD.ADIKda ? v1apS : RHta768t.f6rOkeW;
    }

    public static final void LyrUgTu(xxxBs8 xxxbs8, GYt7G gYt7G, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_I5TUgJER i5TUgJER2 = hHi9mQZa.f6rOkeW;
        a9wpCYS.tGbU5au(-714464401);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(gYt7G) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER2) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                Object v5wTnZ = new DataModel_V5wTnZ(null, DepthMeshTextureRenderer.lfEweIeJ);
                a9wpCYS.IlzY9q(v5wTnZ);
                NypfFTf = v5wTnZ;
            }
            NI5BUy O6GpiiET = O6GpiiET(i5TUgJER2, a9wpCYS, (i2 >> 6) & 14);
            ezDzCv6(gYt7G.f6rOkeW(O6GpiiET), EffectDef_ahYTF0COw.ABtCvv(274270255, new PoseTrack_EbtLQ(xxxbs8, (bcOBOeMNL) NypfFTf, i5TUgJER, O6GpiiET), a9wpCYS), a9wpCYS, 56);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(xxxbs8, gYt7G, i5TUgJER, i);
        }
    }

    public static boolean M2b6zB(String str) {
        Integer JDp16;
        str.getClass();
        List vMWSEP5G = FrFCZD.vMWSEP5G(str, new char[]{':'});
        if (vMWSEP5G.size() == 2 && (JDp16 = IfHYK.JDp16((String) vMWSEP5G.get(0))) != null) {
            int intValue = JDp16.intValue();
            Integer JDp162 = IfHYK.JDp16((String) vMWSEP5G.get(1));
            if (JDp162 != null) {
                int intValue2 = JDp162.intValue();
                if (intValue >= 0 && intValue < 4096 && intValue2 >= 0 && intValue2 < 64) {
                    if (intValue < 0 || intValue >= 4096 || intValue2 < 0 || intValue2 >= 64) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                    } else {
                        if (str.equals(intValue + ":" + intValue2)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static yuVIJjIt NypfFTf(List list, Float f, gGXc3OEx ggxc3oex) {
        if (list.size() != 4) {
            return null;
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long j = ((GXIrryl0) it.next()).f6rOkeW;
                if (Math.abs(Float.intBitsToFloat((int) (j >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (j & 4294967295L))) > Float.MAX_VALUE) {
                    return null;
                }
            }
        }
        float[] rGxYDgGQl = EffectDef_kkE67MZZm.rGxYDgGQl(w1oFEcp8(list, 0), w1oFEcp8(list, 1), w1oFEcp8(list, 3), w1oFEcp8(list, 2));
        float[] efpUr = EffectDef_kkE67MZZm.efpUr(w1oFEcp8(list, 0), w1oFEcp8(list, 1), w1oFEcp8(list, 3), w1oFEcp8(list, 2));
        for (float f2 : efpUr) {
            if (f2 != TimelineKeyframeEngine.ezDzCv6) {
                GXIrryl0 vm8bbaTX = vm8bbaTX((Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L), rGxYDgGQl);
                if (vm8bbaTX == null) {
                    return null;
                }
                long j2 = vm8bbaTX.f6rOkeW;
                GXIrryl0 vm8bbaTX2 = vm8bbaTX((Float.floatToRawIntBits(0.51f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L), rGxYDgGQl);
                if (vm8bbaTX2 == null) {
                    return null;
                }
                float l844Z2 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(vm8bbaTX2.f6rOkeW, j2));
                GXIrryl0 vm8bbaTX3 = vm8bbaTX((Float.floatToRawIntBits(0.51f) & 4294967295L) | (Float.floatToRawIntBits(0.5f) << 32), rGxYDgGQl);
                if (vm8bbaTX3 == null) {
                    return null;
                }
                float l844Z3 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(vm8bbaTX3.f6rOkeW, j2));
                if (l844Z2 < 1.0E-4f || l844Z3 < 1.0E-4f) {
                    return null;
                }
                return new yuVIJjIt(rGxYDgGQl, efpUr, EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : l844Z2 / l844Z3, 0.01f, 100.0f), ggxc3oex);
            }
        }
        return null;
    }

    public static final void Nz1TwXGk(GH189hEdB gH189hEdB, long j, long j2, boolean Ads_z) {
        gH189hEdB.getClass();
        if (Ads_z) {
            GH189hEdB.nRQYckxJL(gH189hEdB, FLGa5.ezDzCv6(j2, 0.18f), gH189hEdB.JYycKj(18.0f), j, TimelineKeyframeEngine.ezDzCv6, null, 120);
        }
        GH189hEdB.nRQYckxJL(gH189hEdB, XcKdE5p6S.AAWjF6fH, gH189hEdB.JYycKj(7.5f), j, TimelineKeyframeEngine.ezDzCv6, null, 120);
        GH189hEdB.nRQYckxJL(gH189hEdB, j2, gH189hEdB.JYycKj(6.0f), j, TimelineKeyframeEngine.ezDzCv6, null, 120);
    }

    public static final NI5BUy O6GpiiET(PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2 = 4;
        boolean Ads_z = (((i & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(i5TUgJER)) || (i & 6) == 4;
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj = FIgRr.f6rOkeW;
        if (Ads_z || NypfFTf == obj) {
            NypfFTf = new NI5BUy(i5TUgJER);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        NI5BUy nI5BUy = (NI5BUy) NypfFTf;
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nI5BUy);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf2 == obj) {
            NypfFTf2 = new Graphics_EvuP78JL3(i2, nI5BUy);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(nI5BUy, (dLG4I) NypfFTf2, a9wpCYS);
        return nI5BUy;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QVd7WzeM(xxxBs8 xxxbs8, PoseTrack_PGGFC5a1 pGGFC5a1, zFzmRRpJ zfzmrrpj, satMbpofb satmbpofb, Z0dd3U1Ur z0dd3U1Ur, dM6j60 dm6j60, boolean Ads_z, UI_VipWXoCM vipWXoCM, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        PoseTrack_PGGFC5a1 pGGFC5a12;
        int i4;
        int i5;
        zFzmRRpJ zfzmrrpj2;
        satMbpofb satmbpofb2;
        int i6;
        boolean z2;
        UI_VipWXoCM vipWXoCM2;
        PoseTrack_PGGFC5a1 pGGFC5a13;
        zFzmRRpJ zfzmrrpj3;
        satMbpofb satmbpofb3;
        Z0dd3U1Ur z0dd3U1Ur2;
        dM6j60 dm6j602;
        d1j8kzvbl v1apS;
        satMbpofb satmbpofb4;
        int i7;
        zFzmRRpJ zfzmrrpj4;
        dM6j60 dm6j603;
        Z0dd3U1Ur z0dd3U1Ur3;
        UI_VipWXoCM f6rOkeW2;
        satMbpofb satmbpofb5;
        boolean z3;
        int Ads_i8;
        a9wpCYS.tGbU5au(53695811);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            pGGFC5a12 = pGGFC5a1;
            if (a9wpCYS.HFMOOd6dn(pGGFC5a12)) {
                i4 = 32;
                int UI_i9 = i3 | i4;
                i5 = i2 & 4;
                if (i5 == 0) {
                    UI_i9 |= 384;
                } else if ((i & 384) == 0) {
                    zfzmrrpj2 = zfzmrrpj;
                    UI_i9 |= a9wpCYS.HFMOOd6dn(zfzmrrpj2) ? 256 : Token.CATCH;
                    int i10 = UI_i9 | 3072;
                    if ((i & 24576) == 0) {
                        if ((i2 & 16) == 0) {
                            satmbpofb2 = satmbpofb;
                            if (a9wpCYS.HFMOOd6dn(satmbpofb2)) {
                                Ads_i8 = 16384;
                                i10 |= Ads_i8;
                            }
                        } else {
                            satmbpofb2 = satmbpofb;
                        }
                        Ads_i8 = 8192;
                        i10 |= Ads_i8;
                    } else {
                        satmbpofb2 = satmbpofb;
                    }
                    i6 = i10 | 46858240 | (a9wpCYS.ADIKda(dlg4i) ? 536870912 : 268435456);
                    if (a9wpCYS.EdgpIq(i6 & 1, (306783379 & i6) != 306783378)) {
                        a9wpCYS.nRQYckxJL();
                        if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                            if ((i2 & 2) != 0) {
                                pGGFC5a12 = bX7eL.f6rOkeW(0, 3, a9wpCYS);
                                i6 &= -113;
                            }
                            zFzmRRpJ avma1e = i5 != 0 ? new Avma1e(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6) : zfzmrrpj2;
                            if ((i2 & 16) != 0) {
                                satmbpofb4 = EffectDef_kpF3wsvz.ezDzCv6;
                                i6 &= -57345;
                            } else {
                                satmbpofb4 = satmbpofb2;
                            }
                            NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                            httcPZQ f6rOkeW3 = nKjK4vwB.f6rOkeW(a9wpCYS);
                            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(f6rOkeW3);
                            Object NypfFTf = a9wpCYS.NypfFTf();
                            if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
                                NypfFTf = new PoseTrack_ij1uMBl(f6rOkeW3);
                                a9wpCYS.IlzY9q(NypfFTf);
                            }
                            i7 = i6 & (-238551041);
                            zfzmrrpj4 = avma1e;
                            dm6j603 = (PoseTrack_ij1uMBl) NypfFTf;
                            z0dd3U1Ur3 = ncUaWNd;
                            f6rOkeW2 = PIkosALTu.f6rOkeW(a9wpCYS);
                            satmbpofb5 = satmbpofb4;
                            z3 = true;
                        } else {
                            a9wpCYS.VIhQS3();
                            if ((i2 & 2) != 0) {
                                i6 &= -113;
                            }
                            if ((i2 & 16) != 0) {
                                i6 &= -57345;
                            }
                            z0dd3U1Ur3 = z0dd3U1Ur;
                            dm6j603 = dm6j60;
                            i7 = i6 & (-238551041);
                            zfzmrrpj4 = zfzmrrpj2;
                            satmbpofb5 = satmbpofb2;
                            z3 = Ads_z;
                            f6rOkeW2 = vipWXoCM;
                        }
                        a9wpCYS.qLct9R1Ik();
                        PoseTrack_PGGFC5a1 pGGFC5a14 = pGGFC5a12;
                        Timeline_xc1.whjgU(xxxbs8, pGGFC5a14, zfzmrrpj4, true, dm6j603, z3, f6rOkeW2, z0dd3U1Ur3, satmbpofb5, null, null, dlg4i, a9wpCYS, 806882304 | (i7 & 14) | 24576 | (i7 & Token.DOT) | (i7 & 896), ((i7 >> 12) & 14) | ((i7 >> 18) & 7168), 6400);
                        UI_VipWXoCM vipWXoCM3 = f6rOkeW2;
                        dm6j602 = dm6j603;
                        satmbpofb3 = satmbpofb5;
                        vipWXoCM2 = vipWXoCM3;
                        Z0dd3U1Ur z0dd3U1Ur4 = z0dd3U1Ur3;
                        z2 = z3;
                        z0dd3U1Ur2 = z0dd3U1Ur4;
                        zfzmrrpj3 = zfzmrrpj4;
                        pGGFC5a13 = pGGFC5a14;
                    } else {
                        a9wpCYS.VIhQS3();
                        z2 = Ads_z;
                        vipWXoCM2 = vipWXoCM;
                        pGGFC5a13 = pGGFC5a12;
                        zfzmrrpj3 = zfzmrrpj2;
                        satmbpofb3 = satmbpofb2;
                        z0dd3U1Ur2 = z0dd3U1Ur;
                        dm6j602 = dm6j60;
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS != null) {
                        v1apS.ul9uLJUM = new rohfEQ(xxxbs8, pGGFC5a13, zfzmrrpj3, satmbpofb3, z0dd3U1Ur2, dm6j602, z2, vipWXoCM2, dlg4i, i, i2, 1);
                        return;
                    }
                    return;
                }
                zfzmrrpj2 = zfzmrrpj;
                int i102 = UI_i9 | 3072;
                if ((i & 24576) == 0) {
                }
                i6 = i102 | 46858240 | (a9wpCYS.ADIKda(dlg4i) ? 536870912 : 268435456);
                if (a9wpCYS.EdgpIq(i6 & 1, (306783379 & i6) != 306783378)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                }
            }
        } else {
            pGGFC5a12 = pGGFC5a1;
        }
        i4 = 16;
        int i92 = i3 | i4;
        i5 = i2 & 4;
        if (i5 == 0) {
        }
        zfzmrrpj2 = zfzmrrpj;
        int i1022 = i92 | 3072;
        if ((i & 24576) == 0) {
        }
        i6 = i1022 | 46858240 | (a9wpCYS.ADIKda(dlg4i) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i6 & 1, (306783379 & i6) != 306783378)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
        }
    }

    public static void QsFrG(long j, Zmx3Uz2p zmx3Uz2p, boolean Ads_z, PoseTrack_XWtVkYo xWtVkYo) {
        if (Ads_z) {
            int i = daAp3zg.ezDzCv6;
            int i2 = (int) (j >> 32);
            int i3 = (int) (j & 4294967295L);
            int codePointBefore = i2 > 0 ? Character.codePointBefore(zmx3Uz2p, i2) : 10;
            int codePointAt = i3 < zmx3Uz2p.AAWjF6fH.length() ? Character.codePointAt(zmx3Uz2p, i3) : 10;
            if (EffectDef_IbZHUkiv.UhKhm3qDn(codePointBefore) && (EffectDef_IbZHUkiv.w1oFEcp8(codePointAt) || EffectDef_IbZHUkiv.NypfFTf(codePointAt))) {
                do {
                    i2 -= Character.charCount(codePointBefore);
                    if (i2 == 0) {
                        break;
                    } else {
                        codePointBefore = Character.codePointBefore(zmx3Uz2p, i2);
                    }
                } while (EffectDef_IbZHUkiv.UhKhm3qDn(codePointBefore));
                j = PoseTrack_ATPsxy9L.HFMOOd6dn(i2, i3);
            } else if (EffectDef_IbZHUkiv.UhKhm3qDn(codePointAt) && (EffectDef_IbZHUkiv.w1oFEcp8(codePointBefore) || EffectDef_IbZHUkiv.NypfFTf(codePointBefore))) {
                do {
                    i3 += Character.charCount(codePointAt);
                    if (i3 == zmx3Uz2p.AAWjF6fH.length()) {
                        break;
                    } else {
                        codePointAt = Character.codePointAt(zmx3Uz2p, i3);
                    }
                } while (EffectDef_IbZHUkiv.UhKhm3qDn(codePointAt));
                j = PoseTrack_ATPsxy9L.HFMOOd6dn(i2, i3);
            }
        }
        int i4 = (int) (4294967295L & j);
        xWtVkYo.invoke(new Gm9Y3Anoa(new IMuYOR86[]{new a3E89WuSW(i4, i4), new arVviDp(daAp3zg.ul9uLJUM(j), 0)}));
    }

    public static final void UgSSdblux(PoseTrack_I5TUgJER i5TUgJER, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, boolean Ads_z, EDfeZl eDfeZl, zFzmRRpJ zfzmrrpj, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-1325192924);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(i5TUgJER) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE92) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(eDfeZl) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(zfzmrrpj) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(null) ? 67108864 : 33554432;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (38347923 & i2) != 38347922)) {
            xxxBs8 yzolvGg = androidx.compose.foundation.layout.MediaCodec_X5PRUel.yzolvGg(K1RHrz.qLct9R1Ik(K1RHrz.UgSSdblux(androidx.compose.foundation.MediaCodec_X5PRUel.UgSSdblux(xxxbs8, null, Jw7CVvN.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, 6, true), Ads_z, null, oeH2scV0n, 24), 1.0f), 112.0f, 48.0f, 280.0f, 8), zfzmrrpj);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
            int YjE2wtb2 = Timeline_lEaEuxc.YjE2wtb2(a9wpCYS);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, yzolvGg);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(YjE2wtb2))) {
                v9PYFr2V.rGxYDgGQl(YjE2wtb2, a9wpCYS, YjE2wtb2, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.f6rOkeW(((UCCmvy) a9wpCYS.QVd7WzeM(YRG76mwM.f6rOkeW)).yzolvGg, EffectDef_ahYTF0COw.ABtCvv(865999929, new YPJBuGG(hZG6iE9, eDfeZl, Ads_z, hZG6iE92, i5TUgJER), a9wpCYS), a9wpCYS, 48);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Xdk71fkw(i5TUgJER, oeH2scV0n, xxxbs8, hZG6iE9, hZG6iE92, Ads_z, eDfeZl, zfzmrrpj, i);
        }
    }

    public static U9p57 UhKhm3qDn(lHFZAkfR lhfzakfr, HZG6iE9 hZG6iE9) {
        ASQ5gIfx aSQ5gIfx = new ASQ5gIfx(EffectDef_kg2B870dM.u7AVZt5(lhfzakfr, eNIMli.ADIKda));
        aSQ5gIfx.nATouEU(Pi26iq7t.ADIKda, aSQ5gIfx, hZG6iE9);
        return aSQ5gIfx.LyrUgTu;
    }

    public static final PKZt48 VIhQS3() {
        PKZt48 pKZt48 = HFMOOd6dn;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Pin", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(20.0f, 4.0f);
        ol8hshfc.UgSSdblux(4.0f);
        ol8hshfc.ul9uLJUM(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        ol8hshfc.LyrUgTu(12.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(16.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.yzolvGg(6.0f);
        ol8hshfc.ul9uLJUM(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(7.64f, 15.0f);
        ol8hshfc.UgSSdblux(6.49f);
        ol8hshfc.LyrUgTu(-4.5f);
        ol8hshfc.ADIKda(-0.9f, 0.66f);
        ol8hshfc.ADIKda(-0.58f, -0.89f);
        ol8hshfc.pCMOplmOO(6.77f, 9.0f);
        ol8hshfc.HFMOOd6dn(0.87f);
        ol8hshfc.yzolvGg(15.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.5f, 15.0f);
        ol8hshfc.UgSSdblux(9.61f);
        ol8hshfc.LyrUgTu(-1.02f);
        ol8hshfc.l844Z(1.07f, -1.07f, 1.77f, -1.77f, 2.13f, -2.15f);
        ol8hshfc.l844Z(0.4f, -0.42f, 0.54f, -0.69f, 0.54f, -1.06f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.4f, -0.31f, -0.72f, -0.81f, -0.72f);
        ol8hshfc.l844Z(-0.52f, TimelineKeyframeEngine.ezDzCv6, -0.8f, 0.39f, -0.9f, 0.72f);
        ol8hshfc.ADIKda(-1.01f, -0.42f);
        ol8hshfc.l844Z(0.01f, -0.02f, 0.18f, -0.76f, 1.0f, -1.15f);
        ol8hshfc.l844Z(0.69f, -0.33f, 1.48f, -0.2f, 1.95f, 0.03f);
        ol8hshfc.l844Z(0.86f, 0.44f, 0.91f, 1.24f, 0.91f, 1.48f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.64f, -0.31f, 1.26f, -0.92f, 1.86f);
        ol8hshfc.l844Z(-0.25f, 0.25f, -0.72f, 0.71f, -1.4f, 1.39f);
        ol8hshfc.ADIKda(0.03f, 0.05f);
        ol8hshfc.HFMOOd6dn(2.37f);
        ol8hshfc.yzolvGg(15.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(18.75f, 14.15f);
        ol8hshfc.ul9uLJUM(18.67f, 14.28f, 18.19f, 15.0f, 16.99f, 15.0f);
        ol8hshfc.l844Z(-0.04f, TimelineKeyframeEngine.ezDzCv6, -1.6f, 0.08f, -2.05f, -1.51f);
        ol8hshfc.ADIKda(1.03f, -0.41f);
        ol8hshfc.l844Z(0.03f, 0.1f, 0.19f, 0.86f, 1.02f, 0.86f);
        ol8hshfc.l844Z(0.41f, TimelineKeyframeEngine.ezDzCv6, 0.89f, -0.28f, 0.89f, -0.77f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.55f, -0.48f, -0.79f, -1.04f, -0.79f);
        ol8hshfc.HFMOOd6dn(-0.5f);
        ol8hshfc.LyrUgTu(-1.0f);
        ol8hshfc.HFMOOd6dn(0.46f);
        ol8hshfc.l844Z(0.33f, TimelineKeyframeEngine.ezDzCv6, 0.88f, -0.14f, 0.88f, -0.72f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.39f, -0.31f, -0.65f, -0.75f, -0.65f);
        ol8hshfc.l844Z(-0.5f, TimelineKeyframeEngine.ezDzCv6, -0.74f, 0.32f, -0.85f, 0.64f);
        ol8hshfc.ADIKda(-0.99f, -0.41f);
        ol8hshfc.ul9uLJUM(15.2f, 9.9f, 15.68f, 9.0f, 16.94f, 9.0f);
        ol8hshfc.l844Z(1.09f, TimelineKeyframeEngine.ezDzCv6, 1.54f, 0.64f, 1.62f, 0.75f);
        ol8hshfc.l844Z(0.33f, 0.5f, 0.28f, 1.16f, 0.02f, 1.57f);
        ol8hshfc.l844Z(-0.15f, 0.22f, -0.32f, 0.38f, -0.52f, 0.48f);
        ol8hshfc.LyrUgTu(0.07f);
        ol8hshfc.l844Z(0.28f, 0.11f, 0.51f, 0.28f, 0.68f, 0.52f);
        ol8hshfc.ul9uLJUM(19.11f, 12.91f, 19.07f, 13.66f, 18.75f, 14.15f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        HFMOOd6dn = whjgU2;
        return whjgU2;
    }

    public static final void VqSO4Lt(PoseTrack_dlRYbzBTh dlrybzbth, xxxBs8 xxxbs8, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-511989831);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(dlrybzbth) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            obTvKK6 nxY6Wnl = Timeline_lEaEuxc.nxY6Wnl(a9wpCYS);
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            KJ6awnFR5 kJ6awnFR5 = KJ6awnFR5.v1apS;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, dlrybzbth.ezDzCv6, dlrybzbth);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, dlrybzbth.ul9uLJUM, nxY6Wnl);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, dlrybzbth.l844Z, hZG6iE9);
            msyZfDThs.whjgU.getClass();
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            a9wpCYS.VqSO4Lt(true);
            if (a9wpCYS.rDKpR1()) {
                a9wpCYS.rinpGNjq6(-1259216055);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-1259274676);
                boolean ADIKda = a9wpCYS.ADIKda(dlrybzbth);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new UI_XLz1l(18, dlrybzbth);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) NypfFTf, a9wpCYS);
                a9wpCYS.VqSO4Lt(false);
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new SpPsSN(dlrybzbth, xxxbs8, hZG6iE9, i);
        }
    }

    public static void YjE2wtb2(String str, boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_xd5R7wH.UgSSdblux(str);
    }

    public static String efpUr(String str) {
        str.getClass();
        if (M2b6zB(str)) {
            return "morph:".concat(str);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(UI_l8wZe l8wze, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        qSmQx qsmqx;
        boolean Ads_z;
        d1j8kzvbl v1apS;
        a9wpCYS.tGbU5au(-149765515);
        lPmhInb lpmhinb = a9wpCYS.kYyJL6z;
        SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
        a9wpCYS.vm8bbaTX(201, PoseTrack_ozfQRXd.whjgU);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (EffectDef_kpF3wsvz.efpUr(NypfFTf, FIgRr.f6rOkeW)) {
            qsmqx = null;
        } else {
            NypfFTf.getClass();
            qsmqx = (qSmQx) NypfFTf;
        }
        GYt7G gYt7G = (GYt7G) l8wze.ul9uLJUM;
        qSmQx ezDzCv62 = gYt7G.ezDzCv6(l8wze, qsmqx);
        boolean equals = ezDzCv62.equals(qsmqx);
        if (!equals) {
            a9wpCYS.IlzY9q(ezDzCv62);
        }
        int i2 = 1;
        if (a9wpCYS.w1oFEcp8) {
            if (l8wze.ezDzCv6 || !yzolvGg.containsKey(gYt7G)) {
                yzolvGg = yzolvGg.pCMOplmOO(gYt7G, ezDzCv62);
            }
            a9wpCYS.IexGxNR = true;
        } else {
            qilMAlM7 qilmalm7 = a9wpCYS.lfEweIeJ;
            Object whjgU2 = qilmalm7.whjgU(qilmalm7.HFMOOd6dn, qilmalm7.whjgU);
            whjgU2.getClass();
            SLvc5Mh sLvc5Mh = (SLvc5Mh) whjgU2;
            if (!(a9wpCYS.rDKpR1() && equals) && (l8wze.ezDzCv6 || !yzolvGg.containsKey(gYt7G))) {
                yzolvGg = yzolvGg.pCMOplmOO(gYt7G, ezDzCv62);
            } else if ((equals && !a9wpCYS.LjzdkTaiR) || !a9wpCYS.LjzdkTaiR) {
                yzolvGg = sLvc5Mh;
            }
            if (a9wpCYS.u7AVZt5 || sLvc5Mh != yzolvGg) {
                Ads_z = true;
                if (Ads_z && !a9wpCYS.w1oFEcp8) {
                    a9wpCYS.vnhhF08tq(yzolvGg);
                }
                lpmhinb.ul9uLJUM(a9wpCYS.LjzdkTaiR ? 1 : 0);
                a9wpCYS.LjzdkTaiR = Ads_z;
                a9wpCYS.BeCsUfuE = yzolvGg;
                a9wpCYS.Je7HgT(202, PoseTrack_ozfQRXd.ezDzCv6, yzolvGg, 0);
                hZG6iE9.invoke(a9wpCYS, Integer.valueOf((i >> 3) & 14));
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.LjzdkTaiR = lpmhinb.ezDzCv6() != 0;
                a9wpCYS.BeCsUfuE = null;
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                    v1apS.ul9uLJUM = new PoseTrack_VmFU5i(l8wze, hZG6iE9, i, i2);
                    return;
                }
                return;
            }
        }
        Ads_z = false;
        if (Ads_z) {
            a9wpCYS.vnhhF08tq(yzolvGg);
        }
        lpmhinb.ul9uLJUM(a9wpCYS.LjzdkTaiR ? 1 : 0);
        a9wpCYS.LjzdkTaiR = Ads_z;
        a9wpCYS.BeCsUfuE = yzolvGg;
        a9wpCYS.Je7HgT(202, PoseTrack_ozfQRXd.ezDzCv6, yzolvGg, 0);
        hZG6iE9.invoke(a9wpCYS, Integer.valueOf((i >> 3) & 14));
        a9wpCYS.VqSO4Lt(false);
        a9wpCYS.VqSO4Lt(false);
        a9wpCYS.LjzdkTaiR = lpmhinb.ezDzCv6() != 0;
        a9wpCYS.BeCsUfuE = null;
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void f6rOkeW(boolean Ads_z, xxxBs8 xxxbs8, boolean z2, tdhKPld tdhkpld, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean z3;
        boolean Ads_z4;
        a9wpCYS.tGbU5au(-1406741137);
        int i2 = i | (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | 3072 | (a9wpCYS.HFMOOd6dn(tdhkpld) ? 16384 : 8192) | 196608;
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                Ads_z4 = true;
            } else {
                a9wpCYS.VIhQS3();
                Ads_z4 = z2;
            }
            a9wpCYS.qLct9R1Ik();
            float floor = (float) Math.floor(((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).JYycKj(2.0f));
            nu3SKHOkG nu3skhokg = Ads_z ? nu3SKHOkG.ADIKda : nu3SKHOkG.AAWjF6fH;
            a9wpCYS.rinpGNjq6(2066218639);
            a9wpCYS.VqSO4Lt(false);
            Graphics_mwICN mwicn = null;
            float f = TimelineKeyframeEngine.ezDzCv6;
            int i3 = 0;
            qLct9R1Ik(nu3skhokg, null, new rt0wCs(floor, f, 2, i3, mwicn, 26), new rt0wCs(floor, f, 0, i3, mwicn, 30), xxxbs8, Ads_z4, tdhkpld, a9wpCYS, (i2 << 6) & 33546240);
            z3 = Ads_z4;
        } else {
            a9wpCYS.VIhQS3();
            z3 = z2;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new VN820(Ads_z, xxxbs8, z3, tdhkpld, i);
        }
    }

    public static final float j8bBm6Bc(Gs0LuPN gs0LuPN, String str, float f, float f2, float f3) {
        float ETXmI = (float) gs0LuPN.ETXmI(str, f);
        Float valueOf = Float.valueOf(ETXmI);
        if (Math.abs(ETXmI) > Float.MAX_VALUE) {
            valueOf = null;
        }
        return valueOf != null ? EffectDef_p54LN8d.j8bBm6Bc(valueOf.floatValue(), f2, f3) : f;
    }

    public static final void jFnKp(k7lr2I k7lr2i, aj7olK aj7olk, GzURhGOF gzURhGOF, float f, PjpjxCns pjpjxCns, YTBtfvRE4 yTBtfvRE4, AE05qdu aE05qdu, int i) {
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i2);
            dhzptyi.f6rOkeW.HFMOOd6dn(aj7olk, gzURhGOF, f, pjpjxCns, yTBtfvRE4, aE05qdu, i);
            aj7olk.K9OlLG(TimelineKeyframeEngine.ezDzCv6, dhzptyi.f6rOkeW.whjgU());
        }
    }

    public static final void l844Z(final xxxBs8 xxxbs8, final GrIF41zF grIF41zF, final bcOBOeMNL bcoboemnl, final i54hsDt i54hsdt, final QSmcwHoKz qSmcwHoKz, final long j, final float f, final PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        int i2;
        float f2;
        a9wpCYS.tGbU5au(848986741);
        int i3 = i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(grIF41zF) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(i54hsdt) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(qSmcwHoKz) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6) ? 1048576 : 524288) | (a9wpCYS.ul9uLJUM(f) ? 8388608 : 4194304) | (a9wpCYS.HFMOOd6dn(null) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(i5TUgJER) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 306783379) != 306783378)) {
            makpzB ul9uLJUM2 = SQUvBp.ul9uLJUM(grIF41zF, "DropDownMenu", a9wpCYS, (((i3 >> 3) & 14) | 48) & Token.VAR);
            xrwK4I BeCsUfuE = EffectDef_t4.BeCsUfuE(L3RpaCgi.AAWjF6fH, a9wpCYS);
            xrwK4I BeCsUfuE2 = EffectDef_t4.BeCsUfuE(L3RpaCgi.ETXmI, a9wpCYS);
            UXKMcjV uXKMcjV = EffectDef_uz.HFMOOd6dn;
            Object ezDzCv62 = ul9uLJUM2.ezDzCv6();
            DataModel_V5wTnZ v5wTnZ = ul9uLJUM2.ul9uLJUM;
            boolean booleanValue = ((Boolean) ezDzCv62).booleanValue();
            a9wpCYS.rinpGNjq6(143964305);
            float f3 = booleanValue ? 1.0f : 0.8f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf = Float.valueOf(f3);
            boolean booleanValue2 = ((Boolean) v5wTnZ.getValue()).booleanValue();
            a9wpCYS.rinpGNjq6(143964305);
            float f4 = booleanValue2 ? 1.0f : 0.8f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf2 = Float.valueOf(f4);
            ul9uLJUM2.UgSSdblux();
            a9wpCYS.rinpGNjq6(-745957716);
            a9wpCYS.VqSO4Lt(false);
            lmSQ2x ezDzCv63 = SQUvBp.ezDzCv6(ul9uLJUM2, valueOf, valueOf2, BeCsUfuE, uXKMcjV, a9wpCYS, 0);
            boolean booleanValue3 = ((Boolean) ul9uLJUM2.ezDzCv6()).booleanValue();
            a9wpCYS.rinpGNjq6(892761509);
            float f5 = booleanValue3 ? 1.0f : 0.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf3 = Float.valueOf(f5);
            boolean booleanValue4 = ((Boolean) v5wTnZ.getValue()).booleanValue();
            a9wpCYS.rinpGNjq6(892761509);
            float f6 = booleanValue4 ? 1.0f : 0.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf4 = Float.valueOf(f6);
            ul9uLJUM2.UgSSdblux();
            a9wpCYS.rinpGNjq6(2839488);
            a9wpCYS.VqSO4Lt(false);
            lmSQ2x ezDzCv64 = SQUvBp.ezDzCv6(ul9uLJUM2, valueOf3, valueOf4, BeCsUfuE2, uXKMcjV, a9wpCYS, 0);
            boolean booleanValue5 = ((Boolean) a9wpCYS.QVd7WzeM(ucVf0MJW.f6rOkeW)).booleanValue();
            boolean pCMOplmOO = a9wpCYS.pCMOplmOO(booleanValue5) | a9wpCYS.HFMOOd6dn(ezDzCv63) | ((i3 & Token.DOT) == 32) | a9wpCYS.HFMOOd6dn(ezDzCv64);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (pCMOplmOO || NypfFTf == FIgRr.f6rOkeW) {
                i2 = 1;
                f2 = TimelineKeyframeEngine.ezDzCv6;
                Object rFi0NoM = new RFi0NoM(booleanValue5, grIF41zF, bcoboemnl, ezDzCv63, ezDzCv64, 4);
                a9wpCYS.IlzY9q(rFi0NoM);
                NypfFTf = rFi0NoM;
            } else {
                i2 = 1;
                f2 = TimelineKeyframeEngine.ezDzCv6;
            }
            int i4 = i3 >> 9;
            int i5 = i3 >> 6;
            PoseTrack_FkG7Z0.f6rOkeW(androidx.compose.ui.graphics.MediaCodec_X5PRUel.f6rOkeW(Ag92vGOx1.f6rOkeW, (dLG4I) NypfFTf), qSmcwHoKz, j, 0L, f2, f, null, EffectDef_ahYTF0COw.ABtCvv(-1463404422, new PoseTrack_TiOs8H(xxxbs8, i54hsdt, i5TUgJER, i2), a9wpCYS), a9wpCYS, (i4 & 896) | (i4 & Token.DOT) | 12582912 | (57344 & i5) | (458752 & i5) | (i5 & 3670016), 8);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(grIF41zF, bcoboemnl, i54hsdt, qSmcwHoKz, j, f, i5TUgJER, i) { // from class: hFRTnIM5
                public final /* synthetic */ GrIF41zF AAWjF6fH;
                public final /* synthetic */ i54hsDt ETXmI;
                public final /* synthetic */ PoseTrack_I5TUgJER K9OlLG;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ bcOBOeMNL QVd7WzeM;
                public final /* synthetic */ float wZgCypW;
                public final /* synthetic */ QSmcwHoKz yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(385);
                    EffectDef_gFtJR2g0.l844Z(xxxBs8.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static bGT0H10G lfEweIeJ(Gs0LuPN gs0LuPN) {
        if (gs0LuPN == null) {
            return bGT0H10G.ADIKda;
        }
        boolean QVd7WzeM = gs0LuPN.QVd7WzeM("enabled", false);
        String rj2oTU = gs0LuPN.rj2oTU("focusLayerId", "");
        if (rj2oTU.length() == 0) {
            rj2oTU = null;
        }
        return new bGT0H10G(QVd7WzeM, rj2oTU, j8bBm6Bc(gs0LuPN, "focusOffset", TimelineKeyframeEngine.ezDzCv6, -100000.0f, 100000.0f), j8bBm6Bc(gs0LuPN, "aperture", 40.0f, TimelineKeyframeEngine.ezDzCv6, 1000.0f), EffectDef_p54LN8d.Nz1TwXGk(gs0LuPN.yzolvGg(0, "irisShape"), 0, 14), j8bBm6Bc(gs0LuPN, "irisRotation", TimelineKeyframeEngine.ezDzCv6, -360.0f, 360.0f), j8bBm6Bc(gs0LuPN, "highlightBoost", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f), j8bBm6Bc(gs0LuPN, "highlightThreshold", 0.8f, TimelineKeyframeEngine.ezDzCv6, 1.0f));
    }

    public static final boolean nRQYckxJL(URTwCe9Pt uRTwCe9Pt) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) uRTwCe9Pt.O6GpiiET(Graphics_k91.VqSO4Lt);
        if (lbpc7rgt0 != null) {
            return lbpc7rgt0.whjgU();
        }
        return true;
    }

    public static final void nxY6Wnl(lbPc7RGt0 lbpc7rgt0) {
        if (!lbpc7rgt0.whjgU()) {
            throw lbpc7rgt0.ADIKda();
        }
    }

    public static final kAN64NTt oi1me3gJ(DataModel_ku1nCC8J ku1ncc8j, r6tv99dhV r6tv99dhv, DataModel_rDGEZzxE rdgezzxe, PoseTrack_A9wpCYS a9wpCYS) {
        ku1ncc8j.getClass();
        r6tv99dhv.getClass();
        rdgezzxe.getClass();
        boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(r6tv99dhv);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new kAN64NTt(new XZ0nn4ut(ku1ncc8j, 1), r6tv99dhv, rdgezzxe);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (kAN64NTt) NypfFTf;
    }

    public static final float pCMOplmOO(float f, float f2, float f3, de0C1i de0c1i, float f4) {
        return (((((Number) de0c1i.getValue()).floatValue() - f4) / f2) * f3) + f;
    }

    public static final void qLct9R1Ik(nu3SKHOkG nu3skhokg, OeH2scV0n oeH2scV0n, rt0wCs rt0wcs, rt0wCs rt0wcs2, xxxBs8 xxxbs8, boolean Ads_z, tdhKPld tdhkpld, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-406243761);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.l844Z(nu3skhokg.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(rt0wcs) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(rt0wcs2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(tdhkpld) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(null) ? 8388608 : 4194304;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (4793491 & i2) != 4793490)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) != 0 && !a9wpCYS.YjE2wtb2()) {
                a9wpCYS.VIhQS3();
            }
            a9wpCYS.qLct9R1Ik();
            xxxBs8 xxxbs82 = Ag92vGOx1.f6rOkeW;
            xxxBs8 l844Z2 = oeH2scV0n != null ? androidx.compose.foundation.selection.BJ6if9D7.l844Z(nu3skhokg, Jw7CVvN.f6rOkeW(YCcCvrr.ul9uLJUM / 2.0f, 4, false), Ads_z, new wiscaxPx(1), oeH2scV0n) : xxxbs82;
            if (oeH2scV0n != null) {
                tJZwnV tjzwnv = Foxmjk.f6rOkeW;
                xxxbs82 = MinimumInteractiveModifier.f6rOkeW;
            }
            xxxBs8 LyrUgTu = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(xxxbs8.l844Z(xxxbs82).l844Z(l844Z2), 2.0f);
            int i3 = ((i2 >> 15) & 14) | ((i2 << 3) & Token.DOT) | ((i2 >> 9) & 7168);
            int i4 = i2 << 6;
            whjgU(Ads_z, nu3skhokg, LyrUgTu, tdhkpld, rt0wcs, rt0wcs2, a9wpCYS, i3 | (57344 & i4) | (i4 & 458752));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new pTuosRS(nu3skhokg, oeH2scV0n, rt0wcs, rt0wcs2, xxxbs8, Ads_z, tdhkpld, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x036c A[LOOP:6: B:103:0x033d->B:115:0x036c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0376 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final WorkMgr_w6epFAJOX rDKpR1(Context context, NUGcc17J nUGcc17J) {
        mdU72gy mdu72gy;
        boolean Ads_z;
        context.getClass();
        OfzvRP ofzvRP = new OfzvRP(nUGcc17J.whjgU);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ZZggHg zZggHg = ofzvRP.f6rOkeW;
        zZggHg.getClass();
        PoseTrack_SidGeT8 sidGeT8 = nUGcc17J.ezDzCv6;
        boolean z2 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        sidGeT8.getClass();
        if (z2) {
            mdu72gy = new mdU72gy(applicationContext, null);
            mdu72gy.ADIKda = true;
        } else {
            if (FrFCZD.M2b6zB("androidx.work.workdb")) {
                Analytics_hLre3N.wZgCypW("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                return null;
            }
            mdU72gy mdu72gy2 = new mdU72gy(applicationContext, "androidx.work.workdb");
            mdu72gy2.pCMOplmOO = new Net_UkNN4wF(15, applicationContext);
            mdu72gy = mdu72gy2;
        }
        mdu72gy.UgSSdblux = zZggHg;
        NksF7 nksF7 = new NksF7(sidGeT8);
        ArrayList arrayList = mdu72gy.ezDzCv6;
        arrayList.add(nksF7);
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.pCMOplmOO);
        int i = 2;
        mdu72gy.f6rOkeW(new WorkMgr_W66yUy(applicationContext, 2, 3));
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.ADIKda);
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.AAWjF6fH);
        mdu72gy.f6rOkeW(new WorkMgr_W66yUy(applicationContext, 5, 6));
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.QVd7WzeM);
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.ETXmI);
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.yzolvGg);
        mdu72gy.f6rOkeW(new WorkMgr_W66yUy(applicationContext));
        mdu72gy.f6rOkeW(new WorkMgr_W66yUy(applicationContext, 10, 11));
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.ul9uLJUM);
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.l844Z);
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.UgSSdblux);
        mdu72gy.f6rOkeW(WorkMgr_no9P81zud.HFMOOd6dn);
        mdu72gy.QVd7WzeM = false;
        mdu72gy.ETXmI = true;
        Executor executor = mdu72gy.UgSSdblux;
        if (executor == null && mdu72gy.HFMOOd6dn == null) {
            dSta2FfV2 dsta2ffv2 = UTI8g2KyD.l844Z;
            mdu72gy.HFMOOd6dn = dsta2ffv2;
            mdu72gy.UgSSdblux = dsta2ffv2;
        } else if (executor != null && mdu72gy.HFMOOd6dn == null) {
            mdu72gy.HFMOOd6dn = executor;
        } else if (executor == null) {
            mdu72gy.UgSSdblux = mdu72gy.HFMOOd6dn;
        }
        HashSet hashSet = mdu72gy.K9OlLG;
        LinkedHashSet linkedHashSet = mdu72gy.wZgCypW;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(intValue))) {
                    MLInfer_w0AmcI.K9OlLG(lwH0w.pCMOplmOO(intValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: "));
                    return null;
                }
            }
        }
        XGjaVQZv xGjaVQZv = mdu72gy.pCMOplmOO;
        if (xGjaVQZv == null) {
            xGjaVQZv = new Model3D_ts1(24);
        }
        XGjaVQZv xGjaVQZv2 = xGjaVQZv;
        if (mdu72gy.yzolvGg > 0) {
            if (mdu72gy.whjgU != null) {
                Analytics_hLre3N.wZgCypW("Required value was null.");
                return null;
            }
            Analytics_hLre3N.wZgCypW("Cannot create auto-closing database for an in-memory database.");
            return null;
        }
        boolean z3 = mdu72gy.ADIKda;
        int i2 = mdu72gy.AAWjF6fH;
        if (i2 == 0) {
            throw null;
        }
        Context context2 = mdu72gy.f6rOkeW;
        if (i2 != 1) {
            i = i2;
        } else {
            Object systemService = context2.getSystemService("activity");
            systemService.getClass();
            if (!((ActivityManager) systemService).isLowRamDevice()) {
                i = 3;
            }
        }
        Executor executor2 = mdu72gy.UgSSdblux;
        if (executor2 == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return null;
        }
        Executor executor3 = mdu72gy.HFMOOd6dn;
        if (executor3 == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return null;
        }
        boolean Ads_z4 = mdu72gy.QVd7WzeM;
        boolean z5 = mdu72gy.ETXmI;
        String str = mdu72gy.whjgU;
        NUDm3ByB nUDm3ByB = mdu72gy.LyrUgTu;
        ArrayList arrayList2 = mdu72gy.ul9uLJUM;
        ArrayList arrayList3 = mdu72gy.l844Z;
        OuYkTrt ouYkTrt = new OuYkTrt(context2, str, xGjaVQZv2, nUDm3ByB, arrayList, z3, i, executor2, executor3, Ads_z4, z5, linkedHashSet, arrayList2, arrayList3);
        Package r10 = WorkDatabase.class.getPackage();
        r10.getClass();
        String name = r10.getName();
        String canonicalName = WorkDatabase.class.getCanonicalName();
        canonicalName.getClass();
        name.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String replace = canonicalName.replace('.', '_');
        replace.getClass();
        String concat = replace.concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? concat : name + '.' + concat, true, WorkDatabase.class.getClassLoader());
            cls.getClass();
            WorkDatabase workDatabase = (WorkDatabase) cls.newInstance();
            WorkMgr_toYETLi3w toyetli3w = workDatabase.ul9uLJUM;
            LinkedHashMap linkedHashMap = workDatabase.HFMOOd6dn;
            workDatabase.ezDzCv6 = workDatabase.l844Z(ouYkTrt);
            Set ADIKda = workDatabase.ADIKda();
            BitSet bitSet = new BitSet();
            Iterator it2 = ADIKda.iterator();
            while (true) {
                int i3 = -1;
                if (!it2.hasNext()) {
                    int size = arrayList3.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i4 = size - 1;
                            if (!bitSet.get(size)) {
                                Analytics_hLre3N.wZgCypW("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                return null;
                            }
                            if (i4 < 0) {
                                break;
                            }
                            size = i4;
                        }
                    }
                    for (boC2Gc9 boc2gc9 : workDatabase.HFMOOd6dn(linkedHashMap)) {
                        int i5 = boc2gc9.f6rOkeW;
                        int i6 = boc2gc9.whjgU;
                        LinkedHashMap linkedHashMap2 = nUDm3ByB.f6rOkeW;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i5))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i5));
                            if (map == null) {
                                map = LQieKsISC.ADIKda;
                            }
                            Ads_z = map.containsKey(Integer.valueOf(i6));
                        } else {
                            Ads_z = false;
                        }
                        if (!Ads_z) {
                            nUDm3ByB.f6rOkeW(boc2gc9);
                        }
                    }
                    workDatabase.pCMOplmOO().setWriteAheadLoggingEnabled(ouYkTrt.HFMOOd6dn == 3);
                    workDatabase.UgSSdblux = ouYkTrt.l844Z;
                    workDatabase.whjgU = ouYkTrt.pCMOplmOO;
                    ouYkTrt.ADIKda.getClass();
                    new ArrayDeque();
                    workDatabase.l844Z = ouYkTrt.UgSSdblux;
                    Map AAWjF6fH = workDatabase.AAWjF6fH();
                    BitSet bitSet2 = new BitSet();
                    for (Map.Entry entry : AAWjF6fH.entrySet()) {
                        Class cls2 = (Class) entry.getKey();
                        for (Class cls3 : (List) entry.getValue()) {
                            int size2 = arrayList2.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    int i7 = size2 - 1;
                                    if (cls3.isAssignableFrom(arrayList2.get(size2).getClass())) {
                                        bitSet2.set(size2);
                                        break;
                                    }
                                    if (i7 < 0) {
                                        break;
                                    }
                                    size2 = i7;
                                }
                                if (size2 >= 0) {
                                    StringBuilder sb = new StringBuilder("A required type converter (");
                                    sb.append(cls3);
                                    String canonicalName2 = cls2.getCanonicalName();
                                    sb.append(") for ");
                                    sb.append(canonicalName2);
                                    sb.append(" Net_is missing in the database configuration.");
                                    throw new IllegalArgumentException(sb.toString().toString());
                                }
                                workDatabase.AAWjF6fH.put(cls3, arrayList2.get(size2));
                            }
                            size2 = -1;
                            if (size2 >= 0) {
                            }
                        }
                    }
                    int size3 = arrayList2.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int Ads_i8 = size3 - 1;
                            if (!bitSet2.get(size3)) {
                                throw new IllegalArgumentException("Unexpected type converter " + arrayList2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                            if (Ads_i8 < 0) {
                                break;
                            }
                            size3 = Ads_i8;
                        }
                    }
                    Context applicationContext2 = context.getApplicationContext();
                    applicationContext2.getClass();
                    vjrotf vjrotfVar = new vjrotf(applicationContext2, ofzvRP);
                    WorkMgr_QuMH90fp quMH90fp = new WorkMgr_QuMH90fp(context.getApplicationContext(), nUGcc17J, ofzvRP, workDatabase);
                    return new WorkMgr_w6epFAJOX(context.getApplicationContext(), nUGcc17J, ofzvRP, workDatabase, (List) WorkMgr_uDCIpd.VqSO4Lt.UgSSdblux(context, nUGcc17J, ofzvRP, workDatabase, vjrotfVar, quMH90fp), quMH90fp, vjrotfVar);
                }
                Class cls4 = (Class) it2.next();
                int size4 = arrayList3.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int UI_i9 = size4 - 1;
                        if (cls4.isAssignableFrom(arrayList3.get(size4).getClass())) {
                            bitSet.set(size4);
                            i3 = size4;
                            break;
                        }
                        if (UI_i9 < 0) {
                            break;
                        }
                        size4 = UI_i9;
                    }
                }
                if (i3 < 0) {
                    Analytics_BvM6dqV.UgSSdblux(cls4.getCanonicalName(), ") Net_is missing in the database configuration.", "A required auto migration spec (");
                    return null;
                }
                linkedHashMap.put(cls4, arrayList3.get(i3));
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + WorkDatabase.class.getCanonicalName() + ". " + concat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + WorkDatabase.class + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance Ads_of " + WorkDatabase.class + ".canonicalName");
        }
    }

    public static String rGxYDgGQl(int i, int i2, String str) {
        if (i < 0) {
            return EffectDef_sZJ9jWcP.qLct9R1Ik("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return EffectDef_sZJ9jWcP.qLct9R1Ik("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005c, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final View rj2oTU(View view, View view2, int i) {
        int nextFocusForwardId;
        View udFZ2CUi;
        int i2 = 1;
        if (i != 1) {
            if (i == 2 && (nextFocusForwardId = view.getNextFocusForwardId()) != -1) {
                UI_jHGTk jhgtk = new UI_jHGTk(nextFocusForwardId, i2);
                View view3 = null;
                while (true) {
                    udFZ2CUi = udFZ2CUi(view, jhgtk, view3);
                    if (udFZ2CUi != null || view == view2) {
                        break;
                    }
                    Object parent = view.getParent();
                    if (parent == null || !(parent instanceof View)) {
                        break;
                    }
                    View view4 = (View) parent;
                    view3 = view;
                    view = view4;
                }
                return udFZ2CUi;
            }
        } else if (view.getId() != -1) {
            PoseTrack_SFHymAY sFHymAY = new PoseTrack_SFHymAY(view2, 10, view);
            View view5 = null;
            while (true) {
                View udFZ2CUi2 = udFZ2CUi(view, sFHymAY, view5);
                if (udFZ2CUi2 != null || view == view2) {
                    break;
                }
                Object parent2 = view.getParent();
                if (parent2 == null || !(parent2 instanceof View)) {
                    break;
                }
                View view6 = (View) parent2;
                view5 = view;
                view = view6;
            }
            return null;
        }
        return null;
    }

    public static final long tGbU5au(G47j96X g47j96X) {
        float f = g47j96X.ezDzCv6 - g47j96X.f6rOkeW;
        float f2 = g47j96X.ul9uLJUM - g47j96X.whjgU;
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final View udFZ2CUi(View view, dLG4I dlg4i, View view2) {
        View udFZ2CUi;
        if (((Boolean) dlg4i.invoke(view)).booleanValue()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != view2 && (udFZ2CUi = udFZ2CUi(childAt, dlg4i, view2)) != null) {
                return udFZ2CUi;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(UI_l8wZe[] l8wzeArr, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        SLvc5Mh f6rOkeW2;
        boolean Ads_z;
        d1j8kzvbl v1apS;
        a9wpCYS.tGbU5au(415205898);
        lPmhInb lpmhinb = a9wpCYS.kYyJL6z;
        SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
        a9wpCYS.vm8bbaTX(201, PoseTrack_ozfQRXd.whjgU);
        boolean z2 = a9wpCYS.w1oFEcp8;
        sxNddG sxnddg = PoseTrack_ozfQRXd.ul9uLJUM;
        if (z2) {
            SLvc5Mh ICM9sxe = EffectDef_IbZHUkiv.ICM9sxe(l8wzeArr, yzolvGg, SLvc5Mh.LyrUgTu);
            yzolvGg.getClass();
            EvFWE1Xom evFWE1Xom = new EvFWE1Xom(yzolvGg);
            evFWE1Xom.wZgCypW = yzolvGg;
            evFWE1Xom.putAll(ICM9sxe);
            f6rOkeW2 = evFWE1Xom.f6rOkeW();
            a9wpCYS.vm8bbaTX(204, sxnddg);
            a9wpCYS.IexGxNR();
            a9wpCYS.bZnQgG(f6rOkeW2);
            a9wpCYS.IexGxNR();
            a9wpCYS.bZnQgG(ICM9sxe);
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.IexGxNR = true;
        } else {
            qilMAlM7 qilmalm7 = a9wpCYS.lfEweIeJ;
            Object pCMOplmOO = qilmalm7.pCMOplmOO(qilmalm7.HFMOOd6dn, 0);
            pCMOplmOO.getClass();
            SLvc5Mh sLvc5Mh = (SLvc5Mh) pCMOplmOO;
            qilMAlM7 qilmalm72 = a9wpCYS.lfEweIeJ;
            Object pCMOplmOO2 = qilmalm72.pCMOplmOO(qilmalm72.HFMOOd6dn, 1);
            pCMOplmOO2.getClass();
            SLvc5Mh sLvc5Mh2 = (SLvc5Mh) pCMOplmOO2;
            SLvc5Mh ICM9sxe2 = EffectDef_IbZHUkiv.ICM9sxe(l8wzeArr, yzolvGg, sLvc5Mh2);
            if (a9wpCYS.rDKpR1() && !a9wpCYS.u7AVZt5 && sLvc5Mh2.equals(ICM9sxe2)) {
                a9wpCYS.ETXmI = a9wpCYS.lfEweIeJ.rj2oTU() + a9wpCYS.ETXmI;
                f6rOkeW2 = sLvc5Mh;
            } else {
                yzolvGg.getClass();
                EvFWE1Xom evFWE1Xom2 = new EvFWE1Xom(yzolvGg);
                evFWE1Xom2.wZgCypW = yzolvGg;
                evFWE1Xom2.putAll(ICM9sxe2);
                f6rOkeW2 = evFWE1Xom2.f6rOkeW();
                a9wpCYS.vm8bbaTX(204, sxnddg);
                a9wpCYS.IexGxNR();
                a9wpCYS.bZnQgG(f6rOkeW2);
                a9wpCYS.IexGxNR();
                a9wpCYS.bZnQgG(ICM9sxe2);
                a9wpCYS.VqSO4Lt(false);
                if (a9wpCYS.u7AVZt5 || !EffectDef_kpF3wsvz.efpUr(f6rOkeW2, sLvc5Mh)) {
                    Ads_z = true;
                    if (Ads_z && !a9wpCYS.w1oFEcp8) {
                        a9wpCYS.vnhhF08tq(f6rOkeW2);
                    }
                    lpmhinb.ul9uLJUM(a9wpCYS.LjzdkTaiR ? 1 : 0);
                    a9wpCYS.LjzdkTaiR = Ads_z;
                    a9wpCYS.BeCsUfuE = f6rOkeW2;
                    a9wpCYS.Je7HgT(202, PoseTrack_ozfQRXd.ezDzCv6, f6rOkeW2, 0);
                    hZG6iE9.invoke(a9wpCYS, Integer.valueOf((i >> 3) & 14));
                    a9wpCYS.VqSO4Lt(false);
                    a9wpCYS.VqSO4Lt(false);
                    a9wpCYS.LjzdkTaiR = lpmhinb.ezDzCv6() != 0;
                    a9wpCYS.BeCsUfuE = null;
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        v1apS.ul9uLJUM = new PoseTrack_VmFU5i(l8wzeArr, hZG6iE9, i, 2);
                        return;
                    }
                    return;
                }
            }
        }
        Ads_z = false;
        if (Ads_z) {
            a9wpCYS.vnhhF08tq(f6rOkeW2);
        }
        lpmhinb.ul9uLJUM(a9wpCYS.LjzdkTaiR ? 1 : 0);
        a9wpCYS.LjzdkTaiR = Ads_z;
        a9wpCYS.BeCsUfuE = f6rOkeW2;
        a9wpCYS.Je7HgT(202, PoseTrack_ozfQRXd.ezDzCv6, f6rOkeW2, 0);
        hZG6iE9.invoke(a9wpCYS, Integer.valueOf((i >> 3) & 14));
        a9wpCYS.VqSO4Lt(false);
        a9wpCYS.VqSO4Lt(false);
        a9wpCYS.LjzdkTaiR = lpmhinb.ezDzCv6() != 0;
        a9wpCYS.BeCsUfuE = null;
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final void v1apS(URTwCe9Pt uRTwCe9Pt, CancellationException cancellationException) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) uRTwCe9Pt.O6GpiiET(Graphics_k91.VqSO4Lt);
        if (lbpc7rgt0 != null) {
            lbpc7rgt0.f6rOkeW(cancellationException);
        }
    }

    public static GXIrryl0 vm8bbaTX(long j, float[] fArr) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float ezDzCv62 = v9PYFr2V.ezDzCv6(fArr[5], Float.intBitsToFloat(i) * fArr[2], i2) + fArr[8];
        if (Math.abs(ezDzCv62) > Float.MAX_VALUE || Math.abs(ezDzCv62) < 0.001f) {
            return null;
        }
        float ezDzCv63 = (v9PYFr2V.ezDzCv6(fArr[3], Float.intBitsToFloat(i) * fArr[0], i2) + fArr[6]) / ezDzCv62;
        float ezDzCv64 = (v9PYFr2V.ezDzCv6(fArr[4], Float.intBitsToFloat(i) * fArr[1], i2) + fArr[7]) / ezDzCv62;
        long floatToRawIntBits = (Float.floatToRawIntBits(ezDzCv63) << 32) | (Float.floatToRawIntBits(ezDzCv64) & 4294967295L);
        GXIrryl0 gXIrryl0 = new GXIrryl0(floatToRawIntBits);
        if (Math.abs(Float.intBitsToFloat((int) (floatToRawIntBits >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))) > Float.MAX_VALUE) {
            return null;
        }
        return gXIrryl0;
    }

    public static int vnhhF08tq(HandwritingGesture handwritingGesture, PoseTrack_XWtVkYo xWtVkYo) {
        String fallbackText;
        fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        xWtVkYo.invoke(new ovfyZe(fallbackText, 1));
        return 5;
    }

    public static final float[] w1oFEcp8(List list, int i) {
        return new float[]{Float.intBitsToFloat((int) (((GXIrryl0) list.get(i)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list.get(i)).f6rOkeW & 4294967295L))};
    }

    public static void wDcZsq(boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_xd5R7wH.ADIKda();
    }

    public static void wG8XtF(String str, boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_hLre3N.wZgCypW(str);
    }

    public static final void wZgCypW(long j, k9aSAXlAz k9asaxlaz, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-684938728);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.UgSSdblux(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(k9asaxlaz) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            jtMa5 jtma5 = PoseTrack_SOH0xex.f6rOkeW;
            ul9uLJUM(new UI_l8wZe[]{v9PYFr2V.UgSSdblux(j, Ucrd6dHCp.f6rOkeW), jtma5.f6rOkeW(((k9aSAXlAz) a9wpCYS.QVd7WzeM(jtma5)).l844Z(k9asaxlaz))}, hZG6iE9, a9wpCYS, ((i2 >> 3) & Token.DOT) | 8);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new msJyc6h(j, k9asaxlaz, hZG6iE9, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(boolean Ads_z, nu3SKHOkG nu3skhokg, xxxBs8 xxxbs8, tdhKPld tdhkpld, rt0wCs rt0wcs, rt0wCs rt0wcs2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        xxxBs8 xxxbs82;
        PoseTrack_A9wpCYS a9wpCYS2;
        float f;
        int ordinal;
        float f2;
        Object obj;
        nu3SKHOkG nu3skhokg2;
        PwOUBh iidoln7;
        boolean z2;
        int ordinal2;
        float f3;
        int ordinal3;
        ZXFhL UgSSdblux2;
        Object NypfFTf;
        ss1 ss1Var;
        long j;
        de0C1i nxY6Wnl;
        long j2;
        Hj9E6EAU hj9E6EAU;
        de0C1i nxY6Wnl2;
        boolean HFMOOd6dn2;
        Object NypfFTf2;
        a9wpCYS.tGbU5au(-891330208);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.l844Z(nu3skhokg.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            xxxbs82 = xxxbs8;
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 256 : Token.CATCH;
        } else {
            xxxbs82 = xxxbs8;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(tdhkpld) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(rt0wcs) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(rt0wcs2) ? 131072 : Parser.ARGC_LIMIT;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            makpzB l844Z2 = SQUvBp.l844Z(nu3skhokg, null, a9wpCYS, (i2 >> 3) & 14, 2);
            DataModel_V5wTnZ v5wTnZ = l844Z2.ul9uLJUM;
            PwOUBh BeCsUfuE = EffectDef_t4.BeCsUfuE(L3RpaCgi.ADIKda, a9wpCYS);
            UXKMcjV uXKMcjV = EffectDef_uz.HFMOOd6dn;
            nu3SKHOkG nu3skhokg3 = (nu3SKHOkG) l844Z2.ezDzCv6();
            a9wpCYS.rinpGNjq6(-768316570);
            int ordinal4 = nu3skhokg3.ordinal();
            float f4 = TimelineKeyframeEngine.ezDzCv6;
            if (ordinal4 != 0) {
                if (ordinal4 == 1) {
                    f = 0.0f;
                    a9wpCYS.VqSO4Lt(false);
                    Float valueOf = Float.valueOf(f);
                    nu3SKHOkG nu3skhokg4 = (nu3SKHOkG) v5wTnZ.getValue();
                    a9wpCYS.rinpGNjq6(-768316570);
                    ordinal = nu3skhokg4.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            f2 = 0.0f;
                            a9wpCYS.VqSO4Lt(false);
                            Float valueOf2 = Float.valueOf(f2);
                            ZXFhL UgSSdblux3 = l844Z2.UgSSdblux();
                            a9wpCYS.rinpGNjq6(1780794470);
                            obj = UgSSdblux3.f6rOkeW;
                            nu3skhokg2 = nu3SKHOkG.AAWjF6fH;
                            if (obj == nu3skhokg2) {
                                iidoln7 = BeCsUfuE;
                                z2 = false;
                            } else {
                                iidoln7 = UgSSdblux3.whjgU == nu3skhokg2 ? new Iidoln7(100) : BeCsUfuE;
                                z2 = false;
                            }
                            a9wpCYS.VqSO4Lt(z2);
                            boolean z3 = z2;
                            lmSQ2x ezDzCv62 = SQUvBp.ezDzCv6(l844Z2, valueOf, valueOf2, iidoln7, uXKMcjV, a9wpCYS, 0);
                            nu3SKHOkG nu3skhokg5 = (nu3SKHOkG) l844Z2.ezDzCv6();
                            a9wpCYS.rinpGNjq6(1840054703);
                            ordinal2 = nu3skhokg5.ordinal();
                            if (ordinal2 != 0 || ordinal2 == 1) {
                                f3 = 0.0f;
                            } else {
                                if (ordinal2 != 2) {
                                    Analytics_hLre3N.ADIKda();
                                    return;
                                }
                                f3 = 1.0f;
                            }
                            a9wpCYS.VqSO4Lt(z3);
                            Float valueOf3 = Float.valueOf(f3);
                            nu3SKHOkG nu3skhokg6 = (nu3SKHOkG) v5wTnZ.getValue();
                            a9wpCYS.rinpGNjq6(1840054703);
                            ordinal3 = nu3skhokg6.ordinal();
                            if (ordinal3 != 0 && ordinal3 != 1) {
                                if (ordinal3 == 2) {
                                    Analytics_hLre3N.ADIKda();
                                    return;
                                }
                                f4 = 1.0f;
                            }
                            a9wpCYS.VqSO4Lt(z3);
                            Float valueOf4 = Float.valueOf(f4);
                            UgSSdblux2 = l844Z2.UgSSdblux();
                            a9wpCYS.rinpGNjq6(630790831);
                            if (UgSSdblux2.f6rOkeW == nu3skhokg2) {
                                BeCsUfuE = EffectDef_vg0.WfEYtijf();
                            } else if (UgSSdblux2.whjgU == nu3skhokg2) {
                                BeCsUfuE = new Iidoln7(100);
                            }
                            PwOUBh pwOUBh = BeCsUfuE;
                            a9wpCYS.VqSO4Lt(false);
                            lmSQ2x ezDzCv63 = SQUvBp.ezDzCv6(l844Z2, valueOf3, valueOf4, pwOUBh, uXKMcjV, a9wpCYS, 0);
                            NypfFTf = a9wpCYS.NypfFTf();
                            ss1Var = FIgRr.f6rOkeW;
                            if (NypfFTf == ss1Var) {
                                NypfFTf = new Hj9E6EAU();
                                a9wpCYS.IlzY9q(NypfFTf);
                            }
                            Hj9E6EAU hj9E6EAU2 = (Hj9E6EAU) NypfFTf;
                            de0C1i f6rOkeW2 = fEI4tqi.f6rOkeW(nu3skhokg == nu3skhokg2 ? tdhkpld.whjgU : tdhkpld.f6rOkeW, tdhKPld.f6rOkeW(nu3skhokg, a9wpCYS), null, a9wpCYS, 0, 12);
                            PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
                            if (Ads_z) {
                                int ordinal5 = nu3skhokg.ordinal();
                                if (ordinal5 != 0) {
                                    if (ordinal5 == 1) {
                                        j = tdhkpld.ul9uLJUM;
                                    } else if (ordinal5 != 2) {
                                        Analytics_hLre3N.ADIKda();
                                        return;
                                    }
                                }
                                j = tdhkpld.ezDzCv6;
                            } else {
                                int ordinal6 = nu3skhokg.ordinal();
                                if (ordinal6 == 0) {
                                    j = tdhkpld.l844Z;
                                } else if (ordinal6 == 1) {
                                    j = tdhkpld.UgSSdblux;
                                } else {
                                    if (ordinal6 != 2) {
                                        Analytics_hLre3N.ADIKda();
                                        return;
                                    }
                                    j = tdhkpld.HFMOOd6dn;
                                }
                            }
                            if (Ads_z) {
                                a9wpCYS3.rinpGNjq6(496051715);
                                nxY6Wnl = fEI4tqi.f6rOkeW(j, tdhKPld.f6rOkeW(nu3skhokg, a9wpCYS3), null, a9wpCYS, 0, 12);
                                a9wpCYS3 = a9wpCYS;
                                a9wpCYS3.VqSO4Lt(false);
                            } else {
                                a9wpCYS3.rinpGNjq6(496141925);
                                nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(new FLGa5(j), a9wpCYS3);
                                a9wpCYS3.VqSO4Lt(false);
                            }
                            if (Ads_z) {
                                int ordinal7 = nu3skhokg.ordinal();
                                if (ordinal7 != 0) {
                                    if (ordinal7 == 1) {
                                        j2 = tdhkpld.ADIKda;
                                    } else if (ordinal7 != 2) {
                                        Analytics_hLre3N.ADIKda();
                                        return;
                                    }
                                }
                                j2 = tdhkpld.pCMOplmOO;
                            } else {
                                int ordinal8 = nu3skhokg.ordinal();
                                if (ordinal8 == 0) {
                                    j2 = tdhkpld.AAWjF6fH;
                                } else if (ordinal8 == 1) {
                                    j2 = tdhkpld.QVd7WzeM;
                                } else {
                                    if (ordinal8 != 2) {
                                        Analytics_hLre3N.ADIKda();
                                        return;
                                    }
                                    j2 = tdhkpld.ETXmI;
                                }
                            }
                            if (Ads_z) {
                                hj9E6EAU = hj9E6EAU2;
                                a9wpCYS3.rinpGNjq6(633231558);
                                nxY6Wnl2 = fEI4tqi.f6rOkeW(j2, tdhKPld.f6rOkeW(nu3skhokg, a9wpCYS3), null, a9wpCYS, 0, 12);
                                a9wpCYS2 = a9wpCYS;
                                a9wpCYS2.VqSO4Lt(false);
                            } else {
                                hj9E6EAU = hj9E6EAU2;
                                long j3 = j2;
                                a9wpCYS2 = a9wpCYS3;
                                a9wpCYS2.rinpGNjq6(633321768);
                                nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(new FLGa5(j3), a9wpCYS2);
                                a9wpCYS2.VqSO4Lt(false);
                            }
                            xxxBs8 QVd7WzeM = K1RHrz.QVd7WzeM(K1RHrz.LjzdkTaiR(xxxbs82));
                            HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.HFMOOd6dn(nxY6Wnl2) | a9wpCYS2.ADIKda(rt0wcs2) | a9wpCYS2.HFMOOd6dn(f6rOkeW2) | a9wpCYS2.HFMOOd6dn(ezDzCv62) | a9wpCYS2.HFMOOd6dn(ezDzCv63) | a9wpCYS2.ADIKda(rt0wcs);
                            NypfFTf2 = a9wpCYS2.NypfFTf();
                            if (!HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                                Graphics_Ug6F1ApM ug6F1ApM = new Graphics_Ug6F1ApM(nxY6Wnl, nxY6Wnl2, rt0wcs2, f6rOkeW2, ezDzCv62, ezDzCv63, rt0wcs, hj9E6EAU);
                                a9wpCYS2.IlzY9q(ug6F1ApM);
                                NypfFTf2 = ug6F1ApM;
                            }
                            EffectDef_wUzRf.f6rOkeW(QVd7WzeM, (dLG4I) NypfFTf2, a9wpCYS2, 0);
                        } else if (ordinal != 2) {
                            Analytics_hLre3N.ADIKda();
                            return;
                        }
                    }
                    f2 = 1.0f;
                    a9wpCYS.VqSO4Lt(false);
                    Float valueOf22 = Float.valueOf(f2);
                    ZXFhL UgSSdblux32 = l844Z2.UgSSdblux();
                    a9wpCYS.rinpGNjq6(1780794470);
                    obj = UgSSdblux32.f6rOkeW;
                    nu3skhokg2 = nu3SKHOkG.AAWjF6fH;
                    if (obj == nu3skhokg2) {
                    }
                    a9wpCYS.VqSO4Lt(z2);
                    boolean MediaCodec_z32 = z2;
                    lmSQ2x ezDzCv622 = SQUvBp.ezDzCv6(l844Z2, valueOf, valueOf22, iidoln7, uXKMcjV, a9wpCYS, 0);
                    nu3SKHOkG nu3skhokg52 = (nu3SKHOkG) l844Z2.ezDzCv6();
                    a9wpCYS.rinpGNjq6(1840054703);
                    ordinal2 = nu3skhokg52.ordinal();
                    if (ordinal2 != 0) {
                    }
                    f3 = 0.0f;
                    a9wpCYS.VqSO4Lt(MediaCodec_z32);
                    Float valueOf32 = Float.valueOf(f3);
                    nu3SKHOkG nu3skhokg62 = (nu3SKHOkG) v5wTnZ.getValue();
                    a9wpCYS.rinpGNjq6(1840054703);
                    ordinal3 = nu3skhokg62.ordinal();
                    if (ordinal3 != 0) {
                        if (ordinal3 == 2) {
                        }
                    }
                    a9wpCYS.VqSO4Lt(MediaCodec_z32);
                    Float valueOf42 = Float.valueOf(f4);
                    UgSSdblux2 = l844Z2.UgSSdblux();
                    a9wpCYS.rinpGNjq6(630790831);
                    if (UgSSdblux2.f6rOkeW == nu3skhokg2) {
                    }
                    PwOUBh pwOUBh2 = BeCsUfuE;
                    a9wpCYS.VqSO4Lt(false);
                    lmSQ2x ezDzCv632 = SQUvBp.ezDzCv6(l844Z2, valueOf32, valueOf42, pwOUBh2, uXKMcjV, a9wpCYS, 0);
                    NypfFTf = a9wpCYS.NypfFTf();
                    ss1Var = FIgRr.f6rOkeW;
                    if (NypfFTf == ss1Var) {
                    }
                    Hj9E6EAU hj9E6EAU22 = (Hj9E6EAU) NypfFTf;
                    de0C1i f6rOkeW22 = fEI4tqi.f6rOkeW(nu3skhokg == nu3skhokg2 ? tdhkpld.whjgU : tdhkpld.f6rOkeW, tdhKPld.f6rOkeW(nu3skhokg, a9wpCYS), null, a9wpCYS, 0, 12);
                    PoseTrack_A9wpCYS a9wpCYS32 = a9wpCYS;
                    if (Ads_z) {
                    }
                    if (Ads_z) {
                    }
                    if (Ads_z) {
                    }
                    if (Ads_z) {
                    }
                    xxxBs8 QVd7WzeM2 = K1RHrz.QVd7WzeM(K1RHrz.LjzdkTaiR(xxxbs82));
                    HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.HFMOOd6dn(nxY6Wnl2) | a9wpCYS2.ADIKda(rt0wcs2) | a9wpCYS2.HFMOOd6dn(f6rOkeW22) | a9wpCYS2.HFMOOd6dn(ezDzCv622) | a9wpCYS2.HFMOOd6dn(ezDzCv632) | a9wpCYS2.ADIKda(rt0wcs);
                    NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (!HFMOOd6dn2) {
                    }
                    Graphics_Ug6F1ApM ug6F1ApM2 = new Graphics_Ug6F1ApM(nxY6Wnl, nxY6Wnl2, rt0wcs2, f6rOkeW22, ezDzCv622, ezDzCv632, rt0wcs, hj9E6EAU);
                    a9wpCYS2.IlzY9q(ug6F1ApM2);
                    NypfFTf2 = ug6F1ApM2;
                    EffectDef_wUzRf.f6rOkeW(QVd7WzeM2, (dLG4I) NypfFTf2, a9wpCYS2, 0);
                } else if (ordinal4 != 2) {
                    Analytics_hLre3N.ADIKda();
                    return;
                }
            }
            f = 1.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf5 = Float.valueOf(f);
            nu3SKHOkG nu3skhokg42 = (nu3SKHOkG) v5wTnZ.getValue();
            a9wpCYS.rinpGNjq6(-768316570);
            ordinal = nu3skhokg42.ordinal();
            if (ordinal != 0) {
            }
            f2 = 1.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf222 = Float.valueOf(f2);
            ZXFhL UgSSdblux322 = l844Z2.UgSSdblux();
            a9wpCYS.rinpGNjq6(1780794470);
            obj = UgSSdblux322.f6rOkeW;
            nu3skhokg2 = nu3SKHOkG.AAWjF6fH;
            if (obj == nu3skhokg2) {
            }
            a9wpCYS.VqSO4Lt(z2);
            boolean z322 = z2;
            lmSQ2x ezDzCv6222 = SQUvBp.ezDzCv6(l844Z2, valueOf5, valueOf222, iidoln7, uXKMcjV, a9wpCYS, 0);
            nu3SKHOkG nu3skhokg522 = (nu3SKHOkG) l844Z2.ezDzCv6();
            a9wpCYS.rinpGNjq6(1840054703);
            ordinal2 = nu3skhokg522.ordinal();
            if (ordinal2 != 0) {
            }
            f3 = 0.0f;
            a9wpCYS.VqSO4Lt(z322);
            Float valueOf322 = Float.valueOf(f3);
            nu3SKHOkG nu3skhokg622 = (nu3SKHOkG) v5wTnZ.getValue();
            a9wpCYS.rinpGNjq6(1840054703);
            ordinal3 = nu3skhokg622.ordinal();
            if (ordinal3 != 0) {
            }
            a9wpCYS.VqSO4Lt(z322);
            Float valueOf422 = Float.valueOf(f4);
            UgSSdblux2 = l844Z2.UgSSdblux();
            a9wpCYS.rinpGNjq6(630790831);
            if (UgSSdblux2.f6rOkeW == nu3skhokg2) {
            }
            PwOUBh pwOUBh22 = BeCsUfuE;
            a9wpCYS.VqSO4Lt(false);
            lmSQ2x ezDzCv6322 = SQUvBp.ezDzCv6(l844Z2, valueOf322, valueOf422, pwOUBh22, uXKMcjV, a9wpCYS, 0);
            NypfFTf = a9wpCYS.NypfFTf();
            ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
            }
            Hj9E6EAU hj9E6EAU222 = (Hj9E6EAU) NypfFTf;
            de0C1i f6rOkeW222 = fEI4tqi.f6rOkeW(nu3skhokg == nu3skhokg2 ? tdhkpld.whjgU : tdhkpld.f6rOkeW, tdhKPld.f6rOkeW(nu3skhokg, a9wpCYS), null, a9wpCYS, 0, 12);
            PoseTrack_A9wpCYS a9wpCYS322 = a9wpCYS;
            if (Ads_z) {
            }
            if (Ads_z) {
            }
            if (Ads_z) {
            }
            if (Ads_z) {
            }
            xxxBs8 QVd7WzeM22 = K1RHrz.QVd7WzeM(K1RHrz.LjzdkTaiR(xxxbs82));
            HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.HFMOOd6dn(nxY6Wnl2) | a9wpCYS2.ADIKda(rt0wcs2) | a9wpCYS2.HFMOOd6dn(f6rOkeW222) | a9wpCYS2.HFMOOd6dn(ezDzCv6222) | a9wpCYS2.HFMOOd6dn(ezDzCv6322) | a9wpCYS2.ADIKda(rt0wcs);
            NypfFTf2 = a9wpCYS2.NypfFTf();
            if (!HFMOOd6dn2) {
            }
            Graphics_Ug6F1ApM ug6F1ApM22 = new Graphics_Ug6F1ApM(nxY6Wnl, nxY6Wnl2, rt0wcs2, f6rOkeW222, ezDzCv6222, ezDzCv6322, rt0wcs, hj9E6EAU);
            a9wpCYS2.IlzY9q(ug6F1ApM22);
            NypfFTf2 = ug6F1ApM22;
            EffectDef_wUzRf.f6rOkeW(QVd7WzeM22, (dLG4I) NypfFTf2, a9wpCYS2, 0);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new mfQtOocA6(Ads_z, nu3skhokg, xxxbs8, tdhkpld, rt0wcs, rt0wcs2, i);
        }
    }

    public static final void yzolvGg(OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(868183225);
        int i2 = i | (a9wpCYS.ADIKda(oeH2scV0n2) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            EffectDef_P7QN3tBz.f6rOkeW(oeH2scV0n, EffectDef_ahYTF0COw.ABtCvv(-1392229007, new CxhWm2f8(oeH2scV0n2, clntcv2m, 7, Ads_b), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(-920872657, new CxhWm2f8(oeH2scV0n, clntcv2m, 8, Ads_b), a9wpCYS), null, EffectDef_ahYTF0COw.ABtCvv(-213838132, new EffectDef_ZiYWu(6, clntcv2m), a9wpCYS), null, 0L, 0L, 0L, 0L, null, a9wpCYS, 1575990, 0, 16308);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new AB9AZhjQY(oeH2scV0n, oeH2scV0n2, i, 0);
        }
    }

    public abstract void CaRhJh1(fzy9vWcdn fzy9vwcdn, fzy9vWcdn fzy9vwcdn2);

    public abstract boolean kYyJL6z(FgrKOuA9F fgrKOuA9F, d85VZWqv d85vzwqv, d85VZWqv d85vzwqv2);

    public abstract boolean nccOKIk2y(FgrKOuA9F fgrKOuA9F, fzy9vWcdn fzy9vwcdn, fzy9vWcdn fzy9vwcdn2);

    public abstract void rinpGNjq6(fzy9vWcdn fzy9vwcdn, Thread thread);

    public abstract boolean u7AVZt5(FgrKOuA9F fgrKOuA9F, Object obj, Object obj2);
}
