package defpackage;

import android.content.Context;
import com.angkin.keyflow.nativeverify.NativeIdentity;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.DataInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class VPJTV {
    public static final byte[] f6rOkeW;
    public static volatile DataModel_YFwOZ whjgU;

    static {
        int[] iArr = {49, 63, 35, 60, 54, 53, 45, Token.CASE, 42, 40, 53, Token.CASE, 41, 50, 59, 62, 63, 40, Token.CASE, 44, Token.COLON};
        byte[] bArr = new byte[21];
        for (int i = 0; i < 21; i++) {
            bArr[i] = (byte) (iArr[i] ^ 90);
        }
        f6rOkeW = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Type inference failed for: r2v0, types: [DataModel_QTFpCLH] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String ezDzCv6(Context context, oaLkD oalkd) {
        byte[] qTFpCLH;
        boolean Ads_z;
        byte[] bArr;
        String whjgU2;
        oalkd.getClass();
        String ul9uLJUM = ul9uLJUM(kTEmRQrkC.f6rOkeW(kTEmRQrkC.ezDzCv6(context)), oalkd);
        if (ul9uLJUM != null) {
            return ul9uLJUM;
        }
        DataModel_YFwOZ yFwOZ = whjgU;
        if (yFwOZ != null) {
            Object obj = yFwOZ.ADIKda;
            if (obj instanceof DataModel_QTFpCLH) {
                obj = null;
            }
            bArr = (byte[]) obj;
        } else {
            try {
                whjgU2 = NativeIdentity.f6rOkeW.whjgU(context);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (whjgU2 != null && whjgU2.length() == 64) {
                qTFpCLH = new byte[32];
                for (int i = 0; i < 32; i++) {
                    int i2 = i * 2;
                    int digit = Character.digit(whjgU2.charAt(i2), 16);
                    int digit2 = Character.digit(whjgU2.charAt(i2 + 1), 16);
                    if (digit >= 0 && digit2 >= 0) {
                        qTFpCLH[i] = (byte) (digit2 | (digit << 4));
                    }
                }
                Ads_z = qTFpCLH instanceof DataModel_QTFpCLH;
                byte[] bArr2 = qTFpCLH;
                if (Ads_z) {
                    bArr2 = null;
                }
                bArr = bArr2;
                whjgU = new DataModel_YFwOZ(bArr);
            }
            qTFpCLH = 0;
            Ads_z = qTFpCLH instanceof DataModel_QTFpCLH;
            byte[] bArr22 = qTFpCLH;
            if (Ads_z) {
            }
            bArr = bArr22;
            whjgU = new DataModel_YFwOZ(bArr);
        }
        if (bArr != null) {
            return l844Z(bArr, oalkd);
        }
        return null;
    }

    public static oaLkD f6rOkeW(byte[] bArr) {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        try {
            if (dataInputStream.readByte() != 1) {
                throw new IllegalArgumentException("bad frame");
            }
            byte[] bArr2 = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(bArr2);
            byte[] bArr3 = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(bArr3);
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, dataInputStream.readUnsignedByte());
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
            Iterator it = rinpGNjq6.iterator();
            while (((vga4y9f) it).QVd7WzeM) {
                ((vga4y9f) it).nextInt();
                byte[] bArr4 = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(bArr4);
                byte[] bArr5 = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(bArr5);
                arrayList.add(new NShhRRyN1(bArr4, bArr5));
            }
            oaLkD oalkd = new oaLkD(bArr2, bArr3, arrayList);
            dataInputStream.close();
            return oalkd;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                EffectDef_ts0.DeqBrqJkz(dataInputStream, th);
                throw th2;
            }
        }
    }

    public static String l844Z(byte[] bArr, oaLkD oalkd) {
        byte[] bArr2;
        Object qTFpCLH;
        Object qTFpCLH2;
        oalkd.getClass();
        ArrayList arrayList = oalkd.ezDzCv6;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bArr2 = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            NShhRRyN1 nShhRRyN1 = (NShhRRyN1) obj;
            try {
                qTFpCLH2 = whjgU(bArr, nShhRRyN1.f6rOkeW, nShhRRyN1.whjgU);
            } catch (Throwable th) {
                qTFpCLH2 = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                qTFpCLH2 = null;
            }
            bArr2 = (byte[]) qTFpCLH2;
            if (bArr2 != null) {
                break;
            }
        }
        if (bArr2 == null) {
            return null;
        }
        try {
            qTFpCLH = new String(whjgU(bArr2, oalkd.f6rOkeW, oalkd.whjgU), ePEtAg9.f6rOkeW);
        } catch (Throwable th2) {
            qTFpCLH = new DataModel_QTFpCLH(th2);
        }
        return (String) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    public static String ul9uLJUM(List list, oaLkD oalkd) {
        oalkd.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(f6rOkeW);
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            digest.getClass();
            String l844Z = l844Z(digest, oalkd);
            if (l844Z != null) {
                return l844Z;
            }
        }
        return null;
    }

    public static byte[] whjgU(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(Token.CATCH, bArr2));
        byte[] doFinal = cipher.doFinal(bArr3);
        doFinal.getClass();
        return doFinal;
    }
}
