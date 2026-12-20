.class Ldev/palettelab/PaletteLabPanel$27$1;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel$27;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Ldev/palettelab/PaletteLabPanel$27;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel$27;)V
    .registers 2

    .prologue
    .line 462
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$27$1;->this$1:Ldev/palettelab/PaletteLabPanel$27;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .prologue
    .line 464
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$27$1;->this$1:Ldev/palettelab/PaletteLabPanel$27;

    iget-object v0, v0, Ldev/palettelab/PaletteLabPanel$27;->val$b:Ljava/lang/String;

    invoke-static {v0}, Ldev/palettelab/PaletteCore;->gen(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 465
    iget-object v1, p0, Ldev/palettelab/PaletteLabPanel$27$1;->this$1:Ldev/palettelab/PaletteLabPanel$27;

    iget-object v1, v1, Ldev/palettelab/PaletteLabPanel$27;->this$0:Ldev/palettelab/PaletteLabPanel;

    # getter for: Ldev/palettelab/PaletteLabPanel;->ui:Landroid/os/Handler;
    invoke-static {v1}, Ldev/palettelab/PaletteLabPanel;->access$300(Ldev/palettelab/PaletteLabPanel;)Landroid/os/Handler;

    move-result-object v1

    new-instance v2, Ldev/palettelab/PaletteLabPanel$27$1$1;

    invoke-direct {v2, p0, v0}, Ldev/palettelab/PaletteLabPanel$27$1$1;-><init>(Ldev/palettelab/PaletteLabPanel$27$1;Ljava/util/List;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 472
    return-void
.end method
