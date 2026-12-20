package defpackage;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class Ee9CXeMs {
    public static final byte f6rOkeW = Byte.parseByte("01110000", 2);
    public static final byte whjgU = Byte.parseByte("00001111", 2);

    public static String f6rOkeW() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte Ads_b = array[0];
        array[16] = Ads_b;
        array[0] = (byte) ((Ads_b & whjgU) | f6rOkeW);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }
}
