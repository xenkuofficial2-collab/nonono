package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class j1 extends dr1 {
    public final /* synthetic */ int VqSO4Lt;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ j1(String str, int i) {
        super(str);
        this.VqSO4Lt = i;
    }

    private final void l844Z(ByteBuffer byteBuffer) {
    }

    @Override // defpackage.dr1
    public final void ezDzCv6(ByteBuffer byteBuffer) {
        switch (this.VqSO4Lt) {
            case 0:
                byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
                break;
        }
    }
}
