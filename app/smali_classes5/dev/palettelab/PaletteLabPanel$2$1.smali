.class Ldev/palettelab/PaletteLabPanel$2$1;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel$2;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Ldev/palettelab/PaletteLabPanel$2;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel$2;)V
    .registers 2

    .prologue
    .line 118
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$2$1;->this$1:Ldev/palettelab/PaletteLabPanel$2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .prologue
    const/4 v1, 0x1

    .line 118
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$2$1;->this$1:Ldev/palettelab/PaletteLabPanel$2;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    # setter for: Ldev/palettelab/PaletteLabPanel;->packReady:Z
    invoke-static {v0, v1}, Ldev/palettelab/PaletteLabPanel;->access$102(Ldev/palettelab/PaletteLabPanel;Z)Z

    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$2$1;->this$1:Ldev/palettelab/PaletteLabPanel$2;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$2;->this$0:Ldev/palettelab/PaletteLabPanel;

    const-wide/16 v2, 0x0

    # invokes: Ldev/palettelab/PaletteLabPanel;->requestGen(ZJ)V
    invoke-static {v0, v1, v2, v3}, Ldev/palettelab/PaletteLabPanel;->access$200(Ldev/palettelab/PaletteLabPanel;ZJ)V

    return-void
.end method
