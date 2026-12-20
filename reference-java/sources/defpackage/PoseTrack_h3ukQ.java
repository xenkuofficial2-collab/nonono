package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.UUID;

/* loaded from: classes.dex */
public final class PoseTrack_h3ukQ extends VpuE4n implements OeH2scV0n {
    public static final PoseTrack_h3ukQ BeCsUfuE;
    public static final PoseTrack_h3ukQ DeqBrqJkz;
    public static final PoseTrack_h3ukQ ETXmI;
    public static final PoseTrack_h3ukQ HyZdy;
    public static final PoseTrack_h3ukQ IexGxNR;
    public static final PoseTrack_h3ukQ JDp16;
    public static final PoseTrack_h3ukQ K9OlLG;
    public static final PoseTrack_h3ukQ LjzdkTaiR;
    public static final PoseTrack_h3ukQ LyrUgTu;
    public static final PoseTrack_h3ukQ Nz1TwXGk;
    public static final PoseTrack_h3ukQ O6GpiiET;
    public static final PoseTrack_h3ukQ QVd7WzeM;
    public static final PoseTrack_h3ukQ VqSO4Lt;
    public static final PoseTrack_h3ukQ YjE2wtb2;
    public static final PoseTrack_h3ukQ efpUr;
    public static final PoseTrack_h3ukQ j8bBm6Bc;
    public static final PoseTrack_h3ukQ jFnKp;
    public static final PoseTrack_h3ukQ kYyJL6z;
    public static final PoseTrack_h3ukQ lfEweIeJ;
    public static final PoseTrack_h3ukQ nccOKIk2y;
    public static final PoseTrack_h3ukQ qLct9R1Ik;
    public static final PoseTrack_h3ukQ rDKpR1;
    public static final PoseTrack_h3ukQ rGxYDgGQl;
    public static final PoseTrack_h3ukQ rj2oTU;
    public static final PoseTrack_h3ukQ u7AVZt5;
    public static final PoseTrack_h3ukQ v1apS;
    public static final PoseTrack_h3ukQ wDcZsq;
    public static final PoseTrack_h3ukQ wG8XtF;
    public static final PoseTrack_h3ukQ wZgCypW;
    public static final PoseTrack_h3ukQ yzolvGg;
    public final /* synthetic */ int AAWjF6fH;

    static {
        int i = 0;
        QVd7WzeM = new PoseTrack_h3ukQ(i, 0);
        ETXmI = new PoseTrack_h3ukQ(i, 1);
        yzolvGg = new PoseTrack_h3ukQ(i, 2);
        LyrUgTu = new PoseTrack_h3ukQ(i, 3);
        wZgCypW = new PoseTrack_h3ukQ(i, 4);
        K9OlLG = new PoseTrack_h3ukQ(i, 5);
        VqSO4Lt = new PoseTrack_h3ukQ(i, 6);
        qLct9R1Ik = new PoseTrack_h3ukQ(i, 7);
        rj2oTU = new PoseTrack_h3ukQ(i, 8);
        rGxYDgGQl = new PoseTrack_h3ukQ(i, 9);
        O6GpiiET = new PoseTrack_h3ukQ(i, 10);
        v1apS = new PoseTrack_h3ukQ(i, 11);
        LjzdkTaiR = new PoseTrack_h3ukQ(i, 12);
        kYyJL6z = new PoseTrack_h3ukQ(i, 13);
        u7AVZt5 = new PoseTrack_h3ukQ(i, 14);
        nccOKIk2y = new PoseTrack_h3ukQ(i, 15);
        efpUr = new PoseTrack_h3ukQ(i, 16);
        wG8XtF = new PoseTrack_h3ukQ(i, 17);
        YjE2wtb2 = new PoseTrack_h3ukQ(i, 18);
        wDcZsq = new PoseTrack_h3ukQ(i, 19);
        JDp16 = new PoseTrack_h3ukQ(i, 20);
        rDKpR1 = new PoseTrack_h3ukQ(i, 21);
        lfEweIeJ = new PoseTrack_h3ukQ(i, 22);
        j8bBm6Bc = new PoseTrack_h3ukQ(i, 23);
        Nz1TwXGk = new PoseTrack_h3ukQ(i, 24);
        IexGxNR = new PoseTrack_h3ukQ(i, 25);
        BeCsUfuE = new PoseTrack_h3ukQ(i, 26);
        jFnKp = new PoseTrack_h3ukQ(i, 27);
        HyZdy = new PoseTrack_h3ukQ(i, 28);
        DeqBrqJkz = new PoseTrack_h3ukQ(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_h3ukQ(int i, int i2) {
        super(i);
        this.AAWjF6fH = i2;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Choreographer choreographer;
        int i = this.AAWjF6fH;
        int i2 = 2;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                return UUID.randomUUID().toString();
            case 1:
                AndroidCompositionLocals_androidKt.whjgU("LocalConfiguration");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.whjgU("LocalContext");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.whjgU("LocalImageVectorCache");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.whjgU("LocalResourceIdCache");
                throw null;
            case 5:
                AndroidCompositionLocals_androidKt.whjgU("LocalView");
                throw null;
            case 6:
                return UUID.randomUUID();
            case 7:
                return "DEFAULT_TEST_TAG";
            case 8:
                return UUID.randomUUID();
            case 9:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    choreographer = (Choreographer) EffectDef_kpF3wsvz.M2b6zB(K7AczM5.f6rOkeW, new KIdWla(i2, skjdi, 0));
                }
                XAZyRP xAZyRP = new XAZyRP(choreographer, GLRender_Nah0nt.kYyJL6z(Looper.getMainLooper()));
                return EffectDef_P7QN3tBz.IexGxNR(xAZyRP, xAZyRP.rGxYDgGQl);
            case 10:
            case 11:
            case 12:
                return rHta768t;
            case 13:
                return null;
            case 14:
                return new MKA2OqNGg(2);
            case 15:
            case 16:
                return null;
            case 17:
                RyRPy.whjgU("LocalAutofillManager");
                throw null;
            case 18:
                RyRPy.whjgU("LocalAutofillTree");
                throw null;
            case 19:
                RyRPy.whjgU("LocalClipboard");
                throw null;
            case 20:
                RyRPy.whjgU("LocalClipboardManager");
                throw null;
            case 21:
                return Boolean.TRUE;
            case 22:
                RyRPy.whjgU("LocalDensity");
                throw null;
            case 23:
                RyRPy.whjgU("LocalFocusManager");
                throw null;
            case 24:
                RyRPy.whjgU("LocalFontFamilyResolver");
                throw null;
            case 25:
                RyRPy.whjgU("LocalFontLoader");
                throw null;
            case 26:
                RyRPy.whjgU("LocalGraphicsContext");
                throw null;
            case 27:
                RyRPy.whjgU("LocalHapticFeedback");
                throw null;
            case 28:
                RyRPy.whjgU("LocalInputManager");
                throw null;
            default:
                RyRPy.whjgU("LocalLayoutDirection");
                throw null;
        }
    }
}
