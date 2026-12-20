package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class UI_oObl24 {
    public Rect ETXmI;
    public KDFtU HFMOOd6dn;
    public final DAfRLw QVd7WzeM;
    public FfwSpBk UgSSdblux;
    public dLG4I ezDzCv6;
    public final View f6rOkeW;
    public JA4Hu l844Z;
    public final MediaCodec_khwFzL whjgU;
    public final UI_cl28zKQ yzolvGg;
    public dLG4I ul9uLJUM = new qvLrDS(2);
    public TYxuuP pCMOplmOO = new TYxuuP(4, daAp3zg.whjgU, "");
    public VgWOo3NpF ADIKda = VgWOo3NpF.HFMOOd6dn;
    public final ArrayList AAWjF6fH = new ArrayList();

    public UI_oObl24(View view, PoseTrack_MCyXLp mCyXLp, MediaCodec_khwFzL khwfzl) {
        this.f6rOkeW = view;
        this.whjgU = khwfzl;
        int i = 1;
        this.ezDzCv6 = new qvLrDS(i);
        this.QVd7WzeM = EffectDef_t4.qLct9R1Ik(JLpte67F.QVd7WzeM, new GLRender_N2FX9(i, this));
        this.yzolvGg = new UI_cl28zKQ(mCyXLp, khwfzl);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final BOjgn f6rOkeW(EditorInfo editorInfo) {
        int i;
        A92Mc a92Mc;
        int i2;
        int i3;
        TYxuuP tYxuuP = this.pCMOplmOO;
        String str = tYxuuP.f6rOkeW.AAWjF6fH;
        long j = tYxuuP.whjgU;
        VgWOo3NpF vgWOo3NpF = this.ADIKda;
        int i4 = vgWOo3NpF.l844Z;
        int i5 = vgWOo3NpF.ul9uLJUM;
        boolean Ads_z = vgWOo3NpF.f6rOkeW;
        if (i4 != 1) {
            if (i4 == 0) {
                i = 1;
            } else if (i4 == 2) {
                i = 2;
            } else if (i4 == 6) {
                i = 5;
            } else if (i4 == 5) {
                i = 7;
            } else if (i4 == 3) {
                i = 3;
            } else if (i4 == 4) {
                i = 4;
            } else {
                if (i4 != 7) {
                    Analytics_xd5R7wH.UgSSdblux("invalid ImeAction");
                    return null;
                }
                i = 6;
            }
            editorInfo.imeOptions = i;
            a92Mc = vgWOo3NpF.UgSSdblux;
            if (EffectDef_kpF3wsvz.efpUr(a92Mc, A92Mc.QVd7WzeM)) {
            }
            if (i5 != 1) {
            }
            i2 = 1;
            editorInfo.inputType = i2;
            if (!Ads_z) {
            }
            i3 = editorInfo.inputType;
            if ((i3 & 1) == 1) {
            }
            int i6 = daAp3zg.ezDzCv6;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            EffectDef_wMIEmhTEE.OOSfM96gc(editorInfo, str);
            editorInfo.imeOptions |= 33554432;
            if (exj4V.f6rOkeW) {
            }
            if (MMGBgqS.whjgU()) {
            }
            if (editorInfo.extras == null) {
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
            UI_fxoN3xx fxon3xx = mJcshr3u.f6rOkeW;
            if (nJkLoz.ul9uLJUM()) {
            }
            BOjgn bOjgn = new BOjgn(this.pCMOplmOO, new gUgBW1mY(6, this), this.ADIKda.ezDzCv6, this.l844Z, this.UgSSdblux, this.HFMOOd6dn);
            this.AAWjF6fH.add(new WeakReference(bOjgn));
            return bOjgn;
        }
        if (!Ads_z) {
            i = 0;
            editorInfo.imeOptions = i;
            a92Mc = vgWOo3NpF.UgSSdblux;
            if (EffectDef_kpF3wsvz.efpUr(a92Mc, A92Mc.QVd7WzeM)) {
                editorInfo.hintLocales = null;
            } else {
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(a92Mc, 10));
                Iterator it = a92Mc.ADIKda.iterator();
                while (it.hasNext()) {
                    arrayList.add(((eW4MH2i) it.next()).f6rOkeW);
                }
                Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
                editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        i2 = 2;
                    } else if (i5 == 4) {
                        i2 = 3;
                    } else if (i5 == 5) {
                        i2 = 17;
                    } else if (i5 == 6) {
                        i2 = 33;
                    } else if (i5 == 7) {
                        i2 = Token.FINALLY;
                    } else if (i5 == 8) {
                        i2 = 18;
                    } else {
                        if (i5 != 9) {
                            Analytics_xd5R7wH.UgSSdblux("Invalid Keyboard Type");
                            return null;
                        }
                        i2 = 8194;
                    }
                    editorInfo.inputType = i2;
                    if (!Ads_z && (i2 & 1) == 1) {
                        editorInfo.inputType = 131072 | i2;
                        if (vgWOo3NpF.l844Z == 1) {
                            editorInfo.imeOptions |= 1073741824;
                        }
                    }
                    i3 = editorInfo.inputType;
                    if ((i3 & 1) == 1) {
                        int i7 = vgWOo3NpF.whjgU;
                        if (i7 == 1) {
                            editorInfo.inputType = i3 | 4096;
                        } else if (i7 == 2) {
                            editorInfo.inputType = i3 | 8192;
                        } else if (i7 == 3) {
                            editorInfo.inputType = i3 | 16384;
                        }
                        if (vgWOo3NpF.ezDzCv6) {
                            editorInfo.inputType |= 32768;
                        }
                    }
                    int i62 = daAp3zg.ezDzCv6;
                    editorInfo.initialSelStart = (int) (j >> 32);
                    editorInfo.initialSelEnd = (int) (j & 4294967295L);
                    EffectDef_wMIEmhTEE.OOSfM96gc(editorInfo, str);
                    editorInfo.imeOptions |= 33554432;
                    if (exj4V.f6rOkeW || i5 == 7 || i5 == 8) {
                        if (MMGBgqS.whjgU()) {
                            wa7e14.whjgU(editorInfo, false);
                        }
                        if (editorInfo.extras == null) {
                            editorInfo.extras = new Bundle();
                        }
                        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
                    } else {
                        if (MMGBgqS.whjgU()) {
                            wa7e14.whjgU(editorInfo, true);
                        }
                        if (editorInfo.extras == null) {
                            editorInfo.extras = new Bundle();
                        }
                        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
                        editorInfo.setSupportedHandwritingGestures(oq9Xze3p.w1oFEcp8(Axs8n.HyZdy(), Axs8n.vMWSEP5G(), Axs8n.JYycKj(), Axs8n.bZnQgG(), Axs8n.Jtx7w0m(), Axs8n.qKXwb9(), Axs8n.RB9Whqf()));
                        editorInfo.setSupportedHandwritingGesturePreviews(MediaCodec_L8WylxF6.v1apS(Axs8n.HyZdy(), Axs8n.vMWSEP5G(), Axs8n.JYycKj(), Axs8n.bZnQgG()));
                    }
                    UI_fxoN3xx fxon3xx2 = mJcshr3u.f6rOkeW;
                    if (nJkLoz.ul9uLJUM()) {
                        nJkLoz.f6rOkeW().ADIKda(editorInfo);
                    }
                    BOjgn bOjgn2 = new BOjgn(this.pCMOplmOO, new gUgBW1mY(6, this), this.ADIKda.ezDzCv6, this.l844Z, this.UgSSdblux, this.HFMOOd6dn);
                    this.AAWjF6fH.add(new WeakReference(bOjgn2));
                    return bOjgn2;
                }
                editorInfo.imeOptions |= Integer.MIN_VALUE;
            }
            i2 = 1;
            editorInfo.inputType = i2;
            if (!Ads_z) {
                editorInfo.inputType = 131072 | i2;
                if (vgWOo3NpF.l844Z == 1) {
                }
            }
            i3 = editorInfo.inputType;
            if ((i3 & 1) == 1) {
            }
            int i622 = daAp3zg.ezDzCv6;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            EffectDef_wMIEmhTEE.OOSfM96gc(editorInfo, str);
            editorInfo.imeOptions |= 33554432;
            if (exj4V.f6rOkeW) {
            }
            if (MMGBgqS.whjgU()) {
            }
            if (editorInfo.extras == null) {
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
            UI_fxoN3xx fxon3xx22 = mJcshr3u.f6rOkeW;
            if (nJkLoz.ul9uLJUM()) {
            }
            BOjgn bOjgn22 = new BOjgn(this.pCMOplmOO, new gUgBW1mY(6, this), this.ADIKda.ezDzCv6, this.l844Z, this.UgSSdblux, this.HFMOOd6dn);
            this.AAWjF6fH.add(new WeakReference(bOjgn22));
            return bOjgn22;
        }
        i = 6;
        editorInfo.imeOptions = i;
        a92Mc = vgWOo3NpF.UgSSdblux;
        if (EffectDef_kpF3wsvz.efpUr(a92Mc, A92Mc.QVd7WzeM)) {
        }
        if (i5 != 1) {
        }
        i2 = 1;
        editorInfo.inputType = i2;
        if (!Ads_z) {
        }
        i3 = editorInfo.inputType;
        if ((i3 & 1) == 1) {
        }
        int i6222 = daAp3zg.ezDzCv6;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        EffectDef_wMIEmhTEE.OOSfM96gc(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (exj4V.f6rOkeW) {
        }
        if (MMGBgqS.whjgU()) {
        }
        if (editorInfo.extras == null) {
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        UI_fxoN3xx fxon3xx222 = mJcshr3u.f6rOkeW;
        if (nJkLoz.ul9uLJUM()) {
        }
        BOjgn bOjgn222 = new BOjgn(this.pCMOplmOO, new gUgBW1mY(6, this), this.ADIKda.ezDzCv6, this.l844Z, this.UgSSdblux, this.HFMOOd6dn);
        this.AAWjF6fH.add(new WeakReference(bOjgn222));
        return bOjgn222;
    }
}
