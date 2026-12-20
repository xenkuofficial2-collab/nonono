.class public final LJHk8tbuKP;
.super LDt3zE4z;
.source "SourceFile"


# instance fields
.field public final K9OlLG:LPoseTrack_fPHcPXCO;


# direct methods
.method public constructor <init>(LPoseTrack_fPHcPXCO;)V
    .locals 0

    invoke-direct {p0}, LqJUVbflLJ;-><init>()V

    iput-object p1, p0, LJHk8tbuKP;->K9OlLG:LPoseTrack_fPHcPXCO;

    return-void
.end method


# virtual methods
.method public final VqSO4Lt()Z
    .locals 0

    const/4 p0, 0x1

    return p0
.end method

.method public final qLct9R1Ik(Ljava/lang/Throwable;)V
    .locals 1

    invoke-virtual {p0}, LDt3zE4z;->K9OlLG()LGrnGlHY1B;

    move-result-object p1

    iget-object p0, p0, LJHk8tbuKP;->K9OlLG:LPoseTrack_fPHcPXCO;

    invoke-virtual {p0, p1}, LPoseTrack_fPHcPXCO;->LyrUgTu(LGrnGlHY1B;)Ljava/lang/Throwable;

    move-result-object p1

    invoke-virtual {p0}, LPoseTrack_fPHcPXCO;->LjzdkTaiR()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LPoseTrack_fPHcPXCO;->ETXmI:LSkjdi;

    check-cast v0, LLpWftIoY;

    invoke-virtual {v0, p1}, LLpWftIoY;->yzolvGg(Ljava/lang/Throwable;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p1}, LPoseTrack_fPHcPXCO;->K9OlLG(Ljava/lang/Throwable;)Z

    invoke-virtual {p0}, LPoseTrack_fPHcPXCO;->LjzdkTaiR()Z

    move-result p1

    if-nez p1, :cond_2

    invoke-virtual {p0}, LPoseTrack_fPHcPXCO;->ETXmI()V

    :cond_2
    :goto_1
    return-void
.end method
