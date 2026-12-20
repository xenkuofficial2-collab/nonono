package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.K1RHrz;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Graphics_Zhxy6 {
    public static final Graphics_VeIeXWM f6rOkeW;

    static {
        int maxMemory = (int) (Runtime.getRuntime().maxMemory() / 8);
        if (maxMemory < 4194304) {
            maxMemory = 4194304;
        }
        f6rOkeW = new Graphics_VeIeXWM(maxMemory, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ezDzCv6(Context context, dxk4a dxk4aVar, int i, ZoQjxgQI zoQjxgQI) {
        ak0CbKR2 ak0cbkr2;
        int i2;
        String str;
        Bitmap bitmap;
        if (zoQjxgQI instanceof ak0CbKR2) {
            ak0cbkr2 = (ak0CbKR2) zoQjxgQI;
            int i3 = ak0cbkr2.QVd7WzeM;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ak0cbkr2.QVd7WzeM = i3 - Integer.MIN_VALUE;
                Object obj = ak0cbkr2.AAWjF6fH;
                i2 = ak0cbkr2.QVd7WzeM;
                Graphics_VeIeXWM veIeXWM = f6rOkeW;
                if (i2 != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    String str2 = dxk4aVar.f6rOkeW + "@" + i;
                    Bitmap bitmap2 = (Bitmap) veIeXWM.get(str2);
                    if (bitmap2 != null) {
                        return bitmap2;
                    }
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    Graphics_cGuGna cgugna = new Graphics_cGuGna(context, dxk4aVar, i, (Skjdi) null);
                    ak0cbkr2.ADIKda = str2;
                    ak0cbkr2.QVd7WzeM = 1;
                    Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, cgugna, ak0cbkr2);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (K54fJgGL == chvqd) {
                        return chvqd;
                    }
                    obj = K54fJgGL;
                    str = str2;
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = ak0cbkr2.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                bitmap = (Bitmap) obj;
                if (bitmap != null) {
                }
                return bitmap;
            }
        }
        ak0cbkr2 = new ak0CbKR2(zoQjxgQI);
        Object obj2 = ak0cbkr2.AAWjF6fH;
        i2 = ak0cbkr2.QVd7WzeM;
        Graphics_VeIeXWM veIeXWM2 = f6rOkeW;
        if (i2 != 0) {
        }
        bitmap = (Bitmap) obj2;
        if (bitmap != null) {
        }
        return bitmap;
    }

    public static final void f6rOkeW(Context context, dxk4a dxk4aVar, int i, xxxBs8 xxxbs8, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        int i4;
        dxk4a dxk4aVar2;
        Object dH2cbX;
        Integer num;
        bcOBOeMNL bcoboemnl;
        context.getClass();
        dxk4aVar.getClass();
        Object obj = dxk4aVar.f6rOkeW;
        a9wpCYS.tGbU5au(1429342820);
        if ((i2 & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(context) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(dxk4aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 = i;
            i3 |= a9wpCYS.l844Z(i4) ? 256 : Token.CATCH;
        } else {
            i4 = i;
        }
        if ((i2 & 3072) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= a9wpCYS.ADIKda(i5TUgJER) ? 16384 : 8192;
        }
        int i5 = i3;
        if (a9wpCYS.EdgpIq(i5 & 1, (i5 & 9363) != 9362)) {
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(obj);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == obj2) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == obj2) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf2;
            Integer valueOf = Integer.valueOf(i4);
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(dxk4aVar) | ((i5 & 896) == 256);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf3 == obj2) {
                num = valueOf;
                bcoboemnl = bcoboemnl3;
                dH2cbX = new Graphics_DH2cbX(context, dxk4aVar, i4, bcoboemnl, bcoboemnl2, null);
                dxk4aVar2 = dxk4aVar;
                a9wpCYS.IlzY9q(dH2cbX);
            } else {
                num = valueOf;
                dH2cbX = NypfFTf3;
                bcoboemnl = bcoboemnl3;
                dxk4aVar2 = dxk4aVar;
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(obj, num, (HZG6iE9) dH2cbX, a9wpCYS);
            xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(xxxbs8, XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            Bitmap bitmap = (Bitmap) bcoboemnl2.getValue();
            if (bitmap != null) {
                a9wpCYS.rinpGNjq6(2092654415);
                Timeline_an1.AAWjF6fH(new Graphics_d1CbL(bitmap), dxk4aVar2.whjgU, K1RHrz.ezDzCv6, pK9WRK.f6rOkeW, a9wpCYS, 24960, 232);
                a9wpCYS.VqSO4Lt(false);
            } else {
                if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                    a9wpCYS.rinpGNjq6(2092909762);
                    i5TUgJER.whjgU(BJ6if9D7.f6rOkeW, a9wpCYS, Integer.valueOf(((i5 >> 9) & Token.DOT) | 6));
                } else {
                    a9wpCYS.rinpGNjq6(2086264292);
                }
                a9wpCYS.VqSO4Lt(false);
            }
            a9wpCYS.VqSO4Lt(true);
        } else {
            dxk4aVar2 = dxk4aVar;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new dRC05Fb(context, dxk4aVar2, i, xxxbs8, i5TUgJER, i2);
        }
    }

    public static final Bitmap whjgU(Context context, dxk4a dxk4aVar, int i) {
        dxk4aVar.getClass();
        Uri uri = dxk4aVar.f6rOkeW;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(context, uri);
            byte[] embeddedPicture = mediaMetadataRetriever.getEmbeddedPicture();
            if (embeddedPicture == null) {
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i2 = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length, options);
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            if (i3 > 0 && i4 > 0) {
                while (true) {
                    i3 /= 2;
                    if (i3 < i || (i4 = i4 / 2) < i) {
                        break;
                    }
                    i2 *= 2;
                }
            }
            options2.inSampleSize = i2;
            return BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length, options2);
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused) {
            }
        }
    }
}
