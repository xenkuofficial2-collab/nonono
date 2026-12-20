package defpackage;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes2.dex */
public final class hs extends SSLSocketFactory {
    public final SSLSocketFactory f6rOkeW = (SSLSocketFactory) SSLSocketFactory.getDefault();
    public final /* synthetic */ Net_is whjgU;

    public hs(Net_is isVar) {
        this.whjgU = isVar;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i) {
        Socket createSocket = this.f6rOkeW.createSocket(str, i);
        f6rOkeW(createSocket);
        return createSocket;
    }

    public final void f6rOkeW(Socket socket) {
        Net_is isVar = this.whjgU;
        int i = isVar.nccOKIk2y;
        if (i > 0) {
            socket.setReceiveBufferSize(i);
        }
        if (socket != null) {
            isVar.efpUr.add(socket);
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f6rOkeW.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f6rOkeW.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        Socket createSocket = this.f6rOkeW.createSocket(str, i, inetAddress, i2);
        f6rOkeW(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i) {
        Socket createSocket = this.f6rOkeW.createSocket(inetAddress, i);
        f6rOkeW(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        Socket createSocket = this.f6rOkeW.createSocket(inetAddress, i, inetAddress2, i2);
        f6rOkeW(createSocket);
        return createSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i, boolean Ads_z) {
        Socket createSocket = this.f6rOkeW.createSocket(socket, str, i, Ads_z);
        f6rOkeW(createSocket);
        return createSocket;
    }
}
