package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.AEADBadTagException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class DRR6J {
    public Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public Object whjgU;

    public DRR6J(int i) {
        this.f6rOkeW = i;
        switch (i) {
            case 3:
                this.whjgU = null;
                this.ezDzCv6 = new Object();
                break;
            case 4:
            default:
                this.ezDzCv6 = new int[2];
                break;
            case 5:
                pq pqVar = new pq();
                this.whjgU = pqVar;
                this.ezDzCv6 = new AtomicInteger(0);
                GLRender_qv0 qv0Var = new GLRender_qv0(this);
                pqVar.l844Z(new Ads_z71(pqVar, 0, qv0Var), kq.pCMOplmOO);
                break;
        }
    }

    public byte[] AAWjF6fH(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() < 16) {
            Analytics_BvM6dqV.QVd7WzeM("ciphertext too short");
            return null;
        }
        int position = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(position);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((IkXwYNXjC) this.ezDzCv6).j8bBm6Bc(0, bArr).get(bArr4);
            int length = bArr2.length;
            int i = length & 15;
            int i2 = i == 0 ? length : (length + 16) - i;
            int remaining = byteBuffer.remaining();
            int i3 = remaining % 16;
            int i4 = (i3 == 0 ? remaining : (remaining + 16) - i3) + i2;
            ByteBuffer order = ByteBuffer.allocate(i4 + 16).order(ByteOrder.LITTLE_ENDIAN);
            order.put(bArr2);
            order.position(i2);
            order.put(byteBuffer);
            order.position(i4);
            order.putLong(length);
            order.putLong(remaining);
            if (!MessageDigest.isEqual(EffectDef_p54LN8d.nATouEU(bArr4, order.array()), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(position);
            IkXwYNXjC ikXwYNXjC = (IkXwYNXjC) this.whjgU;
            ikXwYNXjC.getClass();
            ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
            if (bArr.length != ikXwYNXjC.lfEweIeJ()) {
                int lfEweIeJ = ikXwYNXjC.lfEweIeJ();
                throw new GeneralSecurityException(H6OWkXZ5h.wZgCypW("The nonce length (in bytes) must be ", lfEweIeJ, new StringBuilder(String.valueOf(lfEweIeJ).length() + 36)));
            }
            int remaining2 = byteBuffer.remaining();
            int i5 = remaining2 / 64;
            for (int i6 = 0; i6 < i5 + 1; i6++) {
                ByteBuffer j8bBm6Bc = ikXwYNXjC.j8bBm6Bc(ikXwYNXjC.ADIKda + i6, bArr);
                if (i6 == i5) {
                    MediaCodec_L8WylxF6.j8bBm6Bc(allocate, byteBuffer, j8bBm6Bc, remaining2 % 64);
                } else {
                    MediaCodec_L8WylxF6.j8bBm6Bc(allocate, byteBuffer, j8bBm6Bc, 64);
                }
            }
            return allocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    public MessageDigest ADIKda() {
        synchronized (this.ezDzCv6) {
            MessageDigest messageDigest = (MessageDigest) this.whjgU;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i = 0; i < 2; i++) {
                try {
                    this.whjgU = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return (MessageDigest) this.whjgU;
        }
    }

    public void ETXmI() {
        switch (this.f6rOkeW) {
            case 2:
                try {
                    ((oq) this.whjgU).nxY6Wnl(((PIWWIs) this.ezDzCv6).ADIKda);
                    break;
                } catch (RemoteException e) {
                    s90.ADIKda(e, "#007 Could not call remote method.");
                    return;
                }
            default:
                ((pq) this.whjgU).whjgU(new Exception());
                break;
        }
    }

    public abstract int[] HFMOOd6dn(int i);

    public void K9OlLG(String str) {
        try {
            ((UI_zs) this.ezDzCv6).ul9uLJUM("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    public void LyrUgTu(String str, Throwable th) {
        ((pq) this.whjgU).whjgU(th);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.lpcPh4q)).booleanValue()) {
            h32.YjE2wtb2.pCMOplmOO.l844Z(str, th);
        }
    }

    public void QVd7WzeM(rq rqVar, qq qqVar) {
        WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(this, rqVar, qqVar);
        pq pqVar = (pq) this.whjgU;
        pqVar.l844Z(new Ads_z71(pqVar, 0, utE8I3HR0), kq.pCMOplmOO);
    }

    public String UgSSdblux() {
        String str = (String) this.whjgU;
        if (str != null) {
            return str;
        }
        EffectDef_kpF3wsvz.IlzY9q("text");
        throw null;
    }

    public int[] ezDzCv6(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.ezDzCv6;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public Object l844Z(Context context) {
        Context context2;
        if (this.ezDzCv6 == null) {
            GLRender_Nah0nt.rj2oTU(context);
            int i = mIuZtFwRG.ezDzCv6;
            try {
                context2 = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                context2 = null;
            }
            if (context2 == null) {
                throw new QALzkRA("Could not get remote context.");
            }
            try {
                this.ezDzCv6 = ul9uLJUM((IBinder) context2.getClassLoader().loadClass((String) this.whjgU).newInstance());
            } catch (ClassNotFoundException e) {
                throw new QALzkRA("Could not load creator class.", e);
            } catch (IllegalAccessException e2) {
                throw new QALzkRA("Could not access creator.", e2);
            } catch (InstantiationException e3) {
                throw new QALzkRA("Could not instantiate creator.", e3);
            }
        }
        return this.ezDzCv6;
    }

    public abstract IkXwYNXjC pCMOplmOO(int i, byte[] bArr);

    public abstract Object ul9uLJUM(IBinder iBinder);

    public void wZgCypW(int i, int i2, int i3, int i4) {
        try {
            ((UI_zs) this.ezDzCv6).ul9uLJUM("onSizeChanged", new JSONObject().put("x", i).put("y", i2).put("width", i3).put("height", i4));
        } catch (JSONException unused) {
            int i5 = s90.whjgU;
            s90.l844Z();
        }
    }

    public abstract int[] whjgU(int i);

    public void yzolvGg(String str) {
        try {
            JSONObject put = new JSONObject().put("message", str).put("action", (String) this.whjgU);
            UI_zs zsVar = (UI_zs) this.ezDzCv6;
            if (zsVar != null) {
                zsVar.ul9uLJUM("onError", put);
            }
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    public DRR6J(String str) {
        this.f6rOkeW = 1;
        this.whjgU = str;
    }

    public DRR6J(Context context, PIWWIs pIWWIs) {
        this.f6rOkeW = 2;
        if (EffectDef_t4.f6rOkeW == null) {
            synchronized (EffectDef_t4.class) {
                try {
                    if (EffectDef_t4.f6rOkeW == null) {
                        t1 t1Var = Ads_k3.HFMOOd6dn.whjgU;
                        Ads_nj njVar = new Ads_nj();
                        t1Var.getClass();
                        EffectDef_t4.f6rOkeW = (oq) new Ads_b(t1Var, context, njVar).ul9uLJUM(context, false);
                    }
                } finally {
                }
            }
        }
        this.whjgU = EffectDef_t4.f6rOkeW;
        context.getApplicationContext();
        this.ezDzCv6 = pIWWIs;
    }

    public DRR6J(byte[] bArr) {
        this.f6rOkeW = 7;
        if (PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
            this.whjgU = pCMOplmOO(1, bArr);
            this.ezDzCv6 = pCMOplmOO(0, bArr);
        } else {
            Analytics_BvM6dqV.QVd7WzeM("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
    }

    public /* synthetic */ DRR6J(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.ezDzCv6 = obj;
        this.whjgU = obj2;
    }
}
