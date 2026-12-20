.class public final synthetic LcOKyi;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdLG4I;


# instance fields
.field public final synthetic AAWjF6fH:LGLRender_q04aYW;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:Ljava/util/Map;

.field public final synthetic QVd7WzeM:LNt31MBi;


# direct methods
.method public synthetic constructor <init>(LGLRender_q04aYW;LNt31MBi;Ljava/util/Map;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LcOKyi;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LcOKyi;->AAWjF6fH:LGLRender_q04aYW;

    iput-object p2, p0, LcOKyi;->QVd7WzeM:LNt31MBi;

    iput-object p3, p0, LcOKyi;->ETXmI:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;LGLRender_q04aYW;LNt31MBi;)V
    .locals 1

    .line 13
    const/4 v0, 0x0

    iput v0, p0, LcOKyi;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LcOKyi;->ETXmI:Ljava/util/Map;

    iput-object p2, p0, LcOKyi;->AAWjF6fH:LGLRender_q04aYW;

    iput-object p3, p0, LcOKyi;->QVd7WzeM:LNt31MBi;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LcOKyi;->ADIKda:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    iget-object v3, p0, LcOKyi;->ETXmI:Ljava/util/Map;

    iget-object v4, p0, LcOKyi;->QVd7WzeM:LNt31MBi;

    iget-object p0, p0, LcOKyi;->AAWjF6fH:LGLRender_q04aYW;

    check-cast p1, Lkwxop;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p0, LGLRender_q04aYW;->NypfFTf:LGLRender_SrdR2Jx6;

    if-eqz v4, :cond_0

    move p1, v1

    goto :goto_0

    :cond_0
    move p1, v2

    :goto_0
    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    move v1, v2

    :goto_1
    invoke-virtual {p0, p1, v1}, LGLRender_SrdR2Jx6;->ul9uLJUM(ZZ)Ledw6U7;

    move-result-object p0

    return-object p0

    :pswitch_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v3, :cond_2

    iget-object p1, p0, LGLRender_q04aYW;->udFZ2CUi:LGLRender_iAknp;

    iget-object p0, p0, LGLRender_q04aYW;->nxY6Wnl:LGLRender_GAGLBUT;

    iget-boolean p0, p0, LGLRender_GAGLBUT;->whjgU:Z

    invoke-virtual {p1, p0}, LGLRender_iAknp;->yzolvGg(Z)Ledw6U7;

    move-result-object p0

    goto :goto_3

    :cond_2
    iget-object p0, p0, LGLRender_q04aYW;->nxY6Wnl:LGLRender_GAGLBUT;

    if-eqz v4, :cond_3

    goto :goto_2

    :cond_3
    move v1, v2

    :goto_2
    invoke-virtual {p0, v1}, LGLRender_GAGLBUT;->ezDzCv6(Z)Ledw6U7;

    move-result-object p0

    :goto_3
    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
