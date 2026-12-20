.class public final LkAN64NTt;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final ezDzCv6:LGraphics_vIPEtc6;

.field public final f6rOkeW:LDataModel_rDGEZzxE;

.field public final whjgU:LGLRender_Bf9bOH;


# direct methods
.method public constructor <init>(LXZ0nn4ut;LhykPaUvU;LDataModel_rDGEZzxE;)V
    .locals 2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LkAN64NTt;->f6rOkeW:LDataModel_rDGEZzxE;

    new-instance p3, LGLRender_Bf9bOH;

    const/16 v0, 0x13

    invoke-direct {p3, v0, p0}, LGLRender_Bf9bOH;-><init>(ILjava/lang/Object;)V

    iput-object p3, p0, LkAN64NTt;->whjgU:LGLRender_Bf9bOH;

    new-instance p3, LGraphics_vIPEtc6;

    new-instance v0, LNet_UkNN4wF;

    const/4 v1, 0x7

    invoke-direct {v0, v1, p0}, LNet_UkNN4wF;-><init>(ILjava/lang/Object;)V

    invoke-direct {p3, p1, p2, v0}, LGraphics_vIPEtc6;-><init>(LOeH2scV0n;LhykPaUvU;LIq5AhYq;)V

    iput-object p3, p0, LkAN64NTt;->ezDzCv6:LGraphics_vIPEtc6;

    return-void
.end method
