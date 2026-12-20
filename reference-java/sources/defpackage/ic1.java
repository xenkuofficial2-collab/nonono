package defpackage;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public abstract class ic1 {
    public static final BigInteger HFMOOd6dn;
    public static final BigInteger UgSSdblux;
    public static final long[] ezDzCv6;
    public static final long[] f6rOkeW;
    public static final fc1[] l844Z;
    public static final BigInteger pCMOplmOO;
    public static final fc1[][] ul9uLJUM;
    public static final long[] whjgU;

    static {
        BigInteger subtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        UgSSdblux = subtract;
        BigInteger mod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(subtract)).mod(subtract);
        HFMOOd6dn = mod;
        BigInteger mod2 = BigInteger.valueOf(2L).multiply(mod).mod(subtract);
        pCMOplmOO = mod2;
        BigInteger valueOf = BigInteger.valueOf(2L);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger modPow = valueOf.modPow(subtract.subtract(bigInteger).divide(BigInteger.valueOf(4L)), subtract);
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5();
        BigInteger mod3 = BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(subtract)).mod(subtract);
        rzxh6a5.AAWjF6fH = mod3;
        BigInteger multiply = mod3.pow(2).subtract(bigInteger).multiply(mod.multiply(mod3.pow(2)).add(bigInteger).modInverse(subtract));
        BigInteger modPow2 = multiply.modPow(subtract.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), subtract);
        if (!modPow2.pow(2).subtract(multiply).mod(subtract).equals(BigInteger.ZERO)) {
            modPow2 = modPow2.multiply(modPow).mod(subtract);
        }
        if (modPow2.testBit(0)) {
            modPow2 = subtract.subtract(modPow2);
        }
        rzxh6a5.ADIKda = modPow2;
        f6rOkeW = EffectDef_q6Jrxn.HyZdy(whjgU(mod));
        whjgU = EffectDef_q6Jrxn.HyZdy(whjgU(mod2));
        ezDzCv6 = EffectDef_q6Jrxn.HyZdy(whjgU(modPow));
        ul9uLJUM = (fc1[][]) Array.newInstance((Class<?>) fc1.class, 32, 8);
        AssetMgmt_rZXh6A5 rzxh6a52 = rzxh6a5;
        for (int i = 0; i < 32; i++) {
            AssetMgmt_rZXh6A5 rzxh6a53 = rzxh6a52;
            for (int i2 = 0; i2 < 8; i2++) {
                ul9uLJUM[i][i2] = ezDzCv6(rzxh6a53);
                rzxh6a53 = f6rOkeW(rzxh6a53, rzxh6a52);
            }
            for (int i3 = 0; i3 < 8; i3++) {
                rzxh6a52 = f6rOkeW(rzxh6a52, rzxh6a52);
            }
        }
        AssetMgmt_rZXh6A5 f6rOkeW2 = f6rOkeW(rzxh6a5, rzxh6a5);
        l844Z = new fc1[8];
        for (int i4 = 0; i4 < 8; i4++) {
            l844Z[i4] = ezDzCv6(rzxh6a5);
            rzxh6a5 = f6rOkeW(rzxh6a5, f6rOkeW2);
        }
    }

    public static fc1 ezDzCv6(AssetMgmt_rZXh6A5 rzxh6a5) {
        BigInteger add = ((BigInteger) rzxh6a5.AAWjF6fH).add((BigInteger) rzxh6a5.ADIKda);
        BigInteger bigInteger = UgSSdblux;
        return new fc1(EffectDef_q6Jrxn.HyZdy(whjgU(add.mod(bigInteger))), EffectDef_q6Jrxn.HyZdy(whjgU(((BigInteger) rzxh6a5.AAWjF6fH).subtract((BigInteger) rzxh6a5.ADIKda).mod(bigInteger))), EffectDef_q6Jrxn.HyZdy(whjgU(pCMOplmOO.multiply((BigInteger) rzxh6a5.ADIKda).multiply((BigInteger) rzxh6a5.AAWjF6fH).mod(bigInteger))));
    }

    public static AssetMgmt_rZXh6A5 f6rOkeW(AssetMgmt_rZXh6A5 rzxh6a5, AssetMgmt_rZXh6A5 rzxh6a52) {
        AssetMgmt_rZXh6A5 rzxh6a53 = new AssetMgmt_rZXh6A5();
        BigInteger multiply = HFMOOd6dn.multiply(((BigInteger) rzxh6a5.ADIKda).multiply((BigInteger) rzxh6a52.ADIKda).multiply((BigInteger) rzxh6a5.AAWjF6fH).multiply((BigInteger) rzxh6a52.AAWjF6fH));
        BigInteger bigInteger = UgSSdblux;
        BigInteger mod = multiply.mod(bigInteger);
        BigInteger add = ((BigInteger) rzxh6a5.ADIKda).multiply((BigInteger) rzxh6a52.AAWjF6fH).add(((BigInteger) rzxh6a52.ADIKda).multiply((BigInteger) rzxh6a5.AAWjF6fH));
        BigInteger bigInteger2 = BigInteger.ONE;
        rzxh6a53.ADIKda = add.multiply(bigInteger2.add(mod).modInverse(bigInteger)).mod(bigInteger);
        rzxh6a53.AAWjF6fH = ((BigInteger) rzxh6a5.AAWjF6fH).multiply((BigInteger) rzxh6a52.AAWjF6fH).add(((BigInteger) rzxh6a5.ADIKda).multiply((BigInteger) rzxh6a52.ADIKda)).multiply(bigInteger2.subtract(mod).modInverse(bigInteger)).mod(bigInteger);
        return rzxh6a53;
    }

    public static byte[] whjgU(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        System.arraycopy(byteArray, 0, bArr, 32 - length, length);
        for (int i = 0; i < 16; i++) {
            byte Ads_b = bArr[i];
            int i2 = 31 - i;
            bArr[i] = bArr[i2];
            bArr[i2] = Ads_b;
        }
        return bArr;
    }
}
