package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipAirPlaySockets.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0015J\b\u0010\u0015\u001a\u00020\u0014H\u0015J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\bH\u0014J\b\u0010\u0017\u001a\u00020\bH\u0014J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u0014J\u001c\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u001c\u0010 \u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010!\u001a\u00020\u0005H\u0014J\u001a\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010&\u001a\u00020%2\u0006\u0010#\u001a\u00020\bH\u0016¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/network/NoOpDatagramSocketImpl;", "Ljava/net/DatagramSocketImpl;", "<init>", "()V", "create", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bind", "lport", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "laddr", "Ljava/net/InetAddress;", "send", "p", "Ljava/net/DatagramPacket;", "peek", "i", "peekData", "receive", "setTTL", "ttl", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getTTL", "setTimeToLive", "getTimeToLive", "join", "inetaddr", "leave", "joinGroup", "mcastaddr", "Ljava/net/SocketAddress;", "netIf", "Ljava/net/NetworkInterface;", "leaveGroup", "close", "setOption", "optID", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getOption", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class NoOpDatagramSocketImpl extends java.net.DatagramSocketImpl {
    @Override // java.net.DatagramSocketImpl
    protected void bind(int lport, java.net.InetAddress laddr) {
    }

    @Override // java.net.DatagramSocketImpl
    protected void close() {
    }

    @Override // java.net.DatagramSocketImpl
    protected void create() {
    }

    @Override // java.net.DatagramSocketImpl
    @kotlin.Deprecated(message = "Deprecated in Java")
    protected byte getTTL() {
        return (byte) 0;
    }

    @Override // java.net.DatagramSocketImpl
    protected int getTimeToLive() {
        return 0;
    }

    @Override // java.net.DatagramSocketImpl
    protected void join(java.net.InetAddress inetaddr) {
    }

    @Override // java.net.DatagramSocketImpl
    protected void joinGroup(java.net.SocketAddress mcastaddr, java.net.NetworkInterface netIf) {
    }

    @Override // java.net.DatagramSocketImpl
    protected void leave(java.net.InetAddress inetaddr) {
    }

    @Override // java.net.DatagramSocketImpl
    protected void leaveGroup(java.net.SocketAddress mcastaddr, java.net.NetworkInterface netIf) {
    }

    @Override // java.net.DatagramSocketImpl
    protected int peek(java.net.InetAddress i) {
        return 0;
    }

    @Override // java.net.DatagramSocketImpl
    protected int peekData(java.net.DatagramPacket p) {
        return 0;
    }

    @Override // java.net.DatagramSocketImpl
    protected void receive(java.net.DatagramPacket p) {
    }

    @Override // java.net.DatagramSocketImpl
    protected void send(java.net.DatagramPacket p) {
    }

    @Override // java.net.SocketOptions
    public void setOption(int optID, java.lang.Object value) {
    }

    @Override // java.net.DatagramSocketImpl
    @kotlin.Deprecated(message = "Deprecated in Java")
    protected void setTTL(byte ttl) {
    }

    @Override // java.net.DatagramSocketImpl
    protected void setTimeToLive(int ttl) {
    }

    @Override // java.net.SocketOptions
    public java.lang.Object getOption(int optID) {
        return 0;
    }
}
