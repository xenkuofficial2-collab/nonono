package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.SystemClock;
import java.Ads_io.DataInputStream;
import java.Ads_io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class JCr8p implements j0 {
    public final Object AAWjF6fH;
    public volatile Object ADIKda;

    public JCr8p() {
        this.AAWjF6fH = new CopyOnWriteArraySet();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0128 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0129  */
    @Override // defpackage.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m0 ul9uLJUM(q0 q0Var) {
        qh qhVar;
        qh qhVar2;
        Map l844Z = q0Var.l844Z();
        int size = l844Z.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i = 0;
        for (Map.Entry entry : l844Z.entrySet()) {
            strArr[i] = (String) entry.getKey();
            strArr2[i] = (String) entry.getValue();
            i++;
        }
        ph phVar = new ph(q0Var.QVd7WzeM, strArr, strArr2);
        h32 h32Var = h32.YjE2wtb2;
        h32Var.QVd7WzeM.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            pq pqVar = new pq();
            AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5((Object) this, (Object) pqVar, false);
            mc mcVar = new mc(this, pqVar);
            Context context = (Context) this.AAWjF6fH;
            Looper l844Z2 = h32Var.rGxYDgGQl.l844Z();
            Object obj = vsGKLV7.f6rOkeW;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            this.ADIKda = new Ads_ca(context, l844Z2, Token.GENEXPR, rzxh6a5, mcVar);
            ((Ads_ca) this.ADIKda).yzolvGg();
            th thVar = new th(this, phVar);
            jq jqVar = kq.f6rOkeW;
            h2YQEP DeqBrqJkz = PoseTrack_fr1.DeqBrqJkz(PoseTrack_fr1.nxY6Wnl(pqVar, thVar, jqVar), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.m1spDNHM)).intValue(), TimeUnit.MILLISECONDS, kq.ul9uLJUM);
            DeqBrqJkz.l844Z(new Net_uc(5, this), jqVar);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) DeqBrqJkz.get();
            h32Var.QVd7WzeM.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            StringBuilder sb = new StringBuilder(String.valueOf(elapsedRealtime2).length() + 32);
            sb.append("Http assets remote cache took ");
            sb.append(elapsedRealtime2);
            sb.append("ms");
            s90.f6rOkeW(sb.toString());
            Parcelable.Creator<qh> creator = qh.CREATOR;
            if (parcelFileDescriptor != null) {
                DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
                try {
                    try {
                        int readInt = dataInputStream.readInt();
                        byte[] bArr = new byte[readInt];
                        dataInputStream.readFully(bArr, 0, readInt);
                        EffectDef_vg0.v1apS(dataInputStream);
                        Parcel obtain = Parcel.obtain();
                        try {
                            obtain.unmarshall(bArr, 0, readInt);
                            obtain.setDataPosition(0);
                            qh createFromParcel = creator.createFromParcel(obtain);
                            obtain.recycle();
                            qhVar = createFromParcel;
                        } catch (Throwable th) {
                            obtain.recycle();
                            throw th;
                        }
                    } catch (IOException unused) {
                        int i2 = s90.whjgU;
                        s90.l844Z();
                        EffectDef_vg0.v1apS(dataInputStream);
                    }
                    qhVar2 = qhVar;
                    if (qhVar2 != null) {
                        return null;
                    }
                    if (qhVar2.ADIKda) {
                        throw new s0(qhVar2.AAWjF6fH);
                    }
                    String[] strArr3 = qhVar2.yzolvGg;
                    String[] strArr4 = qhVar2.LyrUgTu;
                    if (strArr3.length != strArr4.length) {
                        return null;
                    }
                    HashMap hashMap = new HashMap();
                    for (int i3 = 0; i3 < strArr3.length; i3++) {
                        hashMap.put(strArr3[i3], strArr4[i3]);
                    }
                    return new m0(qhVar2.QVd7WzeM, qhVar2.ETXmI, hashMap, qhVar2.wZgCypW);
                } catch (Throwable th2) {
                    EffectDef_vg0.v1apS(dataInputStream);
                    throw th2;
                }
            }
            s90.ul9uLJUM("File descriptor Net_is empty, returning null.");
            qhVar = null;
            qhVar2 = qhVar;
            if (qhVar2 != null) {
            }
        } catch (InterruptedException | ExecutionException unused2) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
            StringBuilder sb2 = new StringBuilder(String.valueOf(elapsedRealtime3).length() + 32);
            sb2.append("Http assets remote cache took ");
            sb2.append(elapsedRealtime3);
            sb2.append("ms");
            s90.f6rOkeW(sb2.toString());
            return null;
        } catch (Throwable th3) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime;
            StringBuilder sb3 = new StringBuilder(String.valueOf(elapsedRealtime4).length() + 32);
            sb3.append("Http assets remote cache took ");
            sb3.append(elapsedRealtime4);
            sb3.append("ms");
            s90.f6rOkeW(sb3.toString());
            throw th3;
        }
    }

    public JCr8p(Context context) {
        this.AAWjF6fH = context;
    }
}
