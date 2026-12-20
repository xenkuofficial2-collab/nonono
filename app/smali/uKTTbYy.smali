.class public final LuKTTbYy;
.super LEffectDef_lr;
.source "SourceFile"


# instance fields
.field public final K9OlLG:LWorkMgr_w0;


# direct methods
.method public constructor <init>(LvcdmTr;LdLG4I;I)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LWorkMgr_w0;

    const/16 v1, 0xa

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LWorkMgr_w0;-><init>(IB)V

    new-instance v1, Lfey44x;

    invoke-direct {v1, p2, p1}, Lfey44x;-><init>(LdLG4I;LvcdmTr;)V

    invoke-virtual {v0, p3, v1}, LWorkMgr_w0;->ezDzCv6(ILWN7Mk0L2;)V

    iput-object v0, p0, LuKTTbYy;->K9OlLG:LWorkMgr_w0;

    return-void
.end method


# virtual methods
.method public final nccOKIk2y()LWorkMgr_w0;
    .locals 0

    iget-object p0, p0, LuKTTbYy;->K9OlLG:LWorkMgr_w0;

    return-object p0
.end method
