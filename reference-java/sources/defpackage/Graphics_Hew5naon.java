package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import android.util.Base64;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.Serializable;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Graphics_Hew5naon implements th1 {
    public int AAWjF6fH;
    public int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;
    public Serializable yzolvGg;

    @Override // defpackage.qs1
    public int ADIKda(byte[] bArr, int i, int i2) {
        th1 th1Var = (th1) this.QVd7WzeM;
        int i3 = this.AAWjF6fH;
        if (i3 == 0) {
            byte[] bArr2 = (byte[]) this.yzolvGg;
            int i4 = 0;
            if (th1Var.ADIKda(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int ADIKda = th1Var.ADIKda(bArr3, i4, i6);
                        if (ADIKda != -1) {
                            i4 += ADIKda;
                            i6 -= ADIKda;
                        }
                    }
                    while (i5 > 0) {
                        int i7 = i5 - 1;
                        if (bArr3[i7] != 0) {
                            break;
                        }
                        i5 = i7;
                    }
                    if (i5 > 0) {
                        l62 l62Var = (l62) this.ETXmI;
                        xi0 xi0Var = new xi0(i5, bArr3);
                        long max = !l62Var.ETXmI ? l62Var.ADIKda : Math.max(l62Var.yzolvGg.v1apS(true), l62Var.ADIKda);
                        int wG8XtF = xi0Var.wG8XtF();
                        Y9v3dfF5 y9v3dfF5 = l62Var.QVd7WzeM;
                        y9v3dfF5.getClass();
                        y9v3dfF5.whjgU(wG8XtF, xi0Var);
                        y9v3dfF5.ul9uLJUM(max, 1, wG8XtF, 0, null);
                        l62Var.ETXmI = true;
                    }
                }
                i3 = this.ADIKda;
                this.AAWjF6fH = i3;
            }
            return -1;
        }
        int ADIKda2 = th1Var.ADIKda(bArr, i, Math.min(i3, i2));
        if (ADIKda2 != -1) {
            this.AAWjF6fH -= ADIKda2;
        }
        return ADIKda2;
    }

    @Override // defpackage.th1
    /* renamed from: ETXmI */
    public void mo307ETXmI() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.th1
    public void LyrUgTu(es1 es1Var) {
        es1Var.getClass();
        ((th1) this.QVd7WzeM).LyrUgTu(es1Var);
    }

    @Override // defpackage.th1
    public Uri UgSSdblux() {
        return ((th1) this.QVd7WzeM).UgSSdblux();
    }

    public JSONObject ezDzCv6() {
        String str;
        String encodeToString;
        int i = this.AAWjF6fH;
        int i2 = this.ADIKda;
        ApplicationInfo applicationInfo = (ApplicationInfo) this.ETXmI;
        Context context = (Context) this.QVd7WzeM;
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = applicationInfo.packageName;
            oj0 oj0Var = UI_d22.ETXmI;
            Context context2 = F2hTx.f6rOkeW(context).ADIKda;
            jSONObject.put("name", context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(str2, 0)));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("packageName", applicationInfo.packageName);
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        Drawable drawable = null;
        try {
            str = UI_d22.jFnKp(context);
        } catch (RemoteException unused2) {
            str = null;
        }
        jSONObject.put("adMobAppId", str);
        if (((String) this.yzolvGg).isEmpty()) {
            try {
                js0 f6rOkeW = F2hTx.f6rOkeW(context);
                String str3 = applicationInfo.packageName;
                Context context3 = f6rOkeW.ADIKda;
                ApplicationInfo applicationInfo2 = context3.getPackageManager().getApplicationInfo(str3, 0);
                context3.getPackageManager().getApplicationLabel(applicationInfo2);
                drawable = context3.getPackageManager().getApplicationIcon(applicationInfo2);
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            if (drawable == null) {
                encodeToString = "";
            } else {
                drawable.setBounds(0, 0, i2, i);
                Bitmap createBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                drawable.draw(new Canvas(createBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.yzolvGg = encodeToString;
        }
        if (!((String) this.yzolvGg).isEmpty()) {
            jSONObject.put("icon", (String) this.yzolvGg);
            jSONObject.put("iconWidthPx", i2);
            jSONObject.put("iconHeightPx", i);
        }
        return jSONObject;
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [int[], java.Ads_io.Serializable] */
    public int f6rOkeW(long j) {
        int i = this.ADIKda + 1;
        long[] jArr = (long[]) this.QVd7WzeM;
        int length = jArr.length;
        if (i > length) {
            int i2 = length * 2;
            long[] jArr2 = new long[i2];
            int[] iArr = new int[i2];
            vgE25n5N.VIhQS3(jArr, jArr2, 0, 0, jArr.length);
            vgE25n5N.Je7HgT(0, 0, 14, (int[]) this.ETXmI, iArr);
            this.QVd7WzeM = jArr2;
            this.ETXmI = iArr;
        }
        int i3 = this.ADIKda;
        this.ADIKda = i3 + 1;
        int length2 = ((int[]) this.yzolvGg).length;
        if (this.AAWjF6fH >= length2) {
            int i4 = length2 * 2;
            ?? r2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                r2[i5] = i6;
                i5 = i6;
            }
            vgE25n5N.Je7HgT(0, 0, 14, (int[]) this.yzolvGg, r2);
            this.yzolvGg = r2;
        }
        int i7 = this.AAWjF6fH;
        int[] iArr2 = (int[]) this.yzolvGg;
        this.AAWjF6fH = iArr2[i7];
        long[] jArr3 = (long[]) this.QVd7WzeM;
        jArr3[i3] = j;
        ((int[]) this.ETXmI)[i3] = i7;
        iArr2[i7] = i3;
        while (i3 > 0) {
            int Ads_i8 = ((i3 + 1) >> 1) - 1;
            if (EffectDef_kpF3wsvz.lfEweIeJ(jArr3[Ads_i8], j) <= 0) {
                break;
            }
            whjgU(Ads_i8, i3);
            i3 = Ads_i8;
        }
        return i7;
    }

    @Override // defpackage.th1
    public Map pCMOplmOO() {
        return ((th1) this.QVd7WzeM).pCMOplmOO();
    }

    @Override // defpackage.th1
    public long ul9uLJUM(ek1 ek1Var) {
        throw new UnsupportedOperationException();
    }

    public void whjgU(int i, int i2) {
        long[] jArr = (long[]) this.QVd7WzeM;
        int[] iArr = (int[]) this.ETXmI;
        int[] iArr2 = (int[]) this.yzolvGg;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }
}
